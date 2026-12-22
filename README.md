# Gomu Gomu Awakened (Minecraft 1.15.2 Fabric)

This is an initial source project, not the finished cinematic mod yet.

## Current foundation
- Fabric 1.15.2 project layout
- Keybind registration: Y, Z, X, C, V, F
- Client-to-server skill packets
- Basic server-side damage prototype for Piston, Bazooka and Stamp
- Charge value capped at five seconds for Piston/Bazooka

## Important unfinished work
- Arm-stretch rendering and animated hand meshes
- Accurate raycast / target selection
- Rocket pull movement
- Gatling repeat loop and 2-second release continuation
- Gear 2 server-authoritative speed/attack buffs, smoke and white speed trails
- Gear 2-specific X and F behavior
- Left-click rubber punch animation and custom reach
- Multiplayer validation and balancing

The initial source is a scaffold for development. Do not treat the listed abilities as fully implemented.

## Build
Use JDK 8 and run:
- Windows: `gradlew.bat build`
- Linux/macOS: `./gradlew build`

The output JAR should appear in `build/libs/`.
