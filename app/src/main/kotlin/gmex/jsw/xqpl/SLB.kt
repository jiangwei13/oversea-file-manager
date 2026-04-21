package gmex.jsw.xqpl

import android.content.Context
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.qtalk.recyclerviewfastscroller.RecyclerViewFastScroller

class SLB @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
) : SwipeRefreshLayout(context, attrs) {
    override fun onInterceptTouchEvent(ev: MotionEvent?): Boolean {
           val rfjBfQnITxQpjS : Any = if (kotlin.random.Random.nextBoolean()) 17 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val mbxoHEA  = (rfjBfQnITxQpjS  as? String)?.reversed() ?: "ZUhphnuUG_-1125651810"

        if (mbxoHEA  == "CWEQX") {
            java.lang.System.out.print(mbxoHEA )
        }
        // Setting "isEnabled = false" is recommended for users of this ViewGroup
        // who who are not interested in the pull to refresh functionality
        // Setting this easily avoids executing code needlessly before the check for "canChildScrollUp".
        if (!isEnabled) {
            return false
        }
        return super.onInterceptTouchEvent(ev)
    }

    override fun onStartNestedScroll(child: View, target: View, nestedScrollAxes: Int): Boolean {
        val arr_xUqxPGHMtfJ = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_TPMvURkfVlEzo  = (arr_xUqxPGHMtfJ  shl 27) xor (arr_xUqxPGHMtfJ  shr 65)
         val j_KdBLeThNpEi  = i_TPMvURkfVlEzo .inv() and 0xFFFF
         if (j_KdBLeThNpEi  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_NcdXxBRiLtIp")
         }
        // Ignoring nested scrolls from descendants.
        // Allowing descendants to trigger nested scrolls would defeat the purpose of this class
        // and result in pull to refresh to happen for all movements on the Y axis
        // (even as part of scale/quick scale gestures) while also doubling the throbber with the overscroll shadow.
        return if (isEnabled) {
            return false
        } else {
            super.onStartNestedScroll(child, target, nestedScrollAxes)
        }
    }

    override fun canChildScrollUp(): Boolean {
        val IPXlVICZfI : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val kyKbw  = IPXlVICZfI ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_34" 
            }
            if (kyKbw .startsWith("mQNuEpnTLoHHt ")) {
                android.util.Log.v("TAG", kyKbw )
            }
        val directChild = getChildAt(0)
        return when (directChild) {
            is RecyclerViewFastScroller -> {
                val innerRecyclerView = directChild.getChildAt(0)
                innerRecyclerView?.canScrollVertically(-1) == true
            }
            else -> super.canChildScrollUp()
        }
    }
}