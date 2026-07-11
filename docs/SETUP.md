# Setup

## Requirements
- Android Studio Koala (2024.1) or newer
- JDK 17 (bundled with recent Android Studio)
- A device or emulator on **API 26+** (contacts/call-log need a device with data)

## First open
1. **File → Open** and select the `LuxeDialer` folder.
2. Android Studio will generate the Gradle wrapper and sync automatically.
   - If prompted to update AGP/Kotlin, accept — the code targets stable APIs.
   - If you prefer CLI, run `gradle wrapper` once, then `./gradlew assembleDebug`.
3. Run the `app` configuration on a device.

## Version set (all mutually compatible)
- AGP `8.5.2` · Kotlin `2.0.20` · KSP `2.0.20-1.0.25`
- Compose BOM `2024.09.03` · Hilt `2.52` · Room `2.6.1`
- Defined centrally in `gradle/libs.versions.toml`.

## Permissions
On first launch the app requests: CALL_PHONE, READ_CONTACTS, READ_CALL_LOG,
READ_PHONE_STATE, POST_NOTIFICATIONS. Grant them at the permission gate.

## Becoming the default dialer (for the custom call screens)
Settings tab → **Set Luxe as default dialer**. This uses `RoleManager.ROLE_DIALER`
(API 29+) or `TelecomManager.ACTION_CHANGE_DEFAULT_DIALER` on older versions. Once
granted, `LuxeInCallService` receives calls and shows `OngoingCallActivity`.

## Notes / next steps
- Launcher icon is a vector adaptive icon; replace with your brand art in `res/mipmap`.
- Call-log/contacts are read once per screen open; add a `ContentObserver` for live refresh.
- `BlockedNumberDao` and `SpeedDialDao` exist and are wired into Room but have no UI yet —
  intentional extension points, not dead code paths.
