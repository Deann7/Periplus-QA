package com.periplus.pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;


public class ProductPage {


    private final WebDriver driver;
    private final WebDriverWait wait;


    private final By addToCartBtn    = By.cssSelector(
        "button[id*='add-to-cart'], button[class*='add-to-cart'], "+
        "input[value*='Add to Cart'], a[class*='add-to-cart']");
    private final By successMessage  = By.cssSelector(
        ".alert-success, .success-message, [class*='success'], .cart-message");
    private final By cartCounter     = By.cssSelector(
        ".cart-count, .cart-qty, [class*='cart-number']");


    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(15));
    }


    public String getProductTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector("h1, .product-title, [class*='product-name']")))
            .getText().trim();
    }


    /** Clicks the 'Add to Cart' button and waits for confirmation. */
    public void addToCart() {
        WebElement btn = wait.until(
            ExpectedConditions.elementToBeClickable(addToCartBtn));
        btn.click();
    }


    public boolean isSuccessMessageDisplayed() {
        try {
            return wait.until(
                ExpectedConditions.visibilityOfElementLocated(successMessage))
                .isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }


    public int getCartCount() {
        try {
            String text = driver.findElement(cartCounter).getText().trim();
            return Integer.parseInt(text);
        } catch (Exception e) {
            return 0;
        }
    }
}
