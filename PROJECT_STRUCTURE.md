# Kino — project structure

```
Kino/
├── app/
│   ├── build.gradle.kts               # app module: SDK versions, dependencies
│   └── src/
│       └── main/
│           ├── AndroidManifest.xml    # permissions, activity, launcher intent
│           ├── java/
│           │   └── com/example/mydownloader/
│           │       ├── MainActivity.kt        # UI (Jetpack Compose) + entry point
│           │       └── DownloadViewModel.kt   # download state / logic
│           └── res/
│               ├── mipmap-mdpi/ic_launcher.png      (48 px)
│               ├── mipmap-hdpi/ic_launcher.png      (72 px)
│               ├── mipmap-xhdpi/ic_launcher.png     (96 px)
│               ├── mipmap-xxhdpi/ic_launcher.png    (144 px)
│               └── mipmap-xxxhdpi/ic_launcher.png   (192 px)
├── .gitignore                         # excludes build/, .gradle/, keystores
├── LICENSE                            # GPL-3.0
├── README.md                          # project documentation
├── PROJECT_STRUCTURE.md               # this file
├── build.gradle.kts                   # root build file (plugins, repositories)
├── gradle.properties                  # Gradle/JVM settings
└── settings.gradle.kts                # project name + module include
```

## Not included

- No CI workflow (`.github/workflows/`) — removed on request.
- No Gradle wrapper (`gradlew`, `gradle/wrapper/`). Android Studio adds it on first sync,
  or run `gradle wrapper --gradle-version 8.7` once.
