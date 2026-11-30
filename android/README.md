# G0DM0D3 Mobile (Android)

This Android app is a lightweight WebView container for the official hosted G0DM0D3 interface at https://godmod3.ai/.

## Build

Requires JDK 17, Android SDK Platform 35, and Gradle 8.9.

```bash
cd android
gradle :app:assembleDebug
```

The installable debug APK is written to `app/build/outputs/apk/debug/app-debug.apk`.

## Compatibility

- Minimum Android: 12 (API 31)
- Target Android: 15 (API 35)
- The interface and model APIs require an internet connection.

## Credential handling

The APK does not bundle provider API keys or a G0DM0D3 server token. Enter your own provider credentials in the app's Settings. The hosted interface stores provider keys in the WebView's origin-scoped browser storage and sends them to the provider or local endpoint you select. Treat exported backups as sensitive.

G0DM0D3 has no user-account sign-in or cloud-synced chat history. The optional Node/Express API server has a separate Bearer API-key middleware; that is not the same as the provider API keys used by the hosted standalone web app. Do not embed server or provider secrets in the APK.

The app permits only HTTPS inside its WebView for the G0DM0D3 website; other HTTPS links are opened in the external browser. Clear the app's storage from Android Settings to erase its local WebView data.

## Scope

This is a WebView APK wrapper, not a native rewrite of the React/Next.js UI or the optional Node API server. It loads the official hosted website, so the interface may change when the website is updated.
