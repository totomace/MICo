package com.example.mico.util.math

import kotlin.math.sqrt

/**
 * 3D Vector class cho game engine.
 * Dùng cho positions, directions, velocities.
 */
data class Vector3(
    var x: Float = 0f,
    var y: Float = 0f,
    var z: Float = 0f
) {
    
    // Operator overloading
    operator fun plus(other: Vector3) = Vector3(x + other.x, y + other.y, z + other.z)
    operator fun minus(other: Vector3) = Vector3(x - other.x, y - other.y, z - other.z)
    operator fun times(scalar: Float) = Vector3(x * scalar, y * scalar, z * scalar)
    operator fun div(scalar: Float) = Vector3(x / scalar, y / scalar, z / scalar)
    
    operator fun plusAssign(other: Vector3) {
        x += other.x
        y += other.y
        z += other.z
    }
    
    operator fun minusAssign(other: Vector3) {
        x -= other.x
        y -= other.y
        z -= other.z
    }
    
    operator fun timesAssign(scalar: Float) {
        x *= scalar
        y *= scalar
        z *= scalar
    }
    
    operator fun divAssign(scalar: Float) {
        x /= scalar
        y /= scalar
        z /= scalar
    }
    
    /**
     * Calculate length (magnitude) of vector
     */
    fun length(): Float = sqrt(x * x + y * y + z * z)
    
    /**
     * Calculate squared length (faster than length, useful for comparisons)
     */
    fun lengthSquared(): Float = x * x + y * y + z * z
    
    /**
     * Normalize vector (make length = 1)
     */
    fun normalize(): Vector3 {
        val len = length()
        return if (len > 0f) this / len else this.copy()
    }
    
    /**
     * Normalize this vector in-place
     */
    fun normalizeInPlace(): Vector3 {
        val len = length()
        if (len > 0f) {
            x /= len
            y /= len
            z /= len
        }
        return this
    }
    
    /**
     * Dot product
     */
    fun dot(other: Vector3): Float = x * other.x + y * other.y + z * other.z
    
    /**
     * Cross product
     */
    fun cross(other: Vector3): Vector3 = Vector3(
        y * other.z - z * other.y,
        z * other.x - x * other.z,
        x * other.y - y * other.x
    )
    
    /**
     * Distance to another vector
     */
    fun distanceTo(other: Vector3): Float = (this - other).length()
    
    /**
     * Squared distance (faster)
     */
    fun distanceSquaredTo(other: Vector3): Float = (this - other).lengthSquared()
    
    /**
     * Linear interpolation
     */
    fun lerp(target: Vector3, alpha: Float): Vector3 {
        return Vector3(
            x + (target.x - x) * alpha,
            y + (target.y - y) * alpha,
            z + (target.z - z) * alpha
        )
    }
    
    /**
     * Set values
     */
    fun set(x: Float, y: Float, z: Float): Vector3 {
        this.x = x
        this.y = y
        this.z = z
        return this
    }
    
    fun set(other: Vector3): Vector3 = set(other.x, other.y, other.z)
    
    companion object {
        val ZERO = Vector3(0f, 0f, 0f)
        val ONE = Vector3(1f, 1f, 1f)
        val UP = Vector3(0f, 1f, 0f)
        val DOWN = Vector3(0f, -1f, 0f)
        val LEFT = Vector3(-1f, 0f, 0f)
        val RIGHT = Vector3(1f, 0f, 0f)
        val FORWARD = Vector3(0f, 0f, -1f)
        val BACK = Vector3(0f, 0f, 1f)
    }
}
