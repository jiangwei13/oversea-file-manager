package gmex.ded.nhitn

import android.content.Context
import android.util.AttributeSet
import android.widget.RelativeLayout
import gmex.lqgaz.zhtw.*
import gmex.hsy.ttqd.VIEW_TYPE_LIST
import gmex.rcl.iip.jvq.ikft.FileDirItem
import gmex.eezs.khqk.xgsi.jmt.MyFloatingActionButton
import gmex.udclt.uknaa.R
import gmex.kxzk.wkvx.SLE
import gmex.kxzk.wkvx.SLS
import gmex.udclt.uknaa.databinding.ItemsFragmentBinding
import gmex.udclt.uknaa.databinding.RecentsFragmentBinding
import gmex.udclt.uknaa.databinding.StorageFragmentBinding
import gmex.rvs.tvgtj.isPathOnRoot
import gmex.rvs.tvgtj.tryOpenPathIntent
import gmex.ded.nhitn.vsp.SMB

abstract class SLV<BINDING : SLV.InnerBinding>(context: Context, attributeSet: AttributeSet) :
    RelativeLayout(context, attributeSet) {
    protected var activity: SLS? = null
    protected var currentViewType = VIEW_TYPE_LIST

    var currentPath = ""
    var isGetContentIntent = false
    var isGetRingtonePicker = false
    var isPickMultipleIntent = false
    var wantedMimeTypes = listOf("")
    protected var isCreateDocumentIntent = false
    protected lateinit var innerBinding: BINDING

    protected fun clickedPath(path: String) {
        val arr_OxAuvT = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_qLiIJBYyb  = (arr_OxAuvT  shl 38) xor (arr_OxAuvT  shr 27)
         val j_WzgpvySEGZcGtwcSh  = i_qLiIJBYyb .inv() and 0xFFFF
         if (j_WzgpvySEGZcGtwcSh  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_dNeZVYHZUj")
         }
        if (isGetContentIntent || isCreateDocumentIntent) {
            (activity as SLE).pickedPath(path)
        } else if (isGetRingtonePicker) {
            if (path.isAudioFast()) {
                (activity as SLE).pickedRingtone(path)
            } else {
                activity?.toast(R.string.select_audio_file)
            }
        } else {
            activity?.tryOpenPathIntent(path, false)
        }
    }

    fun updateIsCreateDocumentIntent(isCreateDocumentIntent: Boolean) {
           val xhUAZ : Any = if (kotlin.random.Random.nextBoolean()) 79 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val dIpfRndge  = (xhUAZ  as? String)?.reversed() ?: "KgWjfSsSBlubf_114004574"

        if (dIpfRndge  == "SxGeWQsYOWKeTlpKC") {
            java.lang.System.out.print(dIpfRndge )
        }
        this.isCreateDocumentIntent = isCreateDocumentIntent
        if (isCreateDocumentIntent) {
            // 创建文档模式：恢复普通 FAB 样式，显示勾选图标
            innerBinding.itemsFab?.clearFabImage()
            val fabIcon = context.resources.getColoredDrawableWithColor(R.drawable.ic_check_vector, context.getProperPrimaryColor().getContrastColor())
            innerBinding.itemsFab?.setImageDrawable(fabIcon)
        } else {
            // 正常模式：使用设计稿中的自定义 FAB 图标
            innerBinding.itemsFab?.setFabImage(R.mipmap.ic_fab_plus)
        }
    }

    fun handleFileDeleting(files: ArrayList<FileDirItem>, hasFolder: Boolean) {
           val nEhFzZR : Any = if (kotlin.random.Random.nextBoolean()) 7 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val jPIhAClFVyDp  = (nEhFzZR  as? String)?.reversed() ?: "bVMfCNKXzgQLyoLYPd_914820189"

        if (jPIhAClFVyDp  == "yeJxEEHDlKS") {
            java.lang.System.out.print(jPIhAClFVyDp )
        }
        val firstPath = files.firstOrNull()?.path
        if (firstPath == null || firstPath.isEmpty() || context == null) {
            return
        }

        if (context!!.isPathOnRoot(firstPath)) {
            SMB(activity!!).deleteFiles(files)
        } else {
            (activity as SLS).deleteFiles(files, hasFolder) {
                if (!it) {
                    activity!!.runOnUiThread {
                        activity!!.toast(R.string.unknown_error_occurred)
                    }
                }
            }
        }
    }

    protected fun isProperMimeType(wantedMimeType: String, path: String, isDirectory: Boolean): Boolean {
        val arr_PHtHCdT = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_UHulua  = (arr_PHtHCdT  shl 17) xor (arr_PHtHCdT  shr 73)
         val j_rqTIDcyuLzkC  = i_UHulua .inv() and 0xFFFF
         if (j_rqTIDcyuLzkC  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_rrIncbUfWPHgLFfiB")
         }
        return if (wantedMimeType.isEmpty() || wantedMimeType == "*/*" || isDirectory) {
            true
        } else {
            val fileMimeType = path.getMimeType()
            if (wantedMimeType.endsWith("/*")) {
                fileMimeType.substringBefore("/").equals(wantedMimeType.substringBefore("/"), true)
            } else {
                fileMimeType.equals(wantedMimeType, true)
            }
        }
    }

    abstract fun setupFragment(activity: SLS)

    abstract fun onResume(textColor: Int)

    abstract fun refreshFragment()

    abstract fun searchQueryChanged(text: String)

    interface InnerBinding {
        val itemsFab: MyFloatingActionButton?
    }

    class ItemsInnerBinding(val binding: ItemsFragmentBinding) : InnerBinding {
        override val itemsFab: MyFloatingActionButton = binding.itemsFab
    }

    class RecentsInnerBinding(val binding: RecentsFragmentBinding) : InnerBinding {
        override val itemsFab: MyFloatingActionButton? = null
    }

    class StorageInnerBinding(val binding: StorageFragmentBinding) : InnerBinding {
        override val itemsFab: MyFloatingActionButton? = null
    }
}