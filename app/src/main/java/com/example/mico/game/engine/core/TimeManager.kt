package com.example.mico.game.engine.core

/**
 * Quản lý thời gian trong game.
 * Tính delta time, FPS, và game time.
 */
class TimeManager {
    
    private var lastFrameTime: Long = System.nanoTime()
    private var deltaTime: Float = 0f
    private var frameCount: Int = 0
    private var fpsTimer: Float = 0f
    private var currentFps: Int = 0
    
    // Game time (in seconds)
    private var gameTime: Float = 0f
    
    /**
     * Update timing, gọi mỗi frame
     */
    fun update() {
        val currentTime = System.nanoTime()
        deltaTime = (currentTime - lastFrameTime) / 1_000_000_000f
        lastFrameTime = currentTime
        
        // Clamp delta time để tránh large spikes
        if (deltaTime > MAX_DELTA_TIME) {
            deltaTime = MAX_DELTA_TIME
        }
        
        gameTime += deltaTime
        
        // Calculate FPS
        frameCount++
        fpsTimer += deltaTime
        
        if (fpsTimer >= 1f) {
            currentFps = frameCount
            frameCount = 0
            fpsTimer = 0f
        }
    }
    
    /**
     * Reset timer
     */
    fun reset() {
        lastFrameTime = System.nanoTime()
        deltaTime = 0f
        gameTime = 0f
        frameCount = 0
        fpsTimer = 0f
        currentFps = 0
    }
    
    /**
     * Get delta time (time since last frame in seconds)
     */
    fun getDeltaTime(): Float = deltaTime
    
    /**
     * Get current FPS
     */
    fun getFps(): Int = currentFps
    
    /**
     * Get total game time in seconds
     */
    fun getGameTime(): Float = gameTime
    
    /**
     * Get time scale (for slow-motion effects)
     */
    fun getScaledDeltaTime(): Float = deltaTime * timeScale
    
    // Time scale for slow-motion/fast-forward
    var timeScale: Float = 1f
        set(value) {
            field = value.coerceIn(0f, 10f)
        }
    
    companion object {
        // Maximum delta time to prevent physics issues (60 FPS = 0.016s)
        private const val MAX_DELTA_TIME = 0.1f
        
        // Target frame rate
        const val TARGET_FPS = 60
        const val TARGET_FRAME_TIME = 1f / TARGET_FPS
    }
}
