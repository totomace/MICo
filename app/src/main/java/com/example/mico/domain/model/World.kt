package com.example.mico.domain.model

/**
 * World data model.
 * Chứa thông tin về một thế giới game.
 */
data class World(
    val name: String,
    val seed: Long = System.currentTimeMillis(),
    val createdAt: Long = System.currentTimeMillis(),
    var lastPlayedAt: Long = System.currentTimeMillis(),
    var gameMode: GameMode = GameMode.SURVIVAL,
    var difficulty: Difficulty = Difficulty.NORMAL,
    var isHardcore: Boolean = false,
    
    // World settings
    var spawnX: Int = 0,
    var spawnY: Int = 70,
    var spawnZ: Int = 0,
    
    // Time (in ticks, 20 ticks = 1 second)
    var worldTime: Long = 0,
    
    // Player data reference
    var playerData: Player = Player()
) {
    
    /**
     * Get world age in seconds
     */
    fun getWorldAgeSeconds(): Long = worldTime / 20
    
    /**
     * Get time of day (0-24000)
     */
    fun getTimeOfDay(): Long = worldTime % DAY_LENGTH
    
    /**
     * Check if it's daytime
     */
    fun isDaytime(): Boolean {
        val timeOfDay = getTimeOfDay()
        return timeOfDay in 0..12000
    }
    
    /**
     * Check if it's nighttime
     */
    fun isNighttime(): Boolean = !isDaytime()
    
    /**
     * Set time of day
     */
    fun setTimeOfDay(time: Long) {
        worldTime = (worldTime / DAY_LENGTH) * DAY_LENGTH + time
    }
    
    companion object {
        const val DAY_LENGTH = 24000L // 20 minutes in real time
        const val SUNRISE = 0L
        const val NOON = 6000L
        const val SUNSET = 12000L
        const val MIDNIGHT = 18000L
    }
    
    /**
     * Game modes
     */
    enum class GameMode {
        SURVIVAL,
        CREATIVE,
        ADVENTURE,
        SPECTATOR
    }
    
    /**
     * Difficulty levels
     */
    enum class Difficulty {
        PEACEFUL,
        EASY,
        NORMAL,
        HARD
    }
}
