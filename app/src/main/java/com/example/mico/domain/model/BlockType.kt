package com.example.mico.domain.model

/**
 * Enum định nghĩa tất cả block types trong game.
 * Mỗi block type có một ID unique.
 */
enum class BlockType(val id: Int, val isTransparent: Boolean, val isSolid: Boolean) {
    AIR(0, isTransparent = true, isSolid = false),
    
    // Natural blocks
    STONE(1, isTransparent = false, isSolid = true),
    DIRT(2, isTransparent = false, isSolid = true),
    GRASS(3, isTransparent = false, isSolid = true),
    SAND(4, isTransparent = false, isSolid = true),
    GRAVEL(5, isTransparent = false, isSolid = true),
    
    // Ores
    COAL_ORE(6, isTransparent = false, isSolid = true),
    IRON_ORE(7, isTransparent = false, isSolid = true),
    GOLD_ORE(8, isTransparent = false, isSolid = true),
    DIAMOND_ORE(9, isTransparent = false, isSolid = true),
    
    // Wood
    WOOD_OAK(10, isTransparent = false, isSolid = true),
    WOOD_BIRCH(11, isTransparent = false, isSolid = true),
    WOOD_SPRUCE(12, isTransparent = false, isSolid = true),
    
    // Leaves
    LEAVES_OAK(13, isTransparent = true, isSolid = true),
    LEAVES_BIRCH(14, isTransparent = true, isSolid = true),
    LEAVES_SPRUCE(15, isTransparent = true, isSolid = true),
    
    // Liquids
    WATER(16, isTransparent = true, isSolid = false),
    LAVA(17, isTransparent = true, isSolid = false),
    
    // Plants
    GRASS_PLANT(18, isTransparent = true, isSolid = false),
    FLOWER_RED(19, isTransparent = true, isSolid = false),
    FLOWER_YELLOW(20, isTransparent = true, isSolid = false),
    
    // Building blocks
    PLANKS_OAK(21, isTransparent = false, isSolid = true),
    PLANKS_BIRCH(22, isTransparent = false, isSolid = true),
    COBBLESTONE(23, isTransparent = false, isSolid = true),
    BRICKS(24, isTransparent = false, isSolid = true),
    
    // Glass
    GLASS(25, isTransparent = true, isSolid = true),
    GLASS_PANE(26, isTransparent = true, isSolid = true),
    
    // Other
    BEDROCK(27, isTransparent = false, isSolid = true),
    SNOW(28, isTransparent = false, isSolid = true),
    ICE(29, isTransparent = true, isSolid = true),
    CLAY(30, isTransparent = false, isSolid = true);
    
    companion object {
        private val idMap = values().associateBy { it.id }
        
        /**
         * Get BlockType by ID
         */
        fun fromId(id: Int): BlockType = idMap[id] ?: AIR
        
        /**
         * Check if block ID is valid
         */
        fun isValid(id: Int): Boolean = id in 0 until values().size
    }
}
