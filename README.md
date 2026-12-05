# Azer Browser

A lightweight Android web browser built with Kotlin and Android WebView.

## Features

- **Multiple tabs**: open, switch and close tabs from a tab overview
- **Bookmarks**: save and manage your favorite pages
- **History**: pages you visit are saved
- **Download manager**: downloads run through the system download manager, with a download list screen
- **Reader mode**: distraction-free article view with font size, serif font and dark theme options
- **Dark mode**: theme support
- **Smart address bar**: type a URL or a search term
- **Page loading indicator**: progress bar while pages load
- **External links**: `tel:`, `mailto:` and similar links open in the matching app
- **Settings screen**

## Planned

- [ ] Ad blocker
- [ ] Private browsing
- [ ] Video and music downloads
- [ ] Built-in video player
- [ ] VPN integration
- [ ] Restore open tabs after restart
- [ ] Searchable history with dates
- [ ] Full-screen video and file upload support

## Technology

- Kotlin
- Android
- Android WebView
- GitHub Actions (automatic APK build)

## Build

Requirements: JDK 17 and the Android SDK.

```bash
git clone https://github.com/ruya-ayxanova/Azer-brawsre.git
cd Azer-brawsre
./gradlew assembleDebug
```

The APK will be at:

```
app/build/outputs/apk/debug/app-debug.apk
```

You can also download the APK from the **Actions** tab on GitHub after each successful build.

## Project Structure

```
app/src/main/java/com/azer/browser/
├── MainActivity.kt        # main screen and tab handling
├── ui/                    # screens: home, bookmarks, history, settings
│   ├── tabs/              # tab overview and registry
│   ├── navigation/        # toolbar, progress, WebChromeClient
│   ├── bookmarks/         # bookmark buttons and panel
│   └── downloads/         # download list screen
└── download/system/       # system download manager
```

## Contributing

Issues and pull requests are welcome.

## License

No license has been chosen yet.
