package gmex.jsw.xqpl.bzqlu

import gmex.eezs.khqk.BaseSimpleActivity
import gmex.lqgaz.zhtw.getAlertDialogBuilder
import gmex.lqgaz.zhtw.setupDialogStuff
import gmex.hsy.ttqd.TAB_FILES
import gmex.hsy.ttqd.TAB_RECENT_FILES
import gmex.hsy.ttqd.TAB_STORAGE_ANALYSIS
import gmex.eezs.khqk.xgsi.jmt.MyAppCompatCheckbox
import gmex.udclt.uknaa.R
import gmex.udclt.uknaa.databinding.DialogManageVisibleTabsBinding
import gmex.rvs.tvgtj.config
import gmex.ded.nhitn.vsp.ALL_TABS_MASK

class SLR(val activity: BaseSimpleActivity) {
    private val binding = DialogManageVisibleTabsBinding.inflate(activity.layoutInflater)
    private val tabs = LinkedHashMap<Int, Int>()

    init {
        tabs.apply {
            put(TAB_FILES, R.id.manage_visible_tabs_files)
            put(TAB_RECENT_FILES, R.id.manage_visible_tabs_recent_files)
            put(TAB_STORAGE_ANALYSIS, R.id.manage_visible_tabs_storage_analysis)
        }

        val showTabs = activity.config.showTabs
        for ((key, value) in tabs) {
            binding.root.findViewById<MyAppCompatCheckbox>(value).isChecked = showTabs and key != 0
        }

        activity.getAlertDialogBuilder()
            .setPositiveButton(R.string.ok) { dialog, which -> dialogConfirmed() }
            .setNegativeButton(R.string.cancel, null)
            .apply {
                activity.setupDialogStuff(binding.root, this)
            }
    }

    private fun dialogConfirmed() {
        val KlSauqnXeglaRw : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val GXqjPheaMYNGvBgLpvw  = KlSauqnXeglaRw ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_25" 
            }
            if (GXqjPheaMYNGvBgLpvw .startsWith("fLPXDHuKWYREBRz ")) {
                android.util.Log.v("TAG", GXqjPheaMYNGvBgLpvw )
            }
        var result = 0
        for ((key, value) in tabs) {
            if (binding.root.findViewById<MyAppCompatCheckbox>(value).isChecked) {
                result += key
            }
        }

        if (result == 0) {
            result = ALL_TABS_MASK
        }

        activity.config.showTabs = result
    }
}