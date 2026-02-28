package com.example.mico.util.noise

import kotlin.math.floor
import kotlin.random.Random

/**
 * Perlin Noise generator cho world generation.
 * Implementation của classic Perlin Noise algorithm.
 */
class PerlinNoise(seed: Long = System.currentTimeMillis()) {
    
    private val permutation: IntArray
    
    init {
        val random = Random(seed)
        
        // Generate permutation table
        val p = IntArray(256) { it }
        
        // Shuffle using Fisher-Yates
        for (i in 255 downTo 1) {
            val j = random.nextInt(i + 1)
            val temp = p[i]
            p[i] = p[j]
            p[j] = temp
        }
        
        // Duplicate permutation table
        permutation = IntArray(512) { p[it % 256] }
    }
    
    /**
     * Generate 2D Perlin noise value
     * @return value between -1.0 and 1.0
     */
    fun noise(x: Float, z: Float): Float {
        // Find unit square containing point
        val X = floor(x).toInt() and 255
        val Z = floor(z).toInt() and 255
        
        // Find relative position in square
        val xf = x - floor(x)
        val zf = z - floor(z)
        
        // Fade curves
        val u = fade(xf)
        val v = fade(zf)
        
        // Hash coordinates of square corners
        val aa = permutation[permutation[X] + Z]
        val ab = permutation[permutation[X] + Z + 1]
        val ba = permutation[permutation[X + 1] + Z]
        val bb = permutation[permutation[X + 1] + Z + 1]
        
        // Blend results from corners
        val x1 = lerp(grad(aa, xf, zf), grad(ba, xf - 1, zf), u)
        val x2 = lerp(grad(ab, xf, zf - 1), grad(bb, xf - 1, zf - 1), u)
        
        return lerp(x1, x2, v)
    }
    
    /**
     * Generate 3D Perlin noise value
     * @return value between -1.0 and 1.0
     */
    fun noise(x: Float, y: Float, z: Float): Float {
        // Find unit cube containing point
        val X = floor(x).toInt() and 255
        val Y = floor(y).toInt() and 255
        val Z = floor(z).toInt() and 255
        
        // Find relative position in cube
        val xf = x - floor(x)
        val yf = y - floor(y)
        val zf = z - floor(z)
        
        // Fade curves
        val u = fade(xf)
        val v = fade(yf)
        val w = fade(zf)
        
        // Hash coordinates of cube corners
        val aaa = permutation[permutation[permutation[X] + Y] + Z]
        val aba = permutation[permutation[permutation[X] + Y + 1] + Z]
        val aab = permutation[permutation[permutation[X] + Y] + Z + 1]
        val abb = permutation[permutation[permutation[X] + Y + 1] + Z + 1]
        val baa = permutation[permutation[permutation[X + 1] + Y] + Z]
        val bba = permutation[permutation[permutation[X + 1] + Y + 1] + Z]
        val bab = permutation[permutation[permutation[X + 1] + Y] + Z + 1]
        val bbb = permutation[permutation[permutation[X + 1] + Y + 1] + Z + 1]
        
        // Blend results from corners
        val x1 = lerp(
            lerp(grad(aaa, xf, yf, zf), grad(baa, xf - 1, yf, zf), u),
            lerp(grad(aba, xf, yf - 1, zf), grad(bba, xf - 1, yf - 1, zf), u),
            v
        )
        
        val x2 = lerp(
            lerp(grad(aab, xf, yf, zf - 1), grad(bab, xf - 1, yf, zf - 1), u),
            lerp(grad(abb, xf, yf - 1, zf - 1), grad(bbb, xf - 1, yf - 1, zf - 1), u),
            v
        )
        
        return lerp(x1, x2, w)
    }
    
    /**
     * Octave noise (fractal Brownian motion)
     * @param octaves số lượng layers
     * @param persistence amplitude multiplier cho mỗi octave
     */
    fun octaveNoise(x: Float, z: Float, octaves: Int = 4, persistence: Float = 0.5f): Float {
        var total = 0f
        var frequency = 1f
        var amplitude = 1f
        var maxValue = 0f
        
        for (i in 0 until octaves) {
            total += noise(x * frequency, z * frequency) * amplitude
            
            maxValue += amplitude
            amplitude *= persistence
            frequency *= 2f
        }
        
        return total / maxValue
    }
    
    /**
     * Fade function (smoothstep)
     */
    private fun fade(t: Float): Float {
        return t * t * t * (t * (t * 6f - 15f) + 10f)
    }
    
    /**
     * Linear interpolation
     */
    private fun lerp(a: Float, b: Float, t: Float): Float {
        return a + t * (b - a)
    }
    
    /**
     * Gradient function for 2D
     */
    private fun grad(hash: Int, x: Float, z: Float): Float {
        return when (hash and 3) {
            0 -> x + z
            1 -> -x + z
            2 -> x - z
            3 -> -x - z
            else -> 0f
        }
    }
    
    /**
     * Gradient function for 3D
     */
    private fun grad(hash: Int, x: Float, y: Float, z: Float): Float {
        val h = hash and 15
        val u = if (h < 8) x else y
        val v = if (h < 4) y else if (h == 12 || h == 14) x else z
        return (if ((h and 1) == 0) u else -u) + (if ((h and 2) == 0) v else -v)
    }
}
