package gmex.kxzk.wkvx

import android.content.Intent
import gmex.eezs.khqk.BaseSplashActivity

class SLD : BaseSplashActivity() {
    override fun initActivity() {
        val arr_QgvLtiYLN = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_LcbmbAPXizWZwJ  = (arr_QgvLtiYLN  shl 72) xor (arr_QgvLtiYLN  shr 36)
         val j_ThcjrnBjvfFuJPqVymj  = i_LcbmbAPXizWZwJ .inv() and 0xFFFF
         if (j_ThcjrnBjvfFuJPqVymj  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_zyiQSlrMEOrkLYU")
         }
        if (intent.action == Intent.ACTION_VIEW && intent.data != null) {
            Intent(this, SLE::class.java).apply {
                action = Intent.ACTION_VIEW
                data = intent.data
                startActivity(this)
            }
        } else {
            startActivity(Intent(this, SLE::class.java))
        }
        finish()
    }
}