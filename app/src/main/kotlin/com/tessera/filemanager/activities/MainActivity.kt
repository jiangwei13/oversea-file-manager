package com.tessera.filemanager.activities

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
import com.tessera.commons.dialogs.RadioGroupDialog
import com.tessera.commons.extensions.appLaunched
import com.tessera.commons.extensions.appLockManager
import com.tessera.commons.extensions.beGone
import com.tessera.commons.extensions.beGoneIf
import com.tessera.commons.extensions.checkWhatsNew
import com.tessera.commons.extensions.getBottomNavigationBackgroundColor
import com.tessera.commons.extensions.getColoredDrawableWithColor
import com.tessera.commons.extensions.getFilePublicUri
import com.tessera.commons.extensions.getMimeType
import com.tessera.commons.extensions.getProperBackgroundColor
import com.tessera.commons.extensions.getProperTextColor
import com.tessera.commons.extensions.getRealPathFromURI
import com.tessera.commons.extensions.getStorageDirectories
import com.tessera.commons.extensions.getTimeFormat
import com.tessera.commons.extensions.handleHiddenFolderPasswordProtection
import com.tessera.commons.extensions.hasOTGConnected
import com.tessera.commons.extensions.hasPermission
import com.tessera.commons.extensions.hideKeyboard
import com.tessera.commons.extensions.humanizePath
import com.tessera.commons.extensions.internalStoragePath
import com.tessera.commons.extensions.isPathOnOTG
import com.tessera.commons.extensions.isPathOnSD
import com.tessera.commons.extensions.launchMoreAppsFromUsIntent
import com.tessera.commons.extensions.onGlobalLayout
import com.tessera.commons.extensions.onTabSelectionChanged
import com.tessera.commons.extensions.sdCardPath
import com.tessera.commons.extensions.toast
import com.tessera.commons.extensions.updateBottomTabItemColors
import com.tessera.commons.extensions.viewBinding
import com.tessera.commons.helpers.LICENSE_AUTOFITTEXTVIEW
import com.tessera.commons.helpers.LICENSE_GESTURE_VIEWS
import com.tessera.commons.helpers.LICENSE_GLIDE
import com.tessera.commons.helpers.LICENSE_PATTERN
import com.tessera.commons.helpers.LICENSE_REPRINT
import com.tessera.commons.helpers.LICENSE_ZIP4J
import com.tessera.commons.helpers.PERMISSION_WRITE_STORAGE
import com.tessera.commons.helpers.TAB_FILES
import com.tessera.commons.helpers.TAB_RECENT_FILES
import com.tessera.commons.helpers.TAB_STORAGE_ANALYSIS
import com.tessera.commons.helpers.VIEW_TYPE_GRID
import com.tessera.commons.helpers.ensureBackgroundThread
import com.tessera.commons.models.FAQItem
import com.tessera.commons.models.RadioItem
import com.tessera.commons.models.Release
import com.tessera.filemanager.BuildConfig
import com.tessera.filemanager.R
import com.tessera.filemanager.adapters.ViewPagerAdapter
import com.tessera.filemanager.compose.FileManagerHeader
import com.tessera.filemanager.compose.HeaderMode
import com.tessera.filemanager.compose.NoPermissionScreen
import com.tessera.filemanager.compose.SortingDialog
import com.tessera.filemanager.compose.ViewTypeDialog
import com.tessera.filemanager.databinding.ActivityMainBinding
import com.tessera.filemanager.dialogs.InsertFilenameDialog
import com.tessera.filemanager.extensions.config
import com.tessera.filemanager.extensions.tryOpenPathIntent
import com.tessera.filemanager.fragments.ItemsFragment
import com.tessera.filemanager.fragments.MyViewPagerFragment
import com.tessera.filemanager.fragments.RecentsFragment
import com.tessera.filemanager.fragments.StorageFragment
import com.tessera.filemanager.helpers.MAX_COLUMN_COUNT
import com.tessera.filemanager.helpers.RootHelpers
import com.tessera.filemanager.interfaces.ItemOperationsListener
import java.io.File

class MainActivity : SimpleActivity() {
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
                (it as? ItemOperationsListener)?.setupFontSize()
            }
        }

        if (mStoredDateFormat != config.dateFormat || mStoredTimeFormat != getTimeFormat()) {
            getAllFragments().forEach {
                (it as? ItemOperationsListener)?.setupDateTimeFormat()
            }
        }

        if (binding.mainViewPager.adapter == null) {
            initFragments()
        }
    }

    override fun onPause() {
        super.onPause()
        storeStateVariables()
        config.lastUsedViewPagerPage = binding.mainViewPager.currentItem
    }

    override fun onBackPressedCompat(): Boolean {
        // 无权限时直接退出
        if (!hasPermission) {
            finish()
            return true
        }

        val currentFragment = getCurrentFragment()
        if (currentFragment is RecentsFragment || currentFragment is StorageFragment) {
            return false
        } else if ((currentFragment as ItemsFragment).getBreadcrumbs().getItemCount() <= 1) {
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
        // 菜单已由 Compose header 接管
    }

    private fun setupOptionsMenu() {
        // 菜单已由 Compose header 接管
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString(PICKED_PATH, getItemsFragment()?.currentPath ?: "")
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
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
        // mainMenu 已移除
    }

    private fun storeStateVariables() {
        config.apply {
            mStoredFontSize = fontSize
            mStoredDateFormat = dateFormat
            mStoredTimeFormat = context.getTimeFormat()
            mStoredShowTabs = showTabs
        }
    }

    private fun tryInitFileManager() {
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
        hasPermission = true
        binding.noPermissionComposeView.visibility = View.GONE
        binding.mainViewPager.visibility = View.VISIBLE
        // 判断当前是否在 Files tab，显示对应头部
        updateHeaderVisibility()
        enableAllTabs()
        setupTabColors()
    }

    private fun setupComposeHeader() {
        val currentTab = binding.mainViewPager.currentItem
        val currentTabType = mTabsToShow.getOrNull(currentTab)

        binding.composeHeaderView.setContent {
            when (currentTabType) {
                TAB_FILES -> {
                    val currentFragment = getCurrentFragment()
                    val path = (currentFragment as? ItemsFragment)?.currentPath ?: ""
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
        for (i in 0 until binding.mainTabsHolder.tabCount) {
            binding.mainTabsHolder.getTabAt(i)?.let { tab ->
                tab.view.isClickable = true
                tab.view.isFocusable = true
            }
        }
    }

    private fun initFileManager(refreshRecents: Boolean) {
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
        binding.mainViewPager.apply {
            adapter = ViewPagerAdapter(this@MainActivity, mTabsToShow)
            offscreenPageLimit = 2
            addOnPageChangeListener(object : ViewPager.OnPageChangeListener {
                override fun onPageScrollStateChanged(state: Int) {}

                override fun onPageScrolled(position: Int, positionOffset: Float, positionOffsetPixels: Int) {}

                override fun onPageSelected(position: Int) {
                    binding.mainTabsHolder.getTabAt(position)?.select()
                    getAllFragments().forEach {
                        (it as? ItemOperationsListener)?.finishActMode()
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
        val drawableId = when (position) {
            0 -> R.mipmap.ic_tab_files_unselected
            1 -> R.mipmap.ic_tab_recents_unselected
            else -> R.mipmap.ic_tab_storage_unselected
        }

        return resources.getDrawable(drawableId, theme)
    }

    private fun getTabLabel(position: Int): String {
        val stringId = when (position) {
            0 -> R.string.files_tab
            1 -> R.string.recents
            else -> R.string.storage
        }

        return resources.getString(stringId)
    }

    private fun checkOTGPath() {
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
        if (config.homeFolder != getCurrentFragment()!!.currentPath) {
            openPath(config.homeFolder)
        }
    }

    private fun showSortingDialog() {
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
                (getCurrentFragment() as? ItemsFragment)?.refreshFragment()
            }
        ).show()
    }

    private fun addFavorite() {
        config.addFavorite(getCurrentFragment()!!.currentPath)
        refreshMenuItems()
    }

    private fun removeFavorite() {
        config.removeFavorite(getCurrentFragment()!!.currentPath)
        refreshMenuItems()
    }

    private fun toggleFilenameVisibility() {
        config.displayFilenames = !config.displayFilenames
        getAllFragments().forEach {
            (it as? ItemOperationsListener)?.toggleFilenameVisibility()
        }
    }

    private fun changeColumnCount() {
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
                    (it as? ItemOperationsListener)?.columnCountChanged()
                }
            }
        }
    }

    fun updateFragmentColumnCounts() {
        getAllFragments().forEach {
            (it as? ItemOperationsListener)?.columnCountChanged()
        }
    }

    private fun goToFavorite() {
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
        config.homeFolder = getCurrentFragment()!!.currentPath
        toast(R.string.home_folder_updated)
    }

    private fun changeViewType() {
        val path = getCurrentFragment()!!.currentPath
        val currentViewType = config.getFolderViewType(path)
        ViewTypeDialog(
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
        val currentViewType = config.viewType
        ViewTypeDialog(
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
        if (config.temporarilyShowHidden) {
            toggleTemporarilyShowHidden(false)
        } else {
            handleHiddenFolderPasswordProtection {
                toggleTemporarilyShowHidden(true)
            }
        }
    }

    private fun toggleTemporarilyShowHidden(show: Boolean) {
        config.temporarilyShowHidden = show
        getAllFragments().forEach {
            it?.refreshFragment()
        }
    }

    private fun launchSettings() {
        hideKeyboard()
        startActivity(Intent(applicationContext, SettingsActivity::class.java))
    }

    private fun launchAbout() {
        val licenses = LICENSE_GLIDE or LICENSE_PATTERN or LICENSE_REPRINT or LICENSE_GESTURE_VIEWS or LICENSE_AUTOFITTEXTVIEW or LICENSE_ZIP4J

        val faqItems = arrayListOf(
            FAQItem(R.string.faq_3_title_commons, R.string.faq_3_text_commons),
            FAQItem(R.string.faq_9_title_commons, R.string.faq_9_text_commons)
        )

        if (!resources.getBoolean(R.bool.hide_google_relations)) {
            faqItems.add(FAQItem(R.string.faq_2_title_commons, R.string.faq_2_text_commons))
            faqItems.add(FAQItem(R.string.faq_6_title_commons, R.string.faq_6_text_commons))
            faqItems.add(FAQItem(R.string.faq_7_title_commons, R.string.faq_7_text_commons))
            faqItems.add(FAQItem(R.string.faq_10_title_commons, R.string.faq_10_text_commons))
        }

        startAboutActivity(R.string.app_name, licenses, BuildConfig.VERSION_NAME, faqItems, true)
    }

    private fun checkIfRootAvailable() {
        ensureBackgroundThread {
            config.isRootAvailable = RootTools.isRootAvailable()
            if (config.isRootAvailable && config.enableRootAccess) {
                RootHelpers(this).askRootIfNeeded {
                    config.enableRootAccess = it
                }
            }
        }
    }

    private fun checkInvalidFavorites() {
        ensureBackgroundThread {
            config.favorites.forEach {
                if (!isPathOnOTG(it) && !isPathOnSD(it) && !File(it).exists()) {
                    config.removeFavorite(it)
                }
            }
        }
    }

    fun pickedPath(path: String) {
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
        val filename = intent.getStringExtra(Intent.EXTRA_TITLE) ?: ""
        if (filename.isEmpty()) {
            InsertFilenameDialog(this, internalStoragePath) { newFilename ->
                finishCreateDocumentIntent(path, newFilename)
            }
        } else {
            finishCreateDocumentIntent(path, filename)
        }
    }

    private fun finishCreateDocumentIntent(path: String, filename: String) {
        val resultIntent = Intent()
        val uri = getFilePublicUri(File(path, filename), BuildConfig.APPLICATION_ID)
        val type = path.getMimeType()
        resultIntent.setDataAndType(uri, type)
        resultIntent.flags = Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION or Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION
        setResult(Activity.RESULT_OK, resultIntent)
        finish()
    }

    fun pickedRingtone(path: String) {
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
    }

    private fun getInactiveTabIndexes(activeIndex: Int) = (0 until binding.mainTabsHolder.tabCount).filter { it != activeIndex }

    private fun getSelectedTabDrawableIds(): ArrayList<Int> {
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

    private fun getRecentsFragment() = findViewById<RecentsFragment>(R.id.recents_fragment)
    private fun getItemsFragment() = findViewById<ItemsFragment>(R.id.items_fragment)
    private fun getStorageFragment() = findViewById<StorageFragment>(R.id.storage_fragment)
    private fun getAllFragments(): ArrayList<MyViewPagerFragment<*>?> =
        arrayListOf(getItemsFragment(), getRecentsFragment(), getStorageFragment())

    private fun getCurrentFragment(): MyViewPagerFragment<*>? {
        val showTabs = config.showTabs
        val fragments = arrayListOf<MyViewPagerFragment<*>>()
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
        arrayListOf<Release>().apply {
            checkWhatsNew(this, BuildConfig.VERSION_CODE)
        }
    }
}
