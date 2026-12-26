# NahwuMastery 1.0.1

- Package: `com.hakimz.nawumastery`
- Version code: `3` (must exceed every version code previously uploaded to Play Console)
- Target / compile SDK: Android 16, API 36
- Minimum SDK: API 24
- Android Gradle Plugin: 8.10.1
- Gradle: 8.14.2; JDK: 17

## Build

With the Android SDK configured through ANDROID_HOME or local.properties:

```powershell
.\gradlew.bat :app:bundleRelease :app:lintRelease --console=plain
```

Bundle output: `app/build/outputs/bundle/release/app-release.aab`.
The build uses the existing upload keystore. Its passwords are read from `keystore.properties` (`storeFile`, `storePassword`, `keyAlias`, `keyPassword`); neither file is in Git. Without it, release builds are unsigned.

## Local verification (2026-11-01)

- `bundleRelease` and `lintRelease`: BUILD SUCCESSFUL.
- Lint: 0 errors, 44 warnings; see `app/build/reports/lint-results-release.html`.
- Generated release manifest: package `com.hakimz.nawumastery`, version `1.0.1`, code `3`, target SDK `36`, minimum SDK `24`.
- JAR signature verification succeeded. Upload certificate SHA-256 matches the previous local 1.0.0 bundle: `B5:53:25:7D:43:76:EC:F9:A5:2C:A0:F5:CC:91:45:01:BB:FB:C8:F6:67:D2:F2:1A:CF:82:FD:67:AE:24:F0:D6`.
- All packaged native libraries have LOAD segment alignment of 16384 bytes.
- Delivery copy: `NahwuMastery-v1.0.1-api36.aab` (2,930,470 bytes).
- No Android device was connected; runtime testing and Play Console acceptance remain pending.

## Verify before production

1. Compare the bundle's upload certificate with the Upload key certificate in Play Console > App integrity > App signing. The app signing certificate can differ from the upload certificate.
2. Upload the bundle to internal testing. Confirm that Play Console reports target API 36 and accepts version code 3. If the code was already used, increase versionCode and rebuild.
3. Test an update over the installed production app: saved progress, bookmarks, notes, quiz, dark mode, Arabic text, system back gesture, and content near the status/navigation bars. Include Android 16 and a tablet or resizable window where available.
4. Release the tested bundle to production. Uploading to internal testing alone does not complete the production update requested in the policy notice.

## Release notes (Indonesian)

Pembaruan kompatibilitas untuk Android 16.
