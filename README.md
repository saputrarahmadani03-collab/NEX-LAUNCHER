# NEX Launcher — Android starter project

This is the first Android app shell for the NEX Launcher concept (dark interface with blue/purple neon accents).

## Important limitation
This project is **not yet a playable Minecraft Java launcher**. It contains the launcher interface only. It does not bundle Minecraft, a Java runtime, game assets, or an account-authentication flow. The PLAY button explains this rather than pretending the game can launch.

To make it genuinely playable, the next engineering work is to integrate a compatible Android Java game runtime/renderer, implement Microsoft authentication using the supported official flow, and obtain the user's own licensed Minecraft Java game files. Do not distribute Mojang/Microsoft game files or authentication tokens inside the APK.

## Build the Android app
1. Install Android Studio.
2. Open this folder (`NEX_Launcher_Android_Project`) as an existing project.
3. Let Gradle sync. Use JDK 17.
4. Select **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
5. Android Studio will show the generated APK location.

Minimum Android version: Android 8.0 (API 26). Compile/target SDK: 35.

## Device note
For a phone with 4 GB RAM, start with 1024 MB allocated to the game once a compatible runtime is integrated. Actual performance depends on the device chipset, GPU drivers, Android version, and Minecraft version.
