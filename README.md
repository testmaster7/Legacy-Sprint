# Legacy Sprint · Fabric 26.3

[Download legacy-sprint-1.0.4+26.3.jar](https://github.com/testmaster7/Legacy-Sprint/releases/download/v1.0.4-mc26.3/legacy-sprint-1.0.4%2B26.3.jar) · [Discord](https://discord.gg/1989xcpvp) · [Other releases](https://github.com/testmaster7/Legacy-Sprint/releases)

Auto-sprint on join and after respawn. Press I by default to toggle it. Discord: discord.gg/1989xcpvp

I toggles automatic sprint.

## Install

Use Minecraft Java 26.3, Java 25, Fabric Loader 0.20.1 or newer and [Fabric API for 26.3](https://modrinth.com/mod/fabric-api/versions?g=26.3&l=fabric). Place the matching JAR and Fabric API in the profile's mods folder. Keep one version per mod. Rebind overlapping shortcuts under Controls.

## Build

Run `python3 build.py` with JDK 25, Python 3.10+ and curl. The script checks dependency hashes and writes the client JAR to `build/`. The Linux launch check uses Xvfb and a separate test-only entrypoint.

26.3 port by testmaster7. [Original source](https://github.com/testmaster7/Legacy-Sprint/tree/670948639297b09683d50f493b214a73a7df8025)
