# OneCore File Manager (Android)

A Kotlin MVVM Android app scaffold designed for Android 7 (API 24) through Android 17 (API 37), with version-aware `/data` and `/obb` access strategies and a cyberpunk AMOLED-first UI system.

## Implemented foundation

- **Project baseline**: `minSdk 24`, `targetSdk 37`, `compileSdk 37`.
- **Theme system**: pure black + neon green + cyber blue + neon red palette.
- **Onboarding starter**: version-specific first-launch messaging.
- **Main shell UI**:
  - Bottom navigation with 5 sections (Home, Files, Tools, Storage, Settings).
  - FAB behavior placeholder for panel-aware action.
  - Fragment architecture prepared for expansion.
- **Permission/access architecture**:
  - `StorageAccessManager` supports API-specific method detection:
    - API 24–29: Direct File API
    - API 30–34: MANAGE_EXTERNAL_STORAGE
    - API 35+: SAF tree workflow + persisted URI handling
  - Revalidation hook for API 35+ startup checks.
- **Data layer (Room)**:
  - Entities for workspaces, bookmarks, folder pairs, file operations history.
  - DAO + repository with starter methods.
- **Background worker placeholder**:
  - `AutoSyncWorker` prepared for scheduled folder sync.

## Next implementation milestones

1. Replace placeholder fragments with complete feature screens.
2. Add full SAF UX (folder picker tutorials, cards, re-grant UI).
3. Implement file engine adapters (DocumentFile + java.io.File strategy).
4. Build tool modules (editor, hex, archive, APK inspector, FTP server).
5. Add gesture drawers, search/filter pipelines, and accessibility controls.

## Build

```bash
./gradlew assembleDebug
```

> If Gradle wrapper is missing, generate it with your IDE or local Gradle install.
