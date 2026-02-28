package com.example.mico.game.renderer.opengl

import android.opengl.GLES30
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.FloatBuffer

/**
 * Vertex Buffer Object (VBO) wrapper.
 * Quản lý vertex data trong GPU memory.
 */
class VertexBuffer(
    vertices: FloatArray,
    private val usage: Int = GLES30.GL_STATIC_DRAW
) {
    
    private var vboId: Int = 0
    private var vertexCount: Int = vertices.size
    private val buffer: FloatBuffer
    
    init {
        // Create FloatBuffer
        buffer = ByteBuffer.allocateDirect(vertices.size * FLOAT_SIZE)
            .order(ByteOrder.nativeOrder())
            .asFloatBuffer()
        
        buffer.put(vertices)
        buffer.position(0)
        
        // Generate VBO
        val vbos = IntArray(1)
        GLES30.glGenBuffers(1, vbos, 0)
        vboId = vbos[0]
        
        // Upload data to GPU
        bind()
        GLES30.glBufferData(GLES30.GL_ARRAY_BUFFER, vertices.size * FLOAT_SIZE, buffer, usage)
        unbind()
    }
    
    /**
     * Bind VBO
     */
    fun bind() {
        GLES30.glBindBuffer(GLES30.GL_ARRAY_BUFFER, vboId)
    }
    
    /**
     * Unbind VBO
     */
    fun unbind() {
        GLES30.glBindBuffer(GLES30.GL_ARRAY_BUFFER, 0)
    }
    
    /**
     * Update buffer data
     */
    fun updateData(vertices: FloatArray, offset: Int = 0) {
        buffer.position(0)
        buffer.put(vertices)
        buffer.position(0)
        
        bind()
        GLES30.glBufferSubData(GLES30.GL_ARRAY_BUFFER, offset * FLOAT_SIZE, vertices.size * FLOAT_SIZE, buffer)
        unbind()
        
        vertexCount = vertices.size
    }
    
    /**
     * Get vertex count
     */
    fun getVertexCount(): Int = vertexCount
    
    /**
     * Delete VBO
     */
    fun delete() {
        if (vboId != 0) {
            val vbos = intArrayOf(vboId)
            GLES30.glDeleteBuffers(1, vbos, 0)
            vboId = 0
        }
    }
    
    /**
     * Check if VBO is valid
     */
    fun isValid(): Boolean = vboId != 0
    
    protected fun finalize() {
        delete()
    }
    
    companion object {
        private const val FLOAT_SIZE = 4 // 4 bytes per float
        
        /**
         * Enable vertex attribute
         */
        fun enableAttribute(index: Int, size: Int, stride: Int, offset: Int) {
            GLES30.glEnableVertexAttribArray(index)
            GLES30.glVertexAttribPointer(
                index,
                size,
                GLES30.GL_FLOAT,
                false,
                stride * FLOAT_SIZE,
                offset * FLOAT_SIZE
            )
        }
        
        /**
         * Disable vertex attribute
         */
        fun disableAttribute(index: Int) {
            GLES30.glDisableVertexAttribArray(index)
        }
    }
}
