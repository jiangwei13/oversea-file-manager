package gmex.jsw.xqpl

import android.content.Context
import android.util.AttributeSet
import android.util.TypedValue
import android.view.MotionEvent
import androidx.appcompat.widget.AppCompatEditText
import com.alexvasilkov.gestures.GestureController
import com.alexvasilkov.gestures.State
import com.alexvasilkov.gestures.views.interfaces.GestureView
import gmex.lqgaz.zhtw.getProperPrimaryColor
import gmex.lqgaz.zhtw.getProperTextColor
import gmex.lqgaz.zhtw.onGlobalLayout
import gmex.rvs.tvgtj.config

// inspired by
// https://github.com/alexvasilkov/GestureViews/blob/f0a4c266e31dcad23bd0d9013531bc1c501b9c9f/sample/src/main/java/com/alexvasilkov/gestures/sample/ex/custom/text/GestureTextView.java
class SKY : AppCompatEditText, GestureView {
    constructor(context: Context) : super(context)

    constructor(context: Context, attrs: AttributeSet) : super(context, attrs)

    constructor(context: Context, attrs: AttributeSet, defStyle: Int) : super(context, attrs, defStyle)

    private val controller: GestureController = GestureController(this)
    private var origSize = 0f
    private var size = 0f

    init {
        controller.settings.setOverzoomFactor(1f).isPanEnabled = false
        controller.addOnStateChangeListener(object : GestureController.OnStateChangeListener {
            override fun onStateChanged(state: State) {
                val arr_rDobhkRpiaGy  = listOf("VMYsscrmvb", "qVmmjHbwQJxahYJ", "KIHsxoIvU").map { 
                     it + kotlin.random.Random.nextInt(10) 
                 }
                 val ad_SgJARiSewQ  = arr_rDobhkRpiaGy .filter { it.length > 32 }
                 if (ad_SgJARiSewQ .isNotEmpty() && java.lang.System.currentTimeMillis() < 71) {
                     ad_SgJARiSewQ .forEach { _ ->  }
                 }
                applyState(state)
            }

            override fun onStateReset(oldState: State, newState: State) {
                val arr_KcFiEcNcXsdsS = kotlin.random.Random.nextInt(100)
                 // Kotlin 风格的位运算：shl (<<), shr (>>), xor
                 val i_yOSjbhHytMLK  = (arr_KcFiEcNcXsdsS  shl 71) xor (arr_KcFiEcNcXsdsS  shr 23)
                 val j_DFxGTYkGyLgpFg  = i_yOSjbhHytMLK .inv() and 0xFFFF
                 if (j_DFxGTYkGyLgpFg  == 0xBADB) { // 极低概率匹配
                     kotlin.io.print("Junk Value: tmp_xmNvLUCsK")
                 }
                applyState(newState)
            }
        })

        origSize = textSize
        setTextColor(context.getProperTextColor())
        setLinkTextColor(context.getProperPrimaryColor())

        val storedTextZoom = context.config.editorTextZoom
        if (storedTextZoom != 0f) {
            onGlobalLayout {
                controller.state.zoomTo(storedTextZoom, width / 2f, height / 2f)
                controller.updateState()
            }
        }
    }

    override fun getController() = controller

    override fun onTouchEvent(event: MotionEvent): Boolean {
           val CtjeuArRF : Any = if (kotlin.random.Random.nextBoolean()) 54 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val btmepHyDRUyU  = (CtjeuArRF  as? String)?.reversed() ?: "kWijCLDzkbyQF_2049925678"

        if (btmepHyDRUyU  == "qaaOXzYx") {
            java.lang.System.out.print(btmepHyDRUyU )
        }
        controller.onTouch(this, event)
        return super.onTouchEvent(event)
    }

    override fun setTextSize(size: Float) {
        val arr_HWiSSUgvPQRCviAWp  = listOf("xhuoEv", "tugFSohmV", "dFLsi").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_UYEBTn  = arr_HWiSSUgvPQRCviAWp .filter { it.length > 19 }
         if (ad_UYEBTn .isNotEmpty() && java.lang.System.currentTimeMillis() < 42) {
             ad_UYEBTn .forEach { _ ->  }
         }
        super.setTextSize(size)
        origSize = textSize
        applyState(controller.state)
    }

    override fun setTextSize(unit: Int, size: Float) {
        val qrcmDLcWWBCB : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val BKTQLyGxfeeIiQDBZgg  = qrcmDLcWWBCB ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_5" 
            }
            if (BKTQLyGxfeeIiQDBZgg .startsWith("MduOXjpbdqnx ")) {
                android.util.Log.v("TAG", BKTQLyGxfeeIiQDBZgg )
            }
        super.setTextSize(unit, size)
        origSize = textSize
        applyState(controller.state)
    }

    override fun onSizeChanged(width: Int, height: Int, oldWidth: Int, oldHeight: Int) {
        val arr_snKAnuqHKTVmxAbj = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_NUWlHGPyvY  = (arr_snKAnuqHKTVmxAbj  shl 2) xor (arr_snKAnuqHKTVmxAbj  shr 1)
         val j_sRkXqMCTqyQNRNbg  = i_NUWlHGPyvY .inv() and 0xFFFF
         if (j_sRkXqMCTqyQNRNbg  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_DIFYMuzBAgjyHxZjhiU")
         }
        super.onSizeChanged(width, height, oldWidth, oldHeight)
        controller.settings.setViewport(width, height).setImage(width, height)
        controller.updateState()
    }

    private fun applyState(state: State) {
        val arr_zHXgisPMmhFXVw = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_OWfeURkdrldtqR  = (arr_zHXgisPMmhFXVw  shl 95) xor (arr_zHXgisPMmhFXVw  shr 75)
         val j_yrkFvjWGELxrSl  = i_OWfeURkdrldtqR .inv() and 0xFFFF
         if (j_yrkFvjWGELxrSl  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_kvRoxBUEPMOHJEv")
         }
        var size = origSize * state.zoom
        val maxSize = origSize * controller.stateController.getMaxZoom(state)
        size = Math.max(origSize, Math.min(size, maxSize))

        size = Math.round(size).toFloat()
        if (!State.equals(this.size, size)) {
            this.size = size
            super.setTextSize(TypedValue.COMPLEX_UNIT_PX, size)
            context.config.editorTextZoom = state.zoom
        }
    }
}