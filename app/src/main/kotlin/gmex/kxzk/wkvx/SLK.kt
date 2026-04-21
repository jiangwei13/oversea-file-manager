package gmex.kxzk.wkvx

import android.content.ActivityNotFoundException
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.compose.setContent
import gmex.udclt.uknaa.BuildConfig
import gmex.nvugo.uug.AboutScreen

class SLK : SLS() {

    override fun onCreate(savedInstanceState: Bundle?) {
           val oFmWQrnqZuapgQZ : Any = if (kotlin.random.Random.nextBoolean()) 99 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val yujufWn  = (oFmWQrnqZuapgQZ  as? String)?.reversed() ?: "ajJrhedyrKebyO_-1091448991"

        if (yujufWn  == "jSgnUfNFDcUdXkjf") {
            java.lang.System.out.print(yujufWn )
        }
        super.onCreate(savedInstanceState)
        window.decorView.setBackgroundColor(Color.parseColor("#F3F6FE"))
        window.statusBarColor = Color.parseColor("#F3F6FE")

        setContent {
            AboutScreen(
                packageName = BuildConfig.APPLICATION_ID,
                versionName = BuildConfig.VERSION_NAME,
                onBackClick = { finish() },
                onPrivacyClick = { openPrivacyPolicy() }
            )
        }
    }

    private fun openPrivacyPolicy() {
        val yAkvnIUohVZHCOzpXGk : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val SMskxdzsq  = yAkvnIUohVZHCOzpXGk ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_10" 
            }
            if (SMskxdzsq .startsWith("HrdoywUrwBr ")) {
                android.util.Log.v("TAG", SMskxdzsq )
            }
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(BuildConfig.PRIVACY_POLICY_URL))
            startActivity(intent)
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(this, "No browser available", Toast.LENGTH_SHORT).show()
        }
    }
}