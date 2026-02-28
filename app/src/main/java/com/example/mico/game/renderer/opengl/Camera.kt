package com.example.mico.game.renderer.opengl

import com.example.mico.util.math.Matrix4
import com.example.mico.util.math.Vector3
import kotlin.math.cos
import kotlin.math.sin

/**
 * 3D Camera cho game.
 * Hỗ trợ first-person và third-person views.
 */
class Camera(
    var position: Vector3 = Vector3(0f, 70f, 0f),
    var rotation: Vector3 = Vector3(0f, 0f, 0f) // pitch, yaw, roll
) {
    
    // Projection settings
    var fov: Float = 70f
    var aspectRatio: Float = 1.777f // 16:9
    var nearPlane: Float = 0.1f
    var farPlane: Float = 1000f
    
    // Matrices (cached)
    val viewMatrix = Matrix4()
    val projectionMatrix = Matrix4()
    private val viewProjectionMatrix = Matrix4()
    private var viewDirty = true
    private var projectionDirty = true
    
    /**
     * Get combined view-projection matrix
     */
    fun getViewProjectionMatrix(): Matrix4 {
        if (viewDirty) {
            updateViewMatrix()
            viewDirty = false
        }
        if (projectionDirty) {
            updateProjectionMatrix()
            projectionDirty = false
        }
        
        // Copy projection and multiply with view
        for (i in 0 until 16) {
            viewProjectionMatrix.data[i] = projectionMatrix.data[i]
        }
        viewProjectionMatrix.multiply(viewMatrix)
        
        return viewProjectionMatrix
    }
    
    /**
     * Update view matrix from position and rotation
     */
    fun updateViewMatrix() {
        // Calculate direction vectors
        val forward = getForwardDirection()
        val target = position + forward
        val up = Vector3.UP
        
        // Create look-at matrix
        val result = Matrix4.lookAt(position, target, up)
        
        // Copy to viewMatrix
        for (i in 0 until 16) {
            viewMatrix.data[i] = result.data[i]
        }
    }
    
    /**
     * Update projection matrix
     */
    private fun updateProjectionMatrix() {
        val result = Matrix4.perspective(fov, aspectRatio, nearPlane, farPlane)
        
        for (i in 0 until 16) {
            projectionMatrix.data[i] = result.data[i]
        }
    }
    
    /**
     * Set position
     */
    fun setPosition(x: Float, y: Float, z: Float) {
        position.set(x, y, z)
        viewDirty = true
    }
    
    /**
     * Set rotation (pitch, yaw, roll in degrees)
     */
    fun setRotation(pitch: Float, yaw: Float, roll: Float = 0f) {
        rotation.set(pitch, yaw, roll)
        viewDirty = true
    }
    
    /**
     * Move camera by offset
     */
    fun move(offset: Vector3) {
        position.x += offset.x
        position.y += offset.y
        position.z += offset.z
        viewDirty = true
    }
    
    /**
     * Rotate camera by offset (degrees)
     */
    fun rotate(pitchDelta: Float, yawDelta: Float, rollDelta: Float = 0f) {
        rotation.x += pitchDelta
        rotation.y += yawDelta
        rotation.z += rollDelta
        
        // Clamp pitch để không bị flip
        rotation.x = rotation.x.coerceIn(-89f, 89f)
        
        viewDirty = true
    }
    
    /**
     * Update aspect ratio
     */
    fun setAspectRatio(width: Int, height: Int) {
        aspectRatio = width.toFloat() / height.toFloat()
        projectionDirty = true
    }
    
    /**
     * Get forward direction vector
     */
    fun getForwardDirection(): Vector3 {
        val yawRad = Math.toRadians(rotation.y.toDouble()).toFloat()
        val pitchRad = Math.toRadians(rotation.x.toDouble()).toFloat()
        
        return Vector3(
            -sin(yawRad) * cos(pitchRad),
            sin(pitchRad),
            -cos(yawRad) * cos(pitchRad)
        ).normalize()
    }
    
    /**
     * Get right direction vector
     */
    fun getRightDirection(): Vector3 {
        val yawRad = Math.toRadians(rotation.y.toDouble()).toFloat()
        
        return Vector3(
            cos(yawRad),
            0f,
            -sin(yawRad)
        ).normalize()
    }
    
    /**
     * Get up direction vector
     */
    fun getUpDirection(): Vector3 {
        return getForwardDirection().cross(getRightDirection()).normalize()
    }
    
    /**
     * Move camera forward/backward
     */
    fun moveForward(distance: Float) {
        val forward = getForwardDirection()
        position.x += forward.x * distance
        position.y += forward.y * distance
        position.z += forward.z * distance
        viewDirty = true
    }
    
    /**
     * Move camera left/right
     */
    fun strafe(distance: Float) {
        val right = getRightDirection()
        position.x += right.x * distance
        position.y += right.y * distance
        position.z += right.z * distance
        viewDirty = true
    }
    
    /**
     * Move camera up/down
     */
    fun moveUp(distance: Float) {
        position.y += distance
        viewDirty = true
    }
    
    /**
     * Reset camera
     */
    fun reset() {
        position = Vector3(0f, 70f, 0f)
        rotation = Vector3(0f, 0f, 0f)
        viewDirty = true
    }
}
