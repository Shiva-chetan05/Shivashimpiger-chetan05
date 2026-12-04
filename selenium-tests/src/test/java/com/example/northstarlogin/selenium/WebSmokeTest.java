package com.example.northstarlogin.selenium;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.net.URI;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WebSmokeTest {
    private WebDriver driver;
    private String baseUrl;

    @BeforeEach
    void openConfiguredUrl() {
        baseUrl = System.getenv("SELENIUM_BASE_URL");
        if (baseUrl == null) {
            baseUrl = System.getProperty("selenium.baseUrl", "");
        }
        baseUrl = baseUrl.trim();

        if (baseUrl.isEmpty()) {
            throw new IllegalStateException(
                    "SELENIUM_BASE_URL or -Dselenium.baseUrl must be configured.");
        }

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        driver = new ChromeDriver(options);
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
    void loadsWebPage() {
        assertFalse(driver.getPageSource().trim().isEmpty(),
                "The configured web page should return page content.");
    }

    @Test
    void remainsOnConfiguredOrigin() {
        URI configuredUri = URI.create(baseUrl);
        URI currentUri = URI.create(driver.getCurrentUrl());

        assertTrue(
                configuredUri.getScheme().equalsIgnoreCase(currentUri.getScheme())
                        && configuredUri.getHost().equalsIgnoreCase(currentUri.getHost())
                        && configuredUri.getPort() == currentUri.getPort(),
                "The browser should remain on the configured web origin.");
    }
}
