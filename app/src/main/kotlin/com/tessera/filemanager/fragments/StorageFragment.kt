package com.tessera.filemanager.fragments

import android.annotation.SuppressLint
import android.app.Activity
import android.app.usage.StorageStatsManager
import android.content.ContentResolver
import android.content.Context
import android.content.Intent
import android.os.Handler
import android.os.Looper
import android.os.storage.StorageManager
import android.provider.MediaStore
import android.provider.Settings
import android.util.AttributeSet
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.core.os.bundleOf
import com.tessera.commons.extensions.beGone
import com.tessera.commons.extensions.getProperBackgroundColor
import com.tessera.commons.extensions.beVisible
import com.tessera.commons.extensions.beVisibleIf
import com.tessera.commons.extensions.fadeIn
import com.tessera.commons.extensions.formatSize
import com.tessera.commons.extensions.getIsPathDirectory
import com.tessera.commons.extensions.getLongValue
import com.tessera.commons.extensions.getProperPrimaryColor
import com.tessera.commons.extensions.getStringValue
import com.tessera.commons.extensions.normalizeString
import com.tessera.commons.extensions.queryCursor
import com.tessera.commons.extensions.showErrorToast
import com.tessera.commons.helpers.SHORT_ANIMATION_DURATION
import com.tessera.commons.helpers.VIEW_TYPE_GRID
import com.tessera.commons.helpers.VIEW_TYPE_LIST
import com.tessera.commons.helpers.ensureBackgroundThread
import com.tessera.commons.models.FileDirItem
import com.tessera.commons.views.MyGridLayoutManager
import com.tessera.filemanager.R
import com.tessera.filemanager.activities.MimeTypesActivity
import com.tessera.filemanager.activities.SimpleActivity
import com.tessera.filemanager.adapters.ItemsAdapter
import com.tessera.filemanager.compose.StorageCategoryItem
import com.tessera.filemanager.compose.StorageScreen
import com.tessera.filemanager.compose.StorageImagesColor
import com.tessera.filemanager.compose.StorageVideosColor
import com.tessera.filemanager.compose.StorageAudioColor
import com.tessera.filemanager.compose.StorageDocumentsColor
import com.tessera.filemanager.compose.StorageArchivesColor
import com.tessera.filemanager.compose.StorageOtherColor
import com.tessera.filemanager.databinding.StorageFragmentBinding
import com.tessera.filemanager.extensions.config
import com.tessera.filemanager.extensions.getAllVolumeNames
import com.tessera.filemanager.helpers.ARCHIVES
import com.tessera.filemanager.helpers.AUDIO
import com.tessera.filemanager.helpers.DOCUMENTS
import com.tessera.filemanager.helpers.IMAGES
import com.tessera.filemanager.helpers.OTHERS
import com.tessera.filemanager.helpers.PRIMARY_VOLUME_NAME
import com.tessera.filemanager.helpers.SHOW_MIMETYPE
import com.tessera.filemanager.helpers.VIDEOS
import com.tessera.filemanager.helpers.VOLUME_NAME
import com.tessera.filemanager.helpers.archiveMimeTypes
import com.tessera.filemanager.helpers.extraAudioMimeTypes
import com.tessera.filemanager.helpers.extraDocumentMimeTypes
import com.tessera.filemanager.helpers.getListItemsFromFileDirItems
import com.tessera.filemanager.interfaces.ItemOperationsListener
import com.tessera.filemanager.models.ListItem
import java.util.Locale

class StorageFragment(
    context: Context,
    attributeSet: AttributeSet
) : MyViewPagerFragment<MyViewPagerFragment.StorageInnerBinding>(context, attributeSet), ItemOperationsListener {
    private val SIZE_DIVIDER = 100000
    private var allDeviceListItems = ArrayList<ListItem>()
    private var lastSearchedText = ""
    private lateinit var binding: StorageFragmentBinding

    // Compose 状态
    private val totalStorageText = mutableStateOf("...")
    private val freeStorageText = mutableStateOf("...")
    private val usageProgress = mutableFloatStateOf(0f)
    private val categories = mutableStateListOf<StorageCategoryItem>()

    // 存储各分类大小，用于计算环形进度
    private var totalStorageBytes = 0L
    private var primaryVolumeName = PRIMARY_VOLUME_NAME

    override fun onFinishInflate() {
        super.onFinishInflate()
        binding = StorageFragmentBinding.bind(this)
        innerBinding = StorageInnerBinding(binding)
    }

    override fun setupFragment(activity: SimpleActivity) {
        if (this.activity == null) {
            this.activity = activity
        }

        // 初始化分类列表
        initCategories()

        // 设置 Compose 内容
        binding.storageComposeView.setContent {
            StorageScreen(
                totalStorageText = totalStorageText.value,
                freeStorageText = freeStorageText.value,
                usageProgress = usageProgress.floatValue,
                categories = categories,
                onCategoryClick = { mimeType ->
                    launchMimetypeActivity(mimeType, primaryVolumeName)
                }
            )
        }

        ensureBackgroundThread {
            getVolumeStorageStats(context)
        }

        Handler(Looper.getMainLooper()).postDelayed({
            refreshFragment()
        }, 2000)
    }

    private fun initCategories() {
        categories.clear()
        categories.addAll(
            listOf(
                StorageCategoryItem(
                    name = context.getString(R.string.images),
                    sizeText = "...",
                    sizeUnit = "",
                    iconRes = R.mipmap.ic_storage_images,
                    color = StorageImagesColor,
                    progress = 0f,
                    mimeType = IMAGES
                ),
                StorageCategoryItem(
                    name = context.getString(R.string.videos),
                    sizeText = "...",
                    sizeUnit = "",
                    iconRes = R.mipmap.ic_storage_videos,
                    color = StorageVideosColor,
                    progress = 0f,
                    mimeType = VIDEOS
                ),
                StorageCategoryItem(
                    name = context.getString(R.string.audio),
                    sizeText = "...",
                    sizeUnit = "",
                    iconRes = R.mipmap.ic_storage_audio,
                    color = StorageAudioColor,
                    progress = 0f,
                    mimeType = AUDIO
                ),
                StorageCategoryItem(
                    name = context.getString(R.string.documents),
                    sizeText = "...",
                    sizeUnit = "",
                    iconRes = R.mipmap.ic_storage_documents,
                    color = StorageDocumentsColor,
                    progress = 0f,
                    mimeType = DOCUMENTS
                ),
                StorageCategoryItem(
                    name = context.getString(R.string.archives),
                    sizeText = "...",
                    sizeUnit = "",
                    iconRes = R.mipmap.ic_storage_archives,
                    color = StorageArchivesColor,
                    progress = 0f,
                    mimeType = ARCHIVES
                ),
                StorageCategoryItem(
                    name = context.getString(R.string.others),
                    sizeText = "...",
                    sizeUnit = "",
                    iconRes = R.mipmap.ic_storage_other,
                    color = StorageOtherColor,
                    progress = 0f,
                    mimeType = OTHERS
                )
            )
        )
    }

    override fun onResume(textColor: Int) {
        ensureBackgroundThread {
            getVolumeStorageStats(context)
        }
    }

    private fun launchMimetypeActivity(mimetype: String, volumeName: String) {
        Intent(context, MimeTypesActivity::class.java).apply {
            putExtra(SHOW_MIMETYPE, mimetype)
            putExtra(VOLUME_NAME, volumeName)
            context.startActivity(this)
        }
    }

    private fun getSizes(volumeName: String) {
        ensureBackgroundThread {
            val filesSize = getSizesByMimeType(volumeName)
            val fileSizeImages = filesSize[IMAGES]!!
            val fileSizeVideos = filesSize[VIDEOS]!!
            val fileSizeAudios = filesSize[AUDIO]!!
            val fileSizeDocuments = filesSize[DOCUMENTS]!!
            val fileSizeArchives = filesSize[ARCHIVES]!!
            val fileSizeOthers = filesSize[OTHERS]!!

            post {
                updateCategory(0, fileSizeImages)
                updateCategory(1, fileSizeVideos)
                updateCategory(2, fileSizeAudios)
                updateCategory(3, fileSizeDocuments)
                updateCategory(4, fileSizeArchives)
                updateCategory(5, fileSizeOthers)
            }
        }
    }

    private fun updateCategory(index: Int, sizeBytes: Long) {
        if (index >= categories.size) return
        val formatted = sizeBytes.formatSize()
        val parts = formatted.split(" ")
        val sizeText = parts.getOrElse(0) { "0" }
        val sizeUnit = parts.getOrElse(1) { "B" }
        val progress = if (totalStorageBytes > 0) sizeBytes.toFloat() / totalStorageBytes else 0f

        categories[index] = categories[index].copy(
            sizeText = sizeText,
            sizeUnit = sizeUnit,
            progress = progress
        )
    }

    private fun getSizesByMimeType(volumeName: String): HashMap<String, Long> {
        val uri = MediaStore.Files.getContentUri(volumeName)
        val projection = arrayOf(
            MediaStore.Files.FileColumns.SIZE,
            MediaStore.Files.FileColumns.MIME_TYPE,
            MediaStore.Files.FileColumns.DATA
        )

        var imagesSize = 0L
        var videosSize = 0L
        var audioSize = 0L
        var documentsSize = 0L
        var archivesSize = 0L
        var othersSize = 0L
        try {
            context.queryCursor(uri, projection) { cursor ->
                try {
                    val mimeType =
                        cursor.getStringValue(MediaStore.Files.FileColumns.MIME_TYPE)?.lowercase(Locale.getDefault())
                    val size = cursor.getLongValue(MediaStore.Files.FileColumns.SIZE)
                    if (mimeType == null) {
                        if (size > 0 && size != 4096L) {
                            val path = cursor.getStringValue(MediaStore.Files.FileColumns.DATA)
                            if (!context.getIsPathDirectory(path)) {
                                othersSize += size
                            }
                        }
                        return@queryCursor
                    }

                    when (mimeType.substringBefore("/")) {
                        "image" -> imagesSize += size
                        "video" -> videosSize += size
                        "audio" -> audioSize += size
                        "text" -> documentsSize += size
                        else -> {
                            when {
                                extraDocumentMimeTypes.contains(mimeType) -> documentsSize += size
                                extraAudioMimeTypes.contains(mimeType) -> audioSize += size
                                archiveMimeTypes.contains(mimeType) -> archivesSize += size
                                else -> othersSize += size
                            }
                        }
                    }
                } catch (_: Exception) {
                }
            }
        } catch (_: Exception) {
        }

        val mimeTypeSizes = HashMap<String, Long>().apply {
            put(IMAGES, imagesSize)
            put(VIDEOS, videosSize)
            put(AUDIO, audioSize)
            put(DOCUMENTS, documentsSize)
            put(ARCHIVES, archivesSize)
            put(OTHERS, othersSize)
        }

        return mimeTypeSizes
    }

    @SuppressLint("NewApi")
    private fun getVolumeStorageStats(context: Context) {
        val externalDirs = context.getExternalFilesDirs(null)
        val storageManager = context.getSystemService(AppCompatActivity.STORAGE_SERVICE) as StorageManager

        externalDirs.forEach { file ->
            val volumeName: String
            val totalStorageSpace: Long
            val freeStorageSpace: Long
            val storageVolume = storageManager.getStorageVolume(file) ?: return
            if (storageVolume.isPrimary) {
                volumeName = PRIMARY_VOLUME_NAME
                val storageStatsManager =
                    context.getSystemService(AppCompatActivity.STORAGE_STATS_SERVICE) as StorageStatsManager
                val uuid = StorageManager.UUID_DEFAULT
                totalStorageSpace = storageStatsManager.getTotalBytes(uuid)
                freeStorageSpace = storageStatsManager.getFreeBytes(uuid)
            } else {
                volumeName = storageVolume.uuid!!.lowercase(Locale.US)
                totalStorageSpace = file.totalSpace
                freeStorageSpace = file.freeSpace
            }

            primaryVolumeName = volumeName
            totalStorageBytes = totalStorageSpace

            post {
                totalStorageText.value = totalStorageSpace.formatSize()
                freeStorageText.value = freeStorageSpace.formatSize()
                usageProgress.floatValue = if (totalStorageSpace > 0) {
                    (totalStorageSpace - freeStorageSpace).toFloat() / totalStorageSpace
                } else 0f

                getSizes(volumeName)
            }
        }
    }

    override fun searchQueryChanged(text: String) {
        val normalizedText = text.normalizeString()
        lastSearchedText = text
        binding.apply {
            if (text.isNotEmpty()) {
                // 搜索激活时隐藏 Compose 存储内容，显示搜索覆盖层
                storageComposeView.beGone()
                searchHolder.setBackgroundColor(context.getProperBackgroundColor())
                if (searchHolder.alpha < 1f) {
                    searchHolder.fadeIn()
                }
            } else {
                searchHolder.animate().alpha(0f).setDuration(SHORT_ANIMATION_DURATION).withEndAction {
                    searchHolder.beGone()
                    // 搜索清空时恢复 Compose 存储内容
                    storageComposeView.beVisible()
                    (searchResultsList.adapter as? ItemsAdapter)?.updateItems(allDeviceListItems, text)
                }.start()
            }

            if (text.length == 1) {
                searchResultsList.beGone()
                searchPlaceholder.beVisible()
                searchPlaceholder2.beVisible()
                hideProgressBar()
            } else if (text.isEmpty()) {
                searchResultsList.beGone()
                hideProgressBar()
            } else {
                showProgressBar()
                ensureBackgroundThread {
                    val filtered = allDeviceListItems.filter {
                        it.mName.normalizeString().contains(normalizedText, true)
                    }.toMutableList() as ArrayList<ListItem>

                    if (lastSearchedText != text) {
                        return@ensureBackgroundThread
                    }

                    (context as? Activity)?.runOnUiThread {
                        (searchResultsList.adapter as? ItemsAdapter)?.updateItems(filtered, text)
                        searchResultsList.beVisible()
                        searchPlaceholder.beVisibleIf(filtered.isEmpty())
                        searchPlaceholder2.beGone()
                        hideProgressBar()
                    }
                }
            }
        }
    }

    private fun setupLayoutManager() {
        if (context!!.config.getFolderViewType("") == VIEW_TYPE_GRID) {
            currentViewType = VIEW_TYPE_GRID
            setupGridLayoutManager()
        } else {
            currentViewType = VIEW_TYPE_LIST
            setupListLayoutManager()
        }

        binding.searchResultsList.adapter = null
        addItems()
    }

    private fun setupGridLayoutManager() {
        val layoutManager = binding.searchResultsList.layoutManager as MyGridLayoutManager
        layoutManager.spanCount = context?.config?.fileColumnCnt ?: 3
    }

    private fun setupListLayoutManager() {
        val layoutManager = binding.searchResultsList.layoutManager as MyGridLayoutManager
        layoutManager.spanCount = 1
    }

    private fun addItems() {
        ItemsAdapter(context as SimpleActivity, ArrayList(), this, binding.searchResultsList, false, null, false) {
            clickedPath((it as FileDirItem).path)
        }.apply {
            binding.searchResultsList.adapter = this
        }
    }

    private fun getAllFiles(volumeName: String): ArrayList<FileDirItem> {
        val fileDirItems = ArrayList<FileDirItem>()
        val showHidden = context?.config?.shouldShowHidden() ?: return fileDirItems
        val uri = MediaStore.Files.getContentUri(volumeName)
        val projection = arrayOf(
            MediaStore.Files.FileColumns.DATA,
            MediaStore.Files.FileColumns.DISPLAY_NAME,
            MediaStore.Files.FileColumns.SIZE,
            MediaStore.Files.FileColumns.DATE_MODIFIED
        )

        try {
            val queryArgs = bundleOf(
                ContentResolver.QUERY_ARG_SORT_COLUMNS to arrayOf(MediaStore.Files.FileColumns.DATE_MODIFIED),
                ContentResolver.QUERY_ARG_SORT_DIRECTION to ContentResolver.QUERY_SORT_DIRECTION_DESCENDING
            )

            context?.contentResolver?.query(uri, projection, queryArgs, null)?.use { cursor ->
                if (cursor.moveToFirst()) {
                    do {
                        try {
                            val name = cursor.getStringValue(MediaStore.Files.FileColumns.DISPLAY_NAME)
                            if (!showHidden && name.startsWith(".")) {
                                continue
                            }

                            val size = cursor.getLongValue(MediaStore.Files.FileColumns.SIZE)
                            if (size == 0L) {
                                continue
                            }

                            val path = cursor.getStringValue(MediaStore.Files.FileColumns.DATA)
                            val lastModified = cursor.getLongValue(MediaStore.Files.FileColumns.DATE_MODIFIED) * 1000
                            fileDirItems.add(FileDirItem(path, name, false, 0, size, lastModified))
                        } catch (_: Exception) {
                        }
                    } while (cursor.moveToNext())
                }
            }
        } catch (e: Exception) {
            context?.showErrorToast(e)
        }

        return fileDirItems
    }

    private fun showProgressBar() {
        binding.progressBar.show()
    }

    private fun hideProgressBar() {
        binding.progressBar.hide()
    }

    private fun getRecyclerAdapter() = binding.searchResultsList.adapter as? ItemsAdapter

    override fun refreshFragment() {
        ensureBackgroundThread {
            val volumeNames = activity?.getAllVolumeNames() ?: return@ensureBackgroundThread
            val fileDirItems = volumeNames.map { getAllFiles(it) }.flatten()
            allDeviceListItems = getListItemsFromFileDirItems(ArrayList(fileDirItems))
        }
        setupLayoutManager()
    }

    override fun deleteFiles(files: ArrayList<FileDirItem>) {
        handleFileDeleting(files, false)
    }

    override fun selectedPaths(paths: ArrayList<String>) {}

    override fun setupDateTimeFormat() {
        getRecyclerAdapter()?.updateDateTimeFormat()
    }

    override fun setupFontSize() {
        getRecyclerAdapter()?.updateFontSizes()
    }

    override fun toggleFilenameVisibility() {
        getRecyclerAdapter()?.updateDisplayFilenamesInGrid()
    }

    override fun columnCountChanged() {
        (binding.searchResultsList.layoutManager as MyGridLayoutManager).spanCount = context!!.config.fileColumnCnt
        getRecyclerAdapter()?.apply {
            notifyItemRangeChanged(0, listItems.size)
        }
    }

    override fun finishActMode() {
        getRecyclerAdapter()?.finishActMode()
    }
}
