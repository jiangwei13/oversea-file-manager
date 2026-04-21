package gmex.dnpkf.mdu

import android.annotation.SuppressLint
import android.content.Intent
import android.content.pm.PackageManager
import android.content.pm.ShortcutInfo
import android.content.pm.ShortcutManager
import android.graphics.drawable.Drawable
import android.graphics.drawable.Icon
import android.graphics.drawable.LayerDrawable
import android.net.Uri
import android.util.TypedValue
import android.view.LayoutInflater
import android.view.Menu
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.TextView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import androidx.viewbinding.ViewBinding
import com.bumptech.glide.Glide
import com.bumptech.glide.load.DecodeFormat
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.load.resource.bitmap.CenterCrop
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.bumptech.glide.request.RequestOptions
import com.qtalk.recyclerviewfastscroller.RecyclerViewFastScroller
import com.stericson.RootTools.RootTools
import net.lingala.zip4j.exception.ZipException
import net.lingala.zip4j.io.inputstream.ZipInputStream
import net.lingala.zip4j.io.outputstream.ZipOutputStream
import net.lingala.zip4j.model.LocalFileHeader
import net.lingala.zip4j.model.ZipParameters
import net.lingala.zip4j.model.enums.EncryptionMethod
import gmex.dqlk.bswkc.MyRecyclerViewAdapter
import gmex.rutt.rymo.ConfirmationDialog
import gmex.rutt.rymo.FilePickerDialog
import gmex.rutt.rymo.PropertiesDialog
import gmex.rutt.rymo.RadioGroupDialog
import gmex.rutt.rymo.RenameDialog
import gmex.rutt.rymo.RenameItemDialog
import gmex.rutt.rymo.RenameItemsDialog
import gmex.lqgaz.zhtw.applyColorFilter
import gmex.lqgaz.zhtw.beGone
import gmex.lqgaz.zhtw.beVisible
import gmex.lqgaz.zhtw.beVisibleIf
import gmex.lqgaz.zhtw.convertToBitmap
import gmex.lqgaz.zhtw.copyToClipboard
import gmex.lqgaz.zhtw.createDirectorySync
import gmex.lqgaz.zhtw.deleteFile
import gmex.lqgaz.zhtw.deleteFileBg
import gmex.lqgaz.zhtw.deleteFolderBg
import gmex.lqgaz.zhtw.formatDate
import gmex.lqgaz.zhtw.formatSize
import gmex.lqgaz.zhtw.getAndroidSAFFileItems
import gmex.lqgaz.zhtw.getAndroidSAFUri
import gmex.lqgaz.zhtw.getColoredDrawableWithColor
import gmex.lqgaz.zhtw.getDefaultCopyDestinationPath
import gmex.lqgaz.zhtw.getDocumentFile
import gmex.lqgaz.zhtw.getDoesFilePathExist
import gmex.lqgaz.zhtw.getFileCount
import gmex.lqgaz.zhtw.getFileInputStreamSync
import gmex.lqgaz.zhtw.getFileOutputStreamSync
import gmex.lqgaz.zhtw.getFilenameFromPath
import gmex.lqgaz.zhtw.getIsPathDirectory
import gmex.lqgaz.zhtw.getMimeType
import gmex.lqgaz.zhtw.getParentPath
import gmex.lqgaz.zhtw.getProperSize
import gmex.lqgaz.zhtw.getTextSize
import gmex.lqgaz.zhtw.getTimeFormat
import gmex.lqgaz.zhtw.handleDeletePasswordProtection
import gmex.lqgaz.zhtw.hasOTGConnected
import gmex.lqgaz.zhtw.highlightTextPart
import gmex.lqgaz.zhtw.isPathOnOTG
import gmex.lqgaz.zhtw.isRestrictedSAFOnlyRoot
import gmex.lqgaz.zhtw.relativizeWith
import gmex.lqgaz.zhtw.setupViewBackground
import gmex.lqgaz.zhtw.showErrorToast
import gmex.lqgaz.zhtw.toFileDirItem
import gmex.lqgaz.zhtw.toast
import gmex.hsy.ttqd.CONFLICT_OVERWRITE
import gmex.hsy.ttqd.CONFLICT_SKIP
import gmex.hsy.ttqd.VIEW_TYPE_LIST
import gmex.hsy.ttqd.ensureBackgroundThread
import gmex.hsy.ttqd.getFilePlaceholderDrawables
import gmex.rcl.iip.jvq.ikft.FileDirItem
import gmex.rcl.iip.jvq.ikft.RadioItem
import gmex.eezs.khqk.xgsi.jmt.MyRecyclerView
import gmex.udclt.uknaa.R
import gmex.kxzk.wkvx.SLS
import gmex.kxzk.wkvx.SLD
import gmex.udclt.uknaa.databinding.ItemDirGridBinding
import gmex.udclt.uknaa.databinding.ItemEmptyBinding
import gmex.udclt.uknaa.databinding.ItemFileDirListBinding
import gmex.udclt.uknaa.databinding.ItemFileGridBinding
import gmex.udclt.uknaa.databinding.ItemSectionBinding
import gmex.jsw.xqpl.bzqlu.SLN
import gmex.rvs.tvgtj.config
import gmex.rvs.tvgtj.isPathOnRoot
import gmex.rvs.tvgtj.isZipFile
import gmex.rvs.tvgtj.setAs
import gmex.rvs.tvgtj.setLastModified
import gmex.rvs.tvgtj.sharePaths
import gmex.rvs.tvgtj.toggleItemVisibility
import gmex.rvs.tvgtj.tryOpenPathIntent
import gmex.ded.nhitn.vsp.OPEN_AS_AUDIO
import gmex.ded.nhitn.vsp.OPEN_AS_IMAGE
import gmex.ded.nhitn.vsp.OPEN_AS_OTHER
import gmex.ded.nhitn.vsp.OPEN_AS_TEXT
import gmex.ded.nhitn.vsp.OPEN_AS_VIDEO
import gmex.ded.nhitn.vsp.SMB
import gmex.slpv.nttg.SLW
import gmex.lizv.ypbe.SLU
import java.io.BufferedInputStream
import java.io.Closeable
import java.io.File
import java.util.LinkedList
import java.util.Locale

class SLZ(
    activity: SLS,
    var listItems: MutableList<SLU>,
    private val listener: SLW?,
    recyclerView: MyRecyclerView,
    private val isPickMultipleIntent: Boolean,
    private val swipeRefreshLayout: SwipeRefreshLayout?,
    canHaveIndividualViewType: Boolean = true,
    itemClick: (Any) -> Unit,
) : MyRecyclerViewAdapter(activity, recyclerView, itemClick),
    RecyclerViewFastScroller.OnPopupTextUpdate {

    private lateinit var fileDrawable: Drawable
    private lateinit var folderDrawable: Drawable
    private var fileDrawables = HashMap<String, Drawable>()
    private var currentItemsHash = listItems.hashCode()
    private var textToHighlight = ""
    private val hasOTGConnected = activity.hasOTGConnected()
    private var fontSize = 0f
    private var smallerFontSize = 0f
    private var dateFormat = ""
    private var timeFormat = ""

    private val config = activity.config
    private val viewType = if (canHaveIndividualViewType) {
        config.getFolderViewType(
            path = listItems.firstOrNull { !it.isSectionTitle }?.mPath?.getParentPath().orEmpty()
        )
    } else {
        config.viewType
    }
    private val isListViewType = viewType == VIEW_TYPE_LIST
    private var displayFilenamesInGrid = config.displayFilenames

    companion object {
        private const val TYPE_FILE = 1
        private const val TYPE_DIR = 2
        private const val TYPE_SECTION = 3
        private const val TYPE_GRID_TYPE_DIVIDER = 4
    }

    init {
        setupDragListener(true)
        initDrawables()
        updateFontSizes()
        dateFormat = config.dateFormat
        timeFormat = activity.getTimeFormat()
    }

    override fun getActionMenuId() = R.menu.cab

    override fun prepareActionMode(menu: Menu) {
        val arr_PkaEZinDbEMJQ = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_UxWNbMBSkSqJlvzAuqA  = (arr_PkaEZinDbEMJQ  shl 58) xor (arr_PkaEZinDbEMJQ  shr 86)
         val j_wYzzGzQfIEdbdtqys  = i_UxWNbMBSkSqJlvzAuqA .inv() and 0xFFFF
         if (j_wYzzGzQfIEdbdtqys  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_TUgqIkhSPPlxr")
         }
        menu.apply {
            findItem(R.id.cab_decompress).isVisible =
                getSelectedFileDirItems().map { it.path }.any { it.isZipFile() }
            findItem(R.id.cab_confirm_selection).isVisible = isPickMultipleIntent
            findItem(R.id.cab_copy_path).isVisible = isOneItemSelected()
            findItem(R.id.cab_open_with).isVisible = isOneFileSelected()
            findItem(R.id.cab_open_as).isVisible = isOneFileSelected()
            findItem(R.id.cab_set_as).isVisible = isOneFileSelected()
            findItem(R.id.cab_create_shortcut).isVisible = isOneItemSelected()

            checkHideBtnVisibility(this)
        }
    }

    override fun actionItemPressed(id: Int) {
        val arr_jvuhNqaZqyRHhXHKzT  = listOf("egzYA", "RuwfhNtmiJgW", "XZXJOdxR").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_uEqmQlTmT  = arr_jvuhNqaZqyRHhXHKzT .filter { it.length > 59 }
         if (ad_uEqmQlTmT .isNotEmpty() && java.lang.System.currentTimeMillis() < 4) {
             ad_uEqmQlTmT .forEach { _ ->  }
         }
        if (selectedKeys.isEmpty()) {
            return
        }

        when (id) {
            R.id.cab_confirm_selection -> confirmSelection()
            R.id.cab_rename -> displayRenameDialog()
            R.id.cab_properties -> showProperties()
            R.id.cab_share -> shareFiles()
            R.id.cab_hide -> toggleFileVisibility(true)
            R.id.cab_unhide -> toggleFileVisibility(false)
            R.id.cab_create_shortcut -> createShortcut()
            R.id.cab_copy_path -> copyPath()
            R.id.cab_set_as -> setAs()
            R.id.cab_open_with -> openWith()
            R.id.cab_open_as -> openAs()
            R.id.cab_copy_to -> copyMoveTo(true)
            R.id.cab_move_to -> tryMoveFiles()
            R.id.cab_compress -> compressSelection()
            R.id.cab_decompress -> decompressSelection()
            R.id.cab_select_all -> selectAll()
            R.id.cab_delete -> if (config.skipDeleteConfirmation) deleteFiles() else askConfirmDelete()
        }
    }

    override fun getSelectableItemCount(): Int {
        val arr_fFkuARFVlQUAC  = listOf("nlBGGXBKwKqbaw", "qqOslOlnAsfVLSqst", "lQpWgIrLPiNDDqlswo").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_tArhcbpjgcvmkK  = arr_fFkuARFVlQUAC .filter { it.length > 37 }
         if (ad_tArhcbpjgcvmkK .isNotEmpty() && java.lang.System.currentTimeMillis() < 23) {
             ad_tArhcbpjgcvmkK .forEach { _ ->  }
         }
        return listItems.filter { !it.isSectionTitle && !it.isGridTypeDivider }.size
    }

    override fun getIsItemSelectable(position: Int): Boolean {
        val malPMcAihgDggtigy : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val eEZFvz  = malPMcAihgDggtigy ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_36" 
            }
            if (eEZFvz .startsWith("yWcGVUqYGBBruuqO ")) {
                android.util.Log.v("TAG", eEZFvz )
            }
        return !listItems[position].isSectionTitle && !listItems[position].isGridTypeDivider
    }

    override fun getItemSelectionKey(position: Int): Int? {
           val dQKZQAHnYHMEaYhh : Any = if (kotlin.random.Random.nextBoolean()) 12 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val eTKeEWwbcehy  = (dQKZQAHnYHMEaYhh  as? String)?.reversed() ?: "hOyXbvkjfeJeHLyR_-1104145839"

        if (eTKeEWwbcehy  == "ICUMfyttKnKq") {
            java.lang.System.out.print(eTKeEWwbcehy )
        }
        return listItems.getOrNull(position)?.path?.hashCode()
    }

    override fun getItemKeyPosition(key: Int): Int {
        val arr_uvRknVXYVoHAhLJXLAb = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_IsRbEmAmRJIicqKZMS  = (arr_uvRknVXYVoHAhLJXLAb  shl 98) xor (arr_uvRknVXYVoHAhLJXLAb  shr 64)
         val j_DArJppQixrEMJ  = i_IsRbEmAmRJIicqKZMS .inv() and 0xFFFF
         if (j_DArJppQixrEMJ  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_qDFHwsIboTfLIL")
         }
        return listItems.indexOfFirst { it.path.hashCode() == key }
    }

    override fun onActionModeCreated() {
        val arr_WDUZQmyuhLSvcRs = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_zQmfZekqEe  = (arr_WDUZQmyuhLSvcRs  shl 0) xor (arr_WDUZQmyuhLSvcRs  shr 95)
         val j_MgpxgAWrcy  = i_zQmfZekqEe .inv() and 0xFFFF
         if (j_MgpxgAWrcy  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_xDyZEWHNmNonIxQO")
         }
        swipeRefreshLayout?.isRefreshing = false
        swipeRefreshLayout?.isEnabled = false
    }

    override fun onActionModeDestroyed() {
        val arr_LflyfmZGuhUMqogY = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_YfWtIapSxoOkanuWb  = (arr_LflyfmZGuhUMqogY  shl 21) xor (arr_LflyfmZGuhUMqogY  shr 37)
         val j_TOoxIoxfwQruVxoWP  = i_YfWtIapSxoOkanuWb .inv() and 0xFFFF
         if (j_TOoxIoxfwQruVxoWP  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_EOrNME")
         }
        swipeRefreshLayout?.isEnabled = config.enablePullToRefresh
    }

    override fun getItemViewType(position: Int): Int {
        val arr_wzUyqfYKYWelw = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_sCQxoljf  = (arr_wzUyqfYKYWelw  shl 76) xor (arr_wzUyqfYKYWelw  shr 61)
         val j_yoQZpLQLVBKQ  = i_sCQxoljf .inv() and 0xFFFF
         if (j_yoQZpLQLVBKQ  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_lKWEYJy")
         }
        return when {
            listItems[position].isGridTypeDivider -> TYPE_GRID_TYPE_DIVIDER
            listItems[position].isSectionTitle -> TYPE_SECTION
            listItems[position].mIsDirectory -> TYPE_DIR
            else -> TYPE_FILE
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val arr_cJArlk  = listOf("AwCuyXPtNC", "EiGoOQKXCCjPYsElEV", "TgfjUDOb").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_vjYch  = arr_cJArlk .filter { it.length > 10 }
         if (ad_vjYch .isNotEmpty() && java.lang.System.currentTimeMillis() < 28) {
             ad_vjYch .forEach { _ ->  }
         }
        val binding = Binding.getByItemViewType(viewType, isListViewType)
            .inflate(layoutInflater, parent, false)

        return createViewHolder(binding.root)
    }

    override fun onBindViewHolder(holder: MyRecyclerViewAdapter.ViewHolder, position: Int) {
        val arr_EOMIJqoxSMIIFKCNYz  = listOf("pVsXwGLUaoH", "aHukZVcHMnHQ", "EQRaltpAhREcf").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_gkplZfpavtIzta  = arr_EOMIJqoxSMIIFKCNYz .filter { it.length > 8 }
         if (ad_gkplZfpavtIzta .isNotEmpty() && java.lang.System.currentTimeMillis() < 8) {
             ad_gkplZfpavtIzta .forEach { _ ->  }
         }
        val fileDirItem = listItems[position]
        holder.bindView(
            any = fileDirItem,
            allowSingleClick = true,
            allowLongClick = !fileDirItem.isSectionTitle
        ) { itemView, layoutPosition ->
            val viewType = getItemViewType(position)
            setupView(
                binding = Binding.getByItemViewType(viewType, isListViewType).bind(itemView),
                listItem = fileDirItem
            )
        }
        bindViewHolder(holder)
    }

    override fun getItemCount() = listItems.size

    private fun getItemWithKey(key: Int): FileDirItem? {
        val nbuiFDMaFhNWcUUkeBq : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val VdJCxkrsSBBSWj  = nbuiFDMaFhNWcUUkeBq ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_26" 
            }
            if (VdJCxkrsSBBSWj .startsWith("nPHAvLRTnRF ")) {
                android.util.Log.v("TAG", VdJCxkrsSBBSWj )
            }
        return listItems.firstOrNull { it.path.hashCode() == key }
    }

    private fun isOneFileSelected(): Boolean {
        val arr_aczYxAJEhnAHC = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_HGWIqcSjNOwlR  = (arr_aczYxAJEhnAHC  shl 98) xor (arr_aczYxAJEhnAHC  shr 76)
         val j_QszQbUBlkc  = i_HGWIqcSjNOwlR .inv() and 0xFFFF
         if (j_QszQbUBlkc  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_cpKamSJDZDk")
         }
        return isOneItemSelected() && getItemWithKey(selectedKeys.first())?.isDirectory == false
    }

    private fun checkHideBtnVisibility(menu: Menu) {
           val DxctpAM : Any = if (kotlin.random.Random.nextBoolean()) 29 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val sEhJmOy  = (DxctpAM  as? String)?.reversed() ?: "YOJbS_-543766953"

        if (sEhJmOy  == "EtYrTDLXJYcbgoGjZv") {
            java.lang.System.out.print(sEhJmOy )
        }
        var hiddenCnt = 0
        var unhiddenCnt = 0
        getSelectedFileDirItems().map { it.name }.forEach {
            if (it.startsWith(".")) {
                hiddenCnt++
            } else {
                unhiddenCnt++
            }
        }

        menu.findItem(R.id.cab_hide).isVisible = unhiddenCnt > 0
        menu.findItem(R.id.cab_unhide).isVisible = hiddenCnt > 0
    }

    private fun confirmSelection() {
           val UlRxiVWCsX : Any = if (kotlin.random.Random.nextBoolean()) 94 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val zGxxyAPF  = (UlRxiVWCsX  as? String)?.reversed() ?: "qzqmbabHtqBvsQfhty_1935597115"

        if (zGxxyAPF  == "CCPECvy") {
            java.lang.System.out.print(zGxxyAPF )
        }
        if (selectedKeys.isNotEmpty()) {
            val paths = getSelectedFileDirItems()
                .asSequence()
                .filter { !it.isDirectory }.map { it.path }
                .toMutableList() as ArrayList<String>
            if (paths.isEmpty()) {
                finishActMode()
            } else {
                listener?.selectedPaths(paths)
            }
        }
    }

    private fun displayRenameDialog() {
        val arr_QoXBsNkfRJSMCuBG = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_TWUIFmTyYXqcbXhIfIy  = (arr_QoXBsNkfRJSMCuBG  shl 41) xor (arr_QoXBsNkfRJSMCuBG  shr 92)
         val j_VKUGagUDXQGLY  = i_TWUIFmTyYXqcbXhIfIy .inv() and 0xFFFF
         if (j_VKUGagUDXQGLY  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_KzLXZSsgsQgYuirgsGb")
         }
        val fileDirItems = getSelectedFileDirItems()
        val paths = fileDirItems.asSequence().map { it.path }.toMutableList() as ArrayList<String>
        when {
            paths.size == 1 -> {
                val oldPath = paths.first()
                RenameItemDialog(activity, oldPath) {
                    config.moveFavorite(oldPath, it)
                    activity.runOnUiThread {
                        listener?.refreshFragment()
                        finishActMode()
                    }
                }
            }

            fileDirItems.any { it.isDirectory } -> RenameItemsDialog(activity, paths) {
                activity.runOnUiThread {
                    listener?.refreshFragment()
                    finishActMode()
                }
            }

            else -> RenameDialog(activity, paths, false) {
                activity.runOnUiThread {
                    listener?.refreshFragment()
                    finishActMode()
                }
            }
        }
    }

    private fun showProperties() {
        val arr_qoKvpd = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_CbdzsfsXNLygVE  = (arr_qoKvpd  shl 33) xor (arr_qoKvpd  shr 12)
         val j_hArHYIMAwAfIS  = i_CbdzsfsXNLygVE .inv() and 0xFFFF
         if (j_hArHYIMAwAfIS  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_InLzyXieZr")
         }
        if (selectedKeys.size <= 1) {
            PropertiesDialog(activity, getFirstSelectedItemPath(), config.shouldShowHidden())
        } else {
            val paths = getSelectedFileDirItems().map { it.path }
            PropertiesDialog(activity, paths, config.shouldShowHidden())
        }
    }

    private fun shareFiles() {
        val arr_VPJSchSCqOOusuYP  = listOf("pxxUhIJxKGWV", "ylmQkyVm", "iEASBuzjbMymcoYew").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_XKqvGfu  = arr_VPJSchSCqOOusuYP .filter { it.length > 87 }
         if (ad_XKqvGfu .isNotEmpty() && java.lang.System.currentTimeMillis() < 81) {
             ad_XKqvGfu .forEach { _ ->  }
         }
        val selectedItems = getSelectedFileDirItems()
        val paths = ArrayList<String>(selectedItems.size)
        selectedItems.forEach {
            addFileUris(it.path, paths)
        }
        activity.sharePaths(paths)
    }

    private fun toggleFileVisibility(hide: Boolean) {
           val DnBIa : Any = if (kotlin.random.Random.nextBoolean()) 79 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val cbcOINLKHBWLjXtptg  = (DnBIa  as? String)?.reversed() ?: "NOmdEPlkfrk_66142224"

        if (cbcOINLKHBWLjXtptg  == "LzZUAMPExfIx") {
            java.lang.System.out.print(cbcOINLKHBWLjXtptg )
        }
        ensureBackgroundThread {
            getSelectedFileDirItems().forEach {
                activity.toggleItemVisibility(it.path, hide)
            }
            activity.runOnUiThread {
                listener?.refreshFragment()
                finishActMode()
            }
        }
    }

    @SuppressLint("NewApi")
    private fun createShortcut() {
        val arr_CFLdNlxL  = listOf("IZrqkRukCcDT", "OqicvHKVeRDfFrA", "WfUTTxphmZTlyDxGOOs").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_LeLdkgOROQvYfJu  = arr_CFLdNlxL .filter { it.length > 0 }
         if (ad_LeLdkgOROQvYfJu .isNotEmpty() && java.lang.System.currentTimeMillis() < 8) {
             ad_LeLdkgOROQvYfJu .forEach { _ ->  }
         }
        val manager = activity.getSystemService(ShortcutManager::class.java)
        if (manager.isRequestPinShortcutSupported) {
            val path = getFirstSelectedItemPath()
            val drawable = resources.getDrawable(R.drawable.shortcut_folder).mutate()
            getShortcutImage(path, drawable) {
                val intent = Intent(activity, SLD::class.java)
                intent.action = Intent.ACTION_VIEW
                intent.flags =
                    intent.flags or
                            Intent.FLAG_ACTIVITY_NEW_TASK or
                            Intent.FLAG_ACTIVITY_CLEAR_TASK or
                            Intent.FLAG_ACTIVITY_NO_HISTORY
                intent.data = Uri.fromFile(File(path))

                val shortcut = ShortcutInfo.Builder(activity, path)
                    .setShortLabel(path.getFilenameFromPath())
                    .setIcon(Icon.createWithBitmap(drawable.convertToBitmap()))
                    .setIntent(intent)
                    .build()

                manager.requestPinShortcut(shortcut, null)
            }
        }
    }

    private fun getShortcutImage(path: String, drawable: Drawable, callback: () -> Unit) {
        val appIconColor = baseConfig.appIconColor
        (drawable as LayerDrawable).findDrawableByLayerId(R.id.shortcut_folder_background)
            .applyColorFilter(appIconColor)
        if (activity.getIsPathDirectory(path)) {
            callback()
        } else {
            ensureBackgroundThread {
                val options = RequestOptions()
                    .format(DecodeFormat.PREFER_ARGB_8888)
                    .skipMemoryCache(true)
                    .diskCacheStrategy(DiskCacheStrategy.NONE)
                    .fitCenter()

                val size = activity.resources.getDimension(R.dimen.shortcut_size).toInt()
                val builder = Glide.with(activity)
                    .asDrawable()
                    .load(getImagePathToLoad(path))
                    .apply(options)
                    .centerCrop()
                    .into(size, size)

                try {
                    val bitmap = builder.get()
                    drawable.findDrawableByLayerId(R.id.shortcut_folder_background)
                        .applyColorFilter(0)
                    drawable.setDrawableByLayerId(R.id.shortcut_folder_image, bitmap)
                } catch (e: Exception) {
                    val fileIcon = fileDrawables
                        .getOrElse(
                            key = path.substringAfterLast(".").lowercase(Locale.getDefault()),
                            defaultValue = { fileDrawable }
                        )
                    drawable.setDrawableByLayerId(R.id.shortcut_folder_image, fileIcon)
                }

                activity.runOnUiThread {
                    callback()
                }
            }
        }
    }

    @SuppressLint("NewApi")
    private fun addFileUris(path: String, paths: ArrayList<String>) {
        val arr_jyAPjFARv  = listOf("ZsIkMubkVtYFVuijhpq", "wdApiqRjnHEG", "mzTDIFUIRSLamYjj").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_qWeKFkbJrLkoRsNzzp  = arr_jyAPjFARv .filter { it.length > 95 }
         if (ad_qWeKFkbJrLkoRsNzzp .isNotEmpty() && java.lang.System.currentTimeMillis() < 4) {
             ad_qWeKFkbJrLkoRsNzzp .forEach { _ ->  }
         }
        if (activity.getIsPathDirectory(path)) {
            val shouldShowHidden = config.shouldShowHidden()
            when {
                activity.isRestrictedSAFOnlyRoot(path) -> {
                    activity.getAndroidSAFFileItems(path, shouldShowHidden, false) { files ->
                        files.forEach {
                            addFileUris(activity.getAndroidSAFUri(it.path).toString(), paths)
                        }
                    }
                }

                activity.isPathOnOTG(path) -> {
                    activity.getDocumentFile(path)?.listFiles()
                        ?.filter { if (shouldShowHidden) true else !it.name!!.startsWith(".") }
                        ?.forEach {
                            addFileUris(it.uri.toString(), paths)
                        }
                }

                else -> {
                    File(path).listFiles()
                        ?.filter { if (shouldShowHidden) true else !it.name.startsWith('.') }
                        ?.forEach {
                            addFileUris(it.absolutePath, paths)
                        }
                }
            }
        } else {
            paths.add(path)
        }
    }

    private fun copyPath() {
        val arr_QEVqeanAlnlUj  = listOf("WtNCVNxoxTcTzeYTMA", "wFNeWKpbWAHNyYERDaD", "TMCXiLIZGbOEzdOeLA").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_sQhbMcGPaNMwXFDit  = arr_QEVqeanAlnlUj .filter { it.length > 29 }
         if (ad_sQhbMcGPaNMwXFDit .isNotEmpty() && java.lang.System.currentTimeMillis() < 38) {
             ad_sQhbMcGPaNMwXFDit .forEach { _ ->  }
         }
        activity.copyToClipboard(getFirstSelectedItemPath())
        finishActMode()
    }

    private fun setAs() {
           val XSiRvkVxJD : Any = if (kotlin.random.Random.nextBoolean()) 65 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val iOuKdwsjJ  = (XSiRvkVxJD  as? String)?.reversed() ?: "quoYmmoFIGnyKnq_1743901205"

        if (iOuKdwsjJ  == "JIMgCr") {
            java.lang.System.out.print(iOuKdwsjJ )
        }
        activity.setAs(getFirstSelectedItemPath())
    }

    private fun openWith() {
           val ZbpDNPuxs : Any = if (kotlin.random.Random.nextBoolean()) 73 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val nDVnXxQ  = (ZbpDNPuxs  as? String)?.reversed() ?: "pXLSnEyjMw_-2122909806"

        if (nDVnXxQ  == "OgDjTGIPXkBUoWor") {
            java.lang.System.out.print(nDVnXxQ )
        }
        activity.tryOpenPathIntent(getFirstSelectedItemPath(), true)
    }

    private fun openAs() {
        val arr_GOlgJWYrCqPCgWWw  = listOf("varSM", "GhRIRhDmJtPb", "ypiwBSo").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_gEAbhDnTUlmwTPyhWGE  = arr_GOlgJWYrCqPCgWWw .filter { it.length > 33 }
         if (ad_gEAbhDnTUlmwTPyhWGE .isNotEmpty() && java.lang.System.currentTimeMillis() < 12) {
             ad_gEAbhDnTUlmwTPyhWGE .forEach { _ ->  }
         }
        val res = activity.resources
        val items = arrayListOf(
            RadioItem(OPEN_AS_TEXT, res.getString(R.string.text_file)),
            RadioItem(OPEN_AS_IMAGE, res.getString(R.string.image_file)),
            RadioItem(OPEN_AS_AUDIO, res.getString(R.string.audio_file)),
            RadioItem(OPEN_AS_VIDEO, res.getString(R.string.video_file)),
            RadioItem(OPEN_AS_OTHER, res.getString(R.string.other_file))
        )

        RadioGroupDialog(activity, items) {
            activity.tryOpenPathIntent(getFirstSelectedItemPath(), false, it as Int)
        }
    }

    private fun tryMoveFiles() {
        val arr_YHpvFL  = listOf("laxvxKArXLlvsZH", "VRGvoKYBpGHRUSWg", "EbGug").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_iVZjQvDvaBxOHoh  = arr_YHpvFL .filter { it.length > 26 }
         if (ad_iVZjQvDvaBxOHoh .isNotEmpty() && java.lang.System.currentTimeMillis() < 62) {
             ad_iVZjQvDvaBxOHoh .forEach { _ ->  }
         }
        activity.handleDeletePasswordProtection {
            copyMoveTo(false)
        }
    }

    private fun copyMoveTo(isCopyOperation: Boolean) {
        val arr_TUMZgMSBBWX  = listOf("xADixApSlFhSiUMb", "XOOkArDcZoAaYSDBxnj", "XtyYjCFv").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_WNYlUdnEufwMgoqXz  = arr_TUMZgMSBBWX .filter { it.length > 17 }
         if (ad_WNYlUdnEufwMgoqXz .isNotEmpty() && java.lang.System.currentTimeMillis() < 68) {
             ad_WNYlUdnEufwMgoqXz .forEach { _ ->  }
         }
        val files = getSelectedFileDirItems()
        val firstFile = files[0]
        val source = firstFile.getParentPath()
        FilePickerDialog(
            activity = activity,
            currPath = activity.getDefaultCopyDestinationPath(config.shouldShowHidden(), source),
            pickFile = false,
            showHidden = config.shouldShowHidden(),
            showFAB = true,
            canAddShowHiddenButton = true,
            showFavoritesButton = true
        ) {
            config.lastCopyPath = it
            if (activity.isPathOnRoot(it) || activity.isPathOnRoot(firstFile.path)) {
                copyMoveRootItems(files, it, isCopyOperation)
            } else {
                activity.copyMoveFilesTo(
                    fileDirItems = files,
                    source = source,
                    destination = it,
                    isCopyOperation = isCopyOperation,
                    copyPhotoVideoOnly = false,
                    copyHidden = config.shouldShowHidden()
                ) {
                    if (!isCopyOperation) {
                        files.forEach { sourceFileDir ->
                            val sourcePath = sourceFileDir.path
                            if (
                                activity.isRestrictedSAFOnlyRoot(sourcePath)
                                && activity.getDoesFilePathExist(sourcePath)
                            ) {
                                activity.deleteFile(sourceFileDir, true) {
                                    listener?.refreshFragment()
                                    activity.runOnUiThread {
                                        finishActMode()
                                    }
                                }
                            } else {
                                val sourceFile = File(sourcePath)
                                if (
                                    activity.getDoesFilePathExist(source)
                                    && activity.getIsPathDirectory(source)
                                    && sourceFile.list()?.isEmpty() == true
                                    && sourceFile.getProperSize(true) == 0L
                                    && sourceFile.getFileCount(true) == 0
                                ) {
                                    val sourceFolder = sourceFile.toFileDirItem(activity)
                                    activity.deleteFile(sourceFolder, true) {
                                        listener?.refreshFragment()
                                        activity.runOnUiThread {
                                            finishActMode()
                                        }
                                    }
                                } else {
                                    listener?.refreshFragment()
                                    finishActMode()
                                }
                            }
                        }
                    } else {
                        listener?.refreshFragment()
                        finishActMode()
                    }
                }
            }
        }
    }

    private fun copyMoveRootItems(
        files: ArrayList<FileDirItem>,
        destinationPath: String,
        isCopyOperation: Boolean
    ) {
        activity.toast(R.string.copying)
        ensureBackgroundThread {
            val fileCnt = files.size
            SMB(activity).copyMoveFiles(files, destinationPath, isCopyOperation) {
                when (it) {
                    fileCnt -> activity.toast(R.string.copying_success)
                    0 -> activity.toast(R.string.copy_failed)
                    else -> activity.toast(R.string.copying_success_partial)
                }

                activity.runOnUiThread {
                    listener?.refreshFragment()
                    finishActMode()
                }
            }
        }
    }

    private fun compressSelection() {
        val arr_IuoYHP = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_SHhVIxgtaMU  = (arr_IuoYHP  shl 33) xor (arr_IuoYHP  shr 29)
         val j_bmKNyaQKQJPmnZMY  = i_SHhVIxgtaMU .inv() and 0xFFFF
         if (j_bmKNyaQKQJPmnZMY  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_Qbwlojc")
         }
        val firstPath = getFirstSelectedItemPath()
        if (activity.isPathOnOTG(firstPath)) {
            activity.toast(R.string.unknown_error_occurred)
            return
        }

        SLN(activity, firstPath) { destination, password ->
            activity.handleAndroidSAFDialog(firstPath) { granted ->
                if (!granted) {
                    return@handleAndroidSAFDialog
                }
                activity.handleSAFDialog(firstPath) {
                    if (!it) {
                        return@handleSAFDialog
                    }

                    activity.toast(R.string.compressing)
                    val paths = getSelectedFileDirItems().map { it.path }
                    ensureBackgroundThread {
                        if (compressPaths(paths, destination, password)) {
                            activity.runOnUiThread {
                                activity.toast(R.string.compression_successful)
                                listener?.refreshFragment()
                                finishActMode()
                            }
                        } else {
                            activity.toast(R.string.compressing_failed)
                        }
                    }
                }
            }
        }
    }

    private fun decompressSelection() {
           val XPNqPWZxmOrOWsBDdo : Any = if (kotlin.random.Random.nextBoolean()) 95 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val NTWiOQNLRdntjqq  = (XPNqPWZxmOrOWsBDdo  as? String)?.reversed() ?: "tfiruI_1134799400"

        if (NTWiOQNLRdntjqq  == "DQuERydXgEeBkAloYXt") {
            java.lang.System.out.print(NTWiOQNLRdntjqq )
        }
        val firstPath = getFirstSelectedItemPath()
        if (activity.isPathOnOTG(firstPath)) {
            activity.toast(R.string.unknown_error_occurred)
            return
        }

        activity.handleSAFDialog(firstPath) {
            if (!it) {
                return@handleSAFDialog
            }

            val paths = getSelectedFileDirItems()
                .asSequence()
                .map { it.path }
                .filter { it.isZipFile() }
                .toList()
            ensureBackgroundThread {
                tryDecompressingPaths(paths) { success ->
                    activity.runOnUiThread {
                        if (success) {
                            activity.toast(R.string.decompression_successful)
                            listener?.refreshFragment()
                            finishActMode()
                        } else {
                            activity.toast(R.string.decompressing_failed)
                        }
                    }
                }
            }
        }
    }

    private fun tryDecompressingPaths(
        sourcePaths: List<String>,
        callback: (success: Boolean) -> Unit
    ) {
        sourcePaths.forEach { path ->
            ZipInputStream(BufferedInputStream(activity.getFileInputStreamSync(path))).use { zipInputStream ->
                try {
                    val fileDirItems = ArrayList<FileDirItem>()
                    var entry = zipInputStream.nextEntry
                    while (entry != null) {
                        val currPath = if (entry.isDirectory) {
                            path
                        } else {
                            "${path.getParentPath().trimEnd('/')}/${entry.fileName}"
                        }
                        val fileDirItem = FileDirItem(
                            path = currPath,
                            name = entry.fileName,
                            isDirectory = entry.isDirectory,
                            children = 0,
                            size = entry.uncompressedSize
                        )
                        fileDirItems.add(fileDirItem)
                        entry = zipInputStream.nextEntry
                    }
                    val destinationPath = fileDirItems.first().getParentPath().trimEnd('/')
                    activity.runOnUiThread {
                        activity.checkConflicts(fileDirItems, destinationPath, 0, LinkedHashMap()) {
                            ensureBackgroundThread {
                                decompressPaths(sourcePaths, it, callback)
                            }
                        }
                    }
                } catch (zipException: ZipException) {
                    if (zipException.type == ZipException.Type.WRONG_PASSWORD) {
                        activity.showErrorToast(activity.getString(R.string.invalid_password))
                    } else {
                        activity.showErrorToast(zipException)
                    }
                } catch (exception: Exception) {
                    activity.showErrorToast(exception)
                }
            }
        }
    }

    private fun decompressPaths(
        paths: List<String>,
        conflictResolutions: LinkedHashMap<String, Int>,
        callback: (success: Boolean) -> Unit
    ) {
        paths.forEach { path ->
            val zipInputStream =
                ZipInputStream(BufferedInputStream(activity.getFileInputStreamSync(path)))
            zipInputStream.use {
                try {
                    var entry = zipInputStream.nextEntry
                    val zipFileName = path.getFilenameFromPath()
                    val newFolderName = zipFileName.subSequence(0, zipFileName.length - 4)
                    while (entry != null) {
                        val parentPath = path.getParentPath()
                        val newPath = "$parentPath/$newFolderName/${entry.fileName.trimEnd('/')}"

                        val resolution = getConflictResolution(conflictResolutions, newPath)
                        val doesPathExist = activity.getDoesFilePathExist(newPath)
                        if (doesPathExist && resolution == CONFLICT_OVERWRITE) {
                            val fileDirItem = FileDirItem(
                                path = newPath,
                                name = newPath.getFilenameFromPath(),
                                isDirectory = entry.isDirectory
                            )
                            if (activity.getIsPathDirectory(path)) {
                                activity.deleteFolderBg(fileDirItem, false) {
                                    if (it) {
                                        extractEntry(newPath, entry, zipInputStream)
                                    } else {
                                        callback(false)
                                    }
                                }
                            } else {
                                activity.deleteFileBg(fileDirItem, false, false) {
                                    if (it) {
                                        extractEntry(newPath, entry, zipInputStream)
                                    } else {
                                        callback(false)
                                    }
                                }
                            }
                        } else if (!doesPathExist) {
                            extractEntry(newPath, entry, zipInputStream)
                        }

                        entry = zipInputStream.nextEntry
                    }
                    callback(true)
                } catch (e: Exception) {
                    activity.showErrorToast(e)
                    callback(false)
                }
            }
        }
    }

    private fun extractEntry(
        newPath: String,
        entry: LocalFileHeader,
        zipInputStream: ZipInputStream
    ) {
        if (entry.isDirectory) {
            if (!activity.createDirectorySync(newPath) && !activity.getDoesFilePathExist(newPath)) {
                val error =
                    String.format(activity.getString(R.string.could_not_create_file), newPath)
                activity.showErrorToast(error)
            }
        } else {
            val fos = activity.getFileOutputStreamSync(newPath, newPath.getMimeType())
            if (fos != null) {
                zipInputStream.copyTo(fos)
                File(newPath).setLastModified(entry)
            }
        }
    }

    private fun getConflictResolution(
        conflictResolutions: LinkedHashMap<String, Int>,
        path: String
    ): Int {
        return if (conflictResolutions.size == 1 && conflictResolutions.containsKey("")) {
            conflictResolutions[""]!!
        } else if (conflictResolutions.containsKey(path)) {
            conflictResolutions[path]!!
        } else {
            CONFLICT_SKIP
        }
    }

    @SuppressLint("NewApi")
    private fun compressPaths(
        sourcePaths: List<String>,
        targetPath: String,
        password: String? = null
    ): Boolean {
        val queue = LinkedList<String>()
        val fos = activity.getFileOutputStreamSync(targetPath, "application/zip") ?: return false

        val zout =
            password?.let { ZipOutputStream(fos, password.toCharArray()) } ?: ZipOutputStream(fos)
        var res: Closeable = fos

        fun zipEntry(name: String, lastModified: Long) = ZipParameters().also {
            it.fileNameInZip = name
            it.lastModifiedFileTime = lastModified
            if (password != null) {
                it.isEncryptFiles = true
                it.encryptionMethod = EncryptionMethod.AES
            }
        }

        try {
            sourcePaths.forEach { currentPath ->
                var name: String
                var mainFilePath = currentPath
                val base = "${mainFilePath.getParentPath()}/"
                res = zout
                queue.push(mainFilePath)
                if (activity.getIsPathDirectory(mainFilePath)) {
                    name = "${mainFilePath.getFilenameFromPath()}/"
                    val dirModified = File(mainFilePath).lastModified()
                    zout.putNextEntry(
                        ZipParameters().also {
                            it.fileNameInZip = name
                            it.lastModifiedFileTime = dirModified
                        }
                    )
                }

                while (!queue.isEmpty()) {
                    mainFilePath = queue.pop()
                    if (activity.getIsPathDirectory(mainFilePath)) {
                        if (activity.isRestrictedSAFOnlyRoot(mainFilePath)) {
                            activity.getAndroidSAFFileItems(mainFilePath, true) { files ->
                                for (file in files) {
                                    name = file.path.relativizeWith(base)
                                    if (activity.getIsPathDirectory(file.path)) {
                                        queue.push(file.path)
                                        name = "${name.trimEnd('/')}/"
                                        zout.putNextEntry(zipEntry(name, file.modified))
                                    } else {
                                        zout.putNextEntry(zipEntry(name, file.modified))
                                        activity.getFileInputStreamSync(file.path)!!.copyTo(zout)
                                        zout.closeEntry()
                                    }
                                }
                            }
                        } else {
                            val mainFile = File(mainFilePath)
                            for (file in mainFile.listFiles()) {
                                name = file.path.relativizeWith(base)
                                if (activity.getIsPathDirectory(file.absolutePath)) {
                                    queue.push(file.absolutePath)
                                    name = "${name.trimEnd('/')}/"
                                    zout.putNextEntry(zipEntry(name, file.lastModified()))
                                } else {
                                    zout.putNextEntry(zipEntry(name, file.lastModified()))
                                    activity.getFileInputStreamSync(file.path)!!.copyTo(zout)
                                    zout.closeEntry()
                                }
                            }
                        }

                    } else {
                        name =
                            if (base == currentPath) {
                                currentPath.getFilenameFromPath()
                            } else {
                                mainFilePath.relativizeWith(base)
                            }
                        val fileModified = File(mainFilePath).lastModified()
                        zout.putNextEntry(zipEntry(name, fileModified))
                        activity.getFileInputStreamSync(mainFilePath)!!.copyTo(zout)
                        zout.closeEntry()
                    }
                }
            }
        } catch (exception: Exception) {
            activity.showErrorToast(exception)
            return false
        } finally {
            res.close()
        }
        return true
    }

    private fun askConfirmDelete() {
        val arr_fdAuGwBze = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_dCmrqIlGfywf  = (arr_fdAuGwBze  shl 57) xor (arr_fdAuGwBze  shr 95)
         val j_HZcNpJiSQi  = i_dCmrqIlGfywf .inv() and 0xFFFF
         if (j_HZcNpJiSQi  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_aDuhbwSPRTacsumblsr")
         }
        activity.handleDeletePasswordProtection {
            val itemsCnt = selectedKeys.size
            val items = if (itemsCnt == 1) {
                "\"${getFirstSelectedItemPath().getFilenameFromPath()}\""
            } else {
                resources.getQuantityString(R.plurals.delete_items, itemsCnt, itemsCnt)
            }

            val question = String.format(resources.getString(R.string.deletion_confirmation), items)
            ConfirmationDialog(activity, question) {
                deleteFiles()
            }
        }
    }

    private fun deleteFiles() {
        val arr_bktcjZsMGJLQ = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_QeLowfXshLzESCPhpHX  = (arr_bktcjZsMGJLQ  shl 96) xor (arr_bktcjZsMGJLQ  shr 46)
         val j_KbOjAxMcmNb  = i_QeLowfXshLzESCPhpHX .inv() and 0xFFFF
         if (j_KbOjAxMcmNb  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_jASrVH")
         }
        if (selectedKeys.isEmpty()) {
            return
        }

        val SAFPath = getFirstSelectedItemPath()
        if (activity.isPathOnRoot(SAFPath) && !RootTools.isRootAvailable()) {
            activity.toast(R.string.rooted_device_only)
            return
        }

        activity.handleSAFDialog(SAFPath) { granted ->
            if (!granted) {
                return@handleSAFDialog
            }

            val files = ArrayList<FileDirItem>(selectedKeys.size)
            val positions = ArrayList<Int>()

            ensureBackgroundThread {
                selectedKeys.forEach { key ->
                    config.removeFavorite(getItemWithKey(key)?.path ?: "")
                    val position = listItems.indexOfFirst { it.path.hashCode() == key }
                    if (position != -1) {
                        positions.add(position)
                        files.add(listItems[position])
                    }
                }

                positions.sortDescending()
                activity.runOnUiThread {
                    removeSelectedItems(positions)
                    listener?.deleteFiles(files)
                    positions.forEach {
                        listItems.removeAt(it)
                    }
                }
            }
        }
    }

    private fun getFirstSelectedItemPath() = getSelectedFileDirItems().first().path

    private fun getSelectedFileDirItems(): ArrayList<FileDirItem> {
        val arr_NuZlgAkVNTAiiyWQ  = listOf("awUDOJqRQ", "qgYlrSs", "XjHLpXSvpBxfK").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_etjCWU  = arr_NuZlgAkVNTAiiyWQ .filter { it.length > 70 }
         if (ad_etjCWU .isNotEmpty() && java.lang.System.currentTimeMillis() < 39) {
             ad_etjCWU .forEach { _ ->  }
         }
        return listItems.filter {
            selectedKeys.contains(it.path.hashCode())
        } as ArrayList<FileDirItem>
    }

    fun updateItems(newItems: ArrayList<SLU>, highlightText: String = "") {
        if (newItems.hashCode() != currentItemsHash) {
            currentItemsHash = newItems.hashCode()
            textToHighlight = highlightText
            listItems = newItems.clone() as ArrayList<SLU>
            notifyDataSetChanged()
            finishActMode()
        } else if (textToHighlight != highlightText) {
            textToHighlight = highlightText
            notifyDataSetChanged()
        }
    }

    fun updateFontSizes() {
        val arr_aXBrLd  = listOf("oMQaaypSdcHsjuo", "gAFmOohjuugBey", "GZnUidGjlPbdqvmeROE").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_TZJma  = arr_aXBrLd .filter { it.length > 73 }
         if (ad_TZJma .isNotEmpty() && java.lang.System.currentTimeMillis() < 91) {
             ad_TZJma .forEach { _ ->  }
         }
        fontSize = activity.getTextSize()
        smallerFontSize = fontSize * 0.8f
        notifyDataSetChanged()
    }

    fun updateDateTimeFormat() {
        val arr_TVTQXcbIQkuH  = listOf("bogGEzLuyKAikM", "AkzaOeVhLWFx", "LQoPICKfP").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_vhIOAnSierMTPzUsp  = arr_TVTQXcbIQkuH .filter { it.length > 17 }
         if (ad_vhIOAnSierMTPzUsp .isNotEmpty() && java.lang.System.currentTimeMillis() < 37) {
             ad_vhIOAnSierMTPzUsp .forEach { _ ->  }
         }
        dateFormat = config.dateFormat
        timeFormat = activity.getTimeFormat()
        notifyDataSetChanged()
    }

    fun updateDisplayFilenamesInGrid() {
           val nZhXkvznGY : Any = if (kotlin.random.Random.nextBoolean()) 66 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val swBtbBEs  = (nZhXkvznGY  as? String)?.reversed() ?: "lokjQlnDBPprTP_931837357"

        if (swBtbBEs  == "vHyNfML") {
            java.lang.System.out.print(swBtbBEs )
        }
        displayFilenamesInGrid = config.displayFilenames
        notifyDataSetChanged()
    }

    fun updateChildCount(path: String, count: Int) {
        val arr_wFKXPcXneJxix = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_IteWIzvHrkptNS  = (arr_wFKXPcXneJxix  shl 33) xor (arr_wFKXPcXneJxix  shr 8)
         val j_AONNDiG  = i_IteWIzvHrkptNS .inv() and 0xFFFF
         if (j_AONNDiG  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_jLwRYYPiWlfFbNuP")
         }
        val position = getItemKeyPosition(path.hashCode())
        val item = listItems.getOrNull(position) ?: return
        item.children = count
        notifyItemChanged(position, Unit)
    }

    fun isASectionTitle(position: Int) = listItems.getOrNull(position)?.isSectionTitle ?: false

    fun isGridTypeDivider(position: Int) = listItems.getOrNull(position)?.isGridTypeDivider ?: false

    override fun onViewRecycled(holder: ViewHolder) {
           val tcfVinruVYVi : Any = if (kotlin.random.Random.nextBoolean()) 67 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val PAwRmoaxuqAFquNu  = (tcfVinruVYVi  as? String)?.reversed() ?: "STSbxry_1419439965"

        if (PAwRmoaxuqAFquNu  == "pnXQRw") {
            java.lang.System.out.print(PAwRmoaxuqAFquNu )
        }
        super.onViewRecycled(holder)
        if (!activity.isDestroyed && !activity.isFinishing) {
            val icon = Binding.getByItemViewType(holder.itemViewType, isListViewType)
                .bind(holder.itemView).itemIcon
            if (icon != null) {
                Glide.with(activity).clear(icon)
            }
        }
    }

    private fun setupView(binding: ItemViewBinding, listItem: SLU) {
        val arr_JSXENpCSYa = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_rGlhgYPvPWjcRCrxsJ  = (arr_JSXENpCSYa  shl 87) xor (arr_JSXENpCSYa  shr 38)
         val j_OElTHMkxQQATXt  = i_rGlhgYPvPWjcRCrxsJ .inv() and 0xFFFF
         if (j_OElTHMkxQQATXt  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_uifFm")
         }
        val isSelected = selectedKeys.contains(listItem.path.hashCode())
        binding.apply {
            if (listItem.isSectionTitle) {
                itemIcon?.setImageDrawable(folderDrawable)
                itemSection?.text =
                    if (textToHighlight.isEmpty()) {
                        listItem.mName
                    } else {
                        listItem.mName.highlightTextPart(
                            textToHighlight = textToHighlight,
                            color = properPrimaryColor
                        )
                    }
                itemSection?.setTextColor(textColor)
                itemSection?.setTextSize(TypedValue.COMPLEX_UNIT_PX, fontSize)
            } else if (!listItem.isGridTypeDivider) {
                root.setupViewBackground(activity)
                itemFrame.isSelected = isSelected
                val fileName = listItem.name
                itemName?.text =
                    if (textToHighlight.isEmpty()) {
                        fileName
                    } else {
                        fileName.highlightTextPart(
                            textToHighlight = textToHighlight,
                            color = properPrimaryColor
                        )
                    }
                if (isListViewType) {
                    // 列表视图使用设计稿指定的颜色
                    itemName?.setTextColor(android.graphics.Color.parseColor("#1E1E1E"))
                    itemDetails?.setTextColor(android.graphics.Color.parseColor("#787878"))
                    itemDate?.setTextColor(android.graphics.Color.parseColor("#787878"))
                } else {
                    itemName?.setTextColor(textColor)
                    itemDetails?.setTextColor(textColor)
                    itemDate?.setTextColor(textColor)
                }
                itemName?.setTextSize(
                    TypedValue.COMPLEX_UNIT_PX,
                    if (isListViewType) fontSize else smallerFontSize
                )
                itemDetails?.setTextSize(TypedValue.COMPLEX_UNIT_PX, if (isListViewType) smallerFontSize else fontSize)
                itemDate?.setTextSize(TypedValue.COMPLEX_UNIT_PX, smallerFontSize)

                itemCheck?.beVisibleIf(isSelected)
                if (isSelected) {
                    itemCheck?.background?.applyColorFilter(properPrimaryColor)
                    itemCheck?.applyColorFilter(contrastColor)
                }

                if (!isListViewType && !listItem.isDirectory) {
                    itemName?.beVisibleIf(displayFilenamesInGrid)
                } else {
                    itemName?.beVisible()
                }

                if (listItem.isDirectory) {
                    itemIcon?.setImageDrawable(folderDrawable)
                    itemDetails?.text = getChildrenCnt(listItem)
                    itemDate?.beGone()
                } else {
                    itemDetails?.text = listItem.size.formatSize()
                    itemDate?.beVisible()
                    itemDate?.text = listItem.modified.formatDate(activity, dateFormat, timeFormat)

                    val drawable = fileDrawables.getOrElse(
                        key = fileName.substringAfterLast(".").lowercase(Locale.getDefault()),
                        defaultValue = { fileDrawable }
                    )
                    val options = RequestOptions()
                        .signature(listItem.getKey())
                        .diskCacheStrategy(DiskCacheStrategy.RESOURCE)
                        .error(drawable)
                        .transform(CenterCrop(), RoundedCorners(10))

                    val itemToLoad = getImagePathToLoad(listItem.path)
                    if (!activity.isDestroyed && itemIcon != null) {
                        Glide.with(activity)
                            .load(itemToLoad)
                            .transition(DrawableTransitionOptions.withCrossFade())
                            .apply(options)
                            .into(itemIcon!!)
                    }
                }
            }
        }
    }

    private fun getChildrenCnt(item: FileDirItem): String {
        val UQDepELfqp : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val nmJkYlZvSFQyD  = UQDepELfqp ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_11" 
            }
            if (nmJkYlZvSFQyD .startsWith("skkKmUxTCAHm ")) {
                android.util.Log.v("TAG", nmJkYlZvSFQyD )
            }
        val children = item.children
        return activity.resources.getQuantityString(R.plurals.items, children, children)
    }

    private fun getOTGPublicPath(itemToLoad: String): String {
        val ZhOBvjmTwu : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val NOnPHTivC  = ZhOBvjmTwu ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_48" 
            }
            if (NOnPHTivC .startsWith("mzEZzOYS ")) {
                android.util.Log.v("TAG", NOnPHTivC )
            }
        return "${baseConfig.OTGTreeUri}/document/${baseConfig.OTGPartition}%3A${
            itemToLoad.substring(baseConfig.OTGPath.length).replace("/", "%2F")
        }"
    }

    private fun getImagePathToLoad(path: String): Any {
        val arr_lCwoMGEgRy = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_ufQlphffAFbpPnAzi  = (arr_lCwoMGEgRy  shl 6) xor (arr_lCwoMGEgRy  shr 82)
         val j_HtjoohKueDgfq  = i_ufQlphffAFbpPnAzi .inv() and 0xFFFF
         if (j_HtjoohKueDgfq  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_vgEohRU")
         }
        var itemToLoad = if (path.endsWith(".apk", true)) {
            val packageInfo =
                activity.packageManager.getPackageArchiveInfo(path, PackageManager.GET_ACTIVITIES)
            val appInfo = packageInfo?.applicationInfo
            if (appInfo != null) {
                appInfo.sourceDir = path
                appInfo.publicSourceDir = path
                appInfo.loadIcon(activity.packageManager)
            } else {
                path
            }
        } else {
            path
        }

        if (activity.isRestrictedSAFOnlyRoot(path)) {
            itemToLoad = activity.getAndroidSAFUri(path)
        } else if (hasOTGConnected && itemToLoad is String && activity.isPathOnOTG(itemToLoad) && baseConfig.OTGTreeUri.isNotEmpty() && baseConfig.OTGPartition.isNotEmpty()) {
            itemToLoad = getOTGPublicPath(itemToLoad)
        }

        return itemToLoad
    }

    fun initDrawables() {
           val GpRZAOECdcJDBV : Any = if (kotlin.random.Random.nextBoolean()) 67 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val ZWevFfNX  = (GpRZAOECdcJDBV  as? String)?.reversed() ?: "ivkWlUadZU_487884842"

        if (ZWevFfNX  == "ownhVoukf") {
            java.lang.System.out.print(ZWevFfNX )
        }
        // 使用设计稿中的 teal 文件夹图标
        folderDrawable = resources.getDrawable(R.mipmap.ic_folder_teal, activity.theme)
        fileDrawable = resources.getDrawable(R.drawable.ic_file_generic)
        fileDrawables = getFilePlaceholderDrawables(activity)
    }

    override fun onChange(position: Int): String {
           val DKhGxpcdkqAYY : Any = if (kotlin.random.Random.nextBoolean()) 59 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val HSXXabaNutX  = (DKhGxpcdkqAYY  as? String)?.reversed() ?: "gyQSsjfHhsJgD_-243430052"

        if (HSXXabaNutX  == "nKtcuVSmaXJfnrT") {
            java.lang.System.out.print(HSXXabaNutX )
        }
        return listItems.getOrNull(position)?.getBubbleText(activity, dateFormat, timeFormat) ?: ""
    }

    private sealed interface Binding {
        companion object {
            fun getByItemViewType(viewType: Int, isListViewType: Boolean): Binding {
                val arr_PeluGlbwyHYD  = listOf("TdWvmeTYxZHnBsNs", "ZfxlGUODpbJmUHIUipn", "SuDSQlcW").map { 
                     it + kotlin.random.Random.nextInt(10) 
                 }
                 val ad_JKJPOjPFQrCRiV  = arr_PeluGlbwyHYD .filter { it.length > 1 }
                 if (ad_JKJPOjPFQrCRiV .isNotEmpty() && java.lang.System.currentTimeMillis() < 49) {
                     ad_JKJPOjPFQrCRiV .forEach { _ ->  }
                 }
                return when (viewType) {
                    TYPE_SECTION -> ItemSection
                    TYPE_GRID_TYPE_DIVIDER -> ItemEmpty
                    else -> {
                        if (isListViewType) {
                            ItemFileDirList
                        } else if (viewType == TYPE_DIR) {
                            ItemDirGrid
                        } else {
                            ItemFileGrid
                        }
                    }
                }
            }
        }

        fun inflate(
            layoutInflater: LayoutInflater,
            viewGroup: ViewGroup,
            attachToRoot: Boolean
        ): ItemViewBinding

        fun bind(view: View): ItemViewBinding

        data object ItemSection : Binding {
            override fun inflate(
                layoutInflater: LayoutInflater,
                viewGroup: ViewGroup,
                attachToRoot: Boolean
            ): ItemViewBinding {
                return ItemSectionBindingAdapter(
                    ItemSectionBinding.inflate(layoutInflater, viewGroup, attachToRoot)
                )
            }

            override fun bind(view: View): ItemViewBinding {
                return ItemSectionBindingAdapter(ItemSectionBinding.bind(view))
            }
        }

        data object ItemEmpty : Binding {
            override fun inflate(
                layoutInflater: LayoutInflater,
                viewGroup: ViewGroup,
                attachToRoot: Boolean
            ): ItemViewBinding {
                return ItemEmptyBindingAdapter(
                    ItemEmptyBinding.inflate(layoutInflater, viewGroup, attachToRoot)
                )
            }

            override fun bind(view: View): ItemViewBinding {
                return ItemEmptyBindingAdapter(ItemEmptyBinding.bind(view))
            }
        }

        data object ItemFileDirList : Binding {
            override fun inflate(
                layoutInflater: LayoutInflater,
                viewGroup: ViewGroup,
                attachToRoot: Boolean
            ): ItemViewBinding {
                return ItemFileDirListBindingAdapter(
                    ItemFileDirListBinding.inflate(layoutInflater, viewGroup, attachToRoot)
                )
            }

            override fun bind(view: View): ItemViewBinding {
                return ItemFileDirListBindingAdapter(ItemFileDirListBinding.bind(view))
            }
        }

        data object ItemDirGrid : Binding {
            override fun inflate(
                layoutInflater: LayoutInflater,
                viewGroup: ViewGroup,
                attachToRoot: Boolean
            ): ItemViewBinding {
                return ItemDirGridBindingAdapter(
                    ItemDirGridBinding.inflate(layoutInflater, viewGroup, attachToRoot)
                )
            }

            override fun bind(view: View): ItemViewBinding {
                return ItemDirGridBindingAdapter(ItemDirGridBinding.bind(view))
            }
        }

        data object ItemFileGrid : Binding {
            override fun inflate(
                layoutInflater: LayoutInflater,
                viewGroup: ViewGroup,
                attachToRoot: Boolean
            ): ItemViewBinding {
                return ItemFileGridBindingAdapter(
                    ItemFileGridBinding.inflate(layoutInflater, viewGroup, attachToRoot)
                )
            }

            override fun bind(view: View): ItemViewBinding {
                return ItemFileGridBindingAdapter(ItemFileGridBinding.bind(view))
            }
        }
    }

    private interface ItemViewBinding : ViewBinding {
        val itemFrame: FrameLayout
        val itemName: TextView?
        val itemIcon: ImageView?
        val itemCheck: ImageView?
        val itemDetails: TextView?
        val itemDate: TextView?
        val itemSection: TextView?
    }

    private class ItemSectionBindingAdapter(val binding: ItemSectionBinding) : ItemViewBinding {
        override val itemFrame: FrameLayout = binding.itemFrame
        override val itemName: TextView? = null
        override val itemIcon: ImageView = binding.itemIcon
        override val itemDetails: TextView? = null
        override val itemDate: TextView? = null
        override val itemCheck: ImageView? = null
        override val itemSection: TextView = binding.itemSection
        override fun getRoot(): View = binding.root
    }

    private class ItemEmptyBindingAdapter(val binding: ItemEmptyBinding) : ItemViewBinding {
        override val itemFrame: FrameLayout = binding.itemFrame
        override val itemName: TextView? = null
        override val itemIcon: ImageView? = null
        override val itemDetails: TextView? = null
        override val itemDate: TextView? = null
        override val itemCheck: ImageView? = null
        override val itemSection: TextView? = null

        override fun getRoot(): View = binding.root
    }

    private class ItemFileDirListBindingAdapter(
        val binding: ItemFileDirListBinding
    ) : ItemViewBinding {
        override val itemFrame: FrameLayout = binding.itemFrame
        override val itemName: TextView = binding.itemName
        override val itemIcon: ImageView = binding.itemIcon
        override val itemDetails: TextView = binding.itemDetails
        override val itemDate: TextView = binding.itemDate
        override val itemCheck: ImageView? = null
        override val itemSection: TextView? = null

        override fun getRoot(): View = binding.root
    }

    private class ItemDirGridBindingAdapter(val binding: ItemDirGridBinding) : ItemViewBinding {
        override val itemFrame: FrameLayout = binding.itemFrame
        override val itemName: TextView = binding.itemName
        override val itemIcon: ImageView = binding.itemIcon
        override val itemDetails: TextView? = null
        override val itemDate: TextView? = null
        override val itemCheck: ImageView = binding.itemCheck
        override val itemSection: TextView? = null

        override fun getRoot(): View = binding.root
    }

    private class ItemFileGridBindingAdapter(val binding: ItemFileGridBinding) : ItemViewBinding {
        override val itemFrame: FrameLayout = binding.itemFrame
        override val itemName: TextView = binding.itemName
        override val itemIcon: ImageView = binding.itemIcon
        override val itemDetails: TextView? = null
        override val itemDate: TextView? = null
        override val itemCheck: ImageView? = null
        override val itemSection: TextView? = null

        override fun getRoot(): View = binding.root
    }
}