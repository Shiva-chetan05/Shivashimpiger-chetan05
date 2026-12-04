# Java + Appium UI tests

This module uses Java 17, Appium Java Client, JUnit 5, and a Page Object Model for the Northstar Login app.

## Prerequisites

- Java 17
- Android SDK and an Android emulator or USB-debugging-enabled device
- Node.js and Appium 2
- The Appium UiAutomator2 driver

Install the driver once:

```powershell
appium.cmd driver install uiautomator2
```

## Run

1. Start an emulator or connect an Android device. The default device id is `emulator-5554`.
2. Start Appium in a separate terminal:

   ```powershell
   appium.cmd --address 127.0.0.1 --port 4723
   ```

3. From the repository root, run:

   ```powershell
   .\gradlew.bat :appium-tests:test
   ```

The Gradle test task builds the debug APK first. Appium installs and launches it using `com.example.northstarlogin/.MainActivity`, then the test checks that the welcome title and login controls are visible.

## Optional configuration

Set these environment variables before running the Gradle task to select another server or device:

| Variable | Default |
| --- | --- |
| `APPIUM_SERVER_URL` | `http://127.0.0.1:4723` |
| `ANDROID_UDID` | `emulator-5554` |
| `ANDROID_DEVICE_NAME` | `Android Emulator` |
| `APPIUM_NO_RESET` | `true` |

The page locators are kept in `pages/LoginPage.java`; driver capabilities and session setup live in `automation/DriverFactory.java`.

## Optional Selenium web tests

The same `appium-tests` Gradle module also includes a configurable Selenium smoke test suite.
No web test is run unless `SELENIUM_BASE_URL` is set.

Set the target and browser before running the Gradle task:

```powershell
$env:SELENIUM_BASE_URL="http://localhost:8080"
$env:SELENIUM_BROWSER="chrome"
.\gradlew.bat :appium-tests:test
```

Supported `SELENIUM_BROWSER` values are `chrome`, `firefox`, and `edge`.
