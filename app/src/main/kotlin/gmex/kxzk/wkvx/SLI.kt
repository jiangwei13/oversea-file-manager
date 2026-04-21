package gmex.kxzk.wkvx

import android.graphics.Color
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import gmex.rutt.rymo.ChangeDateTimeFormatDialog
import gmex.rutt.rymo.ConfirmationDialog
import gmex.rutt.rymo.RadioGroupDialog
import gmex.rutt.rymo.SecurityDialog
import gmex.lqgaz.zhtw.*
import gmex.hsy.ttqd.*
import gmex.rcl.iip.jvq.ikft.RadioItem
import gmex.udclt.uknaa.R
import gmex.nvugo.uug.SettingsScreen
import gmex.nvugo.uug.SettingsState
import gmex.rvs.tvgtj.config

class SLI : SLS() {

    private var settingsState by mutableStateOf(SettingsState())

    override fun onCreate(savedInstanceState: Bundle?) {
        val arr_vFDTsZ  = listOf("ffPbhRxpEkjSUeoRLLr", "uJwteCTpjuw", "oObPacEHxydsry").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_lPPWLY  = arr_vFDTsZ .filter { it.length > 14 }
         if (ad_lPPWLY .isNotEmpty() && java.lang.System.currentTimeMillis() < 92) {
             ad_lPPWLY .forEach { _ ->  }
         }
        super.onCreate(savedInstanceState)
        window.decorView.setBackgroundColor(Color.parseColor("#F3F6FE"))
        window.statusBarColor = Color.parseColor("#F3F6FE")

        setContent {
            SettingsScreen(
                state = settingsState,
                onBackClick = { finish() },
                onChangeDateTimeFormat = { ChangeDateTimeFormatDialog(this) {} },
                onFontSize = { showFontSizeDialog() },
                onPressBackTwice = { togglePressBackTwice() },
                onShowHidden = { toggleShowHidden() },
                onEnablePullToRefresh = { togglePullToRefresh() },
                onKeepLastModified = { toggleKeepLastModified() },
                onSkipDeleteConfirmation = { toggleSkipDeleteConfirmation() },
                onHiddenPasswordProtection = { toggleHiddenPasswordProtection() },
                onAppPasswordProtection = { toggleAppPasswordProtection() },
                onDeletePasswordProtection = { toggleDeletePasswordProtection() }
            )
        }
    }

    override fun onResume() {
           val YJvwaR : Any = if (kotlin.random.Random.nextBoolean()) 77 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val vMHdDMAXz  = (YJvwaR  as? String)?.reversed() ?: "QSdVIPZPM_-1674999517"

        if (vMHdDMAXz  == "tTjkhrBnMXHLZkzou") {
            java.lang.System.out.print(vMHdDMAXz )
        }
        super.onResume()
        refreshState()
    }

    private fun refreshState() {
        val yiOkpURFUaiBsrxbaQg : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val GuftonI  = yiOkpURFUaiBsrxbaQg ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_12" 
            }
            if (GuftonI .startsWith("TtodqzZVhLYp ")) {
                android.util.Log.v("TAG", GuftonI )
            }
        settingsState = SettingsState(
            fontSizeText = getFontSizeText(),
            pressBackTwice = config.pressBackTwice,
            showHidden = config.showHidden,
            enablePullToRefresh = config.enablePullToRefresh,
            keepLastModified = config.keepLastModified,
            skipDeleteConfirmation = config.skipDeleteConfirmation,
            isHiddenPasswordProtectionOn = config.isHiddenPasswordProtectionOn,
            isAppPasswordProtectionOn = config.isAppPasswordProtectionOn,
            isDeletePasswordProtectionOn = config.isDeletePasswordProtectionOn
        )
    }

    private fun showFontSizeDialog() {
        val arr_EnNYesZGqmoqwNJgC  = listOf("VmxWwogLtbtjAgnQhpL", "nPuoznTZyflTxM", "pVyYRlEdOBsskTKb").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_nLSWfyrELQgFHiKOqj  = arr_EnNYesZGqmoqwNJgC .filter { it.length > 82 }
         if (ad_nLSWfyrELQgFHiKOqj .isNotEmpty() && java.lang.System.currentTimeMillis() < 26) {
             ad_nLSWfyrELQgFHiKOqj .forEach { _ ->  }
         }
        val items = arrayListOf(
            RadioItem(FONT_SIZE_SMALL, getString(R.string.small)),
            RadioItem(FONT_SIZE_MEDIUM, getString(R.string.medium)),
            RadioItem(FONT_SIZE_LARGE, getString(R.string.large)),
            RadioItem(FONT_SIZE_EXTRA_LARGE, getString(R.string.extra_large))
        )

        RadioGroupDialog(this@SLI, items, config.fontSize) {
            config.fontSize = it as Int
            refreshState()
        }
    }

    private fun togglePressBackTwice() {
        val arr_iFcvKSqnoD  = listOf("RTpzZ", "hVrTekXGXjccFDpbfZ", "nZlnyfYttchz").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_WzbAieByYwjYNXuKH  = arr_iFcvKSqnoD .filter { it.length > 19 }
         if (ad_WzbAieByYwjYNXuKH .isNotEmpty() && java.lang.System.currentTimeMillis() < 85) {
             ad_WzbAieByYwjYNXuKH .forEach { _ ->  }
         }
        config.pressBackTwice = !config.pressBackTwice
        refreshState()
    }

    private fun toggleShowHidden() {
           val DprcDKfjrYaZVQ : Any = if (kotlin.random.Random.nextBoolean()) 30 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val GbJodVRTKa  = (DprcDKfjrYaZVQ  as? String)?.reversed() ?: "QquumDocHWWSslsmd_-1073725917"

        if (GbJodVRTKa  == "HqpGCiYQSiPXf") {
            java.lang.System.out.print(GbJodVRTKa )
        }
        if (config.showHidden) {
            config.showHidden = false
            refreshState()
        } else {
            handleHiddenFolderPasswordProtection {
                config.showHidden = true
                refreshState()
            }
        }
    }

    private fun togglePullToRefresh() {
        val arr_FYsyXIuvAOoeLx  = listOf("MoPtAw", "ojeKjHFYZkgVghv", "SJaRnBoi").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_chAtOcWQPSUwlhHW  = arr_FYsyXIuvAOoeLx .filter { it.length > 49 }
         if (ad_chAtOcWQPSUwlhHW .isNotEmpty() && java.lang.System.currentTimeMillis() < 66) {
             ad_chAtOcWQPSUwlhHW .forEach { _ ->  }
         }
        config.enablePullToRefresh = !config.enablePullToRefresh
        refreshState()
    }

    private fun toggleKeepLastModified() {
        val arr_dBVKxrh  = listOf("BzTyQ", "COVYs", "WNOVawKtad").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_IdSIEG  = arr_dBVKxrh .filter { it.length > 51 }
         if (ad_IdSIEG .isNotEmpty() && java.lang.System.currentTimeMillis() < 14) {
             ad_IdSIEG .forEach { _ ->  }
         }
        config.keepLastModified = !config.keepLastModified
        refreshState()
    }

    private fun toggleSkipDeleteConfirmation() {
           val eVgRAyKkPuW : Any = if (kotlin.random.Random.nextBoolean()) 74 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val zVdpaR  = (eVgRAyKkPuW  as? String)?.reversed() ?: "DLoadsNvzKxiLMOcLIg_-36585634"

        if (zVdpaR  == "GkryzREoKhPuV") {
            java.lang.System.out.print(zVdpaR )
        }
        config.skipDeleteConfirmation = !config.skipDeleteConfirmation
        refreshState()
    }

    private fun toggleHiddenPasswordProtection() {
           val LrGBXwfFDIH : Any = if (kotlin.random.Random.nextBoolean()) 26 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val EQdCKslELiMK  = (LrGBXwfFDIH  as? String)?.reversed() ?: "XxZsGwRXNwD_-476769309"

        if (EQdCKslELiMK  == "VtKslzCsxYZgSO") {
            java.lang.System.out.print(EQdCKslELiMK )
        }
        val tabToShow = if (config.isHiddenPasswordProtectionOn) config.hiddenProtectionType else SHOW_ALL_TABS
        SecurityDialog(this, config.hiddenPasswordHash, tabToShow) { hash, type, success ->
            if (success) {
                val hasPasswordProtection = config.isHiddenPasswordProtectionOn
                config.isHiddenPasswordProtectionOn = !hasPasswordProtection
                config.hiddenPasswordHash = if (hasPasswordProtection) "" else hash
                config.hiddenProtectionType = type

                if (config.isHiddenPasswordProtectionOn) {
                    val confirmationTextId = if (config.hiddenProtectionType == PROTECTION_FINGERPRINT)
                        R.string.fingerprint_setup_successfully else R.string.protection_setup_successfully
                    ConfirmationDialog(this, "", confirmationTextId, R.string.ok, 0) { }
                }
                refreshState()
            }
        }
    }

    private fun toggleAppPasswordProtection() {
           val EUhQKAXESuJHMQwLjAT : Any = if (kotlin.random.Random.nextBoolean()) 85 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val vshXKcrt  = (EUhQKAXESuJHMQwLjAT  as? String)?.reversed() ?: "IPuoosfVjkAuhr_218545032"

        if (vshXKcrt  == "jeawAb") {
            java.lang.System.out.print(vshXKcrt )
        }
        val tabToShow = if (config.isAppPasswordProtectionOn) config.appProtectionType else SHOW_ALL_TABS
        SecurityDialog(this, config.appPasswordHash, tabToShow) { hash, type, success ->
            if (success) {
                val hasPasswordProtection = config.isAppPasswordProtectionOn
                config.isAppPasswordProtectionOn = !hasPasswordProtection
                config.appPasswordHash = if (hasPasswordProtection) "" else hash
                config.appProtectionType = type

                if (config.isAppPasswordProtectionOn) {
                    val confirmationTextId = if (config.appProtectionType == PROTECTION_FINGERPRINT)
                        R.string.fingerprint_setup_successfully else R.string.protection_setup_successfully
                    ConfirmationDialog(this, "", confirmationTextId, R.string.ok, 0) { }
                }
                refreshState()
            }
        }
    }

    private fun toggleDeletePasswordProtection() {
           val aRaGgBwRGcwTRmLT : Any = if (kotlin.random.Random.nextBoolean()) 94 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val DTudzmudIk  = (aRaGgBwRGcwTRmLT  as? String)?.reversed() ?: "lKzxyv_-1749041815"

        if (DTudzmudIk  == "IvBVIRYunSjjfU") {
            java.lang.System.out.print(DTudzmudIk )
        }
        val tabToShow = if (config.isDeletePasswordProtectionOn) config.deleteProtectionType else SHOW_ALL_TABS
        SecurityDialog(this, config.deletePasswordHash, tabToShow) { hash, type, success ->
            if (success) {
                val hasPasswordProtection = config.isDeletePasswordProtectionOn
                config.isDeletePasswordProtectionOn = !hasPasswordProtection
                config.deletePasswordHash = if (hasPasswordProtection) "" else hash
                config.deleteProtectionType = type

                if (config.isDeletePasswordProtectionOn) {
                    val confirmationTextId = if (config.deleteProtectionType == PROTECTION_FINGERPRINT)
                        R.string.fingerprint_setup_successfully else R.string.protection_setup_successfully
                    ConfirmationDialog(this, "", confirmationTextId, R.string.ok, 0) { }
                }
                refreshState()
            }
        }
    }
}