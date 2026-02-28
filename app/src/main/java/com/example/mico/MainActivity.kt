package com.example.mico

import android.app.ActivityManager
import android.content.Context
import android.opengl.GLSurfaceView
import android.os.Bundle
import android.util.Log
import android.view.WindowManager
import androidx.activity.ComponentActivity
import com.example.mico.game.engine.core.GameEngine
import com.example.mico.game.renderer.opengl.GLRenderer
// import dagger.hilt.android.AndroidEntryPoint
// import javax.inject.Inject

// @AndroidEntryPoint  // Temporarily disabled
class MainActivity : ComponentActivity() {
    
    // @Inject  // Temporarily disabled
    private val gameEngine = GameEngine(this)
    
    private lateinit var glSurfaceView: GLSurfaceView
    private lateinit var renderer: GLRenderer
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Keep screen on
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        
        // Check OpenGL ES 3.0 support
        if (!checkOpenGLES30Support()) {
            Log.e(TAG, "OpenGL ES 3.0 not supported!")
            finish()
            return
        }
        
        // Initialize game engine
        gameEngine.initialize()
        gameEngine.start()
        
        // Create GLSurfaceView
        glSurfaceView = GLSurfaceView(this).apply {
            // Set OpenGL ES 3.0 context
            setEGLContextClientVersion(3)
            
            // Create renderer
            renderer = GLRenderer(this@MainActivity, gameEngine)
            setRenderer(renderer)
            
            // Render continuously (for game loop)
            renderMode = GLSurfaceView.RENDERMODE_CONTINUOUSLY
        }
        
        setContentView(glSurfaceView)
        
        Log.i(TAG, "MainActivity created with OpenGL ES 3.0")
    }
    
    override fun onResume() {
        super.onResume()
        glSurfaceView.onResume()
        gameEngine.resume()
    }
    
    override fun onPause() {
        super.onPause()
        glSurfaceView.onPause()
        gameEngine.pause()
    }
    
    override fun onDestroy() {
        super.onDestroy()
        renderer.cleanup()
        gameEngine.stop()
    }
    
    /**
     * Check if device supports OpenGL ES 3.0
     */
    private fun checkOpenGLES30Support(): Boolean {
        val activityManager = getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        val configurationInfo = activityManager.deviceConfigurationInfo
        return configurationInfo.reqGlEsVersion >= 0x30000
    }
    
    companion object {
        private const val TAG = "MainActivity"
    }
}