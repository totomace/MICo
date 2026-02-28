# MICo - Minecraft Clone Architecture

## 🎮 Tổng Quan

MICo là game 3D voxel-based (kiểu Minecraft) được xây dựng trên Android với các công nghệ hiện đại nhất:

- **Kotlin** - Ngôn ngữ chính
- **OpenGL ES 3.0+** - Rendering 3D
- **Clean Architecture** - Kiến trúc phần mềm
- **MVVM Pattern** - Presentation layer
- **Coroutines & Flow** - Async operations
- **Hilt** - Dependency Injection
- **Jetpack Compose** - UI Framework

## 📁 Cấu Trúc Dự Án

### 1. **Data Layer** (`data/`)
Quản lý dữ liệu và tương tác với nguồn dữ liệu bên ngoài.

```
data/
├── local/           # Local storage (Room Database, SharedPreferences)
│   ├── database/    # World data, player saves
│   ├── dao/         # Data Access Objects
│   └── entities/    # Database entities
└── repository/      # Repository implementations
    ├── WorldRepositoryImpl.kt
    ├── PlayerRepositoryImpl.kt
    └── SettingsRepositoryImpl.kt
```

### 2. **Domain Layer** (`domain/`)
Business logic thuần túy, không phụ thuộc vào framework.

```
domain/
├── model/           # Business entities
│   ├── Block.kt
│   ├── Chunk.kt
│   ├── World.kt
│   ├── Player.kt
│   └── Entity.kt
├── usecase/         # Use cases (business operations)
│   ├── world/
│   ├── player/
│   └── game/
└── repository/      # Repository interfaces
```

### 3. **Presentation Layer** (`presentation/`)
UI và ViewModel theo MVVM pattern.

```
presentation/
├── game/            # Main game screen
│   ├── GameViewModel.kt
│   ├── GameScreen.kt
│   └── GameState.kt
├── menu/            # Main menu
│   ├── MenuViewModel.kt
│   └── MenuScreen.kt
└── settings/        # Settings screen
    └── SettingsScreen.kt
```

### 4. **Game Engine** (`game/engine/`)
Core game engine xử lý game loop và các hệ thống cơ bản.

```
game/engine/
├── core/            # Game loop, lifecycle
│   ├── GameEngine.kt
│   ├── GameLoop.kt
│   ├── TimeManager.kt
│   └── Scene.kt
├── input/           # Input handling
│   ├── InputManager.kt
│   ├── TouchHandler.kt
│   └── GestureDetector.kt
└── audio/           # Audio system
    ├── AudioManager.kt
    └── SoundPool.kt
```

### 5. **Renderer** (`game/renderer/`)
OpenGL ES rendering pipeline.

```
game/renderer/
├── opengl/          # OpenGL context and utilities
│   ├── GLRenderer.kt
│   ├── GLContext.kt
│   ├── VertexBuffer.kt
│   ├── IndexBuffer.kt
│   └── Camera.kt
├── shader/          # Shader programs
│   ├── ShaderProgram.kt
│   ├── ChunkShader.kt
│   ├── EntityShader.kt
│   └── SkyboxShader.kt
└── texture/         # Texture management
    ├── TextureAtlas.kt
    ├── TextureManager.kt
    └── TextureLoader.kt
```

### 6. **World System** (`game/world/`)
World generation và chunk management.

```
game/world/
├── generator/       # World generation
│   ├── WorldGenerator.kt
│   ├── TerrainGenerator.kt
│   ├── CaveGenerator.kt
│   └── StructureGenerator.kt
├── chunk/           # Chunk system
│   ├── Chunk.kt
│   ├── ChunkManager.kt
│   ├── ChunkMesh.kt
│   └── ChunkLoader.kt
└── biome/           # Biomes
    ├── BiomeType.kt
    ├── BiomeGenerator.kt
    └── biomes/
        ├── Plains.kt
        ├── Forest.kt
        ├── Desert.kt
        └── Mountains.kt
```

### 7. **Physics** (`game/physics/`)
Collision detection và movement.

```
game/physics/
├── collision/       # Collision system
│   ├── AABB.kt
│   ├── CollisionDetector.kt
│   └── RayCaster.kt
└── movement/        # Physics movement
    ├── PhysicsEngine.kt
    ├── Gravity.kt
    └── Velocity.kt
```

### 8. **Entities** (`game/entities/`)
Player và các entities trong game.

```
game/entities/
├── player/          # Player entity
│   ├── Player.kt
│   ├── PlayerController.kt
│   ├── Inventory.kt
│   └── PlayerState.kt
└── mob/             # Mobs (NPCs, animals)
    ├── Mob.kt
    ├── MobAI.kt
    └── mobs/
        ├── Zombie.kt
        ├── Skeleton.kt
        └── Cow.kt
```

### 9. **Blocks** (`game/blocks/`)
Block system và block types.

```
game/blocks/
├── registry/        # Block registry
│   ├── BlockRegistry.kt
│   └── BlockProperties.kt
└── types/           # Block implementations
    ├── Air.kt
    ├── Stone.kt
    ├── Dirt.kt
    ├── Grass.kt
    ├── Wood.kt
    └── Water.kt
```

### 10. **Game UI** (`game/ui/`)
In-game UI overlay (không phải menu).

```
game/ui/
├── hud/             # Heads-up display
│   ├── HealthBar.kt
│   ├── Hotbar.kt
│   └── Crosshair.kt
└── inventory/       # Inventory UI
    ├── InventoryScreen.kt
    └── CraftingGrid.kt
```

### 11. **Network** (`game/network/`)
Multiplayer support (future).

```
game/network/
└── multiplayer/     # Multiplayer system
    ├── NetworkManager.kt
    ├── Server.kt
    └── Client.kt
```

### 12. **Utilities** (`util/`)
Helper classes và utilities.

```
util/
├── math/            # Math utilities
│   ├── Vector2.kt
│   ├── Vector3.kt
│   ├── Matrix4.kt
│   └── MathUtils.kt
└── noise/           # Noise generation (Perlin, Simplex)
    ├── PerlinNoise.kt
    └── SimplexNoise.kt
```

### 13. **Dependency Injection** (`di/`)
Hilt modules cho DI.

```
di/
├── AppModule.kt
├── EngineModule.kt
├── RendererModule.kt
└── WorldModule.kt
```

## 📦 Assets Structure

```
assets/
├── shaders/         # GLSL shader files
│   ├── chunk_vertex.glsl
│   ├── chunk_fragment.glsl
│   ├── entity_vertex.glsl
│   └── entity_fragment.glsl
├── textures/        # Texture assets
│   ├── blocks/      # Block textures (16x16)
│   ├── entities/    # Entity textures
│   └── ui/          # UI textures
├── models/          # 3D models (OBJ, FBX)
├── sounds/          # Sound effects
│   ├── blocks/      # Block breaking/placing
│   ├── ambient/     # Ambient sounds
│   └── music/       # Background music
└── config/          # Configuration files
    ├── blocks.json
    └── biomes.json
```

## 🏗️ Kiến Trúc Flow

```
User Input → ViewModel → UseCase → Repository → Data Source
     ↓           ↓
   View    ← UI State
     
Game Loop → Engine → Physics/World/Entities → Renderer → Screen
```

## 🚀 Công Nghệ Sử Dụng

### Core Technologies
- **Kotlin 1.9+**
- **Coroutines** - Async programming
- **Flow** - Reactive streams
- **OpenGL ES 3.0+** - 3D graphics

### Android Jetpack
- **Jetpack Compose** - UI
- **ViewModel** - Lifecycle aware data
- **Room** - Local database
- **Hilt** - Dependency injection

### Game Development
- **OpenGL ES Wrapper** - Custom rendering engine
- **Perlin/Simplex Noise** - World generation
- **A* Algorithm** - Pathfinding (cho mobs)
- **Frustum Culling** - Optimization
- **Greedy Meshing** - Chunk optimization

## 🎯 Key Features To Implement

### Phase 1: Core Engine ✓
- [x] Cấu trúc dự án
- [ ] OpenGL ES renderer
- [ ] Camera system
- [ ] Input handling
- [ ] Game loop

### Phase 2: World & Blocks
- [ ] Block system
- [ ] Chunk generation
- [ ] World generation (Perlin noise)
- [ ] Chunk meshing
- [ ] Chunk loading/unloading

### Phase 3: Player & Physics
- [ ] Player controller
- [ ] Collision detection
- [ ] Physics system
- [ ] Block breaking/placing

### Phase 4: UI & Polish
- [ ] HUD overlay
- [ ] Inventory system
- [ ] Menu system
- [ ] Sound effects

### Phase 5: Advanced Features
- [ ] Biomes
- [ ] Caves & structures
- [ ] Mobs & AI
- [ ] Day/night cycle
- [ ] Multiplayer (future)

## 📐 Design Patterns

1. **Singleton** - Managers (InputManager, AudioManager)
2. **Factory** - Block creation, Entity creation
3. **Observer** - Event system
4. **Object Pool** - Chunk pooling, particle systems
5. **State Pattern** - Game states, Player states
6. **Component Pattern** - Entity component system
7. **Repository Pattern** - Data access abstraction

## 🔧 Optimization Techniques

1. **Frustum Culling** - Chỉ render chunks trong view
2. **Greedy Meshing** - Giảm vertex count
3. **Chunk Pooling** - Tái sử dụng chunks
4. **Async Loading** - Load chunks trên background thread
5. **Texture Atlas** - Batch rendering
6. **LOD System** - Level of detail cho distant chunks

## 📝 Coding Conventions

- **Package naming**: lowercase, no underscores
- **Class naming**: PascalCase
- **Function naming**: camelCase
- **Constants**: UPPER_SNAKE_CASE
- **Indentation**: 4 spaces
- **Max line length**: 120 characters

## 🎮 Game Mechanics

### Block System
- 256 block types maximum
- Block properties: solid, transparent, light level
- Block states: facing direction, on/off state

### Chunk System
- Chunk size: 16x256x16 blocks
- Render distance: 4-16 chunks
- Async chunk generation

### Physics
- Gravity: 9.8 m/s²
- Player speed: 4.3 m/s (walking), 5.6 m/s (sprinting)
- Jump height: 1.25 blocks

## 📚 References

- [Learn OpenGL](https://learnopengl.com/)
- [Clean Architecture by Uncle Bob](https://blog.cleancoder.com/uncle-bob/2012/08/13/the-clean-architecture.html)
- [Minecraft Wiki](https://minecraft.fandom.com/)
- [Android Developers](https://developer.android.com/)

---

**Created**: February 2026  
**Version**: 1.0.0  
**License**: MIT
