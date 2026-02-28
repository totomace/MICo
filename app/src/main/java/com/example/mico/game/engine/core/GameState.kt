package com.example.mico.game.engine.core

/**
 * Game State enum
 * Các trạng thái của game
 */
enum class GameState {
    /**
     * Đang load resources
     */
    LOADING,
    
    /**
     * Đang chơi game
     */
    PLAYING,
    
    /**
     * Game bị pause
     */
    PAUSED,
    
    /**
     * Menu chính
     */
    MENU,
    
    /**
     * Inventory screen
     */
    INVENTORY,
    
    /**
     * Đang shutdown
     */
    SHUTDOWN
}
