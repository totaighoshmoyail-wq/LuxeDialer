# Architecture

## Layers (dependencies point inward)
```
ui  ─────────────► domain ◄───────────── data
(Compose + VMs)   (models,repos)     (Room, providers, DataStore)
        └──────────────► core (di, permissions, util) ◄──────────┘
```

- **domain** has zero Android/framework dependencies — just data classes and
  repository interfaces. It's the contract everything else agrees on.
- **data** implements those interfaces:
  - `ContactsRepositoryImpl` → `ContactsContract`, merged with Room favorites
  - `CallLogRepositoryImpl` → `CallLog` provider
  - `SettingsRepositoryImpl` → Preferences DataStore
  - `FavoritesRepositoryImpl` → Room (`FavoriteDao`)
- **ui** is Compose screens + `@HiltViewModel` ViewModels that expose `StateFlow`
  and call repositories/`CallManager`.

## DI (Hilt)
- `DatabaseModule` provides the Room DB + DAOs.
- `RepositoryModule` binds each interface to its impl (`@Binds`).
- ViewModels get constructor injection via `@HiltViewModel` + `hiltViewModel()`.

## Theme engine
`ThemeSpec` (data) → `LuxeTheme` composable maps it onto a Material3 `ColorScheme`
and publishes it through `LocalThemeSpec` so any screen can read gradients/accent.
Selection is persisted in DataStore and re-applied at the Activity root.

## Style engine (the 10×/10× trick)
`DialPadStyle` and `CallScreenStyle` are parameter bundles. `DialPad` and `CallScreen`
read those parameters (shape, fill, layout, avatar, background…) and render accordingly.
This keeps 20 visual variants driven by ~2 composables — easy to test and extend.

## Telecom flow
```
User taps Call ──► CallManager.placeCall() ──► TelecomManager
If default dialer: system ──► LuxeInCallService.onCallAdded()
                            ──► OngoingCall.bind(call)  (StateFlow bridge)
                            ──► launches OngoingCallActivity ──► CallScreen(style)
```
