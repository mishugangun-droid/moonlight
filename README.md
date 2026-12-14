# Moonlight Client

Client-side visual HUD and ClickGUI mod for **Minecraft 1.21.11 + Fabric**.

## Build with GitHub Actions (Android-friendly)

1. Create a GitHub repository and upload the contents of this folder (the `gradlew` file and `build.gradle` must be at the repository root).
2. Open the repository's **Actions** tab.
3. Select **Build Moonlight Client** and run it with **Run workflow**, or push a commit to start it automatically.
4. Open the completed workflow run. Under **Artifacts**, download `moonlight-client-mc-1.21.11-fabric`.
5. Extract the downloaded artifact ZIP. The remapped `moonlight-client-1.0.0.jar` is the mod file.
6. In FCL, launch the matching **Minecraft 1.21.11 / Fabric** profile and place the JAR in that profile's `mods` folder. Keep Fabric API installed too.

## Requirements

- Minecraft 1.21.11
- Fabric Loader 0.18.x or newer compatible release
- Fabric API 0.141.7+1.21.11
- Java 21 runtime

## Current features

- Right Shift opens the ClickGUI.
- HUD watermark, FPS counter, coordinates and module ArrayList.
- Basic HUD, Visual and Utility categories.

This project is a visual/UI starter implementation. It does not contain the original Celestial combat modules.
