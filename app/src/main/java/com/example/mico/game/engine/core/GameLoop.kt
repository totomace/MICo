package com.example.mico.game.engine.core

import android.util.Log

/**
 * Game Loop
 * Fixed timestep game update loop (60 FPS target)
 */
class GameLoop(
    private val gameEngine: GameEngine
) {
    // Target updates per second
    private val targetUPS = 60
    private val targetDeltaTime = 1.0 / targetUPS
    
    // Timing
    private var lastUpdateTime = 0L
    private var accumulator = 0.0
    
    // Stats
    private var updateCount = 0
    private var lastUpsTime = System.currentTimeMillis()
    private var currentUPS = 0
    
    // Running flag
    @Volatile
    var isRunning = false
        private set
    
    /**
     * Start game loop
     */
    fun start() {
        isRunning = true
        lastUpdateTime = System.nanoTime()
        Log.i(TAG, "Game loop started (Target: $targetUPS UPS)")
    }
    
    /**
     * Stop game loop
     */
    fun stop() {
        isRunning = false
        Log.i(TAG, "Game loop stopped")
    }
    
    /**
     * Update game logic
     * Call this from render thread or dedicated game thread
     */
    fun update() {
        if (!isRunning) return
        
        val currentTime = System.nanoTime()
        val frameTime = (currentTime - lastUpdateTime) / 1_000_000_000.0
        lastUpdateTime = currentTime
        
        // Clamp frame time to avoid spiral of death
        val clampedFrameTime = frameTime.coerceAtMost(0.25)
        
        // Accumulate time
        accumulator += clampedFrameTime
        
        // Fixed timestep updates
        while (accumulator >= targetDeltaTime) {
            // Update game engine
            gameEngine.update(targetDeltaTime.toFloat())
            
            accumulator -= targetDeltaTime
            updateCount++
        }
        
        // Update UPS counter
        updateUPS()
    }
    
    /**
     * Update UPS (Updates Per Second) counter
     */
    private fun updateUPS() {
        val currentTime = System.currentTimeMillis()
        
        if (currentTime - lastUpsTime >= 1000) {
            currentUPS = updateCount
            updateCount = 0
            lastUpsTime = currentTime
            
            // Log UPS occasionally
            // Log.d(TAG, "UPS: $currentUPS")
        }
    }
    
    /**
     * Get current UPS
     */
    fun getUPS(): Int = currentUPS
    
    /**
     * Get alpha for interpolation (for smooth rendering)
     */
    fun getAlpha(): Float {
        return (accumulator / targetDeltaTime).toFloat()
    }
    
    companion object {
        private const val TAG = "GameLoop"
    }
}
