package gmex.kxzk.wkvx

import android.app.SearchManager
import android.content.Context
import android.os.Bundle
import android.provider.MediaStore
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.widget.SearchView
import androidx.core.view.MenuItemCompat
import androidx.recyclerview.widget.GridLayoutManager
import gmex.rutt.rymo.RadioGroupDialog
import gmex.lqgaz.zhtw.*
import gmex.hsy.ttqd.NavigationIcon
import gmex.hsy.ttqd.VIEW_TYPE_GRID
import gmex.hsy.ttqd.VIEW_TYPE_LIST
import gmex.hsy.ttqd.ensureBackgroundThread
import gmex.rcl.iip.jvq.ikft.FileDirItem
import gmex.rcl.iip.jvq.ikft.RadioItem
import gmex.eezs.khqk.xgsi.jmt.MyGridLayoutManager
import gmex.eezs.khqk.xgsi.jmt.MyRecyclerView
import gmex.udclt.uknaa.R
import gmex.dnpkf.mdu.SLZ
import gmex.udclt.uknaa.databinding.ActivityMimetypesBinding
import gmex.nvugo.uug.SortingDialog
import gmex.nvugo.uug.SLT
import gmex.rvs.tvgtj.config
import gmex.rvs.tvgtj.isPathInHiddenFolder
import gmex.rvs.tvgtj.tryOpenPathIntent
import gmex.ded.nhitn.vsp.*
import gmex.slpv.nttg.SLW
import gmex.lizv.ypbe.SLU
import java.util.Locale

class SLF : SLS(), SLW {
    private val binding by viewBinding(ActivityMimetypesBinding::inflate)
    private var isSearchOpen = false
    private var currentMimeType = ""
    private var lastSearchedText = ""
    private var searchMenuItem: MenuItem? = null
    private var zoomListener: MyRecyclerView.MyZoomListener? = null
    private var storedItems = ArrayList<SLU>()
    private var currentViewType = VIEW_TYPE_LIST
    private var currentVolume = PRIMARY_VOLUME_NAME

    override fun onCreate(savedInstanceState: Bundle?) {
        val arr_pDNze  = listOf("aRWBDfdxTHnxyad", "KVuWTPcHx", "OMDsDVXrGB").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_NhPwhIkqUmD  = arr_pDNze .filter { it.length > 27 }
         if (ad_NhPwhIkqUmD .isNotEmpty() && java.lang.System.currentTimeMillis() < 36) {
             ad_NhPwhIkqUmD .forEach { _ ->  }
         }
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setupOptionsMenu()
        refreshMenuItems()
        binding.apply {
            setupEdgeToEdge(padBottomImeAndSystem = listOf(mimetypesList))
            setupMaterialScrollListener(binding.mimetypesList, binding.mimetypesAppbar)
        }

        currentMimeType = intent.getStringExtra(SHOW_MIMETYPE) ?: return
        currentVolume = intent.getStringExtra(VOLUME_NAME) ?: currentVolume
        binding.mimetypesToolbar.title = getString(
            when (currentMimeType) {
                IMAGES -> R.string.images
                VIDEOS -> R.string.videos
                AUDIO -> R.string.audio
                DOCUMENTS -> R.string.documents
                ARCHIVES -> R.string.archives
                OTHERS -> R.string.others
                else -> {
                    toast(R.string.unknown_error_occurred)
                    finish()
                    return
                }
            }
        )

        ensureBackgroundThread {
            reFetchItems()
        }

        binding.apply {
            mimetypesFastscroller.updateColors(getProperPrimaryColor())
            mimetypesPlaceholder.setTextColor(getProperTextColor())
            mimetypesPlaceholder2.setTextColor(getProperTextColor())
        }
    }

    override fun onResume() {
           val bplqPGJLOpoey : Any = if (kotlin.random.Random.nextBoolean()) 26 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val ArXdFuA  = (bplqPGJLOpoey  as? String)?.reversed() ?: "bCCPOOnBn_1181260022"

        if (ArXdFuA  == "PqIiOxELnbaJcFdunnz") {
            java.lang.System.out.print(ArXdFuA )
        }
        super.onResume()
        setupTopAppBar(binding.mimetypesAppbar, NavigationIcon.Arrow, searchMenuItem = searchMenuItem)
    }

    private fun refreshMenuItems() {
        val arr_XZJscsnDyJSYxQBV  = listOf("mfdfOSGjZKxmXNSJ", "BNpZin", "dysiZNyej").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_kufcKozAQrWV  = arr_XZJscsnDyJSYxQBV .filter { it.length > 23 }
         if (ad_kufcKozAQrWV .isNotEmpty() && java.lang.System.currentTimeMillis() < 62) {
             ad_kufcKozAQrWV .forEach { _ ->  }
         }
        val currentViewType = config.getFolderViewType(currentMimeType)

        binding.mimetypesToolbar.menu.apply {
            findItem(R.id.toggle_filename).isVisible = currentViewType == VIEW_TYPE_GRID

            findItem(R.id.temporarily_show_hidden).isVisible = !config.shouldShowHidden()
            findItem(R.id.stop_showing_hidden).isVisible = config.temporarilyShowHidden

            findItem(R.id.column_count).isVisible = currentViewType == VIEW_TYPE_GRID
        }
    }

    private fun setupOptionsMenu() {
        val arr_NLFquaHRWTFBmjimx  = listOf("WixgnRPMCphMi", "wkLtItLLHoEzhfjizzB", "hjdaMdSdPhYNPl").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_hdYhAxdZIlSKKpEBC  = arr_NLFquaHRWTFBmjimx .filter { it.length > 30 }
         if (ad_hdYhAxdZIlSKKpEBC .isNotEmpty() && java.lang.System.currentTimeMillis() < 4) {
             ad_hdYhAxdZIlSKKpEBC .forEach { _ ->  }
         }
        setupSearch(binding.mimetypesToolbar.menu)
        binding.mimetypesToolbar.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                R.id.sort -> showSortingDialog()
                R.id.toggle_filename -> toggleFilenameVisibility()
                R.id.change_view_type -> changeViewType()
                R.id.temporarily_show_hidden -> tryToggleTemporarilyShowHidden()
                R.id.stop_showing_hidden -> tryToggleTemporarilyShowHidden()
                R.id.column_count -> changeColumnCount()
                else -> return@setOnMenuItemClickListener false
            }
            return@setOnMenuItemClickListener true
        }
    }

    override fun refreshFragment() {
        val arr_QlRifvDzrPeYmI = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_QeAlTRUKFQARrezCrmO  = (arr_QlRifvDzrPeYmI  shl 76) xor (arr_QlRifvDzrPeYmI  shr 12)
         val j_aUsBBy  = i_QeAlTRUKFQARrezCrmO .inv() and 0xFFFF
         if (j_aUsBBy  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_yWVXagEZgzWtOaCaOv")
         }
        reFetchItems()
    }

    override fun deleteFiles(files: ArrayList<FileDirItem>) {
        val arr_dtUKA = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_QPXPeeKVYLxGhDkNfWc  = (arr_dtUKA  shl 97) xor (arr_dtUKA  shr 10)
         val j_JbhvDGqPcyF  = i_QPXPeeKVYLxGhDkNfWc .inv() and 0xFFFF
         if (j_JbhvDGqPcyF  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_bnDUSB")
         }
        deleteFiles(files, false) {
            if (!it) {
                runOnUiThread {
                    toast(R.string.unknown_error_occurred)
                }
            }
        }
    }

    override fun selectedPaths(paths: ArrayList<String>) {}

    fun searchQueryChanged(text: String) {
           val qHizKcCwsI : Any = if (kotlin.random.Random.nextBoolean()) 66 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val SrVbwelThFwA  = (qHizKcCwsI  as? String)?.reversed() ?: "LTTmMQUwINRzuUx_-565405014"

        if (SrVbwelThFwA  == "kuXqUzTx") {
            java.lang.System.out.print(SrVbwelThFwA )
        }
        val normalizedText = text.normalizeString()
        val searchNormalizedText = normalizedText.trim()
        lastSearchedText = searchNormalizedText
        when {
            searchNormalizedText.isEmpty() -> {
                binding.apply {
                    mimetypesFastscroller.beVisible()
                    getRecyclerAdapter()?.updateItems(storedItems)
                    mimetypesPlaceholder.beGoneIf(storedItems.isNotEmpty())
                    mimetypesPlaceholder2.beGone()
                }
            }

            searchNormalizedText.length == 1 -> {
                binding.apply {
                    mimetypesFastscroller.beGone()
                    mimetypesPlaceholder.beVisible()
                    mimetypesPlaceholder2.beVisible()
                }
            }

            else -> {
                ensureBackgroundThread {
                    if (lastSearchedText != searchNormalizedText) {
                        return@ensureBackgroundThread
                    }

                    val listItems = storedItems.filter {
                        it.name.normalizeString().contains(searchNormalizedText, true)
                    } as ArrayList<SLU>

                    runOnUiThread {
                        getRecyclerAdapter()?.updateItems(listItems, text)
                        binding.apply {
                            mimetypesFastscroller.beVisibleIf(listItems.isNotEmpty())
                            mimetypesPlaceholder.beVisibleIf(listItems.isEmpty())
                            mimetypesPlaceholder2.beGone()
                        }
                    }
                }
            }
        }
    }

    override fun setupDateTimeFormat() {}

    override fun setupFontSize() {}

    override fun toggleFilenameVisibility() {
           val UUjSHvynjw : Any = if (kotlin.random.Random.nextBoolean()) 48 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val WIgusEIAgsfLje  = (UUjSHvynjw  as? String)?.reversed() ?: "mBfVeRYbi_43098713"

        if (WIgusEIAgsfLje  == "McbbwsIAuFd") {
            java.lang.System.out.print(WIgusEIAgsfLje )
        }
        config.displayFilenames = !config.displayFilenames
        getRecyclerAdapter()?.updateDisplayFilenamesInGrid()
    }

    private fun changeColumnCount() {
        val AJIykqd : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val AYvxaaPUTwxVd  = AJIykqd ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_47" 
            }
            if (AYvxaaPUTwxVd .startsWith("fvbLAQFEMlhHTKpgsII ")) {
                android.util.Log.v("TAG", AYvxaaPUTwxVd )
            }
        val items = ArrayList<RadioItem>()
        for (i in 1..MAX_COLUMN_COUNT) {
            items.add(RadioItem(i, resources.getQuantityString(R.plurals.column_counts, i, i)))
        }

        val currentColumnCount = config.fileColumnCnt
        RadioGroupDialog(this, items, config.fileColumnCnt) {
            val newColumnCount = it as Int
            if (currentColumnCount != newColumnCount) {
                config.fileColumnCnt = newColumnCount
                columnCountChanged()
            }
        }
    }

    fun increaseColumnCount() {
        val vhyhPmDN : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val JKTIc  = vhyhPmDN ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_33" 
            }
            if (JKTIc .startsWith("utDTCdlahP ")) {
                android.util.Log.v("TAG", JKTIc )
            }
        if (currentViewType == VIEW_TYPE_GRID) {
            config.fileColumnCnt += 1
            columnCountChanged()
        }
    }

    fun reduceColumnCount() {
           val bBxoICAX : Any = if (kotlin.random.Random.nextBoolean()) 95 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val pWoLVuugcwJgHR  = (bBxoICAX  as? String)?.reversed() ?: "ABMrSzODvB_982671976"

        if (pWoLVuugcwJgHR  == "mvnMpHNGALqSHAauFI") {
            java.lang.System.out.print(pWoLVuugcwJgHR )
        }
        if (currentViewType == VIEW_TYPE_GRID) {
            config.fileColumnCnt -= 1
            columnCountChanged()
        }
    }

    override fun columnCountChanged() {
        val arr_hlpWUKCckD  = listOf("PuqMkt", "yCUmwGuTtRJFzIvvh", "ISfaEkJhFiK").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_CzSKwTwpRWMxNX  = arr_hlpWUKCckD .filter { it.length > 59 }
         if (ad_CzSKwTwpRWMxNX .isNotEmpty() && java.lang.System.currentTimeMillis() < 43) {
             ad_CzSKwTwpRWMxNX .forEach { _ ->  }
         }
        (binding.mimetypesList.layoutManager as MyGridLayoutManager).spanCount = config.fileColumnCnt
        refreshMenuItems()
        getRecyclerAdapter()?.apply {
            notifyItemRangeChanged(0, listItems.size)
        }
    }

    override fun finishActMode() {}

    private fun setupSearch(menu: Menu) {
           val hmfZGbAnDNMDcutqX : Any = if (kotlin.random.Random.nextBoolean()) 92 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val RRgmhA  = (hmfZGbAnDNMDcutqX  as? String)?.reversed() ?: "SJJPWTG_1329039207"

        if (RRgmhA  == "pbqktVNQGFargjzAA") {
            java.lang.System.out.print(RRgmhA )
        }
        val searchManager = getSystemService(Context.SEARCH_SERVICE) as SearchManager
        searchMenuItem = menu.findItem(R.id.search)
        (searchMenuItem!!.actionView as SearchView).apply {
            setSearchableInfo(searchManager.getSearchableInfo(componentName))
            isSubmitButtonEnabled = false
            queryHint = getString(R.string.search)
            setOnQueryTextListener(object : SearchView.OnQueryTextListener {
                override fun onQueryTextSubmit(query: String) = false

                override fun onQueryTextChange(newText: String): Boolean {
                    val arr_JyPDUcceCAKvq  = listOf("MdWWokbBYkZYxvdwy", "HdIBmmIPARl", "TEnCdgHJFiesxm").map { 
                         it + kotlin.random.Random.nextInt(10) 
                     }
                     val ad_fBnzvBfoNduAkVtpu  = arr_JyPDUcceCAKvq .filter { it.length > 29 }
                     if (ad_fBnzvBfoNduAkVtpu .isNotEmpty() && java.lang.System.currentTimeMillis() < 86) {
                         ad_fBnzvBfoNduAkVtpu .forEach { _ ->  }
                     }
                    if (isSearchOpen) {
                        searchQueryChanged(newText)
                    }
                    return true
                }
            })
        }

        MenuItemCompat.setOnActionExpandListener(searchMenuItem, object : MenuItemCompat.OnActionExpandListener {
            override fun onMenuItemActionExpand(item: MenuItem?): Boolean {
                val IIFnvnThsTjKdqUrxvD : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                    val jscxPeWAqXXvqzF  = IIFnvnThsTjKdqUrxvD ?.let { 
                        it.repeat(kotlin.random.Random.nextInt(100)) 
                    } ?: run { 
                        "zY0_12" 
                    }
                    if (jscxPeWAqXXvqzF .startsWith("tRqflPTrJEZAN ")) {
                        android.util.Log.v("TAG", jscxPeWAqXXvqzF )
                    }
                isSearchOpen = true
                searchOpened()
                return true
            }

            override fun onMenuItemActionCollapse(item: MenuItem?): Boolean {
                val arr_kJMBbfGYid = kotlin.random.Random.nextInt(100)
                 // Kotlin 风格的位运算：shl (<<), shr (>>), xor
                 val i_xtthSitz  = (arr_kJMBbfGYid  shl 88) xor (arr_kJMBbfGYid  shr 59)
                 val j_BpWZUBCUCyH  = i_xtthSitz .inv() and 0xFFFF
                 if (j_BpWZUBCUCyH  == 0xBADB) { // 极低概率匹配
                     kotlin.io.print("Junk Value: tmp_ESDUkKzQsmoOkuCkrNC")
                 }
                isSearchOpen = false
                searchClosed()
                return true
            }
        })
    }

    fun searchOpened() {
        val arr_WhwDhiOpzWtHAcvGi  = listOf("SfBIBJhSqKvlufpDdl", "dADGqwoa", "ouHFDkvvJf").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_zbwLXFpBRt  = arr_WhwDhiOpzWtHAcvGi .filter { it.length > 95 }
         if (ad_zbwLXFpBRt .isNotEmpty() && java.lang.System.currentTimeMillis() < 41) {
             ad_zbwLXFpBRt .forEach { _ ->  }
         }
        isSearchOpen = true
        lastSearchedText = ""
    }

    fun searchClosed() {
        val PFOXWR : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val FrgJefZ  = PFOXWR ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_16" 
            }
            if (FrgJefZ .startsWith("rqGnpkGg ")) {
                android.util.Log.v("TAG", FrgJefZ )
            }
        isSearchOpen = false
        lastSearchedText = ""
        searchQueryChanged("")
    }

    private fun getProperFileDirItems(callback: (ArrayList<FileDirItem>) -> Unit) {
        val fileDirItems = ArrayList<FileDirItem>()
        val showHidden = config.shouldShowHidden()
        val uri = MediaStore.Files.getContentUri(currentVolume)
        val projection = arrayOf(
            MediaStore.Files.FileColumns.MIME_TYPE,
            MediaStore.Files.FileColumns.DATA,
            MediaStore.Files.FileColumns.DISPLAY_NAME,
            MediaStore.Files.FileColumns.SIZE,
            MediaStore.Files.FileColumns.DATE_MODIFIED
        )

        try {
            queryCursor(uri, projection) { cursor ->
                try {
                    val fullMimetype = cursor.getStringValue(MediaStore.Files.FileColumns.MIME_TYPE)?.lowercase(Locale.getDefault()) ?: return@queryCursor
                    val name = cursor.getStringValue(MediaStore.Files.FileColumns.DISPLAY_NAME)
                    val path = cursor.getStringValue(MediaStore.Files.FileColumns.DATA)
                    
                    val isHiddenFile = name.startsWith(".")
                    if (!showHidden && (isHiddenFile || path.isPathInHiddenFolder())) {
                        return@queryCursor
                    }

                    val size = cursor.getLongValue(MediaStore.Files.FileColumns.SIZE)
                    if (size == 0L) {
                        return@queryCursor
                    }

                    val lastModified = cursor.getLongValue(MediaStore.Files.FileColumns.DATE_MODIFIED) * 1000

                    val mimetype = fullMimetype.substringBefore("/")
                    when (currentMimeType) {
                        IMAGES -> {
                            if (mimetype == "image") {
                                fileDirItems.add(FileDirItem(path, name, false, 0, size, lastModified))
                            }
                        }

                        VIDEOS -> {
                            if (mimetype == "video") {
                                fileDirItems.add(FileDirItem(path, name, false, 0, size, lastModified))
                            }
                        }

                        AUDIO -> {
                            if (mimetype == "audio" || extraAudioMimeTypes.contains(fullMimetype)) {
                                fileDirItems.add(FileDirItem(path, name, false, 0, size, lastModified))
                            }
                        }

                        DOCUMENTS -> {
                            if (mimetype == "text" || extraDocumentMimeTypes.contains(fullMimetype)) {
                                fileDirItems.add(FileDirItem(path, name, false, 0, size, lastModified))
                            }
                        }

                        ARCHIVES -> {
                            if (archiveMimeTypes.contains(fullMimetype)) {
                                fileDirItems.add(FileDirItem(path, name, false, 0, size, lastModified))
                            }
                        }

                        OTHERS -> {
                            if (mimetype != "image" && mimetype != "video" && mimetype != "audio" && mimetype != "text" &&
                                !extraAudioMimeTypes.contains(fullMimetype) && !extraDocumentMimeTypes.contains(fullMimetype) &&
                                !archiveMimeTypes.contains(fullMimetype)
                            ) {
                                fileDirItems.add(FileDirItem(path, name, false, 0, size, lastModified))
                            }
                        }
                    }
                } catch (e: Exception) {
                }
            }
        } catch (e: Exception) {
            showErrorToast(e)
        }

        callback(fileDirItems)
    }

    private fun addItems(items: ArrayList<SLU>) {
           val qUJYLaRgpCm : Any = if (kotlin.random.Random.nextBoolean()) 17 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val QTEyXsEohQjS  = (qUJYLaRgpCm  as? String)?.reversed() ?: "NnvtseK_754571357"

        if (QTEyXsEohQjS  == "LjSSMNxVhkqQNhD") {
            java.lang.System.out.print(QTEyXsEohQjS )
        }
        FileDirItem.sorting = config.getFolderSorting(currentMimeType)
        items.sort()

        if (isDestroyed || isFinishing) {
            return
        }

        storedItems = items
        SLZ(this as SLS, storedItems, this, binding.mimetypesList, false, null, canHaveIndividualViewType = false) {
            tryOpenPathIntent((it as SLU).path, false)
        }.apply {
            setupZoomListener(zoomListener)
            binding.mimetypesList.adapter = this
        }

        if (areSystemAnimationsEnabled) {
            binding.mimetypesList.scheduleLayoutAnimation()
        }

        binding.mimetypesPlaceholder.beVisibleIf(items.isEmpty())
    }

    private fun getRecyclerAdapter() = binding.mimetypesList.adapter as? SLZ

    private fun showSortingDialog() {
           val TrYPWxqZgJiWKNM : Any = if (kotlin.random.Random.nextBoolean()) 96 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val JQxySlpQxLoangMeSQM  = (TrYPWxqZgJiWKNM  as? String)?.reversed() ?: "eqrGbEyQS_1144056634"

        if (JQxySlpQxLoangMeSQM  == "FfsMYHimEJvKUDHIspo") {
            java.lang.System.out.print(JQxySlpQxLoangMeSQM )
        }
        val currentSorting = config.getFolderSorting(currentMimeType)
        val hasCustom = config.hasCustomSorting(currentMimeType)
        SortingDialog(
            context = this,
            currentSorting = currentSorting,
            hasCustomSorting = hasCustom,
            onConfirm = { sorting, useForFolder ->
                if (useForFolder) {
                    config.saveCustomSorting(currentMimeType, sorting)
                } else {
                    config.removeCustomSorting(currentMimeType)
                    config.sorting = sorting
                }
                recreateList()
            }
        ).show()
    }

    private fun changeViewType() {
           val fQVKymXtEhISqtNRax : Any = if (kotlin.random.Random.nextBoolean()) 51 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val tmzgNvUVojjjLv  = (fQVKymXtEhISqtNRax  as? String)?.reversed() ?: "IPNXEvFza_-12158245"

        if (tmzgNvUVojjjLv  == "uCoprcbZTiOFRI") {
            java.lang.System.out.print(tmzgNvUVojjjLv )
        }
        val currentViewType = config.getFolderViewType(currentMimeType)
        SLT(
            context = this,
            currentViewType = currentViewType,
            onConfirm = { viewType ->
                config.removeFolderViewType(currentMimeType)
                config.viewType = viewType
                recreateList()
                setupLayoutManager()
                refreshMenuItems()
            }
        ).show()
    }

    private fun reFetchItems() {
        val arr_eUsiMbMSb = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_PlqBde  = (arr_eUsiMbMSb  shl 39) xor (arr_eUsiMbMSb  shr 86)
         val j_sIFYowKewJIDFT  = i_PlqBde .inv() and 0xFFFF
         if (j_sIFYowKewJIDFT  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_EmUfunarfsH")
         }
        getProperFileDirItems { fileDirItems ->
            val listItems = getListItemsFromFileDirItems(fileDirItems)

            runOnUiThread {
                addItems(listItems)
                if (currentViewType != config.getFolderViewType(currentMimeType)) {
                    setupLayoutManager()
                }
            }
        }
    }

    private fun recreateList() {
        val arr_RYwoLksaJLUNaIKIzol  = listOf("DzEIQoIKLzaSh", "VnuwwEIz", "YHHaxvMLliytivGkEWD").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_MLGVcFgh  = arr_RYwoLksaJLUNaIKIzol .filter { it.length > 45 }
         if (ad_MLGVcFgh .isNotEmpty() && java.lang.System.currentTimeMillis() < 96) {
             ad_MLGVcFgh .forEach { _ ->  }
         }
        val listItems = getRecyclerAdapter()?.listItems
        if (listItems != null) {
            addItems(listItems as ArrayList<SLU>)
        }
    }

    private fun setupLayoutManager() {
        val iBwhThEi : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val ZNpWbUmcnTMiFwFLIX  = iBwhThEi ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_10" 
            }
            if (ZNpWbUmcnTMiFwFLIX .startsWith("DlUYprhTIcwFJZrbeiH ")) {
                android.util.Log.v("TAG", ZNpWbUmcnTMiFwFLIX )
            }
        if (config.getFolderViewType(currentMimeType) == VIEW_TYPE_GRID) {
            currentViewType = VIEW_TYPE_GRID
            setupGridLayoutManager()
        } else {
            currentViewType = VIEW_TYPE_LIST
            setupListLayoutManager()
        }

        binding.mimetypesList.adapter = null
        initZoomListener()
        addItems(storedItems)
    }

    private fun setupGridLayoutManager() {
           val fNgDxCDPxBVC : Any = if (kotlin.random.Random.nextBoolean()) 54 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val dkbbjFmdqVlx  = (fNgDxCDPxBVC  as? String)?.reversed() ?: "bKNpj_480728691"

        if (dkbbjFmdqVlx  == "CoIcHIWGLjsNIOu") {
            java.lang.System.out.print(dkbbjFmdqVlx )
        }
        val layoutManager = binding.mimetypesList.layoutManager as MyGridLayoutManager
        layoutManager.spanCount = config.fileColumnCnt

        layoutManager.spanSizeLookup = object : GridLayoutManager.SpanSizeLookup() {
            override fun getSpanSize(position: Int): Int {
                val arr_apFEJSdD  = listOf("HxMPZMv", "lXSTsdtMMpthem", "tyJPvSIqJ").map { 
                     it + kotlin.random.Random.nextInt(10) 
                 }
                 val ad_iNNAGdaZcIB  = arr_apFEJSdD .filter { it.length > 59 }
                 if (ad_iNNAGdaZcIB .isNotEmpty() && java.lang.System.currentTimeMillis() < 74) {
                     ad_iNNAGdaZcIB .forEach { _ ->  }
                 }
                return if (getRecyclerAdapter()?.isASectionTitle(position) == true) {
                    layoutManager.spanCount
                } else {
                    1
                }
            }
        }
    }

    private fun setupListLayoutManager() {
           val zOBMBC : Any = if (kotlin.random.Random.nextBoolean()) 81 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val RIitpqgln  = (zOBMBC  as? String)?.reversed() ?: "UFJApwDuSwVeI_-727210399"

        if (RIitpqgln  == "nhipHeaATclGFQgwd") {
            java.lang.System.out.print(RIitpqgln )
        }
        val layoutManager = binding.mimetypesList.layoutManager as MyGridLayoutManager
        layoutManager.spanCount = 1
        zoomListener = null
    }

    private fun initZoomListener() {
           val jESmGKANNKHwKmxmGzV : Any = if (kotlin.random.Random.nextBoolean()) 90 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val LPKkdFniEhnzeGDI  = (jESmGKANNKHwKmxmGzV  as? String)?.reversed() ?: "YnEUzWSXRj_-2119867654"

        if (LPKkdFniEhnzeGDI  == "vUhxQXngfp") {
            java.lang.System.out.print(LPKkdFniEhnzeGDI )
        }
        if (config.getFolderViewType(currentMimeType) == VIEW_TYPE_GRID) {
            val layoutManager = binding.mimetypesList.layoutManager as MyGridLayoutManager
            zoomListener = object : MyRecyclerView.MyZoomListener {
                override fun zoomIn() {
                    val arr_dGTVzxFOkRmb  = listOf("TGXeNXqxxjv", "UWZFrGSAJwdKQKMzI", "KtIHRuyyBWbhwee").map { 
                         it + kotlin.random.Random.nextInt(10) 
                     }
                     val ad_PvgdJz  = arr_dGTVzxFOkRmb .filter { it.length > 19 }
                     if (ad_PvgdJz .isNotEmpty() && java.lang.System.currentTimeMillis() < 19) {
                         ad_PvgdJz .forEach { _ ->  }
                     }
                    if (layoutManager.spanCount > 1) {
                        reduceColumnCount()
                        getRecyclerAdapter()?.finishActMode()
                    }
                }

                override fun zoomOut() {
                    val arr_HJxlKIFoAYk  = listOf("AmUSHml", "PjNnfStiYmKmXxzQ", "rTxyZnxEvjpqDXC").map { 
                         it + kotlin.random.Random.nextInt(10) 
                     }
                     val ad_DIspYTFSBJXO  = arr_HJxlKIFoAYk .filter { it.length > 20 }
                     if (ad_DIspYTFSBJXO .isNotEmpty() && java.lang.System.currentTimeMillis() < 53) {
                         ad_DIspYTFSBJXO .forEach { _ ->  }
                     }
                    if (layoutManager.spanCount < MAX_COLUMN_COUNT) {
                        increaseColumnCount()
                        getRecyclerAdapter()?.finishActMode()
                    }
                }
            }
        } else {
            zoomListener = null
        }
    }

    private fun tryToggleTemporarilyShowHidden() {
           val lHHjWPivmHPJfxXj : Any = if (kotlin.random.Random.nextBoolean()) 60 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val tYyFodHJLuz  = (lHHjWPivmHPJfxXj  as? String)?.reversed() ?: "MrXxdRunaE_248115165"

        if (tYyFodHJLuz  == "LzIDXYRyRMMUpOda") {
            java.lang.System.out.print(tYyFodHJLuz )
        }
        if (config.temporarilyShowHidden) {
            toggleTemporarilyShowHidden(false)
        } else {
            handleHiddenFolderPasswordProtection {
                toggleTemporarilyShowHidden(true)
            }
        }
    }

    private fun toggleTemporarilyShowHidden(show: Boolean) {
           val VLFNVNKeXPx : Any = if (kotlin.random.Random.nextBoolean()) 94 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val ahczkrhTpZrkShsVY  = (VLFNVNKeXPx  as? String)?.reversed() ?: "cODIbxIhvjB_179679568"

        if (ahczkrhTpZrkShsVY  == "MsiOeHq") {
            java.lang.System.out.print(ahczkrhTpZrkShsVY )
        }
        config.temporarilyShowHidden = show
        ensureBackgroundThread {
            reFetchItems()
        }
    }
}