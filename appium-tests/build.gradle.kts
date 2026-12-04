plugins {
    java
}

group = "com.example.northstarlogin"
version = "1.0"

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}

dependencies {
    testImplementation("io.appium:java-client:9.2.3")
    testImplementation("org.seleniumhq.selenium:selenium-java:4.25.0")
    testImplementation("org.junit.jupiter:junit-jupiter:5.11.3")
}

tasks.test {
    useJUnitPlatform()
    dependsOn(":app:assembleDebug")

    systemProperty(
        "appium.app",
        rootProject.file("app/build/outputs/apk/debug/app-debug.apk").absolutePath
    )
    systemProperty(
        "appium.serverUrl",
        System.getenv("APPIUM_SERVER_URL") ?: "http://127.0.0.1:4723"
    )
    systemProperty(
        "android.udid",
        System.getenv("ANDROID_UDID") ?: "emulator-5554"
    )
    systemProperty(
        "android.deviceName",
        System.getenv("ANDROID_DEVICE_NAME") ?: "Android Emulator"
    )
    systemProperty(
        "appium.noReset",
        System.getenv("APPIUM_NO_RESET") ?: "true"
    )
    systemProperty(
        "selenium.baseUrl",
        System.getenv("SELENIUM_BASE_URL") ?: ""
    )
    systemProperty(
        "selenium.browser",
        System.getenv("SELENIUM_BROWSER") ?: "chrome"
    )

    testLogging {
        events("passed", "skipped", "failed")
    }
}
