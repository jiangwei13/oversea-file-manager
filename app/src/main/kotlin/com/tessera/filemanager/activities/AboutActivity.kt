package com.tessera.filemanager.activities

import android.graphics.Color
import android.os.Bundle
import androidx.activity.compose.setContent
import com.tessera.filemanager.BuildConfig
import com.tessera.filemanager.compose.AboutScreen

class AboutActivity : SimpleActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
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
        // TODO: 打开隐私协议页面
    }
}
