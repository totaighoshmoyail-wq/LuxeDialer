# Luxe Dialer

A luxury Android dialer built with **Kotlin + Jetpack Compose**, **MVVM + Clean
Architecture**, **Hilt**, **Room**, and **DataStore**.

## Highlights
- 🎨 **10 luxury themes** — real `ThemeSpec` data driving Material3 (`theme/LuxeThemes.kt`)
- ☎️ **10 dial-pad styles** — one parametric `DialPad` composable driven by `DialPadStyle`
- 📞 **10 call-screen styles** — one parametric `CallScreen` composable driven by `CallScreenStyle`
- 👤 **Contacts** — read from `ContactsContract`, favorites cached in Room
- 📋 **Call log** — read from the `CallLog` provider
- ⚙️ **Settings** — live theme/style pickers persisted via DataStore
- 🔐 **Permissions gate** + **default-dialer role** request
- 🏗️ **Clean layering**: `domain` (models + repo interfaces) ← `data` (impls) ← `ui` (Compose + ViewModels)

## Module map
```
com.luxe.dialer
├── theme/        ThemeSpec, 10 themes, 10 dial-pad + 10 call-screen styles, LuxeTheme engine
├── domain/       model/ + repository/ (pure interfaces, no Android deps)
├── data/         local/ (Room) · contacts/ · calllog/ · settings/ (DataStore) · favorites/
├── core/         di/ (Hilt) · permissions/ · util/
├── telecom/      CallManager · LuxeInCallService · OngoingCall bridge · OngoingCallActivity
└── ui/           navigation/ · dialer/ · contacts/ · calllog/ · settings/ · callscreen/ · components/
```

## Why "10 styles" is real, not stubbed
Each style category is expressed as **data** (`DialPadStyle`, `CallScreenStyle`) and
rendered by a **single** composable. Adding an 11th style = adding one data object.
No duplicated screens, nothing left half-wired.

## Getting started
See `docs/SETUP.md`. Short version: open the folder in **Android Studio (Koala+)**,
let it sync, run on a device (API 26+).

## What needs a real device
The custom in-call UI (`CallScreen` on live calls) only activates once Luxe Dialer is
set as the **system default dialer** (Settings → *Set Luxe as default dialer*). Until
then, calls are placed through the system dialer and everything else works normally.
