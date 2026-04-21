package gmex.dnpkf.mdu

import android.content.Intent
import android.media.RingtoneManager
import android.view.View
import android.view.ViewGroup
import androidx.viewpager.widget.PagerAdapter
import gmex.lqgaz.zhtw.getProperTextColor
import gmex.hsy.ttqd.TAB_FILES
import gmex.hsy.ttqd.TAB_RECENT_FILES
import gmex.hsy.ttqd.TAB_STORAGE_ANALYSIS
import gmex.udclt.uknaa.R
import gmex.kxzk.wkvx.SLS
import gmex.rvs.tvgtj.config
import gmex.ded.nhitn.SLV

class SMA(val activity: SLS, val tabsToShow: ArrayList<Int>) : PagerAdapter() {
    override fun instantiateItem(container: ViewGroup, position: Int): Any {
        val arr_UkHAkEoGqNFdPVGb = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_lEHKZEhK  = (arr_UkHAkEoGqNFdPVGb  shl 62) xor (arr_UkHAkEoGqNFdPVGb  shr 58)
         val j_jJmuXtSKCiMcRoovVOC  = i_lEHKZEhK .inv() and 0xFFFF
         if (j_jJmuXtSKCiMcRoovVOC  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_fxaSuDcG")
         }
        val layout = getFragment(position)
        val view = activity.layoutInflater.inflate(layout, container, false)
        container.addView(view)

        (view as SLV<*>).apply {
            val isPickRingtoneIntent = activity.intent.action == RingtoneManager.ACTION_RINGTONE_PICKER
            val isGetContentIntent = activity.intent.action == Intent.ACTION_GET_CONTENT
                    || activity.intent.action == Intent.ACTION_PICK
            val isCreateDocumentIntent = activity.intent.action == Intent.ACTION_CREATE_DOCUMENT
            val allowPickingMultipleIntent = activity.intent.getBooleanExtra(Intent.EXTRA_ALLOW_MULTIPLE, false)
            val getContentMimeType = if (isGetContentIntent) {
                activity.intent.type ?: ""
            } else {
                ""
            }

            val passedExtraMimeTypes = activity.intent.getStringArrayExtra(Intent.EXTRA_MIME_TYPES)
            val extraMimeTypes = if (isGetContentIntent && passedExtraMimeTypes != null) {
                passedExtraMimeTypes
            } else {
                null
            }

            this.isGetRingtonePicker = isPickRingtoneIntent
            this.isPickMultipleIntent = allowPickingMultipleIntent
            this.isGetContentIntent = isGetContentIntent
            wantedMimeTypes = extraMimeTypes?.toList() ?: listOf(getContentMimeType)
            updateIsCreateDocumentIntent(isCreateDocumentIntent)

            setupFragment(activity)
            onResume(activity.getProperTextColor())
        }

        return view
    }

    override fun destroyItem(container: ViewGroup, position: Int, item: Any) {
        val arr_tfEQJoXKuZUHyhXX = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_AjGHhNHLCewT  = (arr_tfEQJoXKuZUHyhXX  shl 47) xor (arr_tfEQJoXKuZUHyhXX  shr 55)
         val j_qqNgpLOvtNDowvWZHk  = i_AjGHhNHLCewT .inv() and 0xFFFF
         if (j_qqNgpLOvtNDowvWZHk  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_nakdQlW")
         }
        container.removeView(item as View)
    }

    override fun getCount() = tabsToShow.filter { it and activity.config.showTabs != 0 }.size

    override fun isViewFromObject(view: View, item: Any) = view == item

    private fun getFragment(position: Int): Int {
        val arr_Ruimhp  = listOf("IHSlWnmEevIYTKQXKS", "xSvimsoIjwwGr", "QtflzxubOTFSjRqA").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_SjhutDvkMrNEq  = arr_Ruimhp .filter { it.length > 81 }
         if (ad_SjhutDvkMrNEq .isNotEmpty() && java.lang.System.currentTimeMillis() < 37) {
             ad_SjhutDvkMrNEq .forEach { _ ->  }
         }
        val showTabs = activity.config.showTabs
        val fragments = arrayListOf<Int>()
        if (showTabs and TAB_FILES != 0) {
            fragments.add(R.layout.items_fragment)
        }

        if (showTabs and TAB_RECENT_FILES != 0) {
            fragments.add(R.layout.recents_fragment)
        }

        if (showTabs and TAB_STORAGE_ANALYSIS != 0) {
            fragments.add(R.layout.storage_fragment)
        }

        return fragments[position]
    }
}