package com.example.mico.util.math

import kotlin.math.sqrt

/**
 * 2D Vector class.
 * Dùng cho UI positions, texture coordinates, 2D calculations.
 */
data class Vector2(
    var x: Float = 0f,
    var y: Float = 0f
) {
    
    // Operator overloading
    operator fun plus(other: Vector2) = Vector2(x + other.x, y + other.y)
    operator fun minus(other: Vector2) = Vector2(x - other.x, y - other.y)
    operator fun times(scalar: Float) = Vector2(x * scalar, y * scalar)
    operator fun div(scalar: Float) = Vector2(x / scalar, y / scalar)
    
    operator fun plusAssign(other: Vector2) {
        x += other.x
        y += other.y
    }
    
    operator fun minusAssign(other: Vector2) {
        x -= other.x
        y -= other.y
    }
    
    /**
     * Calculate length
     */
    fun length(): Float = sqrt(x * x + y * y)
    
    /**
     * Calculate squared length
     */
    fun lengthSquared(): Float = x * x + y * y
    
    /**
     * Normalize vector
     */
    fun normalize(): Vector2 {
        val len = length()
        return if (len > 0f) this / len else this.copy()
    }
    
    /**
     * Dot product
     */
    fun dot(other: Vector2): Float = x * other.x + y * other.y
    
    /**
     * Distance to another vector
     */
    fun distanceTo(other: Vector2): Float = (this - other).length()
    
    companion object {
        val ZERO = Vector2(0f, 0f)
        val ONE = Vector2(1f, 1f)
        val UP = Vector2(0f, 1f)
        val DOWN = Vector2(0f, -1f)
        val LEFT = Vector2(-1f, 0f)
        val RIGHT = Vector2(1f, 0f)
    }
}
