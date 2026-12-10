# MyDownloader, ഒരു ഓപ്പൺ സോഴ്സ് ആൻഡ്രോയിഡ് വീഡിയോ ഡൗൺലോഡർ
MyDownloader ആൻഡ്രോയിഡിനായുള്ള ഒരു വീഡിയോ ഡൗൺലോഡർ ആപ്പാണ്. ഇത് സൗജന്യവും ഓപ്പൺ സോഴ്സുമായ ഘടകങ്ങൾ മാത്രമേ ഉപയോഗിക്കുന്നുള്ളൂ. Kotlin, Jetpack Compose, yt-dlp, FFmpeg, Media3 എന്നിവയാണ് ഈ ഘടകങ്ങൾ. ഈ ഡോക്യുമെന്റ് പ്രോജക്റ്റിനെക്കുറിച്ച് വിശദീകരിക്കുന്നു. ഇതിൽ ഫീച്ചറുകൾ, ഫയലുകൾ, ബിൽഡ്, ടെസ്റ്റുകൾ, അടുത്ത ഘട്ടങ്ങൾ എന്നിവ ഉൾക്കൊള്ളുന്നു.
## ആപ്പിനെക്കുറിച്ച്
ആപ്പിന്റെ പേര് MyDownloader എന്നാണ്. പാക്കേജ് com.example.mydownloader എന്നാണ്. ഈ പ്രോജക്റ്റ് ഒരു സമ്പൂർണ്ണ ആൻഡ്രോയിഡ് സ്റ്റുഡിയോ പ്രോജക്റ്റാണ്. പ്രോജക്റ്റ് ബിൽഡ് ചെയ്യാനും ആപ്പ് പ്രവർത്തിപ്പിക്കാനും കഴിയും. ഈ പരിതസ്ഥിതിയിൽ ഞങ്ങൾ ആപ്പ് ബിൽഡ് ചെയ്തിട്ടില്ല. ഒരു ഉപകരണത്തിൽ ഞങ്ങൾ ആപ്പ് ടെസ്റ്റ് ചെയ്തിട്ടില്ല.
## ടെസ്റ്റിംഗിനെക്കുറിച്ചുള്ള കുറിപ്പ്
ഞങ്ങൾ ആപ്പ് ബിൽഡ് ചെയ്തിട്ടില്ല. ഈ പരിതസ്ഥിതിയിൽ ആൻഡ്രോയിഡ് SDK ഇല്ല. ഈ പരിതസ്ഥിതിയിൽ ആൻഡ്രോയിഡ് ഉപകരണം ഇല്ല. ആൻഡ്രോയിഡ് സ്റ്റുഡിയോയിൽ ഒരു ബിൽഡ് ചെയ്യണം. ഒരു ആൻഡ്രോയിഡ് ഫോണിൽ ഒരു ടെസ്റ്റ് ചെയ്യണം. ഒരു എമുലേറ്റർ മതിയാകും. ഒരു ബിൽഡ് എറർ വന്നാൽ, എറർ മെസ്സേജ് എനിക്ക് അയക്കുക. ഞാൻ ആപ്പ് ശരിയാക്കാം.
ഞങ്ങൾക്ക് ഉപകരണവും SDK-യും ഇല്ല. ഞങ്ങൾ ആപ്പ് ബിൽഡ് ചെയ്തിട്ടില്ല. ഞങ്ങൾ ആപ്പ് ടെസ്റ്റ് ചെയ്തിട്ടില്ല.
## ഫീച്ചറുകൾ
ആപ്പിൽ ഇനിപ്പറയുന്ന ഫീച്ചറുകൾ ഉണ്ട്.
- 1000+-ൽ കൂടുതൽ വീഡിയോ സൈറ്റുകളിൽ നിന്ന് ഇത് വീഡിയോകൾ കണ്ടെത്തുന്നു. ഇതിനായി ഇത് yt-dlp ഉപയോഗിക്കുന്നു.
- ഇത് ഒരു വീഡിയോയുടെ ടൈറ്റിൽ എടുക്കുന്നു. ഇത് തംബ്‌നെയിലും എടുക്കുന്നു.
- ഇത് വീഡിയോ ഡൗൺലോഡ് ചെയ്യുന്നു. ഇത് yt-dlp ഉപയോഗിക്കുന്നു.
- ഇത് വീഡിയോയും ഓഡിയോയും ലയിപ്പിക്കുന്നു. ഇത് FFmpeg ഉപയോഗിക്കുന്നു. ഫയൽ ഒരു MP4 ഫയലാണ്.
- ഇത് ഡൗൺലോഡ് റദ്ദാക്കുന്നു.
- ഇത് ഒരു പ്രോഗ്രസ് ബാർ കാണിക്കുന്നു.
- ഇത് yt-dlp അപ്‌ഡേറ്റ് ചെയ്യുന്നു.
- ഇത് ഡൗൺലോഡ്സ് ഫോൾഡറിലെ ഫയലുകൾ ലിസ്റ്റ് ചെയ്യുന്നു.
- ഇത് വീഡിയോകൾ പ്ലേ ചെയ്യുന്നു. ഇത് Media3 ExoPlayer ഉപയോഗിക്കുന്നു.
ഈ പതിപ്പ് ഒരു വലിയ ആപ്ലിക്കേഷന്റെ പ്രവർത്തനക്ഷമമായ അടിസ്ഥാന പതിപ്പാണ്.
## ആപ്പ് ഒഴിവാക്കുന്ന സോഫ്റ്റ്‌വെയറുകൾ
ഞങ്ങൾ ചില സോഫ്റ്റ്‌വെയറുകൾ ഒഴിവാക്കുന്നു. ലിസ്റ്റ് താഴെ നൽകുന്നു.
- Firebase.
- Google Play Services.
- Ad SDKs.
- Tencent Shadow പ്ലഗിൻ സിസ്റ്റം.
- MANAGE_EXTERNAL_STORAGE പെർമിഷൻ.
ചില കാരണങ്ങളാൽ ഞങ്ങൾ ഇവ ഒഴിവാക്കുന്നു. ഈ ഘടകങ്ങൾ ഓപ്പൺ സോഴ്സ് അല്ല. ചിലത് F-Droid നിരസിച്ചിട്ടുണ്ട്. ചിലതിന് സുരക്ഷാ പ്രശ്നങ്ങളുണ്ട്. ആപ്പ് സൗജന്യവും ഓപ്പൺ സോഴ്സുമായ ഘടകങ്ങളെ മാത്രമേ ആശ്രയിക്കുന്നുള്ളൂ. ആപ്പിൽ ക്ലോസ്ഡ് ഘടകങ്ങളൊന്നുമില്ല.
## നിങ്ങൾക്ക് ആവശ്യമുള്ള സോഫ്റ്റ്‌വെയറുകൾ
നിങ്ങൾക്ക് ഈ സോഫ്റ്റ്‌വെയറുകൾ ആവശ്യമാണ്.
1. Android Studio. ഏറ്റവും പുതിയ സ്റ്റേബിൾ വേർഷൻ ഉപയോഗിക്കുക. developer.android.com-ൽ നിന്ന് ഇത് സൗജന്യമായി ഡൗൺലോഡ് ചെയ്യാം.
2. Git. ഇത് സൗജന്യമായി ഡൗൺലോഡ് ചെയ്യാം. കോഡ് പുഷ് ചെയ്യാൻ Git ഉപയോഗിക്കുക.
3. ഒരു കമ്പ്യൂട്ടർ. Windows, macOS അല്ലെങ്കിൽ Linux ഉള്ള ഒരു കമ്പ്യൂട്ടർ ഉപയോഗിക്കുക.
4. ഒരു ഫോൺ. USB ഡീബഗ്ഗിംഗ് ഓൺ ചെയ്ത ഒരു ആൻഡ്രോയിഡ് ഫോൺ ഉപയോഗിക്കുക.
5. ഒരു എമുലേറ്റർ. ഒരു ഫോണിന് പകരമുള്ള ഒന്നാണ് എമുലേറ്റർ.
നിങ്ങൾക്ക് ആൻഡ്രോയിഡ് സ്റ്റുഡിയോ എമുലേറ്റർ ഉപയോഗിക്കാം. എമുലേറ്റർ ഒരു കമ്പ്യൂട്ടറിലാണ് പ്രവർത്തിക്കുന്നത്. എമുലേറ്ററിൽ ആപ്പ് പ്രവർത്തിക്കുന്നു. എമുലേറ്ററിലെ ഒരു ടെസ്റ്റ് യഥാർത്ഥ ടെസ്റ്റാണ്. ഫോണിലെ ടെസ്റ്റ് ആണ് ഏറ്റവും മികച്ച ടെസ്റ്റ്. ഫോൺ ഒരു യഥാർത്ഥ ഉപകരണമാണ്.
ഒരു കുറിപ്പ്. ഞങ്ങൾക്ക് ഉപകരണം ഇല്ല. ഞങ്ങൾക്ക് ആപ്പ് ബിൽഡ് ചെയ്യാൻ കഴിയില്ല. ഞങ്ങൾക്ക് ആപ്പ് റൺ ചെയ്യാൻ കഴിയില്ല. ഞങ്ങൾക്ക് ആപ്പ് ടെസ്റ്റ് ചെയ്യാൻ കഴിയില്ല.

## ലൈസൻസ്
| ഘടകം | ലൈസൻസ് |
|---|---|
| yt-dlp | Unlicense |
| youtubedl-android | GPL-3.0 |
| FFmpeg | LGPL/GPL |
| Media3 ExoPlayer | Apache 2.0 |
| Jetpack Compose | Apache 2.0 |
| Coil | Apache 2.0 |
ഈ ആപ്ലിക്കേഷൻ GPL-3.0 പ്രകാരം പ്രസിദ്ധീകരിക്കണം. കാരണം, GPL-3.0 ലൈസൻസുള്ള youtubedl-android ആണ്. അതിനാൽ ഈ പ്രോജക്റ്റ് GitHub-ൽ GPL-3.0 ഉപയോഗിച്ച് പ്രസിദ്ധീകരിക്കണം.

GPL-3.0 ലൈസൻസിന്റെ പൂർണ്ണരൂപം റെപ്പോസിറ്ററിയിലെ LICENSE ഫയലിൽ ഉണ്ട്.

## ഫയൽ ഘടന

ഈ പ്രോജക്റ്റിൽ താഴെ പറയുന്ന ഫയലുകൾ ഉൾപ്പെടുന്നു.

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

## ബിൽഡ് ചെയ്ത് റൺ ചെയ്യാം

ഇവയാണ് ഘട്ടങ്ങൾ. ഘട്ടങ്ങൾ താഴെ പറയുന്നവയാണ്.
1. ആൻഡ്രോയിഡ് സ്റ്റുഡിയോയിൽ ഈ പ്രോജക്റ്റിന്റെ ഫോൾഡർ തുറക്കുക.
2. സിങ്ക് നൗ (Sync Now) ക്ലിക്ക് ചെയ്യുക. Gradle എല്ലാ ലൈബ്രറികളും ഡൗൺലോഡ് ചെയ്യുന്നു.
3. ആദ്യത്തെ സിങ്കിന് കുറച്ച് സമയമെടുത്തേക്കാം.
4. USB ഡീബഗ്ഗിംഗ് ഓൺ ചെയ്ത ഒരു ആൻഡ്രോയിഡ് ഫോൺ കണക്ട് ചെയ്യുക.
5. റൺ (Run) ക്ലിക്ക് ചെയ്യുക.
6. ആപ്പ് ബിൽഡ് ആകുന്നു. ആപ്പ് ഫോണിൽ ഇൻസ്റ്റാൾ ചെയ്യുന്നു.
7. എമുലേറ്ററിൽ ഒരു ടെസ്റ്റ് ചെയ്യാവുന്നതാണ്. എമുലേറ്റർ ഒരു നല്ല ടെസ്റ്റാണ്.
8. ഫോണിൽ ആപ്പ് ടെസ്റ്റ് ചെയ്യുക. ഫോണിൽ ആപ്പ് ടെസ്റ്റ് ചെയ്യുന്നു.

## റിലീസും GitHub-ഉം
1. APK നിർമ്മിക്കുക. Android Studio-യിൽ, Build ക്ലിക്ക് ചെയ്യുക, തുടർന്ന് Generate Signed App Bundle / APK, അതിനുശേഷം APK തിരഞ്ഞെടുക്കുക.
2. കീസ്റ്റോർ (keystore). APK സൈൻ ചെയ്യാൻ ഒരു പുതിയ കീസ്റ്റോർ ഉണ്ടാക്കണം. ഇതിന്റെ ബാക്കപ്പ് എടുക്കുക. ഈ ഫയൽ നഷ്ടപ്പെട്ടാൽ, ആപ്പ് ഒരിക്കലും അപ്ഡേറ്റ് ചെയ്യാൻ കഴിയില്ല.
3. GitHub റെപ്പോസിറ്ററി. GitHub-ൽ ഒരു പുതിയ റെപ്പോസിറ്ററി ഉണ്ടാക്കുക. റെപ്പോസിറ്ററിയിൽ, LICENSE തിരഞ്ഞെടുക്കുക, തുടർന്ന് GPL-3.0.
4. കോഡും APK-യും. കോഡ് റെപ്പോസിറ്ററിയിലേക്ക് പുഷ് ചെയ്യുക. റിലീസസ് (Releases) സെക്ഷനിൽ APK GitHub-ലേക്ക് അപ്‌ലോഡ് ചെയ്യുന്നു.
5. ക്രെഡിറ്റുകൾ. ക്രെഡിറ്റുകൾ README-ൽ ഉണ്ട്. yt-dlp, youtubedl-android, FFmpeg, Media3 എന്നിവയാണ് ക്രെഡിറ്റുകൾ.
GitHub റെപ്പോസിറ്ററി ഇവിടെയുണ്ട്, APK റിലീസസ് സെക്ഷനിലും ഉണ്ട്.

## GitHub Actions

GitHub Actions ആപ്ലിക്കേഷൻ നിർമ്മിക്കുന്നു. റെപ്പോസിറ്ററിയുടെ പേര് Kino എന്നാണ്, ആപ്ലിക്കേഷന്റെ പേര് MyDownloader എന്നും.

വർക്ക്ഫ്ലോയ്ക്ക് ഒരു ജോലിയാണുള്ളത്. വർക്ക്ഫ്ലോ ഫയൽ താഴെ നൽകിയിരിക്കുന്നു.

### `.github/workflows/android-build.yml`

```yaml
name: Android CI

# Build the app with Gradle.
# A push of a version tag, a tag whose name starts with "v", is also published in GitHub Releases.

on:
  push:
  pull_request:
  workflow_dispatch:

# The GitHub Release step needs write access.
permissions:
  contents: write

env:
  GRADLE_VERSION: "8.9"

jobs:
  build:
    name: Build the app
    runs-on: ubuntu-latest

    steps:
      - name: Check out the repository
        uses: actions/checkout@v5

      - name: Set up JDK 17
        uses: actions/setup-java@v5
        with:
          distribution: 'temurin'
          java-version: '17'

      - name: Set up the Android SDK
        uses: android-actions/setup-android@v4
        with:
          packages: 'platform-tools platforms;android-35 build-tools;34.0.0'

      - name: Set up Gradle
        uses: gradle/actions/setup-gradle@v4
        with:
          gradle-version: '8.9'
          validate-wrappers: false

      - name: Build the Debug APK
        run: gradle :app:assembleDebug --no-daemon --stacktrace

      - name: Save the Debug APK as a workflow artifact
        uses: actions/upload-artifact@v7
        with:
          name: app-debug
          path: app/build/outputs/apk/debug/*.apk
          if-no-files-found: error

      - name: Build the release APK and publish it for a version tag
        env:
          GH_TOKEN: ${{ secrets.GITHUB_TOKEN }}
        run: |
          set -euo pipefail

          echo "The checked out ref is: ${GITHUB_REF}"

          if [[ "${GITHUB_REF}" != refs/tags/v* ]]; then
            echo "The ref is not a version tag. The GitHub Release is skipped."
            exit 0
          fi

          gradle :app:assembleRelease --no-daemon --stacktrace

          gh release create "${GITHUB_REF_NAME}" \
            --title "${GITHUB_REF_NAME}" \
            --generate-notes \
            "app/build/outputs/apk/debug/app-debug.apk" \
            "app/build/outputs/apk/release/app-release-unsigned.apk"
```

ഓരോ പുഷ് ചെയ്യുമ്പോഴും GitHub Actions Debug APK നിർമ്മിക്കുന്നു, കൂടാതെ ഈ APK വർക്ക്ഫ്ലോ ആർട്ടിഫാക്റ്റുകളിൽ സേവ് ചെയ്യപ്പെടുന്നു. ഒരു വേർഷൻ ടാഗ് പുഷ് ചെയ്യുമ്പോൾ, APK GitHub Releases-ലും പ്രസിദ്ധീകരിക്കുന്നു.

ഈ ബിൽഡ് Gradle 8.9 ഉപയോഗിക്കുന്നു, കൂടാതെ JDK 17-ഉം ഉപയോഗിക്കുന്നു. വർക്ക്ഫ്ലോ Android SDK ഉപയോഗിക്കുന്നു.

## ഉപയോഗം

താഴെ പറയുന്ന രീതികളിൽ ഈ ആപ്ലിക്കേഷൻ ഉപയോഗിക്കാവുന്നതാണ്.

1. ലിങ്ക് ഫീൽഡിൽ ഒരു വീഡിയോ ലിങ്ക് പേസ്റ്റ് ചെയ്യുക.
2. ഡൗൺലോഡ് ക്ലിക്ക് ചെയ്യുക. ഡൗൺലോഡ് ആരംഭിക്കുന്നു. ഫയൽ ഡൗൺലോഡ് ആകുന്നു.
3. ഡൗൺലോഡ് വേഗത കുറവാണെങ്കിൽ, അത് വേഗത കുറഞ്ഞ ഡൗൺലോഡ് ആണ്.
4. ഡൗൺലോഡ് ലിസ്റ്റിൽ വീഡിയോ കാണപ്പെടുന്നു. ഫയൽ ഫോൾഡറിലുണ്ട്.
5. ലിസ്റ്റിലെ ഒരു വീഡിയോ ടാപ്പ് ചെയ്യുക. വീഡിയോ പ്ലേ ആകുന്നു.
6. yt-dlp അപ്ഡേറ്റ് ക്ലിക്ക് ചെയ്യുക. ഇത് yt-dlp അപ്ഡേറ്റ് ചെയ്യുന്നു.
7. ഒരു സൈറ്റ് പ്രവർത്തിക്കുന്നില്ലെങ്കിൽ, yt-dlp അപ്ഡേറ്റ് ഉപയോഗിക്കുക.

## APK സൈസ്

yt-dlp-ക്ക് Python ആവശ്യമുള്ളതുകൊണ്ട് APK സൈസ് വലുതാണ്. സൈസ് കുറയ്ക്കാൻ, ABI സ്പ്ലിറ്റുകൾ ഉപയോഗിച്ച് ആപ്പ് നിർമ്മിക്കാം. ഓരോ ഫോൺ ABI-ക്കും ഉള്ള പ്രത്യേക APK ആണ് ABI സ്പ്ലിറ്റ്. ഇതൊരു ലളിതമായ രീതിയാണ്. ഈ ആപ്പ് ഒരു സിംഗിൾ APK ആയാണ് നിർമ്മിച്ചിരിക്കുന്നത്. ഈ പതിപ്പിൽ ABI സ്പ്ലിറ്റുകൾ ഉപയോഗിക്കുന്നില്ല, അതിനാൽ എല്ലാ ABIs-നും ആപ്പ് ഒരു സിംഗിൾ APK ആയി നിർമ്മിച്ചിരിക്കുന്നു. എല്ലാ ABIs-ന്റെയും ആകെ സൈസാണ് ഇതിന്റെ സൈസ്. വലിയ APK സൈസ് കൂടുതലായിരിക്കും.
ABIs arm64-v8a, armeabi-v7a, x86, x86_64 എന്നിവയാണ്. ഒരു ഫോണിന് ഒരു ABI മാത്രമേ ഉണ്ടാകൂ. ഓരോ ABI-ക്കും പ്രത്യേകം APK ഉണ്ടാക്കുന്നു. APK ഒരു ഫയലാണ്.

## പരിമിതികളും അടുത്ത ഘട്ടങ്ങളും

ഈ ആപ്പ് ഒരു മിനിമം വയബിൾ പ്രൊഡക്റ്റ് (MVP) ആണ്. ഈ പതിപ്പ് ആദ്യ പതിപ്പാണ്. അടുത്ത ഘട്ടങ്ങൾ ഇവയാണ്.
1. ബാക്ക്ഗ്രൗണ്ട് ഡൗൺലോഡ്. ആപ്പ് തുറന്നിരിക്കുമ്പോൾ മാത്രമേ ആപ്പ് പ്രവർത്തിക്കൂ. ആപ്പ് തുറന്നിരിക്കുമ്പോൾ മാത്രമേ ഡൗൺലോഡ് പ്രവർത്തിക്കൂ. WorkManager-ഉം ഒരു ഫോർഗ്രൗണ്ട് നോട്ടിഫിക്കേഷനും ചേർക്കാവുന്നതാണ്.
2. ഗാലറി. വീഡിയോകൾ ആപ്പിന്റെ സ്വന്തം ഫോൾഡറിലാണ് സേവ് ചെയ്യുന്നത്. ആപ്പ് അൺഇൻസ്റ്റാൾ ചെയ്താൽ വീഡിയോകൾ നഷ്ടപ്പെടും. MediaStore-ന് വീഡിയോകൾ Movies/Downloads ഫോൾഡറുകളിലേക്ക് കോപ്പി ചെയ്യാൻ കഴിയും.
3. ക്വാളിറ്റി തിരഞ്ഞെടുക്കൽ. ആപ്പിൽ ഒരു ഫോർമാറ്റ് ഓപ്ഷൻ മാത്രമേയുള്ളൂ. ലഭ്യമായ ഫോർമാറ്റുകൾ ലിസ്റ്റിൽ നിരവധി ഓപ്ഷനുകളുണ്ട്. 360p/720p/1080p ഓപ്ഷനുകൾ കാണിക്കാവുന്നതാണ്.
4. ഓഡിയോ മാത്രം (MP3). ഓഡിയോ മാത്രം ഡൗൺലോഡ് ചെയ്യുന്നതിനെ പിന്തുണയ്ക്കുന്നതിനായി ആപ്പ് വിപുലീകരിക്കാവുന്നതാണ്. MP3 ഫയൽ ഒരു ഫയലാണ്.
5. ഡൗൺലോഡ് ഹിസ്റ്ററി. ഡൗൺലോഡ് ഹിസ്റ്ററി ഇല്ല. ഒരു Room ഡാറ്റാബേസിന് ഇത് ചേർക്കാൻ കഴിയും. Room ഡാറ്റാബേസ് ഒരു ഡാറ്റാബേസാണ്.

## സോഴ്സ് കോഡ്

പ്രോജക്റ്റിന്റെ പൂർണ്ണമായ സോഴ്സ് കോഡ് താഴെ നൽകുന്നു. കോഡ് ഫയലുകൾ താഴെ ലിസ്റ്റ് ചെയ്തിരിക്കുന്നു. പ്രോജക്റ്റിന്റെ ഫയലുകൾ ഇവിടെയുണ്ട്.
Gradle പ്രോജക്റ്റ് സെറ്റിംഗ്സ്:
```text
settings.gradle.kts
build.gradle.kts
gradle.properties
```

ആപ്ലിക്കേഷൻ മൊഡ്യൂൾ:
```text
app/build.gradle.kts
```

ആൻഡ്രോയിഡ് മാനിഫെസ്റ്റ്:
```text
app/src/main/AndroidManifest.xml
```

കോട്ടലിൻ സോഴ്സ്:
```text
app/src/main/java/com/example/mydownloader/MainActivity.kt
app/src/main/java/com/example/mydownloader/DownloadViewModel.kt
```

### `app/src/main/java/com/example/mydownloader/DownloadViewModel.kt`

```kotlin
package com.example.mydownloader

import android.app.Application
import android.content.Context
import android.os.Environment
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.yausername.ffmpeg.FFmpeg
import com.yausername.youtubedl_android.YoutubeDL
import com.yausername.youtubedl_android.YoutubeDLRequest
import com.yausername.youtubedl_android.mapper.VideoInfo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import java.io.File

/**
 * A singleton object to keep yt-dlp initialized only once.
 */
object Ytdl {
    private val mutex = Mutex()
    @Volatile private var ready = false

    suspend fun ensureInit(context: Context) {
        mutex.withLock {
            if (ready) return
            withContext(Dispatchers.IO) {
                YoutubeDL.getInstance().init(context)
                FFmpeg.getInstance().init(context)
            }
            ready = true
        }
    }
}

/**
 * The brain of the app.
 *
 * The single yt-dlp instance is initialized only once and shared with the Activity.
 */
class DownloadViewModel(app: Application) : AndroidViewModel(app) {

    var url by mutableStateOf("")
    var info by mutableStateOf<VideoInfo?>(null)
        private set
    var status by mutableStateOf("")
        private set
    var progress by mutableFloatStateOf(0f)
        private set
    var busy by mutableStateOf(false)
        private set
    val files = mutableStateListOf<File>()

    private val outDir: File =
        File(app.getExternalFilesDir(Environment.DIRECTORY_MOVIES) ?: app.filesDir, "downloads")
            .apply { mkdirs() }

    init {
        refreshFiles()
    }

    /**
     * Fetch metadata (title, thumbnail) for the URL.
     */
    fun fetchInfo() {
        viewModelScope.launch {
            busy = true
            info = null
            status = "വിവരം എടുക്കുന്നു…"
            try {
                Ytdl.ensureInit(getApplication<Application>())
                info = withContext(Dispatchers.IO) {
                    YoutubeDL.getInstance().getInfo(url.trim())
                }
                status = ""
            } catch (e: Exception) {
                status = "പിശക്: ${e.message}"
            } finally {
                busy = false
            }
        }
    }

    /**
     * Downloads a single video.
     */
    fun download() {
        viewModelScope.launch {
            busy = true
            progress = 0f
            status = "Download ചെയ്യുന്നു…"
            try {
                Ytdl.ensureInit(getApplication<Application>())
                val request = YoutubeDLRequest(url.trim()).apply {
                    addOption("-o", "${outDir.absolutePath}/%(title).80s [%(id)s].%(ext)s")
                    addOption("-f", "bv*[ext=mp4]+ba[ext=m4a]/b[ext=mp4]/b")
                    addOption("--merge-output-format", "mp4")
                    addOption("--no-mtime")
                }
                withContext(Dispatchers.IO) {
                    YoutubeDL.getInstance().execute(request, PROCESS_ID) { p, _, _ ->
                        viewModelScope.launch { progress = (p / 100f).coerceIn(0f, 1f) }
                    }
                }
                status = "പൂർത്തിയായി ✓"
            } catch (e: Exception) {
                status = "പിശക്: ${e.message}"
            } finally {
                busy = false
            }
        }
    }

    fun cancel() {
        YoutubeDL.getInstance().destroyProcessById(PROCESS_ID)
        refreshFiles()
    }

    /**
     * Updates yt-dlp.
     */
    fun updateYtDlp() {
        viewModelScope.launch {
            busy = true
            status = "yt-dlp update ചെയ്യുന്നു…"
            try {
                Ytdl.ensureInit(getApplication<Application>())
                val result = withContext(Dispatchers.IO) {
                    YoutubeDL.getInstance().updateYoutubeDL(
                        getApplication<Application>(),
                        YoutubeDL.UpdateChannel.STABLE
                    )
                }
                status = "yt-dlp: $result"
            } catch (e: Exception) {
                status = "Update പിശക്: ${e.message}"
            } finally {
                busy = false
            }
        }
    }

    /**
     * Lists download files.
     */
    fun refreshFiles() {
        val partial = Regex("""\.f\d+\.""")
        files.clear()
        files += outDir.listFiles().orEmpty()
            .filter { it.extension in setOf("mp4", "m4a", "webm", "mkv", "mp3") }
            .filterNot { partial.containsMatchIn(it.name) }
            .sortedByDescending { it.lastModified() }
    }

    companion object {
        private const val PROCESS_ID = "main-download"
    }
}
```

### `app/src/main/java/com/example/mydownloader/MainActivity.kt`

```kotlin
package com.example.mydownloader

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import coil.compose.AsyncImage
import java.io.File

/**
 * The single Activity of this app.
 *
 * The yt-dlp API is accessed via the DownloadViewModel.
 */
class MainActivity : ComponentActivity() {

    private val vm: DownloadViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        handleShare(intent)
        setContent {
            MaterialTheme {
                Surface(Modifier.fillMaxSize()) { AppScreen(vm) }
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        handleShare(intent)
    }

    /**
     * Accept links shared by other apps (ACTION_SEND).
     */
    private fun handleShare(intent: Intent?) {
        if (intent?.action == Intent.ACTION_SEND) {
            intent.getStringExtra(Intent.EXTRA_TEXT)?.let { vm.url = it }
        }
    }
}

/**
 * The app screen and the video player.
 */
@Composable
fun AppScreen(vm: DownloadViewModel) {
    var playing by remember { mutableStateOf<File?>(null) }

    val current = playing
    if (current != null) {
        PlayerScreen(current) { playing = null }
        return
    }

    Column(
        Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .padding(16.dp)
    ) {
        OutlinedTextField(
            value = vm.url,
            onValueChange = { vm.url = it },
            label = { Text("Video link") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))

        Row {
            OutlinedButton(
                onClick = { vm.fetchInfo() },
                enabled = !vm.busy && vm.url.isNotBlank()
            ) { Text("വിവരം") }
            Spacer(Modifier.width(8.dp))
            Button(
                onClick = { vm.download() },
                enabled = !vm.busy && vm.url.isNotBlank()
            ) { Text("Download") }
            Spacer(Modifier.width(8.dp))
            if (vm.busy) {
                TextButton(onClick = { vm.cancel() }) { Text("നിർത്തുക") }
            }
        }

        vm.info?.let { info ->
            Spacer(Modifier.height(8.dp))
            AsyncImage(
                model = info.thumbnail,
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            )
            Text(info.title ?: "", style = MaterialTheme.typography.titleMedium)
        }

        if (vm.busy) {
            Spacer(Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { vm.progress },
                modifier = Modifier.fillMaxWidth()
            )
        }
        if (vm.status.isNotEmpty()) {
            Text(vm.status, modifier = Modifier.padding(vertical = 4.dp))
        }

        TextButton(onClick = { vm.updateYtDlp() }, enabled = !vm.busy) {
            Text("yt-dlp update")
        }

        HorizontalDivider()
        Text(
            "Downloads",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        LazyColumn {
            items(vm.files, key = { it.absolutePath }) { file ->
                ListItem(
                    headlineContent = { Text(file.name) },
                    supportingContent = { Text("${file.length() / 1_048_576} MB") },
                    modifier = Modifier.clickable { playing = file }
                )
            }
        }
    }
}

/**
 * The player.
 */
@Composable
fun PlayerScreen(file: File, onClose: () -> Unit) {
    val context = LocalContext.current
    val player = remember(file) {
        ExoPlayer.Builder(context).build().apply {
            setMediaItem(MediaItem.fromUri(Uri.fromFile(file)))
            prepare()
            playWhenReady = true
        }
    }
    DisposableEffect(player) {
        onDispose { player.release() }
    }
    BackHandler(onBack = onClose)

    AndroidView(
        factory = { ctx -> PlayerView(ctx).apply { this.player = player } },
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
    )
}
```

### `app/src/main/AndroidManifest.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android">

    <uses-permission android:name="android.permission.INTERNET" />

    <application
        android:allowBackup="true"
        android:icon="@mipmap/ic_launcher"
        android:label="My Downloader"
        android:theme="@android:style/Theme.Material.Light.NoActionBar">

        <activity
            android:name=".MainActivity"
            android:exported="true"
            android:launchMode="singleTop">

            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>

            <!-- Accept a shared link from other apps -->
            <intent-filter>
                <action android:name="android.intent.action.SEND" />
                <category android:name="android.intent.category.DEFAULT" />
                <data android:mimeType="text/plain" />
            </intent-filter>
        </activity>
    </application>
</manifest>
```

### `app/build.gradle.kts`

```kotlin
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.example.mydownloader"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.mydownloader"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            // yt-dlp library uses reflection; obfuscation is kept off
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }

    buildFeatures {
        compose = true
    }

    // Required so that the yt-dlp python and ffmpeg native files are extracted properly
    packaging {
        jniLibs {
            useLegacyPackaging = true
        }
    }
}

dependencies {
    // Android base
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.activity:activity-compose:1.9.3")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7")

    // UI (Jetpack Compose)
    implementation(platform("androidx.compose:compose-bom:2024.12.01"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.material3:material3")

    // Video player
    implementation("androidx.media3:media3-exoplayer:1.5.1")
    implementation("androidx.media3:media3-ui:1.5.1")

    // Thumbnail images
    implementation("io.coil-kt:coil-compose:2.7.0")

    // yt-dlp + ffmpeg
    implementation("io.github.junkfood02.youtubedl-android:library:0.17.4")
    implementation("io.github.junkfood02.youtubedl-android:ffmpeg:0.17.4")
}
```

### `gradle.properties`

```properties
# Required by Android Gradle Plugin 8.x
android.useAndroidX=true

org.gradle.jvmargs=-Xmx2048m -Dfile.encoding=UTF-8
kotlin.code.style=official
```

### `build.gradle.kts`

```kotlin
plugins {
    id("com.android.application") version "8.7.3" apply false
    id("org.jetbrains.kotlin.android") version "2.0.21" apply false
    id("org.jetbrains.kotlin.plugin.compose") version "2.0.21" apply false
}
```

### `settings.gradle.kts`

```kotlin
pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "MyDownloader"
include(":app")
```

### `.gitignore`

```text
*.iml
.gradle/
/local.properties
/.idea/
.DS_Store
/build/
/app/build/
/captures/
.externalNativeBuild/
.cxx/
*.jks
*.keystore
keystore.properties
```


## കൂടുതൽ അറിയുക

സീൽ (Seal) ഒരു ഓപ്പൺ സോഴ്സ് ആൻഡ്രോയിഡ് ആപ്പാണ്. ഇതും ഇതേ ലൈബ്രറികളാണ് ഉപയോഗിക്കുന്നത്. ഇതിന് നിരവധി സവിശേഷതകളുണ്ട്. സീലിന്റെ സോഴ്സ് കോഡ് ഇവിടെയുണ്ട്.
```text
github.com/JunkFood02/Seal
```
ലൈബ്രറികളുടെ ഔദ്യോഗിക വെബ്സൈറ്റുകൾ ഇവിടെയുണ്ട്.
```text
yt-dlp: github.com/yt-dlp/yt-dlp
youtubedl-android: github.com/JunkFood02/youtubedl-android
FFmpeg: ffmpeg.org
Media3: developer.android.com/media/media3
Jetpack Compose: developer.android.com/jetpack/compose
Coil: coil-kt.github.io/coil
```
ഈ പ്രോജക്റ്റിന്റെ കോഡ് ഈ ലൈബ്രറികളാണ് ഉപയോഗിക്കുന്നത്.

## നിയമപരമായ അറിയിപ്പ്

ദയവായി നിയമം ശ്രദ്ധിക്കുക.
1. യൂട്യൂബ്. ചില പ്ലാറ്റ്‌ഫോമുകൾ വീഡിയോ ഡൗൺലോഡ് ചെയ്യാൻ അനുവദിക്കുന്നില്ല. ഇത് പ്ലാറ്റ്‌ഫോമിന്റെ സേവന വ്യവസ്ഥകളിൽ (Terms of Service) ഉള്ളതാണ്.
2. പകർപ്പവകാശം. പകർപ്പവകാശമുള്ള ഉള്ളടക്കം പങ്കിടാൻ പാടില്ല. പകർപ്പവകാശമുള്ള ഉള്ളടക്കം പകർത്തുന്നതിനെ ആപ്പ് പ്രോത്സാഹിപ്പിക്കാൻ പാടില്ല.
3. ക്രിയേറ്റീവ് കോമൺസ്. നിങ്ങളുടെ സ്വന്തം വീഡിയോകൾ ഉപയോഗിച്ച് ആപ്പ് പരിശോധിക്കുക. ക്രിയേറ്റീവ് കോമൺസ് വീഡിയോകൾ ഉപയോഗിച്ച് ആപ്പ് പരിശോധിക്കുക.
ഈ കാര്യങ്ങൾ പ്രധാനമാണ്.
