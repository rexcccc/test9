# Indo's Mod // indominrex (Fabric 1.21)

Clean, rebuilt client-side Fabric mod for DonutSMP streamers featuring dynamic theme switching (**Monochrome / Starmod / Tikomod**), configurable payment alerts (outgoing cutscenes permanently disabled), resizable HUD overlays, and an in-game menu opened with **Right Shift**.

## What Was Fixed in v3
- Aligned all package paths, asset namespaces (`assets/indos_mod`), and `fabric.mod.json` entrypoints under `indos_mod`
- Added a null-check (`client.player != null`) before opening the menu screen so pressing the hotkey on menus won't crash
- Added a **Switch Theme** button inside `IndosModScreen` so you can cycle between **Monochrome**, **Starmod**, and **Tikomod** directly in-game
- Added `gradle.properties` and UTF-8 resource processing in `build.gradle` for reliable GitHub Actions builds

## Controls
- **Right Shift**: Open Indo's Mod Menu (configurable under **Options → Controls → Key Binds → Indo's Mod // indominrex**)
