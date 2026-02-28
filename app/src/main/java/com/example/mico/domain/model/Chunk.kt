package com.example.mico.domain.model

/**
 * Chunk data structure.
 * Một chunk là khối 16x256x16 blocks.
 * 
 * Coordinate system:
 * - X: West (-) to East (+)
 * - Y: Bottom (0) to Top (255)
 * - Z: North (-) to South (+)
 */
class Chunk(
    val chunkX: Int,
    val chunkZ: Int
) {
    // Block data stored as 1D array for better cache performance
    private val blocks: IntArray = IntArray(TOTAL_BLOCKS) { BlockType.AIR.id }
    
    // Track if chunk needs remeshing
    var isDirty: Boolean = true
        private set
    
    // Track if chunk is fully generated
    var isGenerated: Boolean = false
    
    // Track if chunk is empty (all air)
    var isEmpty: Boolean = true
        private set
    
    /**
     * Get block at local coordinates
     */
    fun getBlock(x: Int, y: Int, z: Int): BlockType {
        if (!isValidCoord(x, y, z)) return BlockType.AIR
        
        val index = getIndex(x, y, z)
        return BlockType.fromId(blocks[index])
    }
    
    /**
     * Get block ID at local coordinates (faster than getBlock)
     */
    fun getBlockId(x: Int, y: Int, z: Int): Int {
        if (!isValidCoord(x, y, z)) return BlockType.AIR.id
        
        return blocks[getIndex(x, y, z)]
    }
    
    /**
     * Set block at local coordinates
     */
    fun setBlock(x: Int, y: Int, z: Int, type: BlockType) {
        if (!isValidCoord(x, y, z)) return
        
        val index = getIndex(x, y, z)
        val oldId = blocks[index]
        
        if (oldId != type.id) {
            blocks[index] = type.id
            isDirty = true
            
            // Update isEmpty flag
            if (type != BlockType.AIR) {
                isEmpty = false
            } else {
                checkIfEmpty()
            }
        }
    }
    
    /**
     * Set block by ID (faster)
     */
    fun setBlockId(x: Int, y: Int, z: Int, blockId: Int) {
        if (!isValidCoord(x, y, z)) return
        
        val index = getIndex(x, y, z)
        if (blocks[index] != blockId) {
            blocks[index] = blockId
            isDirty = true
            
            if (blockId != BlockType.AIR.id) {
                isEmpty = false
            } else {
                checkIfEmpty()
            }
        }
    }
    
    /**
     * Fill chunk with single block type
     */
    fun fill(type: BlockType) {
        blocks.fill(type.id)
        isDirty = true
        isEmpty = type == BlockType.AIR
    }
    
    /**
     * Clear chunk (fill with air)
     */
    fun clear() {
        fill(BlockType.AIR)
    }
    
    /**
     * Mark chunk as clean (after meshing)
     */
    fun markClean() {
        isDirty = false
    }
    
    /**
     * Force mark as dirty
     */
    fun markDirty() {
        isDirty = true
    }
    
    /**
     * Check if chunk is completely empty
     */
    private fun checkIfEmpty() {
        isEmpty = blocks.all { it == BlockType.AIR.id }
    }
    
    /**
     * Get world position of chunk origin
     */
    fun getWorldX(): Int = chunkX * WIDTH
    fun getWorldZ(): Int = chunkZ * DEPTH
    
    /**
     * Convert to chunk key for HashMap
     */
    fun getKey(): Long = getChunkKey(chunkX, chunkZ)
    
    override fun toString(): String {
        return "Chunk(x=$chunkX, z=$chunkZ, generated=$isGenerated, dirty=$isDirty, empty=$isEmpty)"
    }
    
    companion object {
        const val WIDTH = 16
        const val HEIGHT = 256
        const val DEPTH = 16
        const val TOTAL_BLOCKS = WIDTH * HEIGHT * DEPTH // 65,536 blocks
        
        /**
         * Check if local coordinates are valid
         */
        fun isValidCoord(x: Int, y: Int, z: Int): Boolean {
            return x in 0 until WIDTH && y in 0 until HEIGHT && z in 0 until DEPTH
        }
        
        /**
         * Convert 3D coordinates to 1D array index
         * Using Y-major order for better vertical access
         */
        fun getIndex(x: Int, y: Int, z: Int): Int {
            return y + z * HEIGHT + x * HEIGHT * DEPTH
        }
        
        /**
         * Create unique key for chunk position
         */
        fun getChunkKey(chunkX: Int, chunkZ: Int): Long {
            return (chunkX.toLong() shl 32) or (chunkZ.toLong() and 0xFFFFFFFFL)
        }
        
        /**
         * Extract chunk X from key
         */
        fun getChunkXFromKey(key: Long): Int = (key shr 32).toInt()
        
        /**
         * Extract chunk Z from key
         */
        fun getChunkZFromKey(key: Long): Int = key.toInt()
    }
}
