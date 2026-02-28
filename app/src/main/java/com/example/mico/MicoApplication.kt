package com.example.mico

import android.app.Application
// import dagger.hilt.android.HiltAndroidApp

/**
 * Main Application class cho MICo game.
 * Được annotate với @HiltAndroidApp để enable Hilt dependency injection.
 */
// @HiltAndroidApp  // Temporarily disabled
class MicoApplication : Application() {
    
    override fun onCreate() {
        super.onCreate()
        
        // Initialize game systems
        initializeGame()
    }
    
    private fun initializeGame() {
        // TODO: Initialize game engine, audio, và các systems khác
    }
}
