package com.tessera.filemanager

import com.github.ajalt.reprint.core.Reprint
import com.tessera.commons.BaseApp

class App : BaseApp() {
    override val isAppLockFeatureAvailable = true

    override fun onCreate() {
        super.onCreate()
        Reprint.initialize(this)
    }
}
