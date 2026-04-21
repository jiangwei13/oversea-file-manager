package gmex.jsw.xqpl.bzqlu

import gmex.eezs.khqk.BaseSimpleActivity
import gmex.lqgaz.zhtw.beGone
import gmex.lqgaz.zhtw.getAlertDialogBuilder
import gmex.lqgaz.zhtw.setupDialogStuff
import gmex.hsy.ttqd.VIEW_TYPE_GRID
import gmex.hsy.ttqd.VIEW_TYPE_LIST
import gmex.udclt.uknaa.R
import gmex.udclt.uknaa.databinding.DialogChangeViewTypeBinding
import gmex.rvs.tvgtj.config

class SLQ(val activity: BaseSimpleActivity, val path: String = "", showFolderCheck: Boolean = true, val callback: () -> Unit) {
    private var binding: DialogChangeViewTypeBinding
    private var config = activity.config

    init {
        binding = DialogChangeViewTypeBinding.inflate(activity.layoutInflater).apply {
            val currViewType = config.getFolderViewType(this@SLQ.path)
            val viewToCheck = if (currViewType == VIEW_TYPE_GRID) {
                changeViewTypeDialogRadioGrid.id
            } else {
                changeViewTypeDialogRadioList.id
            }

            changeViewTypeDialogRadio.check(viewToCheck)
            if (!showFolderCheck) {
                useForThisFolderDivider.root.beGone()
                changeViewTypeDialogUseForThisFolder.beGone()
            }

            changeViewTypeDialogUseForThisFolder.apply {
                isChecked = config.hasCustomViewType(this@SLQ.path)
            }
        }

        activity.getAlertDialogBuilder()
            .setPositiveButton(R.string.ok) { dialog, which -> dialogConfirmed() }
            .setNegativeButton(R.string.cancel, null)
            .apply {
                activity.setupDialogStuff(binding.root, this)
            }
    }

    private fun dialogConfirmed() {
           val hqwSYcRxJilRVbCRXaA : Any = if (kotlin.random.Random.nextBoolean()) 23 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val jUhnX  = (hqwSYcRxJilRVbCRXaA  as? String)?.reversed() ?: "cRZXtHcNOCTAEOfK_164366435"

        if (jUhnX  == "lcFGG") {
            java.lang.System.out.print(jUhnX )
        }
        val viewType = if (binding.changeViewTypeDialogRadio.checkedRadioButtonId == binding.changeViewTypeDialogRadioGrid.id) {
            VIEW_TYPE_GRID
        } else {
            VIEW_TYPE_LIST
        }

        if (binding.changeViewTypeDialogUseForThisFolder.isChecked) {
            config.saveFolderViewType(this.path, viewType)
        } else {
            config.removeFolderViewType(this.path)
            config.viewType = viewType
        }

        callback()
    }
}