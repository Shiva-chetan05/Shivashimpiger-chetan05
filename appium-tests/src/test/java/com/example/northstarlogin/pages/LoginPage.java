package com.example.northstarlogin.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private final AndroidDriver driver;
    private final WebDriverWait wait;

    private final By welcomeTitle =
            AppiumBy.androidUIAutomator("new UiSelector().text(\"Welcome back\")");
    private final By emailInput = AppiumBy.id("com.example.northstarlogin:id/email_input");
    private final By passwordInput =
            AppiumBy.id("com.example.northstarlogin:id/password_input");
    private final By signInButton =
            AppiumBy.id("com.example.northstarlogin:id/login_button");
    private final By statusMessage =
            AppiumBy.id("com.example.northstarlogin:id/status_message");
    private final By showPassword =
            AppiumBy.id("com.example.northstarlogin:id/show_password");

    public LoginPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public boolean isDisplayed() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeTitle));
        return driver.findElement(emailInput).isDisplayed()
                && driver.findElement(passwordInput).isDisplayed()
                && driver.findElement(signInButton).isDisplayed();
    }

    public void enterEmail(String email) {
        driver.findElement(emailInput).clear();
        driver.findElement(emailInput).sendKeys(email);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordInput).clear();
        driver.findElement(passwordInput).sendKeys(password);
    }

    public void signIn() {
        driver.findElement(signInButton).click();
    }

    public String getStatusMessage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(statusMessage));
        return driver.findElement(statusMessage).getText();
    }

    public boolean hasEmailError(String expectedError) {
        return expectedError.equals(driver.findElement(emailInput).getAttribute("error"));
    }

    public boolean hasPasswordError(String expectedError) {
        return expectedError.equals(driver.findElement(passwordInput).getAttribute("error"));
    }

    public void toggleShowPassword() {
        driver.findElement(showPassword).click();
    }

    public String getPasswordText() {
        return driver.findElement(passwordInput).getText();
    }
}
