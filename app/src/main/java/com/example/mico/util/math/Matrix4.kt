package com.example.mico.util.math

import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.tan

/**
 * 4x4 Matrix class cho 3D transformations.
 * Dùng cho view, projection, và model matrices trong OpenGL.
 * 
 * Matrix format (column-major, như OpenGL):
 * [m0  m4  m8   m12]
 * [m1  m5  m9   m13]
 * [m2  m6  m10  m14]
 * [m3  m7  m11  m15]
 */
class Matrix4 {
    
    // Data stored in column-major order (OpenGL format)
    val data = FloatArray(16)
    
    init {
        identity()
    }
    
    /**
     * Set to identity matrix
     */
    fun identity(): Matrix4 {
        for (i in 0 until 16) data[i] = 0f
        data[0] = 1f
        data[5] = 1f
        data[10] = 1f
        data[15] = 1f
        return this
    }
    
    /**
     * Set translation
     */
    fun setTranslation(x: Float, y: Float, z: Float): Matrix4 {
        data[12] = x
        data[13] = y
        data[14] = z
        return this
    }
    
    fun setTranslation(position: Vector3): Matrix4 = setTranslation(position.x, position.y, position.z)
    
    /**
     * Rotate around X axis (pitch)
     */
    fun rotateX(angle: Float): Matrix4 {
        val c = cos(angle)
        val s = sin(angle)
        val rotation = Matrix4()
        rotation.data[5] = c
        rotation.data[6] = s
        rotation.data[9] = -s
        rotation.data[10] = c
        return multiply(rotation)
    }
    
    /**
     * Rotate around Y axis (yaw)
     */
    fun rotateY(angle: Float): Matrix4 {
        val c = cos(angle)
        val s = sin(angle)
        val rotation = Matrix4()
        rotation.data[0] = c
        rotation.data[2] = -s
        rotation.data[8] = s
        rotation.data[10] = c
        return multiply(rotation)
    }
    
    /**
     * Rotate around Z axis (roll)
     */
    fun rotateZ(angle: Float): Matrix4 {
        val c = cos(angle)
        val s = sin(angle)
        val rotation = Matrix4()
        rotation.data[0] = c
        rotation.data[1] = s
        rotation.data[4] = -s
        rotation.data[5] = c
        return multiply(rotation)
    }
    
    /**
     * Multiply with another matrix
     */
    fun multiply(other: Matrix4): Matrix4 {
        val result = Matrix4()
        
        for (row in 0 until 4) {
            for (col in 0 until 4) {
                var sum = 0f
                for (i in 0 until 4) {
                    sum += data[row + i * 4] * other.data[i + col * 4]
                }
                result.data[row + col * 4] = sum
            }
        }
        
        // Copy result back
        System.arraycopy(result.data, 0, data, 0, 16)
        return this
    }
    
    /**
     * Transform a Vector3
     */
    fun transform(vec: Vector3): Vector3 {
        val w = data[3] * vec.x + data[7] * vec.y + data[11] * vec.z + data[15]
        
        return Vector3(
            (data[0] * vec.x + data[4] * vec.y + data[8] * vec.z + data[12]) / w,
            (data[1] * vec.x + data[5] * vec.y + data[9] * vec.z + data[13]) / w,
            (data[2] * vec.x + data[6] * vec.y + data[10] * vec.z + data[14]) / w
        )
    }
    
    /**
     * Copy this matrix
     */
    fun copy(): Matrix4 {
        val result = Matrix4()
        System.arraycopy(data, 0, result.data, 0, 16)
        return result
    }
    
    companion object {
        /**
         * Create identity matrix
         */
        fun identity(): Matrix4 = Matrix4()
        
        /**
         * Create translation matrix
         */
        fun translation(x: Float, y: Float, z: Float): Matrix4 {
            val matrix = Matrix4()
            matrix.data[12] = x
            matrix.data[13] = y
            matrix.data[14] = z
            return matrix
        }
        
        fun translation(position: Vector3): Matrix4 = translation(position.x, position.y, position.z)
        
        /**
         * Create rotation matrix around X axis
         */
        fun rotationX(angleRadians: Float): Matrix4 {
            val matrix = Matrix4()
            val c = cos(angleRadians)
            val s = sin(angleRadians)
            
            matrix.data[5] = c
            matrix.data[6] = s
            matrix.data[9] = -s
            matrix.data[10] = c
            
            return matrix
        }
        
        /**
         * Create rotation matrix around Y axis
         */
        fun rotationY(angleRadians: Float): Matrix4 {
            val matrix = Matrix4()
            val c = cos(angleRadians)
            val s = sin(angleRadians)
            
            matrix.data[0] = c
            matrix.data[2] = -s
            matrix.data[8] = s
            matrix.data[10] = c
            
            return matrix
        }
        
        /**
         * Create rotation matrix around Z axis
         */
        fun rotationZ(angleRadians: Float): Matrix4 {
            val matrix = Matrix4()
            val c = cos(angleRadians)
            val s = sin(angleRadians)
            
            matrix.data[0] = c
            matrix.data[1] = s
            matrix.data[4] = -s
            matrix.data[5] = c
            
            return matrix
        }
        
        /**
         * Create scale matrix
         */
        fun scale(x: Float, y: Float, z: Float): Matrix4 {
            val matrix = Matrix4()
            matrix.data[0] = x
            matrix.data[5] = y
            matrix.data[10] = z
            return matrix
        }
        
        fun scale(scale: Float): Matrix4 = scale(scale, scale, scale)
        
        /**
         * Create perspective projection matrix
         */
        fun perspective(fovDegrees: Float, aspectRatio: Float, near: Float, far: Float): Matrix4 {
            val matrix = Matrix4()
            val fovRadians = Math.toRadians(fovDegrees.toDouble()).toFloat()
            val f = 1f / tan(fovRadians / 2f)
            
            matrix.data[0] = f / aspectRatio
            matrix.data[5] = f
            matrix.data[10] = (far + near) / (near - far)
            matrix.data[11] = -1f
            matrix.data[14] = (2f * far * near) / (near - far)
            matrix.data[15] = 0f
            
            return matrix
        }
        
        /**
         * Create orthographic projection matrix
         */
        fun orthographic(left: Float, right: Float, bottom: Float, top: Float, near: Float, far: Float): Matrix4 {
            val matrix = Matrix4()
            
            matrix.data[0] = 2f / (right - left)
            matrix.data[5] = 2f / (top - bottom)
            matrix.data[10] = -2f / (far - near)
            matrix.data[12] = -(right + left) / (right - left)
            matrix.data[13] = -(top + bottom) / (top - bottom)
            matrix.data[14] = -(far + near) / (far - near)
            
            return matrix
        }
        
        /**
         * Create look-at view matrix
         */
        fun lookAt(eye: Vector3, target: Vector3, up: Vector3): Matrix4 {
            val zAxis = (eye - target).normalize()
            val xAxis = up.cross(zAxis).normalize()
            val yAxis = zAxis.cross(xAxis)
            
            val matrix = Matrix4()
            
            matrix.data[0] = xAxis.x
            matrix.data[4] = xAxis.y
            matrix.data[8] = xAxis.z
            matrix.data[12] = -xAxis.dot(eye)
            
            matrix.data[1] = yAxis.x
            matrix.data[5] = yAxis.y
            matrix.data[9] = yAxis.z
            matrix.data[13] = -yAxis.dot(eye)
            
            matrix.data[2] = zAxis.x
            matrix.data[6] = zAxis.y
            matrix.data[10] = zAxis.z
            matrix.data[14] = -zAxis.dot(eye)
            
            return matrix
        }
    }
}
