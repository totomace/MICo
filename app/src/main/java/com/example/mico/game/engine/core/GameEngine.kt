package com.example.mico.game.engine.core

import android.content.Context
import android.util.Log
import com.example.mico.domain.model.Player
import com.example.mico.domain.model.World
// import dagger.hilt.android.qualifiers.ApplicationContext
// import javax.inject.Inject
// import javax.inject.Singleton

/**
 * Main Game Engine
 * Singleton quản lý toàn bộ game state và systems
 */
// @Singleton  // Temporarily disabled
class GameEngine(private val context: Context) {
    // Game state
    var gameState: GameState = GameState.LOADING
        private set
    
    // Game loop
    val gameLoop = GameLoop(this)
    
    // Game world
    var world: World? = null
        private set
    
    // Player
    var player: Player? = null
        private set
    
    // Initialization flag
    private var isInitialized = false
    
    /**
     * Initialize game engine
     */
    fun initialize() {
        if (isInitialized) {
            Log.w(TAG, "Game engine already initialized")
            return
        }
        
        Log.i(TAG, "Initializing game engine...")
        
        // Create new world
        createNewWorld()
        
        // Create player
        createPlayer()
        
        // Set state to menu/playing
        gameState = GameState.PLAYING
        
        isInitialized = true
        Log.i(TAG, "Game engine initialized")
    }
    
    /**
     * Start game
     */
    fun start() {
        if (!isInitialized) {
            initialize()
        }
        
        gameLoop.start()
        gameState = GameState.PLAYING
        
        Log.i(TAG, "Game started")
    }
    
    /**
     * Pause game
     */
    fun pause() {
        if (gameState == GameState.PLAYING) {
            gameState = GameState.PAUSED
            Log.i(TAG, "Game paused")
        }
    }
    
    /**
     * Resume game
     */
    fun resume() {
        if (gameState == GameState.PAUSED) {
            gameState = GameState.PLAYING
            Log.i(TAG, "Game resumed")
        }
    }
    
    /**
     * Stop game
     */
    fun stop() {
        gameLoop.stop()
        gameState = GameState.SHUTDOWN
        
        Log.i(TAG, "Game stopped")
    }
    
    /**
     * Update game logic (called from game loop)
     */
    fun update(deltaTime: Float) {
        if (gameState != GameState.PLAYING) return
        
        // Update player
        player?.let { updatePlayer(it, deltaTime) }
        
        // Update world
        world?.let { updateWorld(it, deltaTime) }
        
        // TODO: Update other systems (physics, AI, etc.)
    }
    
    /**
     * Update player
     */
    private fun updatePlayer(player: Player, deltaTime: Float) {
        // TODO: Handle player input and movement
        // For now, just apply gravity if not on ground
        if (!player.isOnGround) {
            player.velocity.y -= 9.8f * deltaTime
        }
        
        // Update position
        player.position.x += player.velocity.x * deltaTime
        player.position.y += player.velocity.y * deltaTime
        player.position.z += player.velocity.z * deltaTime
        
        // TODO: Collision detection
    }
    
    /**
     * Update world
     */
    private fun updateWorld(world: World, deltaTime: Float) {
        // Update world tick
        world.worldTime += (20 * deltaTime).toLong() // 20 ticks per second in Minecraft
        
        // TODO: Update chunks, entities, etc.
    }
    
    /**
     * Create new world
     */
    fun createNewWorld(seed: Long = System.currentTimeMillis()) {
        world = World(
            name = "World",
            seed = seed,
            spawnX = 0,
            spawnY = 100,
            spawnZ = 0
        )
        
        Log.i(TAG, "Created new world with seed: $seed")
    }
    
    /**
     * Create player
     */
    private fun createPlayer() {
        val world = world
        val posX = world?.spawnX?.toFloat() ?: 0f
        val posY = world?.spawnY?.toFloat() ?: 100f
        val posZ = world?.spawnZ?.toFloat() ?: 0f
        player = Player(
            position = com.example.mico.util.math.Vector3(posX, posY, posZ)
        )
        
        Log.i(TAG, "Created player at ${player?.position}")
    }
    
    /**
     * Get current FPS from render thread
     */
    fun getFPS(): Int {
        // This should be set from renderer
        return 0
    }
    
    /**
     * Get current UPS from game loop
     */
    fun getUPS(): Int = gameLoop.getUPS()
    
    companion object {
        private const val TAG = "GameEngine"
    }
}
