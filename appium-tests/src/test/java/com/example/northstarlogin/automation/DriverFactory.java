package com.example.northstarlogin.automation;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.URI;
import java.time.Duration;

public final class DriverFactory {
    private DriverFactory() {
    }

    public static AndroidDriver createAndroidDriver() throws Exception {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                .setDeviceName(System.getProperty("android.deviceName", "Android Emulator"))
                .setUdid(System.getProperty("android.udid", "emulator-5554"))
                .setApp(System.getProperty("appium.app"))
                .setAppPackage("com.example.northstarlogin")
                .setAppActivity(".MainActivity")
                .setNoReset(Boolean.parseBoolean(
                        System.getProperty("appium.noReset", "true")))
                .setAutoGrantPermissions(false);

        AndroidDriver driver = new AndroidDriver(
                URI.create(System.getProperty(
                        "appium.serverUrl", "http://127.0.0.1:4723")).toURL(),
                options);
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        return driver;
    }
}
