# Northstar Login

A small native Android login-screen starter built with Kotlin and Android views.

## Open and run

1. Open this folder in Android Studio.
2. Allow Gradle to sync. Use JDK 17 and install Android SDK Platform 35 if prompted.
3. Select an emulator or connected Android device (Android 6.0 / API 23 or later).
4. Run the `app` configuration. `com.example.northstarlogin.MainActivity` is the launcher activity.

The project uses the Gradle 8.9 wrapper, Android Gradle Plugin 8.7.3, and Kotlin 2.0.21. Android Studio may need internet access to download these build dependencies.

To build from PowerShell without Android Studio, run `.\gradlew.bat assembleDebug`. The APK is written to `app\build\outputs\apk\debug\app-debug.apk`.

## Appium UI automation

The `appium-tests` module contains Java + Appium UI tests using the Page Object Model. See [`appium-tests/README.md`](./appium-tests/README.md) for setup and run instructions.

## Included

- Email and password fields with autofill hints.
- Email-format and minimum 8-character password validation.
- Show/hide password control and inline field errors.
- Forgot-password and create-account placeholder actions.
- Responsive, scrollable sign-in screen with accessible labels and feedback.

## Authentication

This is a UI starter, not a complete authentication system. A valid form displays a reminder to connect an authentication service; it does not send, store, or authenticate credentials. Connect the sign-in, recovery, and account-creation actions to a trusted backend or identity provider before using the app for real accounts.
