package com.tessera.filemanager.activities

import android.graphics.Color
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.tessera.commons.dialogs.ChangeDateTimeFormatDialog
import com.tessera.commons.dialogs.ConfirmationDialog
import com.tessera.commons.dialogs.RadioGroupDialog
import com.tessera.commons.dialogs.SecurityDialog
import com.tessera.commons.extensions.*
import com.tessera.commons.helpers.*
import com.tessera.commons.models.RadioItem
import com.tessera.filemanager.R
import com.tessera.filemanager.compose.SettingsScreen
import com.tessera.filemanager.compose.SettingsState
import com.tessera.filemanager.extensions.config

class SettingsActivity : SimpleActivity() {

    private var settingsState by mutableStateOf(SettingsState())

    override fun onCreate(savedInstanceState: Bundle?) {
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
        super.onResume()
        refreshState()
    }

    private fun refreshState() {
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
        val items = arrayListOf(
            RadioItem(FONT_SIZE_SMALL, getString(R.string.small)),
            RadioItem(FONT_SIZE_MEDIUM, getString(R.string.medium)),
            RadioItem(FONT_SIZE_LARGE, getString(R.string.large)),
            RadioItem(FONT_SIZE_EXTRA_LARGE, getString(R.string.extra_large))
        )

        RadioGroupDialog(this@SettingsActivity, items, config.fontSize) {
            config.fontSize = it as Int
            refreshState()
        }
    }

    private fun togglePressBackTwice() {
        config.pressBackTwice = !config.pressBackTwice
        refreshState()
    }

    private fun toggleShowHidden() {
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
        config.enablePullToRefresh = !config.enablePullToRefresh
        refreshState()
    }

    private fun toggleKeepLastModified() {
        config.keepLastModified = !config.keepLastModified
        refreshState()
    }

    private fun toggleSkipDeleteConfirmation() {
        config.skipDeleteConfirmation = !config.skipDeleteConfirmation
        refreshState()
    }

    private fun toggleHiddenPasswordProtection() {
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
