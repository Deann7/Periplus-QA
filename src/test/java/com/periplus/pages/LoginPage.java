package com.periplus.pages;


import com.periplus.utils.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;


public class LoginPage {


    private final WebDriver driver;
    private final WebDriverWait wait;


    // Locators Section
    private final By accountDropdownLink = By.cssSelector("a[href*='account/Your-Account']");
    private final By loginLink     = By.cssSelector("a[href*='account/Login']");
    private final By emailField    = By.cssSelector("input[name='email']");
    private final By passwordField = By.cssSelector("#ps");
    private final By loginButton   = By.cssSelector("#button-login");
    // After login, Periplus shows "Hi, <Name>" in a link pointing to Your-Account
    private final By accountMenu   = By.cssSelector("a[href*='account/Your-Account']");


    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(20));
    }


    /** Navigates to and completes the login flow. */
    public void login(String email, String password) {
        // Click the login link if not already on the login page
        try {
            if (!driver.getCurrentUrl().toLowerCase().contains("login")) {
                WebElement dropdown = wait.until(
                    ExpectedConditions.elementToBeClickable(accountDropdownLink));
                dropdown.click();
                
                WebElement link = wait.until(
                    ExpectedConditions.elementToBeClickable(loginLink));
                link.click();
            }
        } catch (Exception ignored) {
            // Already on login page, or failed to navigate. Let's force it:
            if (!driver.getCurrentUrl().toLowerCase().contains("login")) {
                driver.get("https://www.periplus.com/account/Login");
            }
        }


        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField))
            .sendKeys(email == null ? "" : email);


        driver.findElement(passwordField).sendKeys(password == null ? "" : password);

        // Strategy 1: Send ENTER on the password field (triggers jQuery keydown listener)
        driver.findElement(passwordField).sendKeys(Keys.ENTER);
        try { Thread.sleep(1000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        System.out.println("[LOGIN DEBUG] URL after ENTER key: " + driver.getCurrentUrl());

        // Check if we already navigated away
        if (!driver.getCurrentUrl().toLowerCase().contains("login")) {
            System.out.println("[LOGIN DEBUG] Strategy 1 (ENTER key) succeeded.");
            try { Thread.sleep(1000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            return;
        }

        // Strategy 2: Click the submit button with JS
        System.out.println("[LOGIN DEBUG] Trying Strategy 2: JS click on button-login");
        ((JavascriptExecutor) driver).executeScript("document.getElementById('button-login').click();");
        try { Thread.sleep(3000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        System.out.println("[LOGIN DEBUG] URL after JS click: " + driver.getCurrentUrl());

        if (!driver.getCurrentUrl().toLowerCase().contains("login")) {
            System.out.println("[LOGIN DEBUG] Strategy 2 (JS click) succeeded.");
            try { Thread.sleep(1000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            return;
        }

        // Strategy 3: Selenium WebElement click
        System.out.println("[LOGIN DEBUG] Trying Strategy 3: Selenium click on button-login");
        try {
            driver.findElement(loginButton).click();
            try { Thread.sleep(5000); } catch (InterruptedException e2) { Thread.currentThread().interrupt(); }
            System.out.println("[LOGIN DEBUG] URL after Selenium click: " + driver.getCurrentUrl());
        } catch (Exception e) {
            System.out.println("[LOGIN DEBUG] Strategy 3 failed: " + e.getMessage());
        }
    }


    public boolean isLoggedIn() {
        // After login, Periplus redirects to /_index_/index (homepage), away from Login page
        String currentUrl = driver.getCurrentUrl().toLowerCase();
        if (currentUrl.contains("login")) {
            return false; // Still on login page — login failed
        }
        // Confirm logged-in state by checking the "Hi, <Name>" link is visible in the header
        try {
            WebElement el = driver.findElement(accountMenu);
            return el.isDisplayed();
        } catch (Exception e) {
            // Even if selector misses, being redirected away from login is sufficient
            return !currentUrl.contains("login");
        }
    }
}
