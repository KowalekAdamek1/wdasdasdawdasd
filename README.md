# Zenith Client — Fabric 1.21.11

## Build
Requires JDK 21 and Gradle. Run:

```bash
gradle build
```

The output JAR is in `build/libs/`.

## In game
Install Fabric Loader and Fabric API for Minecraft 1.21.11, then put the built JAR in `.minecraft/mods`.
Open the menu with **Right Shift**. Click a category and click a module to toggle it.

## Current status
This is the initial project scaffold: the custom Zenith menu, category tabs, module registry and keybind are implemented.
The listed PvP modules are UI entries/placeholders; combat automation, entity ESP and other advanced behaviors are not implemented yet.
