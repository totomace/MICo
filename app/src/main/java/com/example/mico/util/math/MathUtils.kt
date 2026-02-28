package com.example.mico.util.math

import kotlin.math.*

/**
 * Math utility functions cho game engine.
 */
object MathUtils {
    
    const val PI = kotlin.math.PI.toFloat()
    const val TWO_PI = PI * 2f
    const val HALF_PI = PI / 2f
    const val DEG_TO_RAD = PI / 180f
    const val RAD_TO_DEG = 180f / PI
    
    /**
     * Convert degrees to radians
     */
    fun toRadians(degrees: Float): Float = degrees * DEG_TO_RAD
    
    /**
     * Convert radians to degrees
     */
    fun toDegrees(radians: Float): Float = radians * RAD_TO_DEG
    
    /**
     * Clamp value between min and max
     */
    fun clamp(value: Float, min: Float, max: Float): Float {
        return when {
            value < min -> min
            value > max -> max
            else -> value
        }
    }
    
    fun clamp(value: Int, min: Int, max: Int): Int {
        return when {
            value < min -> min
            value > max -> max
            else -> value
        }
    }
    
    /**
     * Linear interpolation
     */
    fun lerp(start: Float, end: Float, alpha: Float): Float {
        return start + (end - start) * alpha
    }
    
    /**
     * Smooth interpolation (smoothstep)
     */
    fun smoothStep(start: Float, end: Float, alpha: Float): Float {
        val t = clamp((alpha - start) / (end - start), 0f, 1f)
        return t * t * (3f - 2f * t)
    }
    
    /**
     * Check if value is approximately equal to another
     */
    fun approximately(a: Float, b: Float, epsilon: Float = 0.0001f): Boolean {
        return abs(a - b) < epsilon
    }
    
    /**
     * Get sign of value (-1, 0, or 1)
     */
    fun sign(value: Float): Float = when {
        value > 0f -> 1f
        value < 0f -> -1f
        else -> 0f
    }
    
    /**
     * Round to nearest integer
     */
    fun round(value: Float): Int = kotlin.math.round(value).toInt()
    
    /**
     * Floor value
     */
    fun floor(value: Float): Int = kotlin.math.floor(value).toInt()
    
    /**
     * Ceiling value
     */
    fun ceil(value: Float): Int = kotlin.math.ceil(value).toInt()
    
    /**
     * Get fractional part
     */
    fun fract(value: Float): Float = value - floor(value)
    
    /**
     * Repeat value in range [0, length)
     */
    fun repeat(value: Float, length: Float): Float {
        return value - floor(value / length) * length
    }
    
    /**
     * Ping-pong value between 0 and length
     */
    fun pingPong(value: Float, length: Float): Float {
        val t = repeat(value, length * 2f)
        return length - abs(t - length)
    }
    
    /**
     * Move towards target value
     */
    fun moveTowards(current: Float, target: Float, maxDelta: Float): Float {
        return if (abs(target - current) <= maxDelta) {
            target
        } else {
            current + sign(target - current) * maxDelta
        }
    }
    
    /**
     * Check if point is inside bounds
     */
    fun inBounds(value: Float, min: Float, max: Float): Boolean {
        return value >= min && value <= max
    }
    
    fun inBounds(x: Int, y: Int, z: Int, width: Int, height: Int, depth: Int): Boolean {
        return x in 0 until width && y in 0 until height && z in 0 until depth
    }
    
    /**
     * Calculate distance between two points
     */
    fun distance(x1: Float, y1: Float, x2: Float, y2: Float): Float {
        val dx = x2 - x1
        val dy = y2 - y1
        return sqrt(dx * dx + dy * dy)
    }
    
    fun distance(x1: Float, y1: Float, z1: Float, x2: Float, y2: Float, z2: Float): Float {
        val dx = x2 - x1
        val dy = y2 - y1
        val dz = z2 - z1
        return sqrt(dx * dx + dy * dy + dz * dz)
    }
    
    /**
     * Fast inverse square root (Quake III algorithm)
     */
    fun fastInverseSqrt(value: Float): Float {
        val halfValue = 0.5f * value
        var i = value.toBits()
        i = 0x5f3759df - (i shr 1)
        var result = Float.fromBits(i)
        result *= (1.5f - halfValue * result * result)
        return result
    }
    
    /**
     * Get world position from chunk coordinates
     */
    fun chunkToWorld(chunkCoord: Int, chunkSize: Int): Int {
        return chunkCoord * chunkSize
    }
    
    /**
     * Get chunk coordinate from world position
     */
    fun worldToChunk(worldCoord: Int, chunkSize: Int): Int {
        return if (worldCoord >= 0) {
            worldCoord / chunkSize
        } else {
            (worldCoord + 1) / chunkSize - 1
        }
    }
    
    /**
     * Get local coordinate within chunk
     */
    fun worldToLocal(worldCoord: Int, chunkSize: Int): Int {
        val local = worldCoord % chunkSize
        return if (local >= 0) local else local + chunkSize
    }
}
