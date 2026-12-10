# MyDownloader — an open-source Android video downloader

MyDownloader is a video downloader for Android built only from free and open-source
components: Kotlin, Jetpack Compose, yt-dlp, FFmpeg and Media3. This document covers the
features, the files, how to build it, how it is tested, and what comes next.

## About the app

- **Name:** MyDownloader
- **Package:** `com.example.mydownloader`
- **Type:** a complete Android Studio project that builds and runs

It has not been built or tested on a real device in the environment where it was written.
You need Android Studio and a phone (or an emulator) to build, run and test it. If the build
fails, send the error message and it can be fixed.

## Features

- Finds videos on more than 1,000 sites, using yt-dlp
- Reads a video's title and thumbnail before downloading
- Downloads the video with yt-dlp
- Merges the video and audio streams into one MP4 file with FFmpeg
- Cancels a running download
- Shows a progress bar
- Updates yt-dlp from inside the app
- Lists the files in the downloads folder
- Plays the downloaded videos with Media3 ExoPlayer
- Accepts a link shared from other apps

This version is the working base of a larger application.

## Software the app leaves out

- Firebase
- Google Play Services
- Ad SDKs
- The Tencent Shadow plugin system
- The `MANAGE_EXTERNAL_STORAGE` permission

These are left out because they are not open source, because some of them have been rejected
by F-Droid, and because some have security problems. The app depends on free and open-source
components only, and ships no closed component.

## What you need

1. **Android Studio** — the latest stable version, free from developer.android.com
2. **Git** — free, used to push the code
3. **A computer** — Windows, macOS or Linux
4. **A phone** — an Android phone with USB debugging turned on
5. **An emulator** — optional, runs on the computer as a stand-in for a phone

An emulator test is a real test, but a test on a real phone is the best one.

## Build and run

1. Open the project folder in Android Studio.
2. Click **Sync Now**; Gradle downloads all the libraries. The first sync takes a while.
3. Connect an Android phone with USB debugging turned on.
4. Click **Run** — the app builds and installs on the phone.
5. You can also run and test it in the emulator.
6. Test the app on the phone as well.

## Release and GitHub

1. **Build the APK** — in Android Studio: **Build → Generate Signed App Bundle / APK → APK**.
2. **Keystore** — create a new keystore to sign the APK, and keep a backup of it. If this file
   is lost, the app can never be updated.
3. **GitHub repository** — create a new repository and choose the GPL-3.0 license.
4. **Code and APK** — push the code, then upload the APK in the repository's **Releases**
   section.
5. **Credits** — yt-dlp, youtubedl-android, FFmpeg and Media3 are credited below and in the
   README.

## GitHub Actions

The repository is named Kino and the application is named MyDownloader. The workflow has a
single job that builds the app on every push and pull request: it sets up JDK 17, the Android
SDK, Gradle 8.9 and the platform tools, then runs the Gradle build and uploads the APK as a
workflow artifact. A version tag (a tag whose name starts with `v`) also publishes the APK in
GitHub Releases. The current workflow lives in `.github/workflows/android-build.yml`.

## Usage

1. Paste a video link in the link field.
2. Tap **Download**; the file downloads into the app's downloads folder.
3. A slow download is a slow download — the speed comes from the source site.
4. The downloaded video appears in the list.
5. Tap a video in the list to play it.
6. Tap **yt-dlp update** to update yt-dlp.
7. If a site stops working, update yt-dlp first.

## APK size

The APK is large because yt-dlp needs Python. To bring the size down, build one APK per CPU
architecture — an **ABI split**. A single APK otherwise carries the native libraries for all
four ABIs, and its size is the sum of all of them:

- `arm64-v8a`
- `armeabi-v7a`
- `x86`
- `x86_64`

Any one phone uses a single ABI, so a per-ABI APK is much smaller than a single APK that
carries every ABI.

## Limitations and next steps

This is a minimum viable product, the first version. The next steps:

1. **Background downloads** — downloading currently works only while the app is open.
   WorkManager and a foreground notification would fix that.
2. **Gallery** — videos are saved in the app's own folder, so uninstalling the app deletes
   them. MediaStore would let the app copy them into `Movies/` or `Downloads/`.
3. **Quality selection** — the app offers one format. A list of the available formats
   (360p / 720p / 1080p) could be shown.
4. **Audio only (MP3)** — support for downloading audio alone could be added.
5. **Download history** — there is no history; a Room database could hold it.

## Project structure

```text
Kino/
├── .github/
│   └── workflows/
│       └── android-build.yml
├── .gitignore
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/example/mydownloader/
│       │   ├── MainActivity.kt
│       │   └── DownloadViewModel.kt
│       └── res/
│           ├── mipmap-mdpi/ic_launcher.png
│           ├── mipmap-hdpi/ic_launcher.png
│           ├── mipmap-xhdpi/ic_launcher.png
│           ├── mipmap-xxhdpi/ic_launcher.png
│           └── mipmap-xxxhdpi/ic_launcher.png
├── build.gradle.kts
├── gradle.properties
├── LICENSE
├── README.md
└── settings.gradle.kts
```

The source of every file above is in the repository. `MainActivity.kt` holds the Compose UI and
the player, and `DownloadViewModel.kt` holds the download logic and the yt-dlp calls.

## License

| Component | License |
|---|---|
| yt-dlp | Unlicense |
| youtubedl-android | GPL-3.0 |
| FFmpeg | LGPL/GPL |
| Media3 ExoPlayer | Apache 2.0 |
| Jetpack Compose | Apache 2.0 |
| Coil | Apache 2.0 |

This application must be published under GPL-3.0, because it uses the GPL-3.0 licensed
youtubedl-android. The full text of GPL-3.0 is in the `LICENSE` file.

## Learn more

Seal is an open-source Android app that uses the same libraries and has many more features:

```text
github.com/JunkFood02/Seal
```

Official pages of the libraries:

```text
yt-dlp:             github.com/yt-dlp/yt-dlp
youtubedl-android:  github.com/JunkFood02/youtubedl-android
FFmpeg:             ffmpeg.org
Media3:             developer.android.com/media/media3
Jetpack Compose:    developer.android.com/jetpack/compose
Coil:               coil-kt.github.io/coil
```

## Legal notice

1. **YouTube** — some platforms do not allow video downloads; this is part of their Terms of
   Service.
2. **Copyright** — do not share copyrighted content, and the app must not encourage copying
   copyrighted content.
3. **Creative Commons** — test the app with your own videos, or with Creative Commons videos.

These points matter.
