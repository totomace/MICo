package com.example.mico.game.renderer.opengl

import android.opengl.GLES30
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.IntBuffer

/**
 * Index Buffer Object (IBO/EBO) wrapper.
 * Quản lý index data trong GPU memory cho indexed drawing.
 */
class IndexBuffer(
    indices: IntArray,
    private val usage: Int = GLES30.GL_STATIC_DRAW
) {
    
    private var iboId: Int = 0
    private var indexCount: Int = indices.size
    private val buffer: IntBuffer
    
    init {
        // Create IntBuffer
        buffer = ByteBuffer.allocateDirect(indices.size * INT_SIZE)
            .order(ByteOrder.nativeOrder())
            .asIntBuffer()
        
        buffer.put(indices)
        buffer.position(0)
        
        // Generate IBO
        val ibos = IntArray(1)
        GLES30.glGenBuffers(1, ibos, 0)
        iboId = ibos[0]
        
        // Upload data to GPU
        bind()
        GLES30.glBufferData(GLES30.GL_ELEMENT_ARRAY_BUFFER, indices.size * INT_SIZE, buffer, usage)
        unbind()
    }
    
    /**
     * Bind IBO
     */
    fun bind() {
        GLES30.glBindBuffer(GLES30.GL_ELEMENT_ARRAY_BUFFER, iboId)
    }
    
    /**
     * Unbind IBO
     */
    fun unbind() {
        GLES30.glBindBuffer(GLES30.GL_ELEMENT_ARRAY_BUFFER, 0)
    }
    
    /**
     * Update buffer data
     */
    fun updateData(indices: IntArray, offset: Int = 0) {
        buffer.position(0)
        buffer.put(indices)
        buffer.position(0)
        
        bind()
        GLES30.glBufferSubData(GLES30.GL_ELEMENT_ARRAY_BUFFER, offset * INT_SIZE, indices.size * INT_SIZE, buffer)
        unbind()
        
        indexCount = indices.size
    }
    
    /**
     * Get index count
     */
    fun getIndexCount(): Int = indexCount
    
    /**
     * Draw elements using this IBO
     */
    fun draw(mode: Int = GLES30.GL_TRIANGLES) {
        bind()
        GLES30.glDrawElements(mode, indexCount, GLES30.GL_UNSIGNED_INT, 0)
        unbind()
    }
    
    /**
     * Delete IBO
     */
    fun delete() {
        if (iboId != 0) {
            val ibos = intArrayOf(iboId)
            GLES30.glDeleteBuffers(1, ibos, 0)
            iboId = 0
        }
    }
    
    /**
     * Check if IBO is valid
     */
    fun isValid(): Boolean = iboId != 0
    
    protected fun finalize() {
        delete()
    }
    
    companion object {
        private const val INT_SIZE = 4 // 4 bytes per int
    }
}
