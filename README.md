# Legacy-Sprint
A lightweight, customizable toggle sprint mod for Minecraft Fabric.

## Use

Install the mod and Fabric API in a Minecraft 1.21.11 Fabric instance. Press
**F8** in-game to enable or disable auto-sprint. Change the binding under
**Options → Controls → Key Binds → Legacy Sprint**.

Minecraft starts sprinting whenever movement and vanilla sprint conditions
allow it. The top-left **Sprint Toggled** label indicates that auto-sprint is on.
Auto-sprint starts enabled on join and re-enables after respawn.

## Build

Use JDK 21. Run `gradlew.bat build` on Windows or `./gradlew build` on macOS
and Linux. The mod JAR goes in `build/libs`.
