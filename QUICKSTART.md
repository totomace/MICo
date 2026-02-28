# 🚀 Quick Start Guide - MICo

## Bắt Đầu Nhanh

Chào mừng bạn đến với MICo! Hướng dẫn này sẽ giúp bạn bắt đầu phát triển game Minecraft clone của mình.

## 📋 Bước 1: Kiểm Tra Dependencies

Cấu trúc dự án đã được tạo với các dependencies sau:

### ✅ Đã Cài
- ✅ Kotlin 2.0.21
- ✅ Jetpack Compose
- ✅ Hilt 2.51 (Dependency Injection)
- ✅ Room 2.6.1 (Database)
- ✅ Coroutines 1.8.0
- ✅ Serialization 1.6.3
- ✅ ViewModel Compose
- ✅ DataStore Preferences

### 📝 Sync Gradle

```bash
./gradlew build
```

Hoặc trong Android Studio: **File → Sync Project with Gradle Files**

## 📂 Bước 2: Hiểu Cấu Trúc

### Cấu Trúc Đã Tạo

```
✅ data/              - Data layer (Repository, Database)
✅ domain/            - Business logic (Use cases, Models)
✅ presentation/      - UI layer (Compose screens, ViewModels)
✅ game/              - Game engine
   ✅ engine/         - Core, Input, Audio
   ✅ renderer/       - OpenGL rendering
   ✅ world/          - World generation & chunks
   ✅ physics/        - Physics engine
   ✅ entities/       - Player & mobs
   ✅ blocks/         - Block system
   ✅ ui/             - In-game UI
✅ util/              - Math & Noise utilities
✅ di/                - Hilt modules
✅ assets/            - Game assets (textures, shaders, sounds)
```

### 📖 Documentation

- [README.md](README.md) - Tổng quan dự án
- [ARCHITECTURE.md](ARCHITECTURE.md) - Chi tiết kiến trúc
- [STRUCTURE.md](STRUCTURE.md) - Cấu trúc thư mục chi tiết

## 🎯 Bước 3: Bắt Đầu Implement

### Thứ Tự Implement Đề Xuất

#### 1️⃣ Phase 1: Core Engine (Tuần 1-2)

**a) Setup Application Class với Hilt**

```kotlin
// app/src/main/java/com/example/mico/MicoApplication.kt
@HiltAndroidApp
class MicoApplication : Application()
```

Thêm vào `AndroidManifest.xml`:
```xml
<application
    android:name=".MicoApplication"
    ...>
```

**b) Math Utilities**

Bắt đầu với:
- `util/math/Vector3.kt` - 3D vectors
- `util/math/Matrix4.kt` - Transformation matrices
- `util/math/MathUtils.kt` - Helper functions

**c) Game Loop**

```kotlin
// game/engine/core/GameLoop.kt
class GameLoop {
    private val targetFPS = 60
    private val targetDeltaTime = 1000L / targetFPS
    
    fun start() {
        var lastTime = System.currentTimeMillis()
        while (running) {
            val currentTime = System.currentTimeMillis()
            val deltaTime = (currentTime - lastTime) / 1000f
            
            update(deltaTime)
            render()
            
            lastTime = currentTime
        }
    }
    
    private fun update(deltaTime: Float) {
        // Update game state
    }
    
    private fun render() {
        // Render frame
    }
}
```

**d) OpenGL Setup**

```kotlin
// game/renderer/opengl/GLRenderer.kt
class GLRenderer : GLSurfaceView.Renderer {
    override fun onSurfaceCreated(gl: GL10?, config: EGLConfig?) {
        GLES30.glClearColor(0.53f, 0.81f, 0.92f, 1.0f) // Sky blue
        GLES30.glEnable(GLES30.GL_DEPTH_TEST)
    }
    
    override fun onSurfaceChanged(gl: GL10?, width: Int, height: Int) {
        GLES30.glViewport(0, 0, width, height)
    }
    
    override fun onDrawFrame(gl: GL10?) {
        GLES30.glClear(GLES30.GL_COLOR_BUFFER_BIT or GLES30.GL_DEPTH_BUFFER_BIT)
        // Render here
    }
}
```

#### 2️⃣ Phase 2: Block System (Tuần 3)

**a) Block Model**

```kotlin
// domain/model/Block.kt
data class Block(
    val id: Int,
    val type: BlockType,
    val position: Vector3,
    val properties: BlockProperties
)

enum class BlockType {
    AIR, STONE, DIRT, GRASS, SAND, WATER, WOOD, LEAVES, ORE
}
```

**b) Block Registry**

```kotlin
// game/blocks/registry/BlockRegistry.kt
object BlockRegistry {
    private val blocks = mutableMapOf<BlockType, BlockProperties>()
    
    fun register(type: BlockType, properties: BlockProperties) {
        blocks[type] = properties
    }
    
    fun get(type: BlockType): BlockProperties? = blocks[type]
}
```

#### 3️⃣ Phase 3: World Generation (Tuần 4-5)

**a) Perlin Noise**

```kotlin
// util/noise/PerlinNoise.kt
class PerlinNoise(private val seed: Long = System.currentTimeMillis()) {
    fun noise(x: Float, z: Float): Float {
        // Implement Perlin noise algorithm
        return 0f
    }
}
```

**b) Chunk System**

```kotlin
// domain/model/Chunk.kt
class Chunk(val x: Int, val z: Int) {
    companion object {
        const val WIDTH = 16
        const val HEIGHT = 256
        const val DEPTH = 16
    }
    
    private val blocks = Array(WIDTH * HEIGHT * DEPTH) { BlockType.AIR }
    
    fun getBlock(x: Int, y: Int, z: Int): BlockType {
        val index = x + z * WIDTH + y * WIDTH * DEPTH
        return blocks[index]
    }
    
    fun setBlock(x: Int, y: Int, z: Int, type: BlockType) {
        val index = x + z * WIDTH + y * WIDTH * DEPTH
        blocks[index] = type
    }
}
```

**c) World Generator**

```kotlin
// game/world/generator/WorldGenerator.kt
class WorldGenerator(private val perlinNoise: PerlinNoise) {
    fun generateChunk(chunkX: Int, chunkZ: Int): Chunk {
        val chunk = Chunk(chunkX, chunkZ)
        
        for (x in 0 until Chunk.WIDTH) {
            for (z in 0 until Chunk.DEPTH) {
                val worldX = chunkX * Chunk.WIDTH + x
                val worldZ = chunkZ * Chunk.DEPTH + z
                
                val height = (perlinNoise.noise(worldX * 0.01f, worldZ * 0.01f) * 32 + 64).toInt()
                
                for (y in 0 until height) {
                    chunk.setBlock(x, y, z, BlockType.STONE)
                }
                
                chunk.setBlock(x, height, z, BlockType.GRASS)
            }
        }
        
        return chunk
    }
}
```

#### 4️⃣ Phase 4: Rendering (Tuần 6-7)

**a) Camera**

```kotlin
// game/renderer/opengl/Camera.kt
class Camera {
    var position = Vector3(0f, 64f, 0f)
    var rotation = Vector3(0f, 0f, 0f)
    
    fun getViewMatrix(): Matrix4 {
        // Calculate view matrix
        return Matrix4.identity()
    }
    
    fun getProjectionMatrix(aspectRatio: Float): Matrix4 {
        return Matrix4.perspective(70f, aspectRatio, 0.1f, 1000f)
    }
}
```

**b) Shader Basic**

Create `assets/shaders/chunk_vertex.glsl`:
```glsl
#version 300 es
layout (location = 0) in vec3 aPosition;
layout (location = 1) in vec2 aTexCoord;

uniform mat4 uProjection;
uniform mat4 uView;
uniform mat4 uModel;

out vec2 vTexCoord;

void main() {
    gl_Position = uProjection * uView * uModel * vec4(aPosition, 1.0);
    vTexCoord = aTexCoord;
}
```

Create `assets/shaders/chunk_fragment.glsl`:
```glsl
#version 300 es
precision mediump float;

in vec2 vTexCoord;
out vec4 FragColor;

uniform sampler2D uTexture;

void main() {
    FragColor = texture(uTexture, vTexCoord);
}
```

#### 5️⃣ Phase 5: Player & Physics (Tuần 8-9)

**a) Player**

```kotlin
// game/entities/player/Player.kt
class Player {
    var position = Vector3(0f, 70f, 0f)
    var velocity = Vector3(0f, 0f, 0f)
    var rotation = Vector3(0f, 0f, 0f)
    
    val speed = 4.3f
    val jumpForce = 8f
    
    fun update(deltaTime: Float) {
        // Apply gravity
        velocity.y -= 9.8f * deltaTime
        
        // Update position
        position.x += velocity.x * deltaTime
        position.y += velocity.y * deltaTime
        position.z += velocity.z * deltaTime
    }
}
```

**b) Collision Detection**

```kotlin
// game/physics/collision/AABB.kt
data class AABB(
    val min: Vector3,
    val max: Vector3
) {
    fun intersects(other: AABB): Boolean {
        return (min.x <= other.max.x && max.x >= other.min.x) &&
               (min.y <= other.max.y && max.y >= other.min.y) &&
               (min.z <= other.max.z && max.z >= other.min.z)
    }
}
```

## 🎨 Bước 4: Thêm Assets

### Textures

1. Tạo block textures (16x16 PNG):
   - `assets/textures/blocks/stone.png`
   - `assets/textures/blocks/dirt.png`
   - `assets/textures/blocks/grass_top.png`
   - `assets/textures/blocks/grass_side.png`

### Shaders

Đã có template ở Phase 4 step b) ở trên.

### Sounds (Optional)

Thêm sound effects vào `assets/sounds/blocks/`

## 🧪 Bước 5: Testing

### Unit Test Example

```kotlin
// app/src/test/.../ChunkTest.kt
class ChunkTest {
    @Test
    fun `chunk should have correct dimensions`() {
        val chunk = Chunk(0, 0)
        assertEquals(16, Chunk.WIDTH)
        assertEquals(256, Chunk.HEIGHT)
    }
    
    @Test
    fun `can set and get blocks`() {
        val chunk = Chunk(0, 0)
        chunk.setBlock(0, 0, 0, BlockType.STONE)
        assertEquals(BlockType.STONE, chunk.getBlock(0, 0, 0))
    }
}
```

## 🐛 Troubleshooting

### OpenGL Errors

```kotlin
fun checkGLError(tag: String) {
    val error = GLES30.glGetError()
    if (error != GLES30.GL_NO_ERROR) {
        Log.e(tag, "OpenGL Error: $error")
    }
}
```

### Performance Issues

- Enable Proguard trong release build
- Sử dụng Android Profiler để check memory & CPU
- Kiểm tra draw calls với GPU Profiler

## 📚 Resources

### Learning Materials

- **OpenGL**: [learnopengl.com](https://learnopengl.com/)
- **Perlin Noise**: [Adrian's soapbox](http://flafla2.github.io/2014/08/09/perlinnoise.html)
- **Voxel Engine**: [0fps.net](https://0fps.net/)

### Tools

- **Texture Editor**: Aseprite, GIMP
- **3D Modeling**: Blender
- **Sound Effects**: Audacity

## 🎯 Next Steps

1. ✅ Đọc documentation (README, ARCHITECTURE, STRUCTURE)
2. 🚀 Implement Phase 1: Core Engine
3. 🎨 Thêm basic textures
4. 🌍 Implement world generation
5. 🎮 Implement player controls
6. 🏗️ Build chunk rendering
7. ⚙️ Add physics
8. 🎨 Polish UI/UX

## 💡 Tips

- **Start Small**: Implement từng feature nhỏ, test kỹ trước khi tiếp tục
- **Use Logs**: Log mọi thứ để debug dễ dàng
- **Profile Often**: Check performance thường xuyên
- **Git Commits**: Commit nhỏ và thường xuyên
- **Ask for Help**: Join Discord communities về game dev

## ✨ Motivation

> "The best way to predict the future is to implement it."
> 
> — Alan Kay

Chúc bạn coding vui vẻ! 🚀

---

**Need help?** Check [ARCHITECTURE.md](ARCHITECTURE.md) hoặc tạo issue trên GitHub.
