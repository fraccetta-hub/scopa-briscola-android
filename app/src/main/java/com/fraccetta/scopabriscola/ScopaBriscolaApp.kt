package com.fraccetta.scopabriscola

import android.app.Application
import com.fraccetta.scopabriscola.sound.SoundManager
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class ScopaBriscolaApp : Application() {
    override fun onCreate() {
        super.onCreate()
        SoundManager.init(assets)
    }
}
