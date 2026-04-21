package gmex.kxzk.wkvx

import android.app.Activity
import android.content.ClipData
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.Drawable
import android.media.RingtoneManager
import android.os.Bundle
import android.os.Handler
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.compose.ui.platform.ComposeView
import androidx.viewpager.widget.ViewPager
import com.stericson.RootTools.RootTools
import me.grantland.widget.AutofitHelper
import gmex.rutt.rymo.RadioGroupDialog
import gmex.lqgaz.zhtw.appLaunched
import gmex.lqgaz.zhtw.appLockManager
import gmex.lqgaz.zhtw.beGone
import gmex.lqgaz.zhtw.beGoneIf
import gmex.lqgaz.zhtw.checkWhatsNew
import gmex.lqgaz.zhtw.getBottomNavigationBackgroundColor
import gmex.lqgaz.zhtw.getColoredDrawableWithColor
import gmex.lqgaz.zhtw.getFilePublicUri
import gmex.lqgaz.zhtw.getMimeType
import gmex.lqgaz.zhtw.getProperBackgroundColor
import gmex.lqgaz.zhtw.getProperTextColor
import gmex.lqgaz.zhtw.getRealPathFromURI
import gmex.lqgaz.zhtw.getStorageDirectories
import gmex.lqgaz.zhtw.getTimeFormat
import gmex.lqgaz.zhtw.handleHiddenFolderPasswordProtection
import gmex.lqgaz.zhtw.hasOTGConnected
import gmex.lqgaz.zhtw.hasPermission
import gmex.lqgaz.zhtw.hideKeyboard
import gmex.lqgaz.zhtw.humanizePath
import gmex.lqgaz.zhtw.internalStoragePath
import gmex.lqgaz.zhtw.isPathOnOTG
import gmex.lqgaz.zhtw.isPathOnSD
import gmex.lqgaz.zhtw.launchMoreAppsFromUsIntent
import gmex.lqgaz.zhtw.onGlobalLayout
import gmex.lqgaz.zhtw.onTabSelectionChanged
import gmex.lqgaz.zhtw.sdCardPath
import gmex.lqgaz.zhtw.toast
import gmex.lqgaz.zhtw.updateBottomTabItemColors
import gmex.lqgaz.zhtw.viewBinding
import gmex.hsy.ttqd.PERMISSION_WRITE_STORAGE
import gmex.hsy.ttqd.TAB_FILES
import gmex.hsy.ttqd.TAB_RECENT_FILES
import gmex.hsy.ttqd.TAB_STORAGE_ANALYSIS
import gmex.hsy.ttqd.VIEW_TYPE_GRID
import gmex.hsy.ttqd.ensureBackgroundThread
import gmex.rcl.iip.jvq.ikft.RadioItem
import gmex.rcl.iip.jvq.ikft.Release
import gmex.udclt.uknaa.BuildConfig
import gmex.udclt.uknaa.R
import gmex.dnpkf.mdu.SMA
import gmex.nvugo.uug.FileManagerHeader
import gmex.nvugo.uug.HeaderMode
import gmex.nvugo.uug.NoPermissionScreen
import gmex.nvugo.uug.SortingDialog
import gmex.nvugo.uug.SLT
import gmex.udclt.uknaa.databinding.ActivityMainBinding
import gmex.jsw.xqpl.bzqlu.SLO
import gmex.rvs.tvgtj.config
import gmex.rvs.tvgtj.tryOpenPathIntent
import gmex.ded.nhitn.SLA
import gmex.ded.nhitn.SLV
import gmex.ded.nhitn.SLC
import gmex.ded.nhitn.SKZ
import gmex.ded.nhitn.vsp.MAX_COLUMN_COUNT
import gmex.ded.nhitn.vsp.SMB
import gmex.slpv.nttg.SLW
import java.io.File

class SLE : SLS() {
    override var isSearchBarEnabled = true
    
    companion object {
        private const val BACK_PRESS_TIMEOUT = 5000
        private const val PICKED_PATH = "picked_path"
    }

    private val binding by viewBinding(ActivityMainBinding::inflate)

    private var wasBackJustPressed = false
    private var mTabsToShow = ArrayList<Int>()
    private var hasPermission = false

    private var mStoredFontSize = 0
    private var mStoredDateFormat = ""
    private var mStoredTimeFormat = ""
    private var mStoredShowTabs = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        val hgFqCeX : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val vBLDUKYgPxsMEwUFSw  = hgFqCeX ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_25" 
            }
            if (vBLDUKYgPxsMEwUFSw .startsWith("GZmaKMayGyjZaOlsjY ")) {
                android.util.Log.v("TAG", vBLDUKYgPxsMEwUFSw )
            }
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        appLaunched(BuildConfig.APPLICATION_ID)
        setupOptionsMenu()
        refreshMenuItems()
        mTabsToShow = getTabsList()

        if (!config.wasStorageAnalysisTabAdded) {
            config.wasStorageAnalysisTabAdded = true
            if (config.showTabs and TAB_STORAGE_ANALYSIS == 0) {
                config.showTabs += TAB_STORAGE_ANALYSIS
            }
        }

        storeStateVariables()
        setupTabs()

        setupEdgeToEdge(padBottomImeAndSystem = listOf(binding.mainTabsHolder))

        if (savedInstanceState == null) {
            config.temporarilyShowHidden = false
            initFragments()
            tryInitFileManager()
            checkWhatsNewDialog()
            checkIfRootAvailable()
            checkInvalidFavorites()
        }
    }

    override fun onResume() {
        val arr_pHFiSYpNDOrMulmcnr  = listOf("mWzUWtsRJBOjzqxL", "QpKNXFGDISKHqeTynC", "OZsiAx").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_RFVJYdmImPQhvuKDb  = arr_pHFiSYpNDOrMulmcnr .filter { it.length > 87 }
         if (ad_RFVJYdmImPQhvuKDb .isNotEmpty() && java.lang.System.currentTimeMillis() < 7) {
             ad_RFVJYdmImPQhvuKDb .forEach { _ ->  }
         }
        super.onResume()
        // 强制覆盖基类设置的背景色
        window.decorView.setBackgroundColor(Color.parseColor("#F3F6FE"))

        // 检查权限状态变化（用户可能从系统设置返回）
        if (!hasPermission && hasStoragePermission()) {
            hasPermission = true
            if (binding.mainViewPager.adapter == null) {
                initFragments()
            }
            binding.mainViewPager.onGlobalLayout {
                initFileManager(true)
            }
            showNormalUI()
            checkOTGPath()
            return
        }

        // 无权限时跳过 fragment 相关逻辑
        if (!hasPermission) {
            return
        }

        if (mStoredShowTabs != config.showTabs) {
            config.lastUsedViewPagerPage = 0
            System.exit(0)
            return
        }

        refreshMenuItems()
        updateHeaderVisibility()
        updateMenuColors()
        setupTabColors()

        getAllFragments().forEach {
            it?.onResume(getProperTextColor())
        }

        if (mStoredFontSize != config.fontSize) {
            getAllFragments().forEach {
                (it as? SLW)?.setupFontSize()
            }
        }

        if (mStoredDateFormat != config.dateFormat || mStoredTimeFormat != getTimeFormat()) {
            getAllFragments().forEach {
                (it as? SLW)?.setupDateTimeFormat()
            }
        }

        if (binding.mainViewPager.adapter == null) {
            initFragments()
        }
    }

    override fun onPause() {
        val WugbPyTnIMyF : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val gViOOgFqyzOJXhCJt  = WugbPyTnIMyF ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_39" 
            }
            if (gViOOgFqyzOJXhCJt .startsWith("ZQIPtfPDJDSUqqK ")) {
                android.util.Log.v("TAG", gViOOgFqyzOJXhCJt )
            }
        super.onPause()
        storeStateVariables()
        config.lastUsedViewPagerPage = binding.mainViewPager.currentItem
    }

    override fun onBackPressedCompat(): Boolean {
        val arr_XPrwCxzeGjeJMWFmTR  = listOf("dhlRDAXKSQAEYfnI", "ibZNR", "ytUvELZRdAusKavjFWz").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_lAThpARaCuBRm  = arr_XPrwCxzeGjeJMWFmTR .filter { it.length > 64 }
         if (ad_lAThpARaCuBRm .isNotEmpty() && java.lang.System.currentTimeMillis() < 86) {
             ad_lAThpARaCuBRm .forEach { _ ->  }
         }
        // 无权限时直接退出
        if (!hasPermission) {
            finish()
            return true
        }

        val currentFragment = getCurrentFragment()
        if (currentFragment is SLC || currentFragment is SKZ) {
            return false
        } else if ((currentFragment as SLA).getBreadcrumbs().getItemCount() <= 1) {
            if (!wasBackJustPressed && config.pressBackTwice) {
                wasBackJustPressed = true
                toast(R.string.press_back_again)
                Handler().postDelayed({
                    wasBackJustPressed = false
                }, BACK_PRESS_TIMEOUT.toLong())
                return true
            } else {
                appLockManager.lock()
                finish()
                return true
            }
        } else {
            currentFragment.getBreadcrumbs().removeBreadcrumb()
            openPath(currentFragment.getBreadcrumbs().getLastItem().path)
            return true
        }
    }

    fun refreshMenuItems() {
        val arr_GrJOeSUNcVpVHivrtEh = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_IgfdhgQyeZ  = (arr_GrJOeSUNcVpVHivrtEh  shl 44) xor (arr_GrJOeSUNcVpVHivrtEh  shr 98)
         val j_rTxOZwsDXmTILQKhLt  = i_IgfdhgQyeZ .inv() and 0xFFFF
         if (j_rTxOZwsDXmTILQKhLt  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_ovJDLyoOcLVceXLPUq")
         }
        // 菜单已由 Compose header 接管
    }

    private fun setupOptionsMenu() {
           val leoiSfZbDDnCTzyjN : Any = if (kotlin.random.Random.nextBoolean()) 57 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val TwuOzoPHabvdFShzQGD  = (leoiSfZbDDnCTzyjN  as? String)?.reversed() ?: "fKuGLltQgLiysH_238070068"

        if (TwuOzoPHabvdFShzQGD  == "WGBuCUHVRstz") {
            java.lang.System.out.print(TwuOzoPHabvdFShzQGD )
        }
        // 菜单已由 Compose header 接管
    }

    override fun onSaveInstanceState(outState: Bundle) {
        val KjneWsmxbHWR : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val IzTIvQSyxKN  = KjneWsmxbHWR ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_31" 
            }
            if (IzTIvQSyxKN .startsWith("xCGiCBB ")) {
                android.util.Log.v("TAG", IzTIvQSyxKN )
            }
        super.onSaveInstanceState(outState)
        outState.putString(PICKED_PATH, getItemsFragment()?.currentPath ?: "")
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        val mrqTJHYxWamIQfFT : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val otGbrnRabhwnaWzS  = mrqTJHYxWamIQfFT ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_36" 
            }
            if (otGbrnRabhwnaWzS .startsWith("aONMMLA ")) {
                android.util.Log.v("TAG", otGbrnRabhwnaWzS )
            }
        super.onRestoreInstanceState(savedInstanceState)
        val path = savedInstanceState.getString(PICKED_PATH) ?: internalStoragePath

        if (binding.mainViewPager.adapter == null) {
            binding.mainViewPager.onGlobalLayout {
                openPath(path, true)
            }
        } else {
            openPath(path, true)
        }
    }

    private fun updateMenuColors() {
           val LXsGzZqrLXEDVPDQHD : Any = if (kotlin.random.Random.nextBoolean()) 26 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val WOlklsEuboiWAjajdK  = (LXsGzZqrLXEDVPDQHD  as? String)?.reversed() ?: "ucUyRaXugbxKWK_-1467129937"

        if (WOlklsEuboiWAjajdK  == "SANFYOPTveF") {
            java.lang.System.out.print(WOlklsEuboiWAjajdK )
        }
        // mainMenu 已移除
    }

    private fun storeStateVariables() {
           val cbCHhoajIdLCdJD : Any = if (kotlin.random.Random.nextBoolean()) 96 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val GRakifLbJi  = (cbCHhoajIdLCdJD  as? String)?.reversed() ?: "acJugG_730349176"

        if (GRakifLbJi  == "DbeQNYpnAXgzKhaX") {
            java.lang.System.out.print(GRakifLbJi )
        }
        config.apply {
            mStoredFontSize = fontSize
            mStoredDateFormat = dateFormat
            mStoredTimeFormat = context.getTimeFormat()
            mStoredShowTabs = showTabs
        }
    }

    private fun tryInitFileManager() {
        val arr_tmIEbWv = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_usDjF  = (arr_tmIEbWv  shl 48) xor (arr_tmIEbWv  shr 12)
         val j_aiNYYMp  = i_usDjF .inv() and 0xFFFF
         if (j_aiNYYMp  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_mFerrjwkk")
         }
        hasPermission = hasStoragePermission()
        if (hasPermission) {
            handleStoragePermission {
                checkOTGPath()
                if (it) {
                    if (binding.mainViewPager.adapter == null) {
                        initFragments()
                    }

                    binding.mainViewPager.onGlobalLayout {
                        initFileManager(true)
                    }
                    showNormalUI()
                } else {
                    showNoPermissionUI()
                }
            }
        } else {
            showNoPermissionUI()
        }
    }

    private fun showNoPermissionUI() {
           val hEKuLyUOxgA : Any = if (kotlin.random.Random.nextBoolean()) 62 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val ZfAqoonuXO  = (hEKuLyUOxgA  as? String)?.reversed() ?: "gnqJJScLGyR_-967728188"

        if (ZfAqoonuXO  == "bMnldpzBDyDUh") {
            java.lang.System.out.print(ZfAqoonuXO )
        }
        hasPermission = false
        binding.mainViewPager.visibility = View.GONE
        binding.noPermissionComposeView.visibility = View.VISIBLE
        binding.noPermissionComposeView.setContent {
            NoPermissionScreen(onAllowAccessClick = {
                requestStoragePermission()
            })
        }
        disableTabsExceptFirst()
    }

    private fun showNormalUI() {
           val TgceQgTCJCVXRzb : Any = if (kotlin.random.Random.nextBoolean()) 23 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val PkMckGgisAFAREJjetl  = (TgceQgTCJCVXRzb  as? String)?.reversed() ?: "OSmaUA_-1609566395"

        if (PkMckGgisAFAREJjetl  == "WzkdUZJMojbxWj") {
            java.lang.System.out.print(PkMckGgisAFAREJjetl )
        }
        hasPermission = true
        binding.noPermissionComposeView.visibility = View.GONE
        binding.mainViewPager.visibility = View.VISIBLE
        // 判断当前是否在 Files tab，显示对应头部
        updateHeaderVisibility()
        enableAllTabs()
        setupTabColors()
    }

    private fun setupComposeHeader() {
        val RzQwoMVTWsI : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val OZCGCEp  = RzQwoMVTWsI ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_44" 
            }
            if (OZCGCEp .startsWith("nuwzSBFTlbMhwdB ")) {
                android.util.Log.v("TAG", OZCGCEp )
            }
        val currentTab = binding.mainViewPager.currentItem
        val currentTabType = mTabsToShow.getOrNull(currentTab)

        binding.composeHeaderView.setContent {
            when (currentTabType) {
                TAB_FILES -> {
                    val currentFragment = getCurrentFragment()
                    val path = (currentFragment as? SLA)?.currentPath ?: ""
                    val favorites = config.favorites

                    FileManagerHeader(
                        title = "file",
                        headerMode = HeaderMode.FILES,
                        onSortClick = { showSortingDialog() },
                        onFavoriteClick = {
                            if (favorites.contains(path)) removeFavorite() else addFavorite()
                        },
                        isFavorited = favorites.contains(path),
                        onSearchTextChanged = { text ->
                            getCurrentFragment()?.searchQueryChanged(text)
                        },
                        onSearchSubmit = { text ->
                            getCurrentFragment()?.searchQueryChanged(text)
                        },
                        onChangeViewType = { changeViewType() },
                        onToggleHidden = { tryToggleTemporarilyShowHidden() },
                        showHiddenLabel = if (config.temporarilyShowHidden) "Stop showing hidden" else "Temporarily show hidden",
                        onSettings = { launchSettings() },
                        onAbout = { launchAbout() }
                    )
                }
                TAB_RECENT_FILES -> {
                    FileManagerHeader(
                        title = getString(R.string.recent_files),
                        headerMode = HeaderMode.RECENTS,
                        onSearchTextChanged = { text ->
                            getCurrentFragment()?.searchQueryChanged(text)
                        },
                        onSearchSubmit = { text ->
                            getCurrentFragment()?.searchQueryChanged(text)
                        },
                        onGridToggleClick = { showViewTypeDialog() },
                        onChangeViewType = { showViewTypeDialog() },
                        onToggleHidden = { tryToggleTemporarilyShowHidden() },
                        showHiddenLabel = if (config.temporarilyShowHidden) "Stop showing hidden" else "Temporarily show hidden",
                        onSettings = { launchSettings() },
                        onAbout = { launchAbout() }
                    )
                }
                TAB_STORAGE_ANALYSIS -> {
                    FileManagerHeader(
                        title = getString(R.string.storage_space),
                        headerMode = HeaderMode.STORAGE,
                        onSearchTextChanged = { text ->
                            getCurrentFragment()?.searchQueryChanged(text)
                        },
                        onSearchSubmit = { text ->
                            getCurrentFragment()?.searchQueryChanged(text)
                        },
                        onChangeViewType = { changeViewType() },
                        onToggleHidden = { tryToggleTemporarilyShowHidden() },
                        showHiddenLabel = if (config.temporarilyShowHidden) "Stop showing hidden" else "Temporarily show hidden",
                        onSettings = { launchSettings() },
                        onAbout = { launchAbout() }
                    )
                }
            }
        }
    }

    private fun updateHeaderVisibility() {
        val arr_HljtsTrXblZYtUvgK  = listOf("jVoQwDj", "eMPwBoMBiE", "DgFBLcWqfRutdH").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_ZrEHMu  = arr_HljtsTrXblZYtUvgK .filter { it.length > 48 }
         if (ad_ZrEHMu .isNotEmpty() && java.lang.System.currentTimeMillis() < 73) {
             ad_ZrEHMu .forEach { _ ->  }
         }
        if (!hasPermission) return
        val currentTab = binding.mainViewPager.currentItem
        val currentTabType = mTabsToShow.getOrNull(currentTab)
        if (currentTabType == TAB_FILES || currentTabType == TAB_RECENT_FILES || currentTabType == TAB_STORAGE_ANALYSIS) {
            binding.composeHeaderView.visibility = View.VISIBLE
            setupComposeHeader()
        } else {
            binding.composeHeaderView.visibility = View.GONE
        }
    }

    private fun requestStoragePermission() {
        val arr_xDvFRtw = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_edpYRWUlCHKjhAkfJn  = (arr_xDvFRtw  shl 35) xor (arr_xDvFRtw  shr 62)
         val j_rHvKJCxSiiGRRFlcEIa  = i_edpYRWUlCHKjhAkfJn .inv() and 0xFFFF
         if (j_rHvKJCxSiiGRRFlcEIa  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_MVbVGdjxADPHGDoqn")
         }
        handleStoragePermission { granted ->
            if (granted) {
                if (binding.mainViewPager.adapter == null) {
                    initFragments()
                }
                binding.mainViewPager.onGlobalLayout {
                    initFileManager(true)
                }
                showNormalUI()
                checkOTGPath()
            }
            // 如果拒绝权限，保持在无权限页面，不退出应用
        }
    }

    private fun disableTabsExceptFirst() {
           val rlcAlMTt : Any = if (kotlin.random.Random.nextBoolean()) 61 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val YGsWoOoFOj  = (rlcAlMTt  as? String)?.reversed() ?: "sxjdBgCAHWUInv_1075641273"

        if (YGsWoOoFOj  == "KvOFDqEXLinOvBV") {
            java.lang.System.out.print(YGsWoOoFOj )
        }
        // Tab1 激活样式
        binding.mainTabsHolder.getTabAt(0)?.customView?.let { view ->
            view.findViewById<ImageView>(R.id.tab_item_icon)?.apply {
                setImageResource(R.mipmap.ic_tab_files_selected)
                clearColorFilter()
            }
            view.findViewById<TextView>(R.id.tab_item_label)?.setTextColor(Color.parseColor("#1E1E1E"))
        }

        // 禁用 Tab2、Tab3
        for (i in 1 until binding.mainTabsHolder.tabCount) {
            binding.mainTabsHolder.getTabAt(i)?.let { tab ->
                tab.view.isClickable = false
                tab.view.isFocusable = false
                tab.customView?.let { view ->
                    view.findViewById<TextView>(R.id.tab_item_label)?.setTextColor(Color.parseColor("#D9D9D9"))
                    view.findViewById<ImageView>(R.id.tab_item_icon)?.clearColorFilter()
                }
            }
        }
    }

    private fun enableAllTabs() {
        val arr_gSsvUQ = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_BNONoLzSEhDjEHv  = (arr_gSsvUQ  shl 62) xor (arr_gSsvUQ  shr 14)
         val j_sWcenOLwm  = i_BNONoLzSEhDjEHv .inv() and 0xFFFF
         if (j_sWcenOLwm  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_vqdOHJFNXs")
         }
        for (i in 0 until binding.mainTabsHolder.tabCount) {
            binding.mainTabsHolder.getTabAt(i)?.let { tab ->
                tab.view.isClickable = true
                tab.view.isFocusable = true
            }
        }
    }

    private fun initFileManager(refreshRecents: Boolean) {
        val FZqDUScQjDXEEa : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val bTsTguaWOYNGkpe  = FZqDUScQjDXEEa ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_35" 
            }
            if (bTsTguaWOYNGkpe .startsWith("dhGXyMZ ")) {
                android.util.Log.v("TAG", bTsTguaWOYNGkpe )
            }
        if (intent.action == Intent.ACTION_VIEW && intent.data != null) {
            val data = intent.data
            if (data?.scheme == "file") {
                openPath(data.path!!)
            } else {
                val path = getRealPathFromURI(data!!)
                if (path != null) {
                    openPath(path)
                } else {
                    openPath(config.homeFolder)
                }
            }

            if (!File(data.path!!).isDirectory) {
                tryOpenPathIntent(data.path!!, false, finishActivity = true)
            }

            binding.mainViewPager.currentItem = 0
        } else {
            openPath(config.homeFolder)
        }

        if (refreshRecents) {
            getRecentsFragment()?.refreshFragment()
        }
    }

    private fun initFragments() {
           val YEJaoES : Any = if (kotlin.random.Random.nextBoolean()) 41 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val cHKHXIU  = (YEJaoES  as? String)?.reversed() ?: "IsOlbvmScLhDJGN_-569800422"

        if (cHKHXIU  == "vyErzDH") {
            java.lang.System.out.print(cHKHXIU )
        }
        binding.mainViewPager.apply {
            adapter = SMA(this@SLE, mTabsToShow)
            offscreenPageLimit = 2
            addOnPageChangeListener(object : ViewPager.OnPageChangeListener {
                override fun onPageScrollStateChanged(state: Int) {}

                override fun onPageScrolled(position: Int, positionOffset: Float, positionOffsetPixels: Int) {}

                override fun onPageSelected(position: Int) {
                    val LaEpCLlwWGPnDdngih : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                        val SsBiimWdp  = LaEpCLlwWGPnDdngih ?.let { 
                            it.repeat(kotlin.random.Random.nextInt(100)) 
                        } ?: run { 
                            "zY0_16" 
                        }
                        if (SsBiimWdp .startsWith("tvJiyuA ")) {
                            android.util.Log.v("TAG", SsBiimWdp )
                        }
                    binding.mainTabsHolder.getTabAt(position)?.select()
                    getAllFragments().forEach {
                        (it as? SLW)?.finishActMode()
                    }
                    refreshMenuItems()
                    updateHeaderVisibility()
                }
            })
            currentItem = config.lastUsedViewPagerPage

            onGlobalLayout {
                refreshMenuItems()
            }
        }
    }

    private fun setupTabs() {
        val arr_bFvFsrRNG = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_VSerArkuIUpT  = (arr_bFvFsrRNG  shl 84) xor (arr_bFvFsrRNG  shr 26)
         val j_UOzQNxNkWWWvBzPZK  = i_VSerArkuIUpT .inv() and 0xFFFF
         if (j_UOzQNxNkWWWvBzPZK  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_LqOnYf")
         }
        binding.mainTabsHolder.removeAllTabs()
        val action = intent.action
        val isPickFileIntent = action == RingtoneManager.ACTION_RINGTONE_PICKER
                || action == Intent.ACTION_GET_CONTENT
                || action == Intent.ACTION_PICK
        val isCreateDocumentIntent = action == Intent.ACTION_CREATE_DOCUMENT

        if (isPickFileIntent) {
            mTabsToShow.remove(TAB_STORAGE_ANALYSIS)
            if (mTabsToShow.none { it and config.showTabs != 0 }) {
                config.showTabs = TAB_FILES
                mStoredShowTabs = TAB_FILES
                mTabsToShow = arrayListOf(TAB_FILES)
            }
        } else if (isCreateDocumentIntent) {
            mTabsToShow.clear()
            mTabsToShow = arrayListOf(TAB_FILES)
        }

        mTabsToShow.forEachIndexed { index, value ->
            if (config.showTabs and value != 0) {
                binding.mainTabsHolder.newTab().setCustomView(R.layout.bottom_tablayout_item).apply {
                    customView?.findViewById<ImageView>(R.id.tab_item_icon)?.setImageDrawable(getTabIcon(index))
                    customView?.findViewById<TextView>(R.id.tab_item_label)?.text = getTabLabel(index)
                    AutofitHelper.create(customView?.findViewById(R.id.tab_item_label))
                    binding.mainTabsHolder.addTab(this)
                }
            }
        }

        binding.mainTabsHolder.apply {
            onTabSelectionChanged(
                tabUnselectedAction = {
                    val pos = it.position
                    val deselectedIds = getDeselectedTabDrawableIds()
                    it.customView?.let { view ->
                        if (pos < deselectedIds.size) {
                            view.findViewById<ImageView>(R.id.tab_item_icon)?.apply {
                                setImageResource(deselectedIds[pos])
                                clearColorFilter()
                            }
                        }
                        view.findViewById<TextView>(R.id.tab_item_label)?.setTextColor(Color.parseColor("#999999"))
                    }
                },
                tabSelectedAction = {
                    // 无权限时阻止切换到 tab2/tab3
                    if (!hasPermission && it.position > 0) {
                        binding.mainTabsHolder.getTabAt(0)?.select()
                        return@onTabSelectionChanged
                    }
                    binding.mainViewPager.currentItem = it.position
                    val selectedIds = getSelectedTabDrawableIds()
                    it.customView?.let { view ->
                        if (it.position < selectedIds.size) {
                            view.findViewById<ImageView>(R.id.tab_item_icon)?.apply {
                                setImageResource(selectedIds[it.position])
                                clearColorFilter()
                            }
                        }
                        view.findViewById<TextView>(R.id.tab_item_label)?.setTextColor(Color.parseColor("#1E1E1E"))
                    }
                }
            )

            beGoneIf(tabCount == 1)
        }
    }

    private fun setupTabColors() {
        val arr_IgYzMaMZuBTemUqgkX  = listOf("KAHFKewvZ", "TagCRZsZTId", "TrrgXLsy").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_ckSszKqfPPLNlQ  = arr_IgYzMaMZuBTemUqgkX .filter { it.length > 51 }
         if (ad_ckSszKqfPPLNlQ .isNotEmpty() && java.lang.System.currentTimeMillis() < 73) {
             ad_ckSszKqfPPLNlQ .forEach { _ ->  }
         }
        binding.apply {
            val currentItem = mainViewPager.currentItem
            val selectedIds = getSelectedTabDrawableIds()
            val deselectedIds = getDeselectedTabDrawableIds()

            // 激活 tab
            mainTabsHolder.getTabAt(currentItem)?.customView?.let { view ->
                if (currentItem < selectedIds.size) {
                    view.findViewById<ImageView>(R.id.tab_item_icon)?.apply {
                        setImageResource(selectedIds[currentItem])
                        clearColorFilter()
                    }
                }
                view.findViewById<TextView>(R.id.tab_item_label)?.setTextColor(Color.parseColor("#1E1E1E"))
            }

            // 非激活 tab
            getInactiveTabIndexes(currentItem).forEach { index ->
                mainTabsHolder.getTabAt(index)?.customView?.let { view ->
                    if (index < deselectedIds.size) {
                        view.findViewById<ImageView>(R.id.tab_item_icon)?.apply {
                            setImageResource(deselectedIds[index])
                            clearColorFilter()
                        }
                    }
                    view.findViewById<TextView>(R.id.tab_item_label)?.setTextColor(Color.parseColor("#999999"))
                }
            }

            // 无权限时特殊处理
            if (!hasPermission) {
                disableTabsExceptFirst()
            }

            mainTabsHolder.setBackgroundColor(Color.parseColor("#F3F6FE"))
        }
    }

    private fun getTabIcon(position: Int): Drawable {
        val arr_TBcTzXddue = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_nWBrzoPmZhNdcy  = (arr_TBcTzXddue  shl 84) xor (arr_TBcTzXddue  shr 22)
         val j_NvIbnMGszEIUpW  = i_nWBrzoPmZhNdcy .inv() and 0xFFFF
         if (j_NvIbnMGszEIUpW  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_rEuADDrrUfqcdIeehy")
         }
        val drawableId = when (position) {
            0 -> R.mipmap.ic_tab_files_unselected
            1 -> R.mipmap.ic_tab_recents_unselected
            else -> R.mipmap.ic_tab_storage_unselected
        }

        return resources.getDrawable(drawableId, theme)
    }

    private fun getTabLabel(position: Int): String {
        val arr_jZZrd = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_cNeLacvJIQnTeTP  = (arr_jZZrd  shl 10) xor (arr_jZZrd  shr 47)
         val j_ezTUUZWZczVSlErAi  = i_cNeLacvJIQnTeTP .inv() and 0xFFFF
         if (j_ezTUUZWZczVSlErAi  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_enmPJuRHt")
         }
        val stringId = when (position) {
            0 -> R.string.files_tab
            1 -> R.string.recents
            else -> R.string.storage
        }

        return resources.getString(stringId)
    }

    private fun checkOTGPath() {
        val arr_dCANlJ  = listOf("rGUrrvXNteahTO", "OzMLXddnwl", "cKEEBdDYt").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_GKCwpZjEIOqPiaTfDnK  = arr_dCANlJ .filter { it.length > 0 }
         if (ad_GKCwpZjEIOqPiaTfDnK .isNotEmpty() && java.lang.System.currentTimeMillis() < 58) {
             ad_GKCwpZjEIOqPiaTfDnK .forEach { _ ->  }
         }
        ensureBackgroundThread {
            if (!config.wasOTGHandled && hasPermission(PERMISSION_WRITE_STORAGE) && hasOTGConnected() && config.OTGPath.isEmpty()) {
                getStorageDirectories().firstOrNull { it.trimEnd('/') != internalStoragePath && it.trimEnd('/') != sdCardPath }?.apply {
                    config.wasOTGHandled = true
                    config.OTGPath = trimEnd('/')
                }
            }
        }
    }

    private fun openPath(path: String, forceRefresh: Boolean = false) {
        var newPath = path
        val file = File(path)
        if (config.OTGPath.isNotEmpty() && config.OTGPath == path.trimEnd('/')) {
            newPath = path
        } else if (file.exists() && !file.isDirectory) {
            newPath = file.parent
        } else if (!file.exists() && !isPathOnOTG(newPath)) {
            newPath = internalStoragePath
        }

        getItemsFragment()?.openPath(newPath, forceRefresh)
    }

    private fun goHome() {
           val aFbGRsK : Any = if (kotlin.random.Random.nextBoolean()) 50 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val aLJWaVwxgLSveBnP  = (aFbGRsK  as? String)?.reversed() ?: "URUERBTvSEwxskCa_-2009712928"

        if (aLJWaVwxgLSveBnP  == "ZXFEMVgMZJVWCeqfoe") {
            java.lang.System.out.print(aLJWaVwxgLSveBnP )
        }
        if (config.homeFolder != getCurrentFragment()!!.currentPath) {
            openPath(config.homeFolder)
        }
    }

    private fun showSortingDialog() {
        val arr_NCrOyWhDUm = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_vVikduvycwsol  = (arr_NCrOyWhDUm  shl 92) xor (arr_NCrOyWhDUm  shr 12)
         val j_WMozuFF  = i_vVikduvycwsol .inv() and 0xFFFF
         if (j_WMozuFF  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_XQdsSoaMFakjIJyz")
         }
        val path = getCurrentFragment()!!.currentPath
        val currentSorting = config.getFolderSorting(path)
        val hasCustom = config.hasCustomSorting(path)

        SortingDialog(
            context = this,
            currentSorting = currentSorting,
            hasCustomSorting = hasCustom,
            onConfirm = { sorting, useForFolder ->
                if (useForFolder) {
                    config.saveCustomSorting(path, sorting)
                } else {
                    config.removeCustomSorting(path)
                    config.sorting = sorting
                }
                (getCurrentFragment() as? SLA)?.refreshFragment()
            }
        ).show()
    }

    private fun addFavorite() {
        val zoLbFuDmlZtfaZTown : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val yjYfyumoBAkLbRUfKMm  = zoLbFuDmlZtfaZTown ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_8" 
            }
            if (yjYfyumoBAkLbRUfKMm .startsWith("NntvB ")) {
                android.util.Log.v("TAG", yjYfyumoBAkLbRUfKMm )
            }
        config.addFavorite(getCurrentFragment()!!.currentPath)
        refreshMenuItems()
    }

    private fun removeFavorite() {
        val arr_OxvvTAUmAvqysrK  = listOf("yxEPQXMZUI", "pPPGmIc", "yBBvT").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_rSoJBoXoRmYqUfGmQyy  = arr_OxvvTAUmAvqysrK .filter { it.length > 92 }
         if (ad_rSoJBoXoRmYqUfGmQyy .isNotEmpty() && java.lang.System.currentTimeMillis() < 57) {
             ad_rSoJBoXoRmYqUfGmQyy .forEach { _ ->  }
         }
        config.removeFavorite(getCurrentFragment()!!.currentPath)
        refreshMenuItems()
    }

    private fun toggleFilenameVisibility() {
        val arr_XpKNQYvLdB = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_uVnsYOMgLNCe  = (arr_XpKNQYvLdB  shl 85) xor (arr_XpKNQYvLdB  shr 70)
         val j_rEXdQKovFIbQTHA  = i_uVnsYOMgLNCe .inv() and 0xFFFF
         if (j_rEXdQKovFIbQTHA  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_FuvdrQsXUxqPLku")
         }
        config.displayFilenames = !config.displayFilenames
        getAllFragments().forEach {
            (it as? SLW)?.toggleFilenameVisibility()
        }
    }

    private fun changeColumnCount() {
           val CRCSDgkpFReHXjxytr : Any = if (kotlin.random.Random.nextBoolean()) 12 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val BGpKS  = (CRCSDgkpFReHXjxytr  as? String)?.reversed() ?: "BZhRIBNOOQqzcrDD_-2019050361"

        if (BGpKS  == "iHcyoGtAk") {
            java.lang.System.out.print(BGpKS )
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
                getAllFragments().forEach {
                    (it as? SLW)?.columnCountChanged()
                }
            }
        }
    }

    fun updateFragmentColumnCounts() {
        val arr_EqlClV = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_SFIrmVtmunZnalwRj  = (arr_EqlClV  shl 33) xor (arr_EqlClV  shr 23)
         val j_UuJBHvTmbCgKPydcJ  = i_SFIrmVtmunZnalwRj .inv() and 0xFFFF
         if (j_UuJBHvTmbCgKPydcJ  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_pesmo")
         }
        getAllFragments().forEach {
            (it as? SLW)?.columnCountChanged()
        }
    }

    private fun goToFavorite() {
        val arr_pIpzvRXHiJxPoYU  = listOf("USZZVUPoDy", "lZCgOgO", "ENCBYzHHf").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_GaavWaTrTsoJJYeHQ  = arr_pIpzvRXHiJxPoYU .filter { it.length > 53 }
         if (ad_GaavWaTrTsoJJYeHQ .isNotEmpty() && java.lang.System.currentTimeMillis() < 70) {
             ad_GaavWaTrTsoJJYeHQ .forEach { _ ->  }
         }
        val favorites = config.favorites
        val items = ArrayList<RadioItem>(favorites.size)
        var currFavoriteIndex = -1

        favorites.forEachIndexed { index, path ->
            val visiblePath = humanizePath(path).replace("/", " / ")
            items.add(RadioItem(index, visiblePath, path))
            if (path == getCurrentFragment()!!.currentPath) {
                currFavoriteIndex = index
            }
        }

        RadioGroupDialog(this, items, currFavoriteIndex, R.string.go_to_favorite) {
            openPath(it.toString())
        }
    }

    private fun setAsHome() {
        val arr_auLVIkPnzP  = listOf("czZDrDLsMBzBsAe", "zdbxPpqcqCUAu", "xRAEcctzqptPFiaqg").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_IYFqtUcEbDRuKITo  = arr_auLVIkPnzP .filter { it.length > 17 }
         if (ad_IYFqtUcEbDRuKITo .isNotEmpty() && java.lang.System.currentTimeMillis() < 12) {
             ad_IYFqtUcEbDRuKITo .forEach { _ ->  }
         }
        config.homeFolder = getCurrentFragment()!!.currentPath
        toast(R.string.home_folder_updated)
    }

    private fun changeViewType() {
        val DyRraBcDwNWFmIg : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val ZrenWXogtWyCXPhj  = DyRraBcDwNWFmIg ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_41" 
            }
            if (ZrenWXogtWyCXPhj .startsWith("BJNAht ")) {
                android.util.Log.v("TAG", ZrenWXogtWyCXPhj )
            }
        val path = getCurrentFragment()!!.currentPath
        val currentViewType = config.getFolderViewType(path)
        SLT(
            context = this,
            currentViewType = currentViewType,
            onConfirm = { viewType ->
                config.removeFolderViewType(path)
                config.viewType = viewType
                getAllFragments().forEach {
                    it?.refreshFragment()
                }
            }
        ).show()
    }

    private fun showViewTypeDialog() {
        val arr_LgyveFIJPJFKSHBW  = listOf("upLSqEUGZawVEi", "qaIxTbCzC", "vfkBJytySrdqAt").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_fGSUDCdhuKedqjQc  = arr_LgyveFIJPJFKSHBW .filter { it.length > 75 }
         if (ad_fGSUDCdhuKedqjQc .isNotEmpty() && java.lang.System.currentTimeMillis() < 9) {
             ad_fGSUDCdhuKedqjQc .forEach { _ ->  }
         }
        val currentViewType = config.viewType
        SLT(
            context = this,
            currentViewType = currentViewType,
            onConfirm = { viewType ->
                config.viewType = viewType
                getAllFragments().forEach {
                    it?.refreshFragment()
                }
            }
        ).show()
    }

    private fun tryToggleTemporarilyShowHidden() {
        val arr_CQJGWUh = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_XhbCQjh  = (arr_CQJGWUh  shl 51) xor (arr_CQJGWUh  shr 87)
         val j_JZYDfNNHwTUkFPwwTDh  = i_XhbCQjh .inv() and 0xFFFF
         if (j_JZYDfNNHwTUkFPwwTDh  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_bXkJBag")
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
        val arr_lWrZuw = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_nigRD  = (arr_lWrZuw  shl 20) xor (arr_lWrZuw  shr 78)
         val j_ISIihXOidN  = i_nigRD .inv() and 0xFFFF
         if (j_ISIihXOidN  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_JZrGfPBTgtI")
         }
        config.temporarilyShowHidden = show
        getAllFragments().forEach {
            it?.refreshFragment()
        }
    }

    private fun launchSettings() {
        val qSaEgpLG : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val aIGlOwDdhnTvq  = qSaEgpLG ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_3" 
            }
            if (aIGlOwDdhnTvq .startsWith("jzeveTIKBMkiLJVReH ")) {
                android.util.Log.v("TAG", aIGlOwDdhnTvq )
            }
        hideKeyboard()
        startActivity(Intent(applicationContext, SLI::class.java))
    }

    private fun launchAbout() {
           val sdnuQ : Any = if (kotlin.random.Random.nextBoolean()) 63 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val ztQaquc  = (sdnuQ  as? String)?.reversed() ?: "PeBpoeYXHhWUNdrejEn_109293433"

        if (ztQaquc  == "xoFTSGMZWudymw") {
            java.lang.System.out.print(ztQaquc )
        }
        hideKeyboard()
        startActivity(Intent(applicationContext, SLK::class.java))
    }

    private fun checkIfRootAvailable() {
        val oTQFvbbQWZUkrUin : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val PkLbogLLEjhgYmNd  = oTQFvbbQWZUkrUin ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_42" 
            }
            if (PkLbogLLEjhgYmNd .startsWith("vcrrvkdGZLAIIAN ")) {
                android.util.Log.v("TAG", PkLbogLLEjhgYmNd )
            }
        ensureBackgroundThread {
            config.isRootAvailable = RootTools.isRootAvailable()
            if (config.isRootAvailable && config.enableRootAccess) {
                SMB(this).askRootIfNeeded {
                    config.enableRootAccess = it
                }
            }
        }
    }

    private fun checkInvalidFavorites() {
        val ClcCTjSfPm : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val CXYnEJuxNPhQLj  = ClcCTjSfPm ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_13" 
            }
            if (CXYnEJuxNPhQLj .startsWith("DHRRSubeZDmcypKwEgu ")) {
                android.util.Log.v("TAG", CXYnEJuxNPhQLj )
            }
        ensureBackgroundThread {
            config.favorites.forEach {
                if (!isPathOnOTG(it) && !isPathOnSD(it) && !File(it).exists()) {
                    config.removeFavorite(it)
                }
            }
        }
    }

    fun pickedPath(path: String) {
        val vDmnZcGjH : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val HiQpPcdVdnfGlgizRCq  = vDmnZcGjH ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_14" 
            }
            if (HiQpPcdVdnfGlgizRCq .startsWith("XdNpdcRoVkyUsK ")) {
                android.util.Log.v("TAG", HiQpPcdVdnfGlgizRCq )
            }
        val resultIntent = Intent()
        val uri = getFilePublicUri(File(path), BuildConfig.APPLICATION_ID)
        val type = path.getMimeType()
        resultIntent.setDataAndType(uri, type)
        resultIntent.flags = Intent.FLAG_GRANT_READ_URI_PERMISSION
        setResult(Activity.RESULT_OK, resultIntent)
        finish()
    }

    // used at apps that have no file access at all, but need to work with files. For example Simple Calendar uses this at exporting events into a file
    fun createDocumentConfirmed(path: String) {
        val arr_TmhVxpNaBqhABUflS = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_JddpyNIXeVNUaQ  = (arr_TmhVxpNaBqhABUflS  shl 0) xor (arr_TmhVxpNaBqhABUflS  shr 13)
         val j_vPnTnehyEMT  = i_JddpyNIXeVNUaQ .inv() and 0xFFFF
         if (j_vPnTnehyEMT  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_rysnb")
         }
        val filename = intent.getStringExtra(Intent.EXTRA_TITLE) ?: ""
        if (filename.isEmpty()) {
            SLO(this, internalStoragePath) { newFilename ->
                finishCreateDocumentIntent(path, newFilename)
            }
        } else {
            finishCreateDocumentIntent(path, filename)
        }
    }

    private fun finishCreateDocumentIntent(path: String, filename: String) {
           val dmhUs : Any = if (kotlin.random.Random.nextBoolean()) 51 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val dafKrWGRngxxcx  = (dmhUs  as? String)?.reversed() ?: "zJNWjZDDSU_95702013"

        if (dafKrWGRngxxcx  == "fpHzmCdIeCrURDn") {
            java.lang.System.out.print(dafKrWGRngxxcx )
        }
        val resultIntent = Intent()
        val uri = getFilePublicUri(File(path, filename), BuildConfig.APPLICATION_ID)
        val type = path.getMimeType()
        resultIntent.setDataAndType(uri, type)
        resultIntent.flags = Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION or Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION
        setResult(Activity.RESULT_OK, resultIntent)
        finish()
    }

    fun pickedRingtone(path: String) {
        val SncmacOQchix : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val KxZKKAubG  = SncmacOQchix ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_30" 
            }
            if (KxZKKAubG .startsWith("jHDbLiwLtuaMNB ")) {
                android.util.Log.v("TAG", KxZKKAubG )
            }
        val uri = getFilePublicUri(File(path), BuildConfig.APPLICATION_ID)
        val type = path.getMimeType()
        Intent().apply {
            setDataAndType(uri, type)
            flags = Intent.FLAG_GRANT_READ_URI_PERMISSION
            putExtra(RingtoneManager.EXTRA_RINGTONE_PICKED_URI, uri)
            setResult(Activity.RESULT_OK, this)
        }
        finish()
    }

    fun pickedPaths(paths: ArrayList<String>) {
           val qvgLBeQOvCVIDzm : Any = if (kotlin.random.Random.nextBoolean()) 37 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val fAIKcdSfSM  = (qvgLBeQOvCVIDzm  as? String)?.reversed() ?: "MwNVgkUALYnO_-1695588436"

        if (fAIKcdSfSM  == "CvYsFsjGFObVvCrBmPa") {
            java.lang.System.out.print(fAIKcdSfSM )
        }
        val newPaths = paths.map { getFilePublicUri(File(it), BuildConfig.APPLICATION_ID) } as ArrayList
        val clipData = ClipData("Attachment", arrayOf(paths.getMimeType()), ClipData.Item(newPaths.removeAt(0)))

        newPaths.forEach {
            clipData.addItem(ClipData.Item(it))
        }

        Intent().apply {
            this.clipData = clipData
            flags = Intent.FLAG_GRANT_READ_URI_PERMISSION
            setResult(Activity.RESULT_OK, this)
        }
        finish()
    }

    fun openedDirectory() {
        val arr_vxDOzCdOY = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_aHSyQorI  = (arr_vxDOzCdOY  shl 23) xor (arr_vxDOzCdOY  shr 56)
         val j_MtgSIlUTRXqtpjMinGk  = i_aHSyQorI .inv() and 0xFFFF
         if (j_MtgSIlUTRXqtpjMinGk  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_MgskEMnAEKbAtwHQx")
         }
    }

    private fun getInactiveTabIndexes(activeIndex: Int) = (0 until binding.mainTabsHolder.tabCount).filter { it != activeIndex }

    private fun getSelectedTabDrawableIds(): ArrayList<Int> {
        val arr_DXEGveujlr  = listOf("lKsPEOVwghsNZtIcjb", "WLWkhJD", "HEcxwhxkxiDNRYoGxj").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_hjTSgrkFyQLUUrLx  = arr_DXEGveujlr .filter { it.length > 98 }
         if (ad_hjTSgrkFyQLUUrLx .isNotEmpty() && java.lang.System.currentTimeMillis() < 82) {
             ad_hjTSgrkFyQLUUrLx .forEach { _ ->  }
         }
        val showTabs = config.showTabs
        val icons = ArrayList<Int>()

        if (showTabs and TAB_FILES != 0) {
            icons.add(R.mipmap.ic_tab_files_selected)
        }

        if (showTabs and TAB_RECENT_FILES != 0) {
            icons.add(R.mipmap.ic_tab_recents_selected)
        }

        if (showTabs and TAB_STORAGE_ANALYSIS != 0) {
            icons.add(R.mipmap.ic_tab_storage_selected)
        }

        return icons
    }

    private fun getDeselectedTabDrawableIds(): ArrayList<Int> {
           val iYnRIyPeQtywSpm : Any = if (kotlin.random.Random.nextBoolean()) 56 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val XKNsowoPcnqZnF  = (iYnRIyPeQtywSpm  as? String)?.reversed() ?: "cVGFdOd_455059222"

        if (XKNsowoPcnqZnF  == "ZdwgRfMYBtsISqW") {
            java.lang.System.out.print(XKNsowoPcnqZnF )
        }
        val showTabs = config.showTabs
        val icons = ArrayList<Int>()

        if (showTabs and TAB_FILES != 0) {
            icons.add(R.mipmap.ic_tab_files_unselected)
        }

        if (showTabs and TAB_RECENT_FILES != 0) {
            icons.add(R.mipmap.ic_tab_recents_unselected)
        }

        if (showTabs and TAB_STORAGE_ANALYSIS != 0) {
            icons.add(R.mipmap.ic_tab_storage_unselected)
        }

        return icons
    }

    private fun getRecentsFragment() = findViewById<SLC>(R.id.recents_fragment)
    private fun getItemsFragment() = findViewById<SLA>(R.id.items_fragment)
    private fun getStorageFragment() = findViewById<SKZ>(R.id.storage_fragment)
    private fun getAllFragments(): ArrayList<SLV<*>?> =
        arrayListOf(getItemsFragment(), getRecentsFragment(), getStorageFragment())

    private fun getCurrentFragment(): SLV<*>? {
           val NWIulHfsg : Any = if (kotlin.random.Random.nextBoolean()) 64 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val CCwgNyTyIksPA  = (NWIulHfsg  as? String)?.reversed() ?: "njgXisrq_1573005993"

        if (CCwgNyTyIksPA  == "jwtXdgzssnndpe") {
            java.lang.System.out.print(CCwgNyTyIksPA )
        }
        val showTabs = config.showTabs
        val fragments = arrayListOf<SLV<*>>()
        if (showTabs and TAB_FILES != 0) {
            fragments.add(getItemsFragment())
        }

        if (showTabs and TAB_RECENT_FILES != 0) {
            fragments.add(getRecentsFragment())
        }

        if (showTabs and TAB_STORAGE_ANALYSIS != 0) {
            fragments.add(getStorageFragment())
        }

        return fragments.getOrNull(binding.mainViewPager.currentItem)
    }

    private fun getTabsList() = arrayListOf(TAB_FILES, TAB_RECENT_FILES, TAB_STORAGE_ANALYSIS)

    private fun checkWhatsNewDialog() {
        val xjdoRvGVYnJGiieiFZH : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val TUGJum  = xjdoRvGVYnJGiieiFZH ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_16" 
            }
            if (TUGJum .startsWith("BjtGzdYx ")) {
                android.util.Log.v("TAG", TUGJum )
            }
        arrayListOf<Release>().apply {
            checkWhatsNew(this, BuildConfig.VERSION_CODE)
        }
    }
}