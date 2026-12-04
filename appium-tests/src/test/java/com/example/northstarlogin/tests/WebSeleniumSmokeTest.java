package com.example.northstarlogin.tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeFalse;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

import java.net.URI;

class WebSeleniumSmokeTest {
    private WebDriver driver;
    private String baseUrl;

    @BeforeEach
    void openConfiguredUrl() {
        baseUrl = System.getProperty("selenium.baseUrl", "").trim();
        assumeFalse(baseUrl.isEmpty(),
                "Set SELENIUM_BASE_URL to run the Selenium web smoke tests.");

        String browser = System.getProperty("selenium.browser", "chrome")
                .trim()
                .toLowerCase();

        switch (browser) {
            case "firefox" -> {
                FirefoxOptions options = new FirefoxOptions();
                options.addArguments("--headless");
                driver = new FirefoxDriver(options);
            }
            case "edge" -> {
                EdgeOptions options = new EdgeOptions();
                options.addArguments("--headless=new");
                driver = new EdgeDriver(options);
            }
            default -> {
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--headless=new");
                driver = new ChromeDriver(options);
            }
        }

        assumeTrue(driver != null, "A supported Selenium browser must be available.");
        driver.manage().window().maximize();
        driver.get(baseUrl);
    }

    @AfterEach
    void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void loadsConfiguredWebPage() {
        assertFalse(driver.getPageSource().trim().isEmpty(),
                "The configured web page should return page content.");
    }

    @Test
    void staysOnConfiguredOrigin() {
        URI configuredUri = URI.create(baseUrl);
        URI currentUri = URI.create(driver.getCurrentUrl());

        assertTrue(
                configuredUri.getScheme().equalsIgnoreCase(currentUri.getScheme())
                        && configuredUri.getHost().equalsIgnoreCase(currentUri.getHost())
                        && configuredUri.getPort() == currentUri.getPort(),
                "The browser should remain on the configured web origin.");
    }
}
