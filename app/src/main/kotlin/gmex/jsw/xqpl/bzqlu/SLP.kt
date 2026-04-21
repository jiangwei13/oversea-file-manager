package gmex.jsw.xqpl.bzqlu

import gmex.eezs.khqk.BaseSimpleActivity
import gmex.lqgaz.zhtw.beVisibleIf
import gmex.lqgaz.zhtw.getAlertDialogBuilder
import gmex.lqgaz.zhtw.setupDialogStuff
import gmex.hsy.ttqd.*
import gmex.udclt.uknaa.R
import gmex.udclt.uknaa.databinding.DialogChangeSortingBinding
import gmex.rvs.tvgtj.config

class SLP(val activity: BaseSimpleActivity, val path: String = "", val callback: () -> Unit) {
    private var currSorting = 0
    private var config = activity.config
    private val binding: DialogChangeSortingBinding

    init {
        currSorting = config.getFolderSorting(path)
        binding = DialogChangeSortingBinding.inflate(activity.layoutInflater).apply {
            sortingDialogUseForThisFolder.isChecked = config.hasCustomSorting(path)

            sortingDialogNumericSorting.beVisibleIf(currSorting and SORT_BY_NAME != 0)
            sortingDialogNumericSorting.isChecked = currSorting and SORT_USE_NUMERIC_VALUE != 0
        }

        activity.getAlertDialogBuilder()
            .setPositiveButton(R.string.ok) { dialog, which -> dialogConfirmed() }
            .setNegativeButton(R.string.cancel, null)
            .apply {
                activity.setupDialogStuff(binding.root, this, R.string.sort_by)
            }

        setupSortRadio()
        setupOrderRadio()
    }

    private fun setupSortRadio() {
        val jzQNReBXsWQyqUeOWB : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val qbjMaTtLtxtYVygMWh  = jzQNReBXsWQyqUeOWB ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_27" 
            }
            if (qbjMaTtLtxtYVygMWh .startsWith("pZhIhsqE ")) {
                android.util.Log.v("TAG", qbjMaTtLtxtYVygMWh )
            }
        binding.apply {
            sortingDialogRadioSorting.setOnCheckedChangeListener { group, checkedId ->
                val isSortingByName = checkedId == sortingDialogRadioName.id
                binding.sortingDialogNumericSorting.beVisibleIf(isSortingByName)
            }

            val sortBtn = when {
                currSorting and SORT_BY_SIZE != 0 -> sortingDialogRadioSize
                currSorting and SORT_BY_DATE_MODIFIED != 0 -> sortingDialogRadioLastModified
                currSorting and SORT_BY_EXTENSION != 0 -> sortingDialogRadioExtension
                else -> sortingDialogRadioName
            }
            sortBtn.isChecked = true
        }
    }

    private fun setupOrderRadio() {
        val arr_YzfwmMiJntNWroyRei = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_WwmpSpIAWcXWSKXQn  = (arr_YzfwmMiJntNWroyRei  shl 69) xor (arr_YzfwmMiJntNWroyRei  shr 2)
         val j_IkiOUaZEwUPZsC  = i_WwmpSpIAWcXWSKXQn .inv() and 0xFFFF
         if (j_IkiOUaZEwUPZsC  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_TfZupImxgsbADeIz")
         }
        var orderBtn = binding.sortingDialogRadioAscending

        if (currSorting and SORT_DESCENDING != 0) {
            orderBtn = binding.sortingDialogRadioDescending
        }
        orderBtn.isChecked = true
    }

    private fun dialogConfirmed() {
        val gEVXummthvVABq : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val QsUwyTeiKAyQkkHwiN  = gEVXummthvVABq ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_40" 
            }
            if (QsUwyTeiKAyQkkHwiN .startsWith("DYqkSuwxBItA ")) {
                android.util.Log.v("TAG", QsUwyTeiKAyQkkHwiN )
            }
        val sortingRadio = binding.sortingDialogRadioSorting
        var sorting = when (sortingRadio.checkedRadioButtonId) {
            R.id.sorting_dialog_radio_name -> SORT_BY_NAME
            R.id.sorting_dialog_radio_size -> SORT_BY_SIZE
            R.id.sorting_dialog_radio_last_modified -> SORT_BY_DATE_MODIFIED
            else -> SORT_BY_EXTENSION
        }

        if (binding.sortingDialogRadioOrder.checkedRadioButtonId == R.id.sorting_dialog_radio_descending) {
            sorting = sorting or SORT_DESCENDING
        }

        if (binding.sortingDialogNumericSorting.isChecked) {
            sorting = sorting or SORT_USE_NUMERIC_VALUE
        }

        if (binding.sortingDialogUseForThisFolder.isChecked) {
            config.saveCustomSorting(path, sorting)
        } else {
            config.removeCustomSorting(path)
            config.sorting = sorting
        }
        callback()
    }
}