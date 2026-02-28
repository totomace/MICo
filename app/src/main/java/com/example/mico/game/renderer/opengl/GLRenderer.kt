package com.example.mico.game.renderer.opengl

import android.content.Context
import android.opengl.GLES30
import android.opengl.GLSurfaceView
import android.util.Log
import com.example.mico.game.engine.core.GameEngine
import com.example.mico.game.renderer.shader.ShaderProgram
import com.example.mico.util.math.Matrix4
import com.example.mico.util.math.Vector3
// import javax.inject.Inject
import javax.microedition.khronos.egl.EGLConfig
import javax.microedition.khronos.opengles.GL10

/**
 * Main OpenGL ES 3.0 Renderer cho game.
 * Implements GLSurfaceView.Renderer interface.
 */
class GLRenderer(
    private val context: Context,
    private val gameEngine: GameEngine
) : GLSurfaceView.Renderer {
    
    // Camera
    val camera = Camera()
    
    // Test objects (for initial testing)
    private var testShader: ShaderProgram? = null
    private var testVBO: VertexBuffer? = null
    private var testIBO: IndexBuffer? = null
    
    // Screen dimensions
    private var screenWidth: Int = 0
    private var screenHeight: Int = 0
    
    // Background color (sky blue)
    private var clearColor = Vector3(0.53f, 0.81f, 0.92f)
    
    // Stats
    private var frameCount = 0
    private var lastFpsTime = System.currentTimeMillis()
    private var currentFps = 0
    
    /**
     * Called once when surface is created
     */
    override fun onSurfaceCreated(gl: GL10?, config: EGLConfig?) {
        Log.i(TAG, "OpenGL Surface Created")
        
        // Log OpenGL info
        logOpenGLInfo()
        
        // Set clear color (sky blue)
        GLES30.glClearColor(clearColor.x, clearColor.y, clearColor.z, 1.0f)
        
        // Enable depth testing
        GLES30.glEnable(GLES30.GL_DEPTH_TEST)
        GLES30.glDepthFunc(GLES30.GL_LEQUAL)
        
        // Enable face culling
        GLES30.glEnable(GLES30.GL_CULL_FACE)
        GLES30.glCullFace(GLES30.GL_BACK)
        GLES30.glFrontFace(GLES30.GL_CCW)
        
        // Enable blending for transparency
        GLES30.glEnable(GLES30.GL_BLEND)
        GLES30.glBlendFunc(GLES30.GL_SRC_ALPHA, GLES30.GL_ONE_MINUS_SRC_ALPHA)
        
        // Initialize test objects
        initializeTestObjects()
        
        checkGLError("onSurfaceCreated")
    }
    
    /**
     * Called when surface size changes
     */
    override fun onSurfaceChanged(gl: GL10?, width: Int, height: Int) {
        Log.i(TAG, "Surface Changed: ${width}x${height}")
        
        screenWidth = width
        screenHeight = height
        
        // Set viewport
        GLES30.glViewport(0, 0, width, height)
        
        // Update camera aspect ratio
        camera.setAspectRatio(width, height)
        
        checkGLError("onSurfaceChanged")
    }
    
    /**
     * Called every frame to render
     */
    override fun onDrawFrame(gl: GL10?) {
        // Clear buffers
        GLES30.glClear(GLES30.GL_COLOR_BUFFER_BIT or GLES30.GL_DEPTH_BUFFER_BIT)
        
        // Update FPS counter
        updateFPS()
        
        // Update game engine
        gameEngine.gameLoop.update()
        
        // Render test cube (if initialized)
        renderTestCube()
        
        // TODO: Render game world here
        
        checkGLError("onDrawFrame")
    }
    
    /**
     * Initialize test objects (colored cube)
     */
    private fun initializeTestObjects() {
        try {
            // Load test shaders from assets
            testShader = ShaderProgram()
            testShader?.loadFromAssets(
                context,
                "shaders/test_vertex.glsl",
                "shaders/test_fragment.glsl"
            )
            
            Log.i(TAG, "Test shaders loaded successfully")
        } catch (e: Exception) {
            Log.e(TAG, "Failed to load test shaders: ${e.message}")
            return
        }
        
        // Cube vertices (position + color)
        val vertices = floatArrayOf(
            // Front face (red)
            -1f, -1f,  1f,   1f, 0f, 0f,
             1f, -1f,  1f,   1f, 0f, 0f,
             1f,  1f,  1f,   1f, 0f, 0f,
            -1f,  1f,  1f,   1f, 0f, 0f,
            // Back face (green)
            -1f, -1f, -1f,   0f, 1f, 0f,
             1f, -1f, -1f,   0f, 1f, 0f,
             1f,  1f, -1f,   0f, 1f, 0f,
            -1f,  1f, -1f,   0f, 1f, 0f
        )
        
        // Cube indices
        val indices = intArrayOf(
            // Front
            0, 1, 2, 2, 3, 0,
            // Back
            4, 5, 6, 6, 7, 4,
            // Left
            0, 4, 7, 7, 3, 0,
            // Right
            1, 5, 6, 6, 2, 1,
            // Top
            3, 2, 6, 6, 7, 3,
            // Bottom
            0, 1, 5, 5, 4, 0
        )
        
        // Create buffers
        testVBO = VertexBuffer(vertices)
        val shader = testShader ?: return
        val vbo = testVBO ?: return
        val ibo = testIBO ?: return
        
        // Use shader
        shader.bind()
        
        // Setup camera position
        camera.position.set(0f, 0f, 5f)
        camera.updateViewMatrix()
        
        // Update projection matrix if needed
        val proj = camera.projectionMatrix
        val view = camera.viewMatrix
        
        // Create model matrix (rotate cube for visual effect)
        val time = System.currentTimeMillis() / 1000.0f
        val model = Matrix4()
        model.rotateY(time)
        model.rotateX(time * 0.5f)
        
        // Calculate MVP matrix
        val mvp = Matrix4()
        for (i in 0 until 16) {
            mvp.data[i] = proj.data[i]
        }
        mvp.multiply(view).multiply(model)
        
        // Set MVP uniform
        shader.setUniform("uMVP", mvp)
        
        // Bind VBO and setup attributes
        vbo.bind()
        
        // Position attribute (location 0, 3 floats)
        val stride = 6 * 4 // 6 floats per vertex, 4 bytes per float
        VertexBuffer.enableAttribute(0, 3, stride, 0)
        
        // Color attribute (location 1, 3 floats)
        VertexBuffer.enableAttribute(1, 3, stride, 3 * 4)
        
        // Draw cube
        ibo.bind()
        ibo.draw()
        
        // Cleanup
        VertexBuffer.disableAttribute(0)
        VertexBuffer.disableAttribute(1)
        vbo.unbind()
        ibo.unbind()
        Log.i(TAG, "Test objects initialized")
    }
    
    /**
     * Render test cube
     */
    private fun renderTestCube() {
        // This will be implemented when we add shaders
        // For now, just clear the screen
    }
    
    /**
     * Update FPS counter
     */
    private fun updateFPS() {
        frameCount++
        val currentTime = System.currentTimeMillis()
        
        if (currentTime - lastFpsTime >= 1000) {
            currentFps = frameCount
            frameCount = 0
            lastFpsTime = currentTime
            
            // Log FPS every second
            // Log.d(TAG, "FPS: $currentFps")
        }
    }
    
    /**
     * Get current FPS
     */
    fun getFPS(): Int = currentFps
    
    /**
     * Set clear color
     */
    fun setClearColor(r: Float, g: Float, b: Float) {
        clearColor.set(r, g, b)
        GLES30.glClearColor(r, g, b, 1.0f)
    }
    
    /**
     * Cleanup resources
     */
    fun cleanup() {
        testShader?.delete()
        testVBO?.delete()
        testIBO?.delete()
    }
    
    /**
     * Log OpenGL information
     */
    private fun logOpenGLInfo() {
        val vendor = GLES30.glGetString(GLES30.GL_VENDOR)
        val renderer = GLES30.glGetString(GLES30.GL_RENDERER)
        val version = GLES30.glGetString(GLES30.GL_VERSION)
        val glslVersion = GLES30.glGetString(GLES30.GL_SHADING_LANGUAGE_VERSION)
        
        Log.i(TAG, "OpenGL Vendor: $vendor")
        Log.i(TAG, "OpenGL Renderer: $renderer")
        Log.i(TAG, "OpenGL Version: $version")
        Log.i(TAG, "GLSL Version: $glslVersion")
        
        // Check extensions
        val maxTextureSize = IntArray(1)
        GLES30.glGetIntegerv(GLES30.GL_MAX_TEXTURE_SIZE, maxTextureSize, 0)
        Log.i(TAG, "Max Texture Size: ${maxTextureSize[0]}")
    }
    
    /**
     * Check for OpenGL errors
     */
    private fun checkGLError(tag: String) {
        var error: Int
        while (GLES30.glGetError().also { error = it } != GLES30.GL_NO_ERROR) {
            Log.e(TAG, "OpenGL Error in $tag: $error")
        }
    }
    
    companion object {
        private const val TAG = "GLRenderer"
    }
}
