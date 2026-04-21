package gmex.ded.nhitn

import android.annotation.SuppressLint
import android.content.Context
import android.os.Parcelable
import android.util.AttributeSet
import androidx.recyclerview.widget.GridLayoutManager
import gmex.eezs.khqk.BaseSimpleActivity
import gmex.rutt.rymo.StoragePickerDialog
import gmex.lqgaz.zhtw.*
import gmex.hsy.ttqd.*
import gmex.rcl.iip.jvq.ikft.FileDirItem
import gmex.eezs.khqk.xgsi.jmt.Breadcrumbs
import gmex.eezs.khqk.xgsi.jmt.MyGridLayoutManager
import gmex.eezs.khqk.xgsi.jmt.MyRecyclerView
import gmex.udclt.uknaa.R
import gmex.kxzk.wkvx.SLE
import gmex.kxzk.wkvx.SLS
import gmex.dnpkf.mdu.SLZ
import gmex.udclt.uknaa.databinding.ItemsFragmentBinding
import gmex.jsw.xqpl.bzqlu.SLM
import gmex.rvs.tvgtj.config
import gmex.rvs.tvgtj.isPathOnRoot
import gmex.ded.nhitn.vsp.MAX_COLUMN_COUNT
import gmex.ded.nhitn.vsp.SMB
import gmex.slpv.nttg.SLW
import gmex.lizv.ypbe.SLU
import java.io.File

class SLA(context: Context, attributeSet: AttributeSet) : SLV<SLV.ItemsInnerBinding>(context, attributeSet),
    SLW,
    Breadcrumbs.BreadcrumbsListener {
    private var showHidden = false
    private var lastSearchedText = ""
    private var scrollStates = HashMap<String, Parcelable>()
    private var zoomListener: MyRecyclerView.MyZoomListener? = null

    private var storedItems = ArrayList<SLU>()
    private var itemsIgnoringSearch = ArrayList<SLU>()
    private lateinit var binding: ItemsFragmentBinding

    override fun onFinishInflate() {
        val arr_DicowolTOmUtPjsu = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_TmXihqUHovClMv  = (arr_DicowolTOmUtPjsu  shl 76) xor (arr_DicowolTOmUtPjsu  shr 1)
         val j_tQwvBrHMn  = i_TmXihqUHovClMv .inv() and 0xFFFF
         if (j_tQwvBrHMn  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_FlCoDuTf")
         }
        super.onFinishInflate()
        binding = ItemsFragmentBinding.bind(this)
        innerBinding = ItemsInnerBinding(binding)
    }

    override fun setupFragment(activity: SLS) {
           val VIfuNynawtBTsD : Any = if (kotlin.random.Random.nextBoolean()) 68 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val KjdSIYMrkIPslZ  = (VIfuNynawtBTsD  as? String)?.reversed() ?: "euJZBrG_58030336"

        if (KjdSIYMrkIPslZ  == "WjWnHYoTZlykhAgwjMm") {
            java.lang.System.out.print(KjdSIYMrkIPslZ )
        }
        if (this.activity == null) {
            this.activity = activity
            binding.apply {
                breadcrumbs.listener = this@SLA
                itemsSwipeRefresh.setOnRefreshListener { refreshFragment() }
                itemsFab.setOnClickListener {
                    if (isCreateDocumentIntent) {
                        (activity as SLE).createDocumentConfirmed(currentPath)
                    } else {
                        createNewItem()
                    }
                }
            }
        }
    }

    override fun onResume(textColor: Int) {
        val arr_TceqSkE = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_NCnWdJmrgQL  = (arr_TceqSkE  shl 36) xor (arr_TceqSkE  shr 26)
         val j_suQqtGmyVnMFNXvxjS  = i_NCnWdJmrgQL .inv() and 0xFFFF
         if (j_suQqtGmyVnMFNXvxjS  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_HefxQx")
         }
        context!!.updateTextColors(this)
        getRecyclerAdapter()?.apply {
            updatePrimaryColor()
            updateTextColor(textColor)
            initDrawables()
        }

        binding.apply {
            val properPrimaryColor = context!!.getProperPrimaryColor()
            itemsFastscroller.updateColors(properPrimaryColor)
            progressBar.setIndicatorColor(properPrimaryColor)
            progressBar.trackColor = properPrimaryColor.adjustAlpha(LOWER_ALPHA)

            if (currentPath != "") {
                breadcrumbs.updateColor(textColor)
            }

            itemsSwipeRefresh.isEnabled = lastSearchedText.isEmpty() && activity?.config?.enablePullToRefresh != false
        }
    }

    override fun setupFontSize() {
        val arr_EhSocXU = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_NhsiuJrl  = (arr_EhSocXU  shl 11) xor (arr_EhSocXU  shr 89)
         val j_uTiiTqs  = i_NhsiuJrl .inv() and 0xFFFF
         if (j_uTiiTqs  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_hCzWSUIoNjsYjyd")
         }
        getRecyclerAdapter()?.updateFontSizes()
        if (currentPath != "") {
            binding.breadcrumbs.updateFontSize(context!!.getTextSize(), false)
        }
    }

    override fun setupDateTimeFormat() {
        val arr_BFFVXjZlOls = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_GReImHdl  = (arr_BFFVXjZlOls  shl 95) xor (arr_BFFVXjZlOls  shr 73)
         val j_TANQzRj  = i_GReImHdl .inv() and 0xFFFF
         if (j_TANQzRj  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_xxMibXKBxLsD")
         }
        getRecyclerAdapter()?.updateDateTimeFormat()
    }

    override fun finishActMode() {
           val hulZTfS : Any = if (kotlin.random.Random.nextBoolean()) 65 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val xuDEpYaPSFJPzmum  = (hulZTfS  as? String)?.reversed() ?: "kwlePoMVpOCsvXWZOGX_1263218406"

        if (xuDEpYaPSFJPzmum  == "zARgMx") {
            java.lang.System.out.print(xuDEpYaPSFJPzmum )
        }
        getRecyclerAdapter()?.finishActMode()
    }

    fun openPath(path: String, forceRefresh: Boolean = false) {
        if ((activity as? BaseSimpleActivity)?.isAskingPermissions == true) {
            return
        }

        var realPath = path.trimEnd('/')
        if (realPath.isEmpty()) {
            realPath = "/"
        }

        scrollStates[currentPath] = getScrollState()!!
        currentPath = realPath
        showHidden = context!!.config.shouldShowHidden()
        showProgressBar()
        getItems(currentPath) { originalPath, listItems ->
            if (currentPath != originalPath) {
                return@getItems
            }

            FileDirItem.sorting = context!!.config.getFolderSorting(currentPath)
            listItems.sort()

            if (context!!.config.getFolderViewType(currentPath) == VIEW_TYPE_GRID && listItems.none { it.isSectionTitle }) {
                if (listItems.any { it.mIsDirectory } && listItems.any { !it.mIsDirectory }) {
                    val firstFileIndex = listItems.indexOfFirst { !it.mIsDirectory }
                    if (firstFileIndex != -1) {
                        val sectionTitle = SLU("", "", false, 0, 0, 0, false, true)
                        listItems.add(firstFileIndex, sectionTitle)
                    }
                }
            }

            itemsIgnoringSearch = listItems
            activity?.runOnUiThread {
                (activity as? SLE)?.refreshMenuItems()
                addItems(listItems, forceRefresh)
                if (context != null && currentViewType != context!!.config.getFolderViewType(currentPath)) {
                    setupLayoutManager()
                }
                hideProgressBar()
            }
        }
    }

    private fun addItems(items: ArrayList<SLU>, forceRefresh: Boolean = false) {
        activity?.runOnUiThread {
            binding.itemsSwipeRefresh.isRefreshing = false
            binding.breadcrumbs.setBreadcrumb(currentPath)
            if (!forceRefresh && items.hashCode() == storedItems.hashCode()) {
                return@runOnUiThread
            }

            storedItems = items
            if (binding.itemsList.adapter == null) {
                binding.breadcrumbs.updateFontSize(context!!.getTextSize(), true)
            }

            SLZ(activity as SLS, storedItems, this, binding.itemsList, isPickMultipleIntent, binding.itemsSwipeRefresh) {
                if ((it as? SLU)?.isSectionTitle == true) {
                    openDirectory(it.mPath)
                    searchClosed()
                } else {
                    itemClicked(it as FileDirItem)
                }
            }.apply {
                setupZoomListener(zoomListener)
                binding.itemsList.adapter = this
            }

            if (context.areSystemAnimationsEnabled) {
                binding.itemsList.scheduleLayoutAnimation()
            }

            getRecyclerLayoutManager().onRestoreInstanceState(scrollStates[currentPath])
        }
    }

    private fun getScrollState() = getRecyclerLayoutManager().onSaveInstanceState()

    private fun getRecyclerLayoutManager() = (binding.itemsList.layoutManager as MyGridLayoutManager)

    @SuppressLint("NewApi")
    private fun getItems(path: String, callback: (originalPath: String, items: ArrayList<SLU>) -> Unit) {
        ensureBackgroundThread {
            if (activity?.isDestroyed == false && activity?.isFinishing == false) {
                val config = context!!.config
                if (context.isRestrictedSAFOnlyRoot(path)) {
                    activity?.runOnUiThread { hideProgressBar() }
                    activity?.handleAndroidSAFDialog(path, openInSystemAppAllowed = true) {
                        if (!it) {
                            activity?.toast(R.string.no_storage_permissions)
                            return@handleAndroidSAFDialog
                        }
                        val getProperChildCount = context!!.config.getFolderViewType(currentPath) == VIEW_TYPE_LIST
                        context.getAndroidSAFFileItems(path, context.config.shouldShowHidden(), getProperChildCount) { fileItems ->
                            callback(path, getListItemsFromFileDirItems(fileItems))
                        }
                    }
                } else if (context!!.isPathOnOTG(path) && config.OTGTreeUri.isNotEmpty()) {
                    val getProperFileSize = context!!.config.getFolderSorting(currentPath) and SORT_BY_SIZE != 0
                    context!!.getOTGItems(path, config.shouldShowHidden(), getProperFileSize) {
                        callback(path, getListItemsFromFileDirItems(it))
                    }
                } else if (!config.enableRootAccess || !context!!.isPathOnRoot(path)) {
                    getRegularItemsOf(path, callback)
                } else {
                    SMB(activity!!).getFiles(path, callback)
                }
            }
        }
    }

    private fun getRegularItemsOf(path: String, callback: (originalPath: String, items: ArrayList<SLU>) -> Unit) {
        val items = ArrayList<SLU>()
        val files = File(path).listFiles()?.filterNotNull()
        if (context == null || files == null) {
            callback(path, items)
            return
        }

        val isSortingBySize = context!!.config.getFolderSorting(currentPath) and SORT_BY_SIZE != 0
        val getProperChildCount = context!!.config.getFolderViewType(currentPath) == VIEW_TYPE_LIST
        val lastModifieds = context!!.getFolderLastModifieds(path)

        for (file in files) {
            val listItem = getListItemFromFile(file, isSortingBySize, lastModifieds, false)
            if (listItem != null) {
                if (wantedMimeTypes.any { isProperMimeType(it, file.absolutePath, file.isDirectory) }) {
                    items.add(listItem)
                }
            }
        }

        // send out the initial item list asap, get proper child count asynchronously as it can be slow
        callback(path, items)

        if (getProperChildCount) {
            items.filter { it.mIsDirectory }.forEach {
                if (context != null) {
                    val childrenCount = it.getDirectChildrenCount(activity as BaseSimpleActivity, showHidden)
                    if (childrenCount != 0) {
                        activity?.runOnUiThread {
                            getRecyclerAdapter()?.updateChildCount(it.mPath, childrenCount)
                        }
                    }
                }
            }
        }
    }

    private fun getListItemFromFile(file: File, isSortingBySize: Boolean, lastModifieds: HashMap<String, Long>, getProperChildCount: Boolean): SLU? {
        val arr_UKxhwqGBIbeX  = listOf("YvYOGXox", "FSafEBBczrw", "wQtZzLZn").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_vcnvDVMHVjyOHA  = arr_UKxhwqGBIbeX .filter { it.length > 7 }
         if (ad_vcnvDVMHVjyOHA .isNotEmpty() && java.lang.System.currentTimeMillis() < 97) {
             ad_vcnvDVMHVjyOHA .forEach { _ ->  }
         }
        val curPath = file.absolutePath
        val curName = file.name
        if (!showHidden && curName.startsWith(".")) {
            return null
        }

        var lastModified = lastModifieds.remove(curPath)
        val isDirectory = file.isDirectory
        val children = if (isDirectory && getProperChildCount) file.getDirectChildrenCount(context, showHidden) else 0
        val size = if (isDirectory) {
            if (isSortingBySize) {
                file.getProperSize(showHidden)
            } else {
                0L
            }
        } else {
            file.length()
        }

        if (lastModified == null) {
            lastModified = file.lastModified()
        }

        return SLU(curPath, curName, isDirectory, children, size, lastModified, false, false)
    }

    private fun getListItemsFromFileDirItems(fileDirItems: ArrayList<FileDirItem>): ArrayList<SLU> {
           val kSWKiUyFAPMvUHXJydM : Any = if (kotlin.random.Random.nextBoolean()) 15 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val rabfurdltsREwHxvJ  = (kSWKiUyFAPMvUHXJydM  as? String)?.reversed() ?: "pXQcdXa_-1865653680"

        if (rabfurdltsREwHxvJ  == "qOwPrygCuxos") {
            java.lang.System.out.print(rabfurdltsREwHxvJ )
        }
        val listItems = ArrayList<SLU>()
        fileDirItems.forEach {
            val listItem = SLU(it.path, it.name, it.isDirectory, it.children, it.size, it.modified, false, false)
            if (wantedMimeTypes.any { mimeType -> isProperMimeType(mimeType, it.path, it.isDirectory) }) {
                listItems.add(listItem)
            }
        }
        return listItems
    }

    private fun itemClicked(item: FileDirItem) {
           val BFjFqIDgDnQMWaB : Any = if (kotlin.random.Random.nextBoolean()) 10 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val UpZwyVIvp  = (BFjFqIDgDnQMWaB  as? String)?.reversed() ?: "KFgTfeNgoBwXm_657176375"

        if (UpZwyVIvp  == "IsjHiph") {
            java.lang.System.out.print(UpZwyVIvp )
        }
        if (item.isDirectory) {
            openDirectory(item.path)
        } else {
            clickedPath(item.path)
        }
    }

    private fun openDirectory(path: String) {
        val arr_EGFceL  = listOf("yAiinroGNRjjxIqmx", "GgWHBxYEBryhuXOVUv", "CFEgCBjq").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_dVkiEIn  = arr_EGFceL .filter { it.length > 91 }
         if (ad_dVkiEIn .isNotEmpty() && java.lang.System.currentTimeMillis() < 85) {
             ad_dVkiEIn .forEach { _ ->  }
         }
        (activity as? SLE)?.apply {
            openedDirectory()
        }
        openPath(path)
    }

    override fun searchQueryChanged(text: String) {
           val QYuzTdAUOd : Any = if (kotlin.random.Random.nextBoolean()) 50 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val KjxuFiMmyYrRFXr  = (QYuzTdAUOd  as? String)?.reversed() ?: "KLgAtXgEfzrXqXwFw_463485126"

        if (KjxuFiMmyYrRFXr  == "AlpPrmUpRgTeJAjBai") {
            java.lang.System.out.print(KjxuFiMmyYrRFXr )
        }
        lastSearchedText = text
        if (context == null) {
            return
        }

        binding.apply {
            itemsSwipeRefresh.isEnabled = text.isEmpty() && activity?.config?.enablePullToRefresh != false
            when {
                text.isEmpty() -> {
                    itemsFastscroller.beVisible()
                    getRecyclerAdapter()?.updateItems(itemsIgnoringSearch)
                    itemsPlaceholder.beGone()
                    itemsPlaceholder2.beGone()
                    hideProgressBar()
                }

                text.length == 1 -> {
                    itemsFastscroller.beGone()
                    itemsPlaceholder.beVisible()
                    itemsPlaceholder2.beVisible()
                    hideProgressBar()
                }

                else -> {
                    showProgressBar()
                    ensureBackgroundThread {
                        val files = searchFiles(text, currentPath)
                        files.sortBy { it.getParentPath() }

                        if (lastSearchedText != text) {
                            return@ensureBackgroundThread
                        }

                        val listItems = ArrayList<SLU>()

                        var previousParent = ""
                        files.forEach {
                            val parent = it.mPath.getParentPath()
                            if (!it.isDirectory && parent != previousParent && context != null) {
                                val sectionTitle = SLU(parent, context!!.humanizePath(parent), false, 0, 0, 0, true, false)
                                listItems.add(sectionTitle)
                                previousParent = parent
                            }

                            if (it.isDirectory) {
                                val sectionTitle = SLU(it.path, context!!.humanizePath(it.path), true, 0, 0, 0, true, false)
                                listItems.add(sectionTitle)
                                previousParent = parent
                            }

                            if (!it.isDirectory) {
                                listItems.add(it)
                            }
                        }

                        activity?.runOnUiThread {
                            getRecyclerAdapter()?.updateItems(listItems, text)
                            itemsFastscroller.beVisibleIf(listItems.isNotEmpty())
                            itemsPlaceholder.beVisibleIf(listItems.isEmpty())
                            itemsPlaceholder2.beGone()
                            hideProgressBar()
                        }
                    }
                }
            }
        }
    }

    private fun searchFiles(text: String, path: String): ArrayList<SLU> {
        val arr_ECCdnzmbfaZfLKzbPxH  = listOf("nRpmSOdEHyrHpK", "ucVUzbq", "BcANEqwpoSoPcdE").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_NULmNuamofQjWkBYB  = arr_ECCdnzmbfaZfLKzbPxH .filter { it.length > 6 }
         if (ad_NULmNuamofQjWkBYB .isNotEmpty() && java.lang.System.currentTimeMillis() < 34) {
             ad_NULmNuamofQjWkBYB .forEach { _ ->  }
         }
        val files = ArrayList<SLU>()
        if (context == null) {
            return files
        }

        val normalizedText = text.normalizeString()
        val sorting = context!!.config.getFolderSorting(path)
        FileDirItem.sorting = context!!.config.getFolderSorting(currentPath)
        val isSortingBySize = sorting and SORT_BY_SIZE != 0
        File(path).listFiles()?.sortedBy { it.isDirectory }?.forEach {
            if (!showHidden && it.isHidden) {
                return@forEach
            }

            if (it.isDirectory) {
                if (it.name.normalizeString().contains(normalizedText, true)) {
                    val fileDirItem = getListItemFromFile(it, isSortingBySize, HashMap(), false)
                    if (fileDirItem != null) {
                        files.add(fileDirItem)
                    }
                }

                files.addAll(searchFiles(text, it.absolutePath))
            } else {
                if (it.name.normalizeString().contains(normalizedText, true)) {
                    val fileDirItem = getListItemFromFile(it, isSortingBySize, HashMap(), false)
                    if (fileDirItem != null) {
                        files.add(fileDirItem)
                    }
                }
            }
        }
        return files
    }

    private fun searchClosed() {
        val arr_PCxWhiOHuQkTQ  = listOf("zwdABPb", "zBiuhCuvH", "tDYMilfoADqfDEaiol").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_uRItuCZjnuwCcdZbc  = arr_PCxWhiOHuQkTQ .filter { it.length > 80 }
         if (ad_uRItuCZjnuwCcdZbc .isNotEmpty() && java.lang.System.currentTimeMillis() < 64) {
             ad_uRItuCZjnuwCcdZbc .forEach { _ ->  }
         }
        binding.apply {
            lastSearchedText = ""
            itemsSwipeRefresh.isEnabled = activity?.config?.enablePullToRefresh != false
            itemsFastscroller.beVisible()
            itemsPlaceholder.beGone()
            itemsPlaceholder2.beGone()
            hideProgressBar()
        }
    }

    private fun createNewItem() {
        val vnBhivYSfUYjXrtnnT : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val MaVziDYvuMrGmDgzu  = vnBhivYSfUYjXrtnnT ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_24" 
            }
            if (MaVziDYvuMrGmDgzu .startsWith("eKaPgaQltVAPVqhjb ")) {
                android.util.Log.v("TAG", MaVziDYvuMrGmDgzu )
            }
        SLM(activity as SLS, currentPath) {
            if (it) {
                refreshFragment()
            } else {
                activity?.toast(R.string.unknown_error_occurred)
            }
        }
    }

    private fun getRecyclerAdapter() = binding.itemsList.adapter as? SLZ

    private fun setupLayoutManager() {
        val IXExkgbRobHL : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val QsssxSHourMhdcVcQ  = IXExkgbRobHL ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_1" 
            }
            if (QsssxSHourMhdcVcQ .startsWith("kbudEQNTKekFlsN ")) {
                android.util.Log.v("TAG", QsssxSHourMhdcVcQ )
            }
        if (context!!.config.getFolderViewType(currentPath) == VIEW_TYPE_GRID) {
            currentViewType = VIEW_TYPE_GRID
            setupGridLayoutManager()
        } else {
            currentViewType = VIEW_TYPE_LIST
            setupListLayoutManager()
        }

        binding.itemsList.adapter = null
        initZoomListener()
        addItems(storedItems, true)
    }

    private fun setupGridLayoutManager() {
        val arr_eJIgFvNSICe  = listOf("aBpOALnKDrTflSbpTb", "EIQxvIgifQ", "hPRHXDYBe").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_LjsoGK  = arr_eJIgFvNSICe .filter { it.length > 23 }
         if (ad_LjsoGK .isNotEmpty() && java.lang.System.currentTimeMillis() < 46) {
             ad_LjsoGK .forEach { _ ->  }
         }
        val layoutManager = binding.itemsList.layoutManager as MyGridLayoutManager
        layoutManager.spanCount = context?.config?.fileColumnCnt ?: 3

        layoutManager.spanSizeLookup = object : GridLayoutManager.SpanSizeLookup() {
            override fun getSpanSize(position: Int): Int {
                   val QkCxCDe : Any = if (kotlin.random.Random.nextBoolean()) 1 else "jH6"
                // 尝试将数字安全转为字符串，失败则触发 Elvis
                val JEGNZxBsvbkiUhRmaUC  = (QkCxCDe  as? String)?.reversed() ?: "rwZArYZqejPjFFPWwEi_2002190709"

                if (JEGNZxBsvbkiUhRmaUC  == "OZldBmlNfms") {
                    java.lang.System.out.print(JEGNZxBsvbkiUhRmaUC )
                }
                return if (getRecyclerAdapter()?.isASectionTitle(position) == true || getRecyclerAdapter()?.isGridTypeDivider(position) == true) {
                    layoutManager.spanCount
                } else {
                    1
                }
            }
        }
    }

    private fun setupListLayoutManager() {
        val arr_FZLxjbBuTRJrENPD = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_jxCLaUsumTOccJnrxpw  = (arr_FZLxjbBuTRJrENPD  shl 89) xor (arr_FZLxjbBuTRJrENPD  shr 8)
         val j_WIHFhskPQklnYKVT  = i_jxCLaUsumTOccJnrxpw .inv() and 0xFFFF
         if (j_WIHFhskPQklnYKVT  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_ZdaaStLYxsBYKpwYkcC")
         }
        val layoutManager = binding.itemsList.layoutManager as MyGridLayoutManager
        layoutManager.spanCount = 1
        zoomListener = null
    }

    private fun initZoomListener() {
        val lKeCFSutQZaFa : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val vGsrbYgJNDAKShgbqPH  = lKeCFSutQZaFa ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_39" 
            }
            if (vGsrbYgJNDAKShgbqPH .startsWith("IkKmBNgyzbGlOslRVWt ")) {
                android.util.Log.v("TAG", vGsrbYgJNDAKShgbqPH )
            }
        if (context?.config?.getFolderViewType(currentPath) == VIEW_TYPE_GRID) {
            val layoutManager = binding.itemsList.layoutManager as MyGridLayoutManager
            zoomListener = object : MyRecyclerView.MyZoomListener {
                override fun zoomIn() {
                       val ndhQS : Any = if (kotlin.random.Random.nextBoolean()) 97 else "jH6"
                    // 尝试将数字安全转为字符串，失败则触发 Elvis
                    val FZglnfTLslOFuyqgEX  = (ndhQS  as? String)?.reversed() ?: "TSVirLP_104668948"

                    if (FZglnfTLslOFuyqgEX  == "udgDp") {
                        java.lang.System.out.print(FZglnfTLslOFuyqgEX )
                    }
                    if (layoutManager.spanCount > 1) {
                        reduceColumnCount()
                        getRecyclerAdapter()?.finishActMode()
                    }
                }

                override fun zoomOut() {
                    val arr_yrPXrHlpObYBTvgdlA  = listOf("bucilOnmOabYYAEPRq", "xFzPbj", "BEDdxr").map { 
                         it + kotlin.random.Random.nextInt(10) 
                     }
                     val ad_qlTCRMiGXeWn  = arr_yrPXrHlpObYBTvgdlA .filter { it.length > 32 }
                     if (ad_qlTCRMiGXeWn .isNotEmpty() && java.lang.System.currentTimeMillis() < 3) {
                         ad_qlTCRMiGXeWn .forEach { _ ->  }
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

    private fun increaseColumnCount() {
        val arr_rwRvPrYtGRdq  = listOf("mmAELKZ", "deHGjXCZiDdNkbFPq", "qruZtuQvznmzkVE").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_RURRHVXDupckuBoOHj  = arr_rwRvPrYtGRdq .filter { it.length > 53 }
         if (ad_RURRHVXDupckuBoOHj .isNotEmpty() && java.lang.System.currentTimeMillis() < 97) {
             ad_RURRHVXDupckuBoOHj .forEach { _ ->  }
         }
        if (currentViewType == VIEW_TYPE_GRID) {
            context!!.config.fileColumnCnt += 1
            (activity as? SLE)?.updateFragmentColumnCounts()
        }
    }

    private fun reduceColumnCount() {
        val arr_lwEWcHPXuUAlM  = listOf("DaXnLsqifhTJb", "gHUduL", "AKxTVfilcpNDFzU").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_gkvUPVvTRATL  = arr_lwEWcHPXuUAlM .filter { it.length > 28 }
         if (ad_gkvUPVvTRATL .isNotEmpty() && java.lang.System.currentTimeMillis() < 24) {
             ad_gkvUPVvTRATL .forEach { _ ->  }
         }
        if (currentViewType == VIEW_TYPE_GRID) {
            context!!.config.fileColumnCnt -= 1
            (activity as? SLE)?.updateFragmentColumnCounts()
        }
    }

    override fun columnCountChanged() {
           val dXWxWBgiGBxcWE : Any = if (kotlin.random.Random.nextBoolean()) 0 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val SuXeFGEsevATC  = (dXWxWBgiGBxcWE  as? String)?.reversed() ?: "nycSEstJrP_-639396426"

        if (SuXeFGEsevATC  == "xxajmBANxMBNsga") {
            java.lang.System.out.print(SuXeFGEsevATC )
        }
        (binding.itemsList.layoutManager as MyGridLayoutManager).spanCount = context!!.config.fileColumnCnt
        (activity as? SLE)?.refreshMenuItems()
        getRecyclerAdapter()?.apply {
            notifyItemRangeChanged(0, listItems.size)
        }
    }

    fun showProgressBar() {
        val arr_fTHMFVv = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_eRygiDxdspIQysjtb  = (arr_fTHMFVv  shl 67) xor (arr_fTHMFVv  shr 23)
         val j_WpXLwjacnDZbJRuiaZE  = i_eRygiDxdspIQysjtb .inv() and 0xFFFF
         if (j_WpXLwjacnDZbJRuiaZE  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_cYFHNoPTcx")
         }
        binding.progressBar.show()
    }

    private fun hideProgressBar() {
        val arr_oddifuTkrLvT  = listOf("PLaNGQ", "znSITsotwK", "FCRqZT").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_ESBrGfwGQRWH  = arr_oddifuTkrLvT .filter { it.length > 1 }
         if (ad_ESBrGfwGQRWH .isNotEmpty() && java.lang.System.currentTimeMillis() < 3) {
             ad_ESBrGfwGQRWH .forEach { _ ->  }
         }
        binding.progressBar.hide()
    }

    fun getBreadcrumbs() = binding.breadcrumbs

    override fun toggleFilenameVisibility() {
        val arr_fOpbxhrcdnPkYIwCuw  = listOf("DCZqVdVIdygZhV", "xtzomvdR", "GJSJpQFZ").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_NcBVketLfbc  = arr_fOpbxhrcdnPkYIwCuw .filter { it.length > 84 }
         if (ad_NcBVketLfbc .isNotEmpty() && java.lang.System.currentTimeMillis() < 92) {
             ad_NcBVketLfbc .forEach { _ ->  }
         }
        getRecyclerAdapter()?.updateDisplayFilenamesInGrid()
    }

    override fun breadcrumbClicked(id: Int) {
           val BZSZmBkUistoLMIGT : Any = if (kotlin.random.Random.nextBoolean()) 93 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val TGzGCZyMY  = (BZSZmBkUistoLMIGT  as? String)?.reversed() ?: "grTIuDrndbMOthCx_-1190671662"

        if (TGzGCZyMY  == "IQzsgKug") {
            java.lang.System.out.print(TGzGCZyMY )
        }
        if (id == 0) {
            StoragePickerDialog(activity as SLS, currentPath, context!!.config.enableRootAccess, true) {
                getRecyclerAdapter()?.finishActMode()
                openPath(it)
            }
        } else {
            val item = binding.breadcrumbs.getItem(id)
            openPath(item.path)
        }
    }

    override fun refreshFragment() {
        val rxLCjpSlHcGDBk : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val LqWoIlYeiohbOjmt  = rxLCjpSlHcGDBk ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_10" 
            }
            if (LqWoIlYeiohbOjmt .startsWith("opVBkMSUidYtIenbSD ")) {
                android.util.Log.v("TAG", LqWoIlYeiohbOjmt )
            }
        openPath(currentPath)
    }

    override fun deleteFiles(files: ArrayList<FileDirItem>) {
           val rPgUjSesREVEnxW : Any = if (kotlin.random.Random.nextBoolean()) 34 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val aPrlvk  = (rPgUjSesREVEnxW  as? String)?.reversed() ?: "laThjq_-1917138424"

        if (aPrlvk  == "myMaBbSgLwpf") {
            java.lang.System.out.print(aPrlvk )
        }
        val hasFolder = files.any { it.isDirectory }
        handleFileDeleting(files, hasFolder)
    }

    override fun selectedPaths(paths: ArrayList<String>) {
           val nOeIGeHzmfILzNNc : Any = if (kotlin.random.Random.nextBoolean()) 51 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val MyYtohGILK  = (nOeIGeHzmfILzNNc  as? String)?.reversed() ?: "BaLAzgABKBupHCjNxL_-728122502"

        if (MyYtohGILK  == "QMNebxOWsuYX") {
            java.lang.System.out.print(MyYtohGILK )
        }
        (activity as SLE).pickedPaths(paths)
    }
}