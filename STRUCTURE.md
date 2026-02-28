# 📂 Cấu Trúc Thư Mục MICo - Chi Tiết

## 📊 Tổng Quan Cấu Trúc

```
MICo/
│
├── 📱 app/                                    # Main application module
│   ├── build.gradle.kts                      # Dependencies & config
│   ├── src/
│   │   ├── main/
│   │   │   ├── AndroidManifest.xml           # App manifest
│   │   │   │
│   │   │   ├── 📁 java/com/example/mico/     # Source code
│   │   │   │   │
│   │   │   │   ├── 🎮 MainActivity.kt        # Entry point
│   │   │   │   │
│   │   │   │   ├── 💾 data/                  # DATA LAYER
│   │   │   │   │   ├── local/                # Local storage
│   │   │   │   │   │   ├── database/         # Room database
│   │   │   │   │   │   │   ├── AppDatabase.kt
│   │   │   │   │   │   │   └── WorldDatabase.kt
│   │   │   │   │   │   ├── dao/              # Data Access Objects
│   │   │   │   │   │   │   ├── WorldDao.kt
│   │   │   │   │   │   │   ├── ChunkDao.kt
│   │   │   │   │   │   │   └── PlayerDao.kt
│   │   │   │   │   │   └── entities/         # DB entities
│   │   │   │   │   │       ├── WorldEntity.kt
│   │   │   │   │   │       └── ChunkEntity.kt
│   │   │   │   │   │
│   │   │   │   │   └── repository/           # Repository implementations
│   │   │   │   │       ├── WorldRepositoryImpl.kt
│   │   │   │   │       ├── PlayerRepositoryImpl.kt
│   │   │   │   │       └── SettingsRepositoryImpl.kt
│   │   │   │   │
│   │   │   │   ├── 🏛️ domain/                # DOMAIN LAYER (Business Logic)
│   │   │   │   │   ├── model/                # Business models
│   │   │   │   │   │   ├── Block.kt          # Block model
│   │   │   │   │   │   ├── Chunk.kt          # Chunk (16x256x16 blocks)
│   │   │   │   │   │   ├── World.kt          # World model
│   │   │   │   │   │   ├── Player.kt         # Player model
│   │   │   │   │   │   ├── Entity.kt         # Base entity
│   │   │   │   │   │   ├── Inventory.kt      # Inventory model
│   │   │   │   │   │   └── BlockType.kt      # Block type enum
│   │   │   │   │   │
│   │   │   │   │   ├── usecase/              # Use cases (business operations)
│   │   │   │   │   │   ├── world/
│   │   │   │   │   │   │   ├── GenerateWorldUseCase.kt
│   │   │   │   │   │   │   ├── LoadChunkUseCase.kt
│   │   │   │   │   │   │   └── SaveWorldUseCase.kt
│   │   │   │   │   │   ├── player/
│   │   │   │   │   │   │   ├── MovePlayerUseCase.kt
│   │   │   │   │   │   │   ├── PlaceBlockUseCase.kt
│   │   │   │   │   │   │   └── BreakBlockUseCase.kt
│   │   │   │   │   │   └── game/
│   │   │   │   │   │       ├── StartGameUseCase.kt
│   │   │   │   │   │       └── PauseGameUseCase.kt
│   │   │   │   │   │
│   │   │   │   │   └── repository/           # Repository interfaces
│   │   │   │   │       ├── WorldRepository.kt
│   │   │   │   │       ├── PlayerRepository.kt
│   │   │   │   │       └── SettingsRepository.kt
│   │   │   │   │
│   │   │   │   ├── 🖼️ presentation/          # PRESENTATION LAYER (UI)
│   │   │   │   │   ├── game/                 # Game screen
│   │   │   │   │   │   ├── GameScreen.kt     # Main game UI
│   │   │   │   │   │   ├── GameViewModel.kt  # Game state management
│   │   │   │   │   │   └── GameState.kt      # UI state
│   │   │   │   │   │
│   │   │   │   │   ├── menu/                 # Main menu
│   │   │   │   │   │   ├── MenuScreen.kt     # Menu UI
│   │   │   │   │   │   ├── MenuViewModel.kt  # Menu state
│   │   │   │   │   │   ├── WorldSelectionScreen.kt
│   │   │   │   │   │   └── CreateWorldScreen.kt
│   │   │   │   │   │
│   │   │   │   │   └── settings/             # Settings
│   │   │   │   │       ├── SettingsScreen.kt
│   │   │   │   │       └── SettingsViewModel.kt
│   │   │   │   │
│   │   │   │   ├── 🎮 game/                  # GAME ENGINE
│   │   │   │   │   │
│   │   │   │   │   ├── engine/               # Core engine
│   │   │   │   │   │   ├── core/             # Game loop & lifecycle
│   │   │   │   │   │   │   ├── GameEngine.kt         # Main engine
│   │   │   │   │   │   │   ├── GameLoop.kt           # Game loop (60 FPS)
│   │   │   │   │   │   │   ├── TimeManager.kt        # Delta time
│   │   │   │   │   │   │   ├── Scene.kt              # Scene management
│   │   │   │   │   │   │   └── GameState.kt          # Game state machine
│   │   │   │   │   │   │
│   │   │   │   │   │   ├── input/            # Input handling
│   │   │   │   │   │   │   ├── InputManager.kt       # Central input hub
│   │   │   │   │   │   │   ├── TouchHandler.kt       # Touch input
│   │   │   │   │   │   │   ├── GestureDetector.kt    # Gestures (pinch, swipe)
│   │   │   │   │   │   │   └── VirtualJoystick.kt    # On-screen controls
│   │   │   │   │   │   │
│   │   │   │   │   │   └── audio/            # Audio system
│   │   │   │   │   │       ├── AudioManager.kt       # Audio management
│   │   │   │   │   │       ├── SoundPool.kt          # Sound effects
│   │   │   │   │   │       └── MusicPlayer.kt        # Background music
│   │   │   │   │   │
│   │   │   │   │   ├── renderer/             # OpenGL Renderer
│   │   │   │   │   │   ├── opengl/           # OpenGL utilities
│   │   │   │   │   │   │   ├── GLRenderer.kt         # Main renderer
│   │   │   │   │   │   │   ├── GLContext.kt          # GL context
│   │   │   │   │   │   │   ├── VertexBuffer.kt       # VBO
│   │   │   │   │   │   │   ├── IndexBuffer.kt        # IBO
│   │   │   │   │   │   │   ├── Camera.kt             # 3D camera
│   │   │   │   │   │   │   └── Frustum.kt            # Frustum culling
│   │   │   │   │   │   │
│   │   │   │   │   │   ├── shader/           # Shader programs
│   │   │   │   │   │   │   ├── ShaderProgram.kt      # Base shader
│   │   │   │   │   │   │   ├── ChunkShader.kt        # Chunk rendering
│   │   │   │   │   │   │   ├── EntityShader.kt       # Entity rendering
│   │   │   │   │   │   │   ├── SkyboxShader.kt       # Skybox
│   │   │   │   │   │   │   └── WaterShader.kt        # Water effects
│   │   │   │   │   │   │
│   │   │   │   │   │   └── texture/          # Texture system
│   │   │   │   │   │       ├── TextureAtlas.kt       # Texture atlas
│   │   │   │   │   │       ├── TextureManager.kt     # Texture loading
│   │   │   │   │   │       ├── TextureLoader.kt      # Asset loading
│   │   │   │   │   │       └── AnimatedTexture.kt    # Animated textures
│   │   │   │   │   │
│   │   │   │   │   ├── world/                # World system
│   │   │   │   │   │   ├── generator/        # World generation
│   │   │   │   │   │   │   ├── WorldGenerator.kt     # Main generator
│   │   │   │   │   │   │   ├── TerrainGenerator.kt   # Terrain (Perlin)
│   │   │   │   │   │   │   ├── CaveGenerator.kt      # Cave systems
│   │   │   │   │   │   │   ├── StructureGenerator.kt # Trees, buildings
│   │   │   │   │   │   │   └── OreGenerator.kt       # Ore distribution
│   │   │   │   │   │   │
│   │   │   │   │   │   ├── chunk/            # Chunk system
│   │   │   │   │   │   │   ├── Chunk.kt              # Chunk data
│   │   │   │   │   │   │   ├── ChunkManager.kt       # Chunk loading/unloading
│   │   │   │   │   │   │   ├── ChunkMesh.kt          # Mesh generation
│   │   │   │   │   │   │   ├── ChunkLoader.kt        # Async loading
│   │   │   │   │   │   │   ├── ChunkRenderer.kt      # Chunk rendering
│   │   │   │   │   │   │   └── GreedyMesher.kt       # Mesh optimization
│   │   │   │   │   │   │
│   │   │   │   │   │   └── biome/            # Biome system
│   │   │   │   │   │       ├── BiomeType.kt          # Biome enum
│   │   │   │   │   │       ├── BiomeGenerator.kt     # Biome selection
│   │   │   │   │   │       └── biomes/
│   │   │   │   │   │           ├── Plains.kt
│   │   │   │   │   │           ├── Forest.kt
│   │   │   │   │   │           ├── Desert.kt
│   │   │   │   │   │           ├── Mountains.kt
│   │   │   │   │   │           └── Ocean.kt
│   │   │   │   │   │
│   │   │   │   │   ├── physics/              # Physics engine
│   │   │   │   │   │   ├── collision/        # Collision detection
│   │   │   │   │   │   │   ├── AABB.kt               # Bounding boxes
│   │   │   │   │   │   │   ├── CollisionDetector.kt  # Collision checks
│   │   │   │   │   │   │   ├── RayCaster.kt          # Ray casting
│   │   │   │   │   │   │   └── CollisionResponse.kt  # Collision response
│   │   │   │   │   │   │
│   │   │   │   │   │   └── movement/         # Physics movement
│   │   │   │   │   │       ├── PhysicsEngine.kt      # Physics simulation
│   │   │   │   │   │       ├── Gravity.kt            # Gravity system
│   │   │   │   │   │       ├── Velocity.kt           # Velocity calculations
│   │   │   │   │   │       └── Friction.kt           # Friction
│   │   │   │   │   │
│   │   │   │   │   ├── entities/             # Entities
│   │   │   │   │   │   ├── player/           # Player
│   │   │   │   │   │   │   ├── Player.kt             # Player entity
│   │   │   │   │   │   │   ├── PlayerController.kt   # Player controls
│   │   │   │   │   │   │   ├── Inventory.kt          # Player inventory
│   │   │   │   │   │   │   ├── PlayerState.kt        # Player state
│   │   │   │   │   │   │   └── PlayerRenderer.kt     # Player rendering
│   │   │   │   │   │   │
│   │   │   │   │   │   └── mob/              # Mobs (NPCs)
│   │   │   │   │   │       ├── Mob.kt                # Base mob
│   │   │   │   │   │       ├── MobAI.kt              # AI behavior
│   │   │   │   │   │       ├── Pathfinding.kt        # A* pathfinding
│   │   │   │   │   │       └── mobs/
│   │   │   │   │   │           ├── Zombie.kt         # Hostile mob
│   │   │   │   │   │           ├── Skeleton.kt       # Hostile mob
│   │   │   │   │   │           ├── Cow.kt            # Passive mob
│   │   │   │   │   │           └── Chicken.kt        # Passive mob
│   │   │   │   │   │
│   │   │   │   │   ├── blocks/               # Block system
│   │   │   │   │   │   ├── registry/         # Block registry
│   │   │   │   │   │   │   ├── BlockRegistry.kt      # Block registration
│   │   │   │   │   │   │   ├── BlockProperties.kt    # Block properties
│   │   │   │   │   │   │   └── BlockState.kt         # Block state
│   │   │   │   │   │   │
│   │   │   │   │   │   └── types/            # Block types
│   │   │   │   │   │       ├── Air.kt
│   │   │   │   │   │       ├── Stone.kt
│   │   │   │   │   │       ├── Dirt.kt
│   │   │   │   │   │       ├── Grass.kt
│   │   │   │   │   │       ├── Sand.kt
│   │   │   │   │   │       ├── Water.kt
│   │   │   │   │   │       ├── Wood.kt
│   │   │   │   │   │       ├── Leaves.kt
│   │   │   │   │   │       └── Ore.kt
│   │   │   │   │   │
│   │   │   │   │   ├── ui/                   # In-game UI
│   │   │   │   │   │   ├── hud/              # HUD overlay
│   │   │   │   │   │   │   ├── HUD.kt                # Main HUD
│   │   │   │   │   │   │   ├── HealthBar.kt          # Health display
│   │   │   │   │   │   │   ├── HungerBar.kt          # Hunger bar
│   │   │   │   │   │   │   ├── Hotbar.kt             # Quick inventory
│   │   │   │   │   │   │   ├── Crosshair.kt          # Aiming crosshair
│   │   │   │   │   │   │   └── DebugOverlay.kt       # Debug info (F3)
│   │   │   │   │   │   │
│   │   │   │   │   │   └── inventory/        # Inventory UI
│   │   │   │   │   │       ├── InventoryScreen.kt    # Inventory overlay
│   │   │   │   │   │       ├── CraftingGrid.kt       # Crafting system
│   │   │   │   │   │       └── ItemSlot.kt           # Item slots
│   │   │   │   │   │
│   │   │   │   │   └── network/              # Multiplayer (future)
│   │   │   │   │       └── multiplayer/
│   │   │   │   │           ├── NetworkManager.kt
│   │   │   │   │           ├── Server.kt
│   │   │   │   │           └── Client.kt
│   │   │   │   │
│   │   │   │   ├── 🛠️ util/                  # UTILITIES
│   │   │   │   │   ├── math/                 # Math helpers
│   │   │   │   │   │   ├── Vector2.kt
│   │   │   │   │   │   ├── Vector3.kt
│   │   │   │   │   │   ├── Vector4.kt
│   │   │   │   │   │   ├── Matrix4.kt
│   │   │   │   │   │   ├── Quaternion.kt
│   │   │   │   │   │   └── MathUtils.kt
│   │   │   │   │   │
│   │   │   │   │   └── noise/                # Noise generation
│   │   │   │   │       ├── PerlinNoise.kt    # Perlin noise
│   │   │   │   │       ├── SimplexNoise.kt   # Simplex noise
│   │   │   │   │       └── NoiseGenerator.kt
│   │   │   │   │
│   │   │   │   ├── 💉 di/                    # DEPENDENCY INJECTION
│   │   │   │   │   ├── AppModule.kt          # App-level dependencies
│   │   │   │   │   ├── EngineModule.kt       # Engine dependencies
│   │   │   │   │   ├── RendererModule.kt     # Renderer dependencies
│   │   │   │   │   ├── WorldModule.kt        # World dependencies
│   │   │   │   │   └── DatabaseModule.kt     # Database dependencies
│   │   │   │   │
│   │   │   │   └── 🎨 ui/theme/
│   │   │   │       ├── Color.kt
│   │   │   │       ├── Theme.kt
│   │   │   │       └── Type.kt
│   │   │   │
│   │   │   ├── 📦 assets/                     # GAME ASSETS
│   │   │   │   ├── shaders/                  # GLSL shaders
│   │   │   │   │   ├── chunk_vertex.glsl     # Chunk vertex shader
│   │   │   │   │   ├── chunk_fragment.glsl   # Chunk fragment shader
│   │   │   │   │   ├── entity_vertex.glsl    # Entity vertex shader
│   │   │   │   │   ├── entity_fragment.glsl  # Entity fragment shader
│   │   │   │   │   ├── skybox_vertex.glsl    # Skybox vertex
│   │   │   │   │   ├── skybox_fragment.glsl  # Skybox fragment
│   │   │   │   │   ├── water_vertex.glsl     # Water vertex
│   │   │   │   │   └── water_fragment.glsl   # Water fragment
│   │   │   │   │
│   │   │   │   ├── textures/                 # Textures (16x16 px)
│   │   │   │   │   ├── blocks/               # Block textures
│   │   │   │   │   │   ├── stone.png
│   │   │   │   │   │   ├── dirt.png
│   │   │   │   │   │   ├── grass_top.png
│   │   │   │   │   │   ├── grass_side.png
│   │   │   │   │   │   ├── sand.png
│   │   │   │   │   │   ├── water.png
│   │   │   │   │   │   ├── wood.png
│   │   │   │   │   │   └── leaves.png
│   │   │   │   │   │
│   │   │   │   │   ├── entities/             # Entity textures
│   │   │   │   │   │   ├── player.png
│   │   │   │   │   │   ├── zombie.png
│   │   │   │   │   │   └── cow.png
│   │   │   │   │   │
│   │   │   │   │   └── ui/                   # UI textures
│   │   │   │   │       ├── hotbar.png
│   │   │   │   │       ├── inventory.png
│   │   │   │   │       └── crosshair.png
│   │   │   │   │
│   │   │   │   ├── models/                   # 3D models
│   │   │   │   │   ├── player.obj
│   │   │   │   │   └── zombie.obj
│   │   │   │   │
│   │   │   │   ├── sounds/                   # Sound effects
│   │   │   │   │   ├── blocks/               # Block sounds
│   │   │   │   │   │   ├── stone_break.ogg
│   │   │   │   │   │   ├── stone_place.ogg
│   │   │   │   │   │   ├── grass_break.ogg
│   │   │   │   │   │   └── walk_grass.ogg
│   │   │   │   │   │
│   │   │   │   │   ├── ambient/              # Ambient sounds
│   │   │   │   │   │   ├── cave.ogg
│   │   │   │   │   │   └── rain.ogg
│   │   │   │   │   │
│   │   │   │   │   └── music/                # Background music
│   │   │   │   │       ├── calm1.ogg
│   │   │   │   │       └── calm2.ogg
│   │   │   │   │
│   │   │   │   └── config/                   # Config files (JSON)
│   │   │   │       ├── blocks.json           # Block configurations
│   │   │   │       ├── biomes.json           # Biome settings
│   │   │   │       └── items.json            # Item definitions
│   │   │   │
│   │   │   └── res/                          # Android resources
│   │   │       ├── drawable/
│   │   │       ├── mipmap-*/
│   │   │       ├── values/
│   │   │       └── xml/
│   │   │
│   │   ├── androidTest/                      # Android tests
│   │   │   └── java/com/example/mico/
│   │   │       └── ExampleInstrumentedTest.kt
│   │   │
│   │   └── test/                             # Unit tests
│   │       └── java/com/example/mico/
│   │           └── ExampleUnitTest.kt
│   │
│   └── proguard-rules.pro
│
├── gradle/                                    # Gradle wrapper
│   ├── libs.versions.toml                    # Dependency versions
│   └── wrapper/
│
├── 📄 build.gradle.kts                        # Project build config
├── 📄 settings.gradle.kts                     # Project settings
├── 📄 gradle.properties                       # Gradle properties
├── 📄 local.properties                        # Local SDK path
├── 📄 ARCHITECTURE.md                         # Architecture documentation ✅
└── 📄 STRUCTURE.md                            # This file ✅

```

## 🎯 Các Module Chính

### 1️⃣ Data Layer
- **Mục đích**: Quản lý persistence và data sources
- **Công nghệ**: Room Database, DataStore
- **Trách nhiệm**: Lưu/load world data, player saves, settings

### 2️⃣ Domain Layer  
- **Mục đích**: Business logic thuần túy
- **Công nghệ**: Pure Kotlin
- **Trách nhiệm**: Use cases, entities, repository interfaces

### 3️⃣ Presentation Layer
- **Mục đích**: UI và user interaction
- **Công nghệ**: Jetpack Compose, MVVM
- **Trách nhiệm**: Screens, ViewModels, UI State

### 4️⃣ Game Engine
- **Mục đích**: Core game functionality
- **Công nghệ**: Custom engine, OpenGL ES
- **Components**:
  - **Core**: Game loop (60 FPS), scene management
  - **Input**: Touch, gesture handling
  - **Audio**: Sound effects, music

### 5️⃣ Renderer
- **Mục đích**: 3D graphics rendering
- **Công nghệ**: OpenGL ES 3.0+
- **Components**:
  - **OpenGL**: Context, buffers, camera
  - **Shaders**: GLSL programs
  - **Textures**: Atlas, loading, animation

### 6️⃣ World System
- **Mục đích**: World generation & management
- **Công nghệ**: Perlin/Simplex noise
- **Components**:
  - **Generator**: Terrain, caves, structures
  - **Chunk**: Loading, meshing (Greedy algorithm)
  - **Biome**: Plains, forest, desert, mountains

### 7️⃣ Physics Engine
- **Mục đích**: Physics simulation
- **Components**:
  - **Collision**: AABB, ray casting
  - **Movement**: Gravity, velocity, friction

### 8️⃣ Entities
- **Mục đích**: Game entities
- **Components**:
  - **Player**: Controls, inventory, state
  - **Mobs**: AI, pathfinding (A*)

### 9️⃣ Block System
- **Mục đích**: Block management
- **Components**:
  - **Registry**: Block types & properties
  - **Types**: Stone, dirt, grass, water, etc.

### 🔟 Game UI
- **Mục đích**: In-game overlay
- **Components**:
  - **HUD**: Health, hunger, hotbar, crosshair
  - **Inventory**: Inventory screen, crafting

## 📊 Data Flow

```
User Touch
    ↓
InputManager → ViewModel → UseCase → Repository → Local Storage
    ↓                ↓
PlayerController   UI State
    ↓                ↓
PhysicsEngine    Compose UI
    ↓
World/Entities
    ↓
Renderer (OpenGL)
    ↓
Screen (60 FPS)
```

## 🎮 Game Loop

```kotlin
while (running) {
    // 1. Input
    inputManager.poll()
    
    // 2. Update (60 FPS target)
    world.update(deltaTime)
    entities.update(deltaTime)
    physics.update(deltaTime)
    
    // 3. Render
    renderer.render(camera, world, entities)
    
    // 4. Timing
    timeManager.sync()
}
```

## 🔧 Technical Specs

| Component | Technology | Details |
|-----------|-----------|---------|
| **Language** | Kotlin 2.0.21 | Latest features |
| **Min SDK** | 26 (Android 8.0) | OpenGL ES 3.0+ |
| **Target SDK** | 36 (Android 15) | Latest Android |
| **Graphics** | OpenGL ES 3.0+ | Hardware accelerated |
| **Architecture** | Clean Architecture | Separation of concerns |
| **Pattern** | MVVM | Presentation layer |
| **DI** | Hilt | Dependency injection |
| **Async** | Coroutines + Flow | Reactive programming |
| **Database** | Room | Local persistence |
| **UI** | Jetpack Compose | Modern UI toolkit |

## 📝 Next Steps

1. ✅ Cấu trúc thư mục đã tạo
2. 📝 Implement base classes
3. 🎮 Setup OpenGL renderer
4. 🌍 Implement world generation
5. 🎨 Add textures & shaders
6. 🎮 Implement player controls
7. 🏗️ Build chunk system
8. ⚙️ Add physics engine
9. 🎨 Create UI/HUD
10. 🎵 Add audio system

## 📚 Documentation

- [ARCHITECTURE.md](ARCHITECTURE.md) - Chi tiết kiến trúc
- [README.md](README.md) - Getting started guide

---

**Created**: February 2026  
**Version**: 1.0.0
