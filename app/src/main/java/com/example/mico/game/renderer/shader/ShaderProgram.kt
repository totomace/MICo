package com.example.mico.game.renderer.shader

import android.content.Context
import android.opengl.GLES30
import android.util.Log
import com.example.mico.util.math.Matrix4
import com.example.mico.util.math.Vector2
import com.example.mico.util.math.Vector3
import java.io.BufferedReader
import java.io.InputStreamReader

/**
 * GLSL Shader Program wrapper.
 * Quản lý vertex và fragment shaders.
 */
class ShaderProgram {
    
    private var programId: Int = 0
    private var vertexShaderId: Int = 0
    private var fragmentShaderId: Int = 0
    
    // Cache uniform locations
    private val uniformLocations = mutableMapOf<String, Int>()
    
    /**
     * Create shader program từ source code strings
     */
    fun create(vertexSource: String, fragmentSource: String): Boolean {
        // Compile vertex shader
        vertexShaderId = compileShader(GLES30.GL_VERTEX_SHADER, vertexSource)
        if (vertexShaderId == 0) {
            Log.e(TAG, "Failed to compile vertex shader")
            return false
        }
        
        // Compile fragment shader
        fragmentShaderId = compileShader(GLES30.GL_FRAGMENT_SHADER, fragmentSource)
        if (fragmentShaderId == 0) {
            Log.e(TAG, "Failed to compile fragment shader")
            GLES30.glDeleteShader(vertexShaderId)
            return false
        }
        
        // Link program
        programId = linkProgram(vertexShaderId, fragmentShaderId)
        if (programId == 0) {
            Log.e(TAG, "Failed to link shader program")
            GLES30.glDeleteShader(vertexShaderId)
            GLES30.glDeleteShader(fragmentShaderId)
            return false
        }
        
        // Delete shaders after linking (they're copied into the program)
        GLES30.glDeleteShader(vertexShaderId)
        GLES30.glDeleteShader(fragmentShaderId)
        
        return true
    }
    
    /**
     * Load shader program từ assets
     */
    fun loadFromAssets(context: Context, vertexPath: String, fragmentPath: String): Boolean {
        val vertexSource = loadShaderFile(context, vertexPath)
        val fragmentSource = loadShaderFile(context, fragmentPath)
        
        if (vertexSource.isEmpty() || fragmentSource.isEmpty()) {
            Log.e(TAG, "Failed to load shader files")
            return false
        }
        
        return create(vertexSource, fragmentSource)
    }
    
    /**
     * Compile shader
     */
    private fun compileShader(type: Int, source: String): Int {
        val shaderId = GLES30.glCreateShader(type)
        if (shaderId == 0) {
            Log.e(TAG, "Error creating shader")
            return 0
        }
        
        // Upload source and compile
        GLES30.glShaderSource(shaderId, source)
        GLES30.glCompileShader(shaderId)
        
        // Check compile status
        val status = IntArray(1)
        GLES30.glGetShaderiv(shaderId, GLES30.GL_COMPILE_STATUS, status, 0)
        
        if (status[0] == GLES30.GL_FALSE) {
            val log = GLES30.glGetShaderInfoLog(shaderId)
            Log.e(TAG, "Shader compilation failed:\n$log")
            GLES30.glDeleteShader(shaderId)
            return 0
        }
        
        return shaderId
    }
    
    /**
     * Link shader program
     */
    private fun linkProgram(vertexShader: Int, fragmentShader: Int): Int {
        val programId = GLES30.glCreateProgram()
        if (programId == 0) {
            Log.e(TAG, "Error creating program")
            return 0
        }
        
        // Attach shaders and link
        GLES30.glAttachShader(programId, vertexShader)
        GLES30.glAttachShader(programId, fragmentShader)
        GLES30.glLinkProgram(programId)
        
        // Check link status
        val status = IntArray(1)
        GLES30.glGetProgramiv(programId, GLES30.GL_LINK_STATUS, status, 0)
        
        if (status[0] == GLES30.GL_FALSE) {
            val log = GLES30.glGetProgramInfoLog(programId)
            Log.e(TAG, "Program linking failed:\n$log")
            GLES30.glDeleteProgram(programId)
            return 0
        }
        
        return programId
    }
    
    /**
     * Load shader source từ assets
     */
    private fun loadShaderFile(context: Context, path: String): String {
        return try {
            val inputStream = context.assets.open(path)
            val reader = BufferedReader(InputStreamReader(inputStream))
            val stringBuilder = StringBuilder()
            
            reader.forEachLine { line ->
                stringBuilder.append(line).append("\n")
            }
            
            reader.close()
            stringBuilder.toString()
        } catch (e: Exception) {
            Log.e(TAG, "Error loading shader file: $path", e)
            ""
        }
    }
    
    /**
     * Use/bind shader program
     */
    fun bind() {
        GLES30.glUseProgram(programId)
    }
    
    /**
     * Unbind shader program
     */
    fun unbind() {
        GLES30.glUseProgram(0)
    }
    
    /**
     * Get uniform location (cached)
     */
    private fun getUniformLocation(name: String): Int {
        return uniformLocations.getOrPut(name) {
            GLES30.glGetUniformLocation(programId, name)
        }
    }
    
    /**
     * Set uniform values
     */
    fun setUniform(name: String, value: Int) {
        GLES30.glUniform1i(getUniformLocation(name), value)
    }
    
    fun setUniform(name: String, value: Float) {
        GLES30.glUniform1f(getUniformLocation(name), value)
    }
    
    fun setUniform(name: String, value: Boolean) {
        GLES30.glUniform1i(getUniformLocation(name), if (value) 1 else 0)
    }
    
    fun setUniform(name: String, value: Vector2) {
        GLES30.glUniform2f(getUniformLocation(name), value.x, value.y)
    }
    
    fun setUniform(name: String, value: Vector3) {
        GLES30.glUniform3f(getUniformLocation(name), value.x, value.y, value.z)
    }
    
    fun setUniform(name: String, value: Matrix4) {
        GLES30.glUniformMatrix4fv(getUniformLocation(name), 1, false, value.data, 0)
    }
    
    fun setUniform(name: String, x: Float, y: Float) {
        GLES30.glUniform2f(getUniformLocation(name), x, y)
    }
    
    fun setUniform(name: String, x: Float, y: Float, z: Float) {
        GLES30.glUniform3f(getUniformLocation(name), x, y, z)
    }
    
    fun setUniform(name: String, x: Float, y: Float, z: Float, w: Float) {
        GLES30.glUniform4f(getUniformLocation(name), x, y, z, w)
    }
    
    /**
     * Delete shader program
     */
    fun delete() {
        if (programId != 0) {
            GLES30.glDeleteProgram(programId)
            programId = 0
        }
        uniformLocations.clear()
    }
    
    /**
     * Check if program is valid
     */
    fun isValid(): Boolean = programId != 0
    
    protected fun finalize() {
        delete()
    }
    
    companion object {
        private const val TAG = "ShaderProgram"
    }
}
