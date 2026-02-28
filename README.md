# 🎮 MICo - Minecraft Clone

<div align="center">

![Android](https://img.shields.io/badge/Platform-Android-green.svg)
![Kotlin](https://img.shields.io/badge/Language-Kotlin-blue.svg)
![OpenGL](https://img.shields.io/badge/Graphics-OpenGL_ES_3.0+-red.svg)
![License](https://img.shields.io/badge/License-MIT-yellow.svg)

**Game Minecraft 3D voxel-based được xây dựng với công nghệ Android hiện đại nhất**

[Tính Năng](#-tính-năng) • [Công Nghệ](#-công-nghệ) • [Cài Đặt](#-cài-đặt) • [Kiến Trúc](#-kiến-trúc) • [Đóng Góp](#-đóng-góp)

</div>

---

## 📖 Giới Thiệu

**MICo** (Minecraft Clone) là một game 3D voxel-based giống Minecraft được phát triển hoàn toàn trên nền tảng Android bằng Kotlin. Dự án sử dụng những công nghệ và kiến trúc phần mềm tiên tiến nhất để tạo ra trải nghiệm chơi game mượt mà và hiệu suất cao.

### ✨ Tại Sao MICo?

- 🏗️ **Clean Architecture** - Kiến trúc rõ ràng, dễ maintain
- 🚀 **Modern Stack** - Kotlin, Coroutines, Jetpack Compose, Hilt
- 🎨 **OpenGL ES 3.0+** - Rendering 3D hiệu suất cao
- 🌍 **Procedural Generation** - Thế giới vô hạn với Perlin Noise
- ⚡ **Optimized** - Frustum culling, greedy meshing, chunk pooling
- 📱 **Mobile-First** - Được thiết kế tối ưu cho thiết bị di động

## 🎯 Tính Năng

### ✅ Đang Phát Triển

#### Phase 1: Core Engine
- [x] Cấu trúc dự án Clean Architecture
- [ ] OpenGL ES rendering pipeline
- [ ] Camera system (first-person & third-person)
- [ ] Touch & gesture input handling
- [ ] Game loop (60 FPS target)
- [ ] Audio system (sound effects & music)

#### Phase 2: World & Blocks  
- [ ] Block system với 50+ block types
- [ ] Chunk generation (16x256x16 blocks)
- [ ] World generation với Perlin/Simplex noise
- [ ] Greedy meshing cho chunk optimization
- [ ] Async chunk loading/unloading
- [ ] Multiple biomes (Plains, Forest, Desert, Mountains, Ocean)

#### Phase 3: Player & Physics
- [ ] Player controller (walk, sprint, jump, fly)
- [ ] AABB collision detection
- [ ] Physics engine (gravity, friction, velocity)
- [ ] Block breaking & placing
- [ ] Inventory system (36 slots)
- [ ] Survival mechanics (health, hunger)

#### Phase 4: UI & Polish
- [ ] HUD overlay (health, hunger, hotbar)
- [ ] Inventory screen với crafting
- [ ] Main menu & world selection
- [ ] Settings screen
- [ ] Day/night cycle
- [ ] Particle effects

#### Phase 5: Advanced Features
- [ ] Cave generation
- [ ] Structure generation (trees, buildings)
- [ ] Mobs với AI (Zombie, Skeleton, animals)
- [ ] A* pathfinding
- [ ] Water physics
- [ ] Multiplayer support (future)

## 🛠️ Công Nghệ

### Core Technologies
```
┌─────────────────────────────────────┐
│  Kotlin 2.0.21                      │
│  • Coroutines 1.8.0                 │
│  • Flow (Reactive Streams)          │
│  • Serialization 1.6.3              │
└─────────────────────────────────────┘
```

### Android Stack
```
┌─────────────────────────────────────┐
│  Jetpack Components                 │
│  • Compose (Modern UI)              │
│  • ViewModel (MVVM)                 │
│  • Room 2.6.1 (Database)            │
│  • Hilt 2.51 (DI)                   │
│  • DataStore 1.1.1 (Preferences)    │
└─────────────────────────────────────┘
```

### Game Engine
```
┌─────────────────────────────────────┐
│  Graphics & Physics                 │
│  • OpenGL ES 3.0+                   │
│  • Custom Rendering Engine          │
│  • GLSL Shaders                     │
│  • Perlin & Simplex Noise           │
│  • AABB Collision Detection         │
└─────────────────────────────────────┘
```

## 📦 Cài Đặt

### Yêu Cầu

- **Android Studio**: Hedgehog (2023.1.1) or newer
- **JDK**: Java 11 or newer
- **Android SDK**: API 26+ (Android 8.0+)
- **Device**: Android 8.0+ với GPU hỗ trợ OpenGL ES 3.0+

### Clone & Build

```bash
# Clone repository
git clone https://github.com/yourusername/MICo.git
cd MICo

# Sync Gradle
./gradlew build

# Run on device/emulator
./gradlew installDebug
```

### Cấu Hình

1. Mở project trong Android Studio
2. Sync Gradle files
3. Chọn device hoặc emulator
4. Run ▶️

## 🏗️ Kiến Trúc

MICo sử dụng **Clean Architecture** với 3 layers chính:

```
┌─────────────────────────────────────────────────┐
│              PRESENTATION LAYER                 │
│  • UI (Jetpack Compose)                         │
│  • ViewModels (MVVM)                            │
│  • Game Screens                                 │
└─────────────────┬───────────────────────────────┘
                  │
┌─────────────────▼───────────────────────────────┐
│               DOMAIN LAYER                      │
│  • Use Cases (Business Logic)                   │
│  • Models (Entities)                            │
│  • Repository Interfaces                        │
└─────────────────┬───────────────────────────────┘
                  │
┌─────────────────▼───────────────────────────────┐
│                DATA LAYER                       │
│  • Repository Implementations                   │
│  • Local Database (Room)                        │
│  • Data Sources                                 │
└─────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────┐
│               GAME ENGINE LAYER                 │
│  • Renderer (OpenGL ES)                         │
│  • World System (Generation & Chunks)           │
│  • Physics Engine                               │
│  • Entities & Blocks                            │
└─────────────────────────────────────────────────┘
```

### 📁 Cấu Trúc Thư Mục

```
app/src/main/java/com/example/mico/
├── data/              # Data Layer
│   ├── local/         # Database, DAO
│   └── repository/    # Repository implementations
├── domain/            # Domain Layer  
│   ├── model/         # Business entities
│   ├── usecase/       # Use cases
│   └── repository/    # Repository interfaces
├── presentation/      # Presentation Layer
│   ├── game/          # Game screen
│   ├── menu/          # Menu screens
│   └── settings/      # Settings
├── game/              # Game Engine
│   ├── engine/        # Core, Input, Audio
│   ├── renderer/      # OpenGL rendering
│   ├── world/         # World generation & chunks
│   ├── physics/       # Collision & movement
│   ├── entities/      # Player & mobs
│   ├── blocks/        # Block system
│   └── ui/            # In-game UI
├── util/              # Utilities
│   ├── math/          # Math helpers
│   └── noise/         # Noise generation
└── di/                # Dependency Injection
```

📖 **Chi tiết**: Xem [ARCHITECTURE.md](ARCHITECTURE.md) và [STRUCTURE.md](STRUCTURE.md)

## 🎮 Game Mechanics

### World Generation
```kotlin
// Perlin Noise cho terrain
val height = perlinNoise.noise(x, z) * 64 + 64

// Biome selection
val biome = biomeGenerator.getBiome(temperature, humidity)
```

### Chunk System
```
Chunk Size: 16 x 256 x 16 blocks
Render Distance: 4-16 chunks
Loading: Async (Coroutines)
Meshing: Greedy algorithm
Culling: Frustum culling
```

### Physics
```
Gravity: 9.8 m/s²
Player Speed: 4.3 m/s (walk), 5.6 m/s (sprint)
Jump Height: 1.25 blocks
Tick Rate: 20 TPS (ticks per second)
```

## 🎨 Assets

### Textures
- **Resolution**: 16x16 pixels (Minecraft style)
- **Format**: PNG
- **Atlas**: Combined texture atlas cho batch rendering

### Shaders
- **Language**: GLSL (OpenGL Shading Language)
- **Versions**: 
  - `chunk_shader` - Chunk rendering
  - `entity_shader` - Entity rendering
  - `skybox_shader` - Skybox
  - `water_shader` - Water effects

### Sounds
- **Format**: OGG Vorbis
- **Categories**: 
  - Block sounds (break, place)
  - Ambient sounds (cave, rain)
  - Background music

## 🚀 Performance

### Optimizations

1. **Greedy Meshing** - Giảm 70-90% vertex count
2. **Frustum Culling** - Chỉ render chunks trong view
3. **Chunk Pooling** - Tái sử dụng chunk objects
4. **Async Loading** - Load chunks trên background threads
5. **Texture Atlas** - Batch rendering, giảm draw calls
6. **LOD System** - Giảm detail cho distant chunks

### Target Performance
```
FPS: 60 (VSync on)
Render Distance: 8 chunks default
Chunk Generation: 10-20 chunks/second
Memory: ~200-500 MB
```

## 🧪 Testing

```bash
# Unit tests
./gradlew test

# Instrumented tests
./gradlew connectedAndroidTest

# Coverage report
./gradlew jacocoTestReport
```

## 📚 Documentation

- 📖 [ARCHITECTURE.md](ARCHITECTURE.md) - Chi tiết kiến trúc
- 📂 [STRUCTURE.md](STRUCTURE.md) - Cấu trúc thư mục chi tiết
- 🎮 [GAME_DESIGN.md](GAME_DESIGN.md) - Game design document (TODO)
- 🔧 [CONTRIBUTING.md](CONTRIBUTING.md) - Hướng dẫn đóng góp (TODO)

## 🤝 Đóng Góp

Rất hoan nghênh mọi đóng góp! Nếu bạn muốn đóng góp:

1. Fork repository
2. Tạo feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to branch (`git push origin feature/AmazingFeature`)
5. Open Pull Request

### Coding Standards
- Tuân theo [Kotlin Coding Conventions](https://kotlinlang.org/docs/coding-conventions.html)
- Viết unit tests cho mọi business logic
- Comment code ở những chỗ phức tạp
- Sử dụng meaningful names

## 📝 Roadmap

### 2026 Q1
- ✅ Project setup & architecture
- 🚧 Core engine implementation
- 🚧 OpenGL renderer
- 🎯 Basic world generation

### 2026 Q2
- 🎯 Player controls & physics
- 🎯 Block breaking/placing
- 🎯 Inventory system
- 🎯 HUD & UI

### 2026 Q3
- 🎯 Multiple biomes
- 🎯 Mobs & AI
- 🎯 Sound effects
- 🎯 Performance optimization

### 2026 Q4
- 🎯 Advanced features
- 🎯 Multiplayer support
- 🎯 Polish & bug fixes
- 🎯 Release v1.0

**Legend**: ✅ Done | 🚧 In Progress | 🎯 Planned

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

```
MIT License

Copyright (c) 2026 MICo Team

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction...
```

## 👥 Team

- **Lead Developer**: Your Name (@yourusername)
- **Contributors**: See [CONTRIBUTORS.md](CONTRIBUTORS.md)

## 📞 Contact

- **Email**: your.email@example.com
- **Discord**: [Join our server](https://discord.gg/yourserver)
- **Issues**: [GitHub Issues](https://github.com/yourusername/MICo/issues)

## 🙏 Acknowledgments

- Minecraft by Mojang Studios - Inspiration
- [Learn OpenGL](https://learnopengl.com/) - Graphics tutorials
- Android Developers - Documentation
- Kotlin Community - Best practices

---

<div align="center">

**Made with ❤️ and Kotlin**

[⬆ Back to Top](#-mico---minecraft-clone)

</div>
