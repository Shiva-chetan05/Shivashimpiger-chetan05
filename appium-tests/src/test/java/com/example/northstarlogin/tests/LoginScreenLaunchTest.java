package com.example.northstarlogin.tests;

import com.example.northstarlogin.automation.DriverFactory;
import com.example.northstarlogin.pages.LoginPage;
import io.appium.java_client.android.AndroidDriver;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LoginScreenLaunchTest {
    private AndroidDriver driver;

    @BeforeEach
    void launchApp() throws Exception {
        driver = DriverFactory.createAndroidDriver();
    }

    @AfterEach
    void closeSession() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void launchesLoginScreen() {
        LoginPage loginPage = new LoginPage(driver);
        assertTrue(loginPage.isDisplayed(),
                "The app should launch with its welcome title and login controls visible.");
    }

    @Test
    void rejectsAnInvalidEmail() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterEmail("not-an-email");
        loginPage.enterPassword("Password123");
        loginPage.signIn();

        assertTrue(loginPage.hasEmailError("Enter a valid email address"));
        assertEquals(
                "Check the highlighted field and try again.",
                loginPage.getStatusMessage());
    }

    @Test
    void rejectsAShortPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterEmail("user@example.com");
        loginPage.enterPassword("short");
        loginPage.signIn();

        assertTrue(loginPage.hasPasswordError("Password must be at least 8 characters"));
        assertEquals(
                "Check the highlighted field and try again.",
                loginPage.getStatusMessage());
    }

    @Test
    void acceptsAValidFormAndRequestsBackendConnection() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterEmail("user@example.com");
        loginPage.enterPassword("Password123");
        loginPage.signIn();

        assertEquals(
                "Form looks good. Connect an authentication service to sign in.",
                loginPage.getStatusMessage());
    }

    @Test
    void togglesPasswordVisibility() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterPassword("Password123");
        loginPage.toggleShowPassword();

        assertEquals("Password123", loginPage.getPasswordText());
    }
}
