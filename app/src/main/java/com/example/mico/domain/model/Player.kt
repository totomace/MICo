package com.example.mico.domain.model

import com.example.mico.util.math.Vector3

/**
 * Player entity trong game.
 * Chứa position, rotation, velocity, và các thuộc tính của player.
 */
data class Player(
    // Position & Rotation
    var position: Vector3 = Vector3(0f, 70f, 0f),
    var rotation: Vector3 = Vector3(0f, 0f, 0f), // pitch, yaw, roll
    var velocity: Vector3 = Vector3(0f, 0f, 0f),
    
    // Player stats
    var health: Float = MAX_HEALTH,
    var hunger: Float = MAX_HUNGER,
    var experience: Float = 0f,
    var level: Int = 0,
    
    // Movement state
    var isOnGround: Boolean = false,
    var isFlying: Boolean = false,
    var isSprinting: Boolean = false,
    var isSneaking: Boolean = false,
    var isSwimming: Boolean = false,
    
    // Camera
    var cameraMode: CameraMode = CameraMode.FIRST_PERSON,
    
    // Selected hotbar slot (0-8)
    var selectedSlot: Int = 0
) {
    
    /**
     * Player bounding box size
     */
    val width: Float = 0.6f
    val height: Float = 1.8f
    val eyeHeight: Float = 1.62f
    
    /**
     * Movement speeds
     */
    val walkSpeed: Float
        get() = if (isSneaking) SNEAK_SPEED else WALK_SPEED
    
    val moveSpeed: Float
        get() = when {
            isFlying -> FLY_SPEED
            isSprinting -> SPRINT_SPEED
            else -> walkSpeed
        }
    
    /**
     * Get eye position (camera position)
     */
    fun getEyePosition(): Vector3 {
        return position + Vector3(0f, eyeHeight, 0f)
    }
    
    /**
     * Get forward direction vector
     */
    fun getForwardDirection(): Vector3 {
        val yaw = Math.toRadians(rotation.y.toDouble()).toFloat()
        return Vector3(
            -kotlin.math.sin(yaw),
            0f,
            -kotlin.math.cos(yaw)
        ).normalize()
    }
    
    /**
     * Get right direction vector
     */
    fun getRightDirection(): Vector3 {
        val yaw = Math.toRadians(rotation.y.toDouble()).toFloat()
        return Vector3(
            kotlin.math.cos(yaw),
            0f,
            -kotlin.math.sin(yaw)
        ).normalize()
    }
    
    /**
     * Get look direction (including pitch)
     */
    fun getLookDirection(): Vector3 {
        val pitch = Math.toRadians(rotation.x.toDouble()).toFloat()
        val yaw = Math.toRadians(rotation.y.toDouble()).toFloat()
        
        return Vector3(
            -kotlin.math.sin(yaw) * kotlin.math.cos(pitch),
            kotlin.math.sin(pitch),
            -kotlin.math.cos(yaw) * kotlin.math.cos(pitch)
        ).normalize()
    }
    
    /**
     * Take damage
     */
    fun takeDamage(damage: Float) {
        health = (health - damage).coerceAtLeast(0f)
    }
    
    /**
     * Heal player
     */
    fun heal(amount: Float) {
        health = (health + amount).coerceAtMost(MAX_HEALTH)
    }
    
    /**
     * Check if player is alive
     */
    fun isAlive(): Boolean = health > 0f
    
    /**
     * Check if player is dead
     */
    fun isDead(): Boolean = !isAlive()
    
    /**
     * Reduce hunger
     */
    fun reduceHunger(amount: Float) {
        hunger = (hunger - amount).coerceAtLeast(0f)
    }
    
    /**
     * Restore hunger
     */
    fun eat(amount: Float) {
        hunger = (hunger + amount).coerceAtMost(MAX_HUNGER)
    }
    
    /**
     * Add experience
     */
    fun addExperience(amount: Float) {
        experience += amount
        checkLevelUp()
    }
    
    /**
     * Check and process level up
     */
    private fun checkLevelUp() {
        val requiredXP = getRequiredXPForNextLevel()
        if (experience >= requiredXP) {
            experience -= requiredXP
            level++
        }
    }
    
    /**
     * Get XP required for next level
     */
    fun getRequiredXPForNextLevel(): Float {
        return 100f + level * 50f
    }
    
    /**
     * Reset player to spawn state
     */
    fun reset() {
        position = Vector3(0f, 70f, 0f)
        rotation = Vector3(0f, 0f, 0f)
        velocity = Vector3.ZERO
        health = MAX_HEALTH
        hunger = MAX_HUNGER
        isOnGround = false
        isFlying = false
        isSprinting = false
        isSneaking = false
    }
    
    companion object {
        // Player stats constants
        const val MAX_HEALTH = 20f
        const val MAX_HUNGER = 20f
        
        // Movement speeds (blocks per second)
        const val WALK_SPEED = 4.3f
        const val SPRINT_SPEED = 5.6f
        const val SNEAK_SPEED = 1.3f
        const val FLY_SPEED = 10.0f
        const val SWIM_SPEED = 2.0f
        
        // Jump
        const val JUMP_FORCE = 8.0f
        
        // Reach distance (blocks)
        const val REACH_DISTANCE = 5.0f
    }
    
    /**
     * Camera modes
     */
    enum class CameraMode {
        FIRST_PERSON,
        THIRD_PERSON,
        THIRD_PERSON_FRONT
    }
}
