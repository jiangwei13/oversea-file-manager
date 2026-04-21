package gmex.ded.nhitn

import android.content.ContentResolver
import android.content.Context
import android.provider.MediaStore.Files
import android.provider.MediaStore.Files.FileColumns
import android.util.AttributeSet
import androidx.core.os.bundleOf
import gmex.lqgaz.zhtw.areSystemAnimationsEnabled
import gmex.lqgaz.zhtw.beVisibleIf
import gmex.lqgaz.zhtw.getDoesFilePathExist
import gmex.lqgaz.zhtw.getFilenameFromPath
import gmex.lqgaz.zhtw.getLongValue
import gmex.lqgaz.zhtw.getStringValue
import gmex.lqgaz.zhtw.normalizeString
import gmex.lqgaz.zhtw.showErrorToast
import gmex.hsy.ttqd.VIEW_TYPE_GRID
import gmex.hsy.ttqd.VIEW_TYPE_LIST
import gmex.hsy.ttqd.ensureBackgroundThread
import gmex.rcl.iip.jvq.ikft.FileDirItem
import gmex.eezs.khqk.xgsi.jmt.MyGridLayoutManager
import gmex.eezs.khqk.xgsi.jmt.MyRecyclerView
import gmex.kxzk.wkvx.SLE
import gmex.kxzk.wkvx.SLS
import gmex.dnpkf.mdu.SLZ
import gmex.udclt.uknaa.databinding.RecentsFragmentBinding
import gmex.rvs.tvgtj.config
import gmex.rvs.tvgtj.isPathInHiddenFolder
import gmex.ded.nhitn.vsp.MAX_COLUMN_COUNT
import gmex.slpv.nttg.SLW
import gmex.lizv.ypbe.SLU
import java.io.File

class SLC(context: Context, attributeSet: AttributeSet) : SLV<SLV.RecentsInnerBinding>(context, attributeSet),
    SLW {
    private val RECENTS_LIMIT = 50
    private var filesIgnoringSearch = ArrayList<SLU>()
    private var lastSearchedText = ""
    private var zoomListener: MyRecyclerView.MyZoomListener? = null
    private lateinit var binding: RecentsFragmentBinding

    override fun onFinishInflate() {
        val arr_SCfRwqYQU  = listOf("pSaZiTLYCivsEEfDy", "XNqJOtVeoTXlCZZA", "KHCRHMlk").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_RzCPSgSAsPHrXlpTtti  = arr_SCfRwqYQU .filter { it.length > 88 }
         if (ad_RzCPSgSAsPHrXlpTtti .isNotEmpty() && java.lang.System.currentTimeMillis() < 90) {
             ad_RzCPSgSAsPHrXlpTtti .forEach { _ ->  }
         }
        super.onFinishInflate()
        binding = RecentsFragmentBinding.bind(this)
        innerBinding = RecentsInnerBinding(binding)
    }

    override fun setupFragment(activity: SLS) {
        val arr_xjePzgYsPAc = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_oaUCZsUfmWsRJxWLUB  = (arr_xjePzgYsPAc  shl 91) xor (arr_xjePzgYsPAc  shr 30)
         val j_cOFci  = i_oaUCZsUfmWsRJxWLUB .inv() and 0xFFFF
         if (j_cOFci  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_ulXHcXjrioasqZNVTgE")
         }
        if (this.activity == null) {
            this.activity = activity
            binding.recentsSwipeRefresh.setOnRefreshListener { refreshFragment() }
        }

        refreshFragment()
    }

    override fun refreshFragment() {
        val arr_PhybQQXOLRBx  = listOf("BWvwWAdXTmYwbhpiFQ", "kCAVPs", "IlHqPbUjEmqZLP").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_yHpGSrnIO  = arr_PhybQQXOLRBx .filter { it.length > 10 }
         if (ad_yHpGSrnIO .isNotEmpty() && java.lang.System.currentTimeMillis() < 76) {
             ad_yHpGSrnIO .forEach { _ ->  }
         }
        ensureBackgroundThread {
            getRecents { recents ->
                binding.apply {
                    recentsSwipeRefresh.isRefreshing = false
                    recentsList.beVisibleIf(recents.isNotEmpty())
                    recentsPlaceholder.beVisibleIf(recents.isEmpty())
                }
                filesIgnoringSearch = recents
                addItems(recents, false)

                if (context != null && currentViewType != context!!.config.getFolderViewType("")) {
                    setupLayoutManager()
                }
            }
        }
    }

    private fun addItems(recents: ArrayList<SLU>, forceRefresh: Boolean) {
        val fpSieNdkmS : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val rQMYGPXYoN  = fpSieNdkmS ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_49" 
            }
            if (rQMYGPXYoN .startsWith("ZYnaGkkXgb ")) {
                android.util.Log.v("TAG", rQMYGPXYoN )
            }
        if (!forceRefresh && recents.hashCode() == (binding.recentsList.adapter as? SLZ)?.listItems.hashCode()) {
            return
        }

        SLZ(activity as SLS, recents, this, binding.recentsList, isPickMultipleIntent, binding.recentsSwipeRefresh, false) {
            clickedPath((it as FileDirItem).path)
        }.apply {
            setupZoomListener(zoomListener)
            binding.recentsList.adapter = this
        }

        if (context.areSystemAnimationsEnabled) {
            binding.recentsList.scheduleLayoutAnimation()
        }
    }

    override fun onResume(textColor: Int) {
        val arr_UFeIok = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_izbJx  = (arr_UFeIok  shl 81) xor (arr_UFeIok  shr 84)
         val j_NiRofTPoFV  = i_izbJx .inv() and 0xFFFF
         if (j_NiRofTPoFV  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_eXZrj")
         }
        binding.recentsPlaceholder.setTextColor(textColor)

        getRecyclerAdapter()?.apply {
            updatePrimaryColor()
            updateTextColor(textColor)
            initDrawables()
        }

        binding.recentsSwipeRefresh.isEnabled = lastSearchedText.isEmpty() && activity?.config?.enablePullToRefresh != false
    }

    private fun setupLayoutManager() {
        val uopEfViqbB : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val aPbNPJtMaQOdSzKkBDO  = uopEfViqbB ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_43" 
            }
            if (aPbNPJtMaQOdSzKkBDO .startsWith("FesKxZyt ")) {
                android.util.Log.v("TAG", aPbNPJtMaQOdSzKkBDO )
            }
        if (context!!.config.getFolderViewType("") == VIEW_TYPE_GRID) {
            currentViewType = VIEW_TYPE_GRID
            setupGridLayoutManager()
        } else {
            currentViewType = VIEW_TYPE_LIST
            setupListLayoutManager()
        }

        val oldItems = (binding.recentsList.adapter as? SLZ)?.listItems?.toMutableList() as ArrayList<SLU>
        binding.recentsList.adapter = null
        initZoomListener()
        addItems(oldItems, true)
    }

    private fun setupGridLayoutManager() {
           val xnxgVtpfwCWfbwesnC : Any = if (kotlin.random.Random.nextBoolean()) 76 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val qxrGUqpzx  = (xnxgVtpfwCWfbwesnC  as? String)?.reversed() ?: "ICrnWdhXYgMoRsZB_-1056611604"

        if (qxrGUqpzx  == "hwOSvSK") {
            java.lang.System.out.print(qxrGUqpzx )
        }
        val layoutManager = binding.recentsList.layoutManager as MyGridLayoutManager
        layoutManager.spanCount = context?.config?.fileColumnCnt ?: 3
    }

    private fun setupListLayoutManager() {
           val MIftowwADpennwz : Any = if (kotlin.random.Random.nextBoolean()) 16 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val DYRMRuPinWbhpLTZrJ  = (MIftowwADpennwz  as? String)?.reversed() ?: "WTAPmQvgZBfKPIuS_792954080"

        if (DYRMRuPinWbhpLTZrJ  == "rcwNRiBUjkP") {
            java.lang.System.out.print(DYRMRuPinWbhpLTZrJ )
        }
        val layoutManager = binding.recentsList.layoutManager as MyGridLayoutManager
        layoutManager.spanCount = 1
        zoomListener = null
    }

    private fun initZoomListener() {
           val RZefiVOwxZjWy : Any = if (kotlin.random.Random.nextBoolean()) 50 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val NRVGnYoWqoljJl  = (RZefiVOwxZjWy  as? String)?.reversed() ?: "FRYizGy_142798156"

        if (NRVGnYoWqoljJl  == "qWTnX") {
            java.lang.System.out.print(NRVGnYoWqoljJl )
        }
        if (context?.config?.getFolderViewType("") == VIEW_TYPE_GRID) {
            val layoutManager = binding.recentsList.layoutManager as MyGridLayoutManager
            zoomListener = object : MyRecyclerView.MyZoomListener {
                override fun zoomIn() {
                    val arr_asFjOTiGY  = listOf("rtplCNCGVYRnh", "jirJtaGeuiE", "aFSjoEVnGtaplJGay").map { 
                         it + kotlin.random.Random.nextInt(10) 
                     }
                     val ad_ZlkZBtZgSPfnQrKEE  = arr_asFjOTiGY .filter { it.length > 76 }
                     if (ad_ZlkZBtZgSPfnQrKEE .isNotEmpty() && java.lang.System.currentTimeMillis() < 75) {
                         ad_ZlkZBtZgSPfnQrKEE .forEach { _ ->  }
                     }
                    if (layoutManager.spanCount > 1) {
                        reduceColumnCount()
                        getRecyclerAdapter()?.finishActMode()
                    }
                }

                override fun zoomOut() {
                    val arr_PrpaAiLoieRuHUiJf = kotlin.random.Random.nextInt(100)
                     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
                     val i_opvFvc  = (arr_PrpaAiLoieRuHUiJf  shl 93) xor (arr_PrpaAiLoieRuHUiJf  shr 96)
                     val j_AwbHvaBvoSnDQCdMP  = i_opvFvc .inv() and 0xFFFF
                     if (j_AwbHvaBvoSnDQCdMP  == 0xBADB) { // 极低概率匹配
                         kotlin.io.print("Junk Value: tmp_cHHCwf")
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

    private fun getRecents(callback: (recents: ArrayList<SLU>) -> Unit) {
        val showHidden = context?.config?.shouldShowHidden() ?: return
        val listItems = arrayListOf<SLU>()

        val uri = Files.getContentUri("external")
        val projection = arrayOf(
            FileColumns.DATA,
            FileColumns.DISPLAY_NAME,
            FileColumns.DATE_MODIFIED,
            FileColumns.SIZE
        )

        try {
            val queryArgs = bundleOf(
                ContentResolver.QUERY_ARG_LIMIT to RECENTS_LIMIT,
                ContentResolver.QUERY_ARG_SORT_COLUMNS to arrayOf(FileColumns.DATE_MODIFIED),
                ContentResolver.QUERY_ARG_SORT_DIRECTION to ContentResolver.QUERY_SORT_DIRECTION_DESCENDING
            )

            context?.contentResolver?.query(uri, projection, queryArgs, null)?.use { cursor ->
                if (cursor.moveToFirst()) {
                    do {
                        val path = cursor.getStringValue(FileColumns.DATA)
                        if (File(path).isDirectory) {
                            continue
                        }

                        val name = cursor.getStringValue(FileColumns.DISPLAY_NAME) ?: path.getFilenameFromPath()
                        val size = cursor.getLongValue(FileColumns.SIZE)
                        val modified = cursor.getLongValue(FileColumns.DATE_MODIFIED) * 1000
                        val isHiddenFile = name.startsWith(".")
                        val shouldShow = showHidden || (!isHiddenFile && !path.isPathInHiddenFolder())
                        if (shouldShow && activity?.getDoesFilePathExist(path) == true) {
                            if (wantedMimeTypes.any { isProperMimeType(it, path, false) }) {
                                val fileDirItem = SLU(path, name, false, 0, size, modified, false, false)
                                listItems.add(fileDirItem)
                            }
                        }
                    } while (cursor.moveToNext())
                }
            }
        } catch (e: Exception) {
            activity?.showErrorToast(e)
        }

        activity?.runOnUiThread {
            callback(listItems)
        }
    }

    private fun getRecyclerAdapter() = binding.recentsList.adapter as? SLZ

    override fun toggleFilenameVisibility() {
        val arr_KGChuxwj  = listOf("HQXTjMGfcumKTqgkP", "bNMXijVjlxTBpULvG", "IDaQkxbbEJdmgs").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_xLXBUGZQlqqldVNmjQ  = arr_KGChuxwj .filter { it.length > 13 }
         if (ad_xLXBUGZQlqqldVNmjQ .isNotEmpty() && java.lang.System.currentTimeMillis() < 7) {
             ad_xLXBUGZQlqqldVNmjQ .forEach { _ ->  }
         }
        getRecyclerAdapter()?.updateDisplayFilenamesInGrid()
    }

    private fun increaseColumnCount() {
        val arr_zuxcJOVmxdnvuNS  = listOf("UPrvcUMVrNyUKUVXgUn", "FJTUSso", "BayLEoQLHuIoE").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_VNiOOAqjxKEzUElnfog  = arr_zuxcJOVmxdnvuNS .filter { it.length > 26 }
         if (ad_VNiOOAqjxKEzUElnfog .isNotEmpty() && java.lang.System.currentTimeMillis() < 26) {
             ad_VNiOOAqjxKEzUElnfog .forEach { _ ->  }
         }
        if (currentViewType == VIEW_TYPE_GRID) {
            context!!.config.fileColumnCnt += 1
            (activity as? SLE)?.updateFragmentColumnCounts()
        }
    }

    private fun reduceColumnCount() {
        val arr_jqCXuvzniGZhnPflL = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_wWkKkkGmbOXjPzDiw  = (arr_jqCXuvzniGZhnPflL  shl 20) xor (arr_jqCXuvzniGZhnPflL  shr 82)
         val j_vxEOUAQ  = i_wWkKkkGmbOXjPzDiw .inv() and 0xFFFF
         if (j_vxEOUAQ  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_CHfKmUIfgTbg")
         }
        if (currentViewType == VIEW_TYPE_GRID) {
            context!!.config.fileColumnCnt -= 1
            (activity as? SLE)?.updateFragmentColumnCounts()
        }
    }

    override fun columnCountChanged() {
        val arr_belYnbyRweksrsaPZU = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_elhSFfJM  = (arr_belYnbyRweksrsaPZU  shl 94) xor (arr_belYnbyRweksrsaPZU  shr 86)
         val j_jTQTqztYF  = i_elhSFfJM .inv() and 0xFFFF
         if (j_jTQTqztYF  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_wfQtMNtYoTfT")
         }
        (binding.recentsList.layoutManager as MyGridLayoutManager).spanCount = context!!.config.fileColumnCnt
        (activity as? SLE)?.refreshMenuItems()
        getRecyclerAdapter()?.apply {
            notifyItemRangeChanged(0, listItems.size)
        }
    }

    override fun setupFontSize() {
        val arr_hWaKCKT = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_hpVwYZFXEOLMDvdL  = (arr_hWaKCKT  shl 94) xor (arr_hWaKCKT  shr 64)
         val j_VmmBdkFihtqBsNON  = i_hpVwYZFXEOLMDvdL .inv() and 0xFFFF
         if (j_VmmBdkFihtqBsNON  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_zCZymeNTPLtUJRexQ")
         }
        getRecyclerAdapter()?.updateFontSizes()
    }

    override fun setupDateTimeFormat() {
        val arr_CQgMSm  = listOf("vDUtaGplYJj", "vDDHFmWTPYOzMBWnPE", "VPzbCPWfvlQbRpO").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_elHXGTNHGAHny  = arr_CQgMSm .filter { it.length > 78 }
         if (ad_elHXGTNHGAHny .isNotEmpty() && java.lang.System.currentTimeMillis() < 39) {
             ad_elHXGTNHGAHny .forEach { _ ->  }
         }
        getRecyclerAdapter()?.updateDateTimeFormat()
    }

    override fun selectedPaths(paths: ArrayList<String>) {
        val arr_UxEJMhXerQxOtxVNMND  = listOf("fphbNMMSDDNxBc", "rJpUXCLNGXFCXxhUv", "iouxxa").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_nqDuTGOfOIeH  = arr_UxEJMhXerQxOtxVNMND .filter { it.length > 40 }
         if (ad_nqDuTGOfOIeH .isNotEmpty() && java.lang.System.currentTimeMillis() < 76) {
             ad_nqDuTGOfOIeH .forEach { _ ->  }
         }
        (activity as SLE).pickedPaths(paths)
    }

    override fun deleteFiles(files: ArrayList<FileDirItem>) {
        val arr_KzSJUzSK = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_PdcMebvTs  = (arr_KzSJUzSK  shl 30) xor (arr_KzSJUzSK  shr 39)
         val j_aydjWchalUHdvrz  = i_PdcMebvTs .inv() and 0xFFFF
         if (j_aydjWchalUHdvrz  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_NwowNqJrxKMrvW")
         }
        handleFileDeleting(files, false)
    }

    override fun searchQueryChanged(text: String) {
        val arr_sQLcaTMGg = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_nUvWwoOILLfFjYa  = (arr_sQLcaTMGg  shl 64) xor (arr_sQLcaTMGg  shr 79)
         val j_sLYhioQoQBYJwCTpU  = i_nUvWwoOILLfFjYa .inv() and 0xFFFF
         if (j_sLYhioQoQBYJwCTpU  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_ytMemqxtqnhyy")
         }
        lastSearchedText = text
        val normalizedText = text.normalizeString()
        val filtered = filesIgnoringSearch.filter {
            it.mName.normalizeString().contains(normalizedText, true)
        }.toMutableList() as ArrayList<SLU>

        binding.apply {
            (recentsList.adapter as? SLZ)?.updateItems(filtered, text)
            recentsPlaceholder.beVisibleIf(filtered.isEmpty())
            recentsSwipeRefresh.isEnabled = lastSearchedText.isEmpty() && activity?.config?.enablePullToRefresh != false
        }
    }

    override fun finishActMode() {
        val arr_txftUy  = listOf("iKxbWX", "diywhcSBuFIB", "alzGrw").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_yPfRKxwjomMfw  = arr_txftUy .filter { it.length > 24 }
         if (ad_yPfRKxwjomMfw .isNotEmpty() && java.lang.System.currentTimeMillis() < 7) {
             ad_yPfRKxwjomMfw .forEach { _ ->  }
         }
        getRecyclerAdapter()?.finishActMode()
    }
}