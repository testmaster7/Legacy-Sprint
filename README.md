# Legacy-Sprint
Legacy Sprint enables auto-sprint when you join a world or server and again when you respawn. The top-left *Sprint Toggled* label shows when it’s active. Press **I** by default to toggle it.

[discord.gg/1989xcpvp](https://discord.gg/1989xcpvp)

## Use

Install the mod and Fabric API in a Minecraft 1.21.11 Fabric instance. Press
**I** in-game to enable or disable auto-sprint. Change the binding under
**Options → Controls → Key Binds → Legacy Sprint**.

Minecraft starts sprinting whenever movement and vanilla sprint conditions
allow it. The top-left **Sprint Toggled** label indicates that auto-sprint is on.
Auto-sprint starts enabled on join and re-enables after respawn.

## Build

Use JDK 21. Run `gradlew.bat build` on Windows or `./gradlew build` on macOS
and Linux. The mod JAR goes in `build/libs`.
