package com.periplus.pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;


public class CartPage {


    private final WebDriver driver;
    private final WebDriverWait wait;
    private static final String CART_URL = "https://www.periplus.com/index.php?route=checkout/cart";


    private final By cartItems   = By.cssSelector(".cart-item, tr.product-row, [class*='cart-product']");
    private final By cartEmpty   = By.cssSelector(".empty-cart, [class*='empty']");
    private final By productName = By.cssSelector(".cart-item .product-name, td.name a");


    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(15));
    }


    public void navigateToCart() {
        driver.navigate().to(CART_URL);
    }


    public boolean isProductInCart(String productTitle) {
        try {
            List<WebElement> items = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(cartItems));
            return items.stream()
                .anyMatch(item -> item.getText().toLowerCase()
                    .contains(productTitle.toLowerCase()));
        } catch (Exception e) {
            return false;
        }
    }


    public int getCartItemCount() {
        try {
            return driver.findElements(cartItems).size();
        } catch (Exception e) {
            return 0;
        }
    }
}

