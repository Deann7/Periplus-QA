package com.periplus.pages;


import com.periplus.utils.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;


public class HomePage {


    private final WebDriver driver;
    private final WebDriverWait wait;


    private final By searchBar     = By.cssSelector("input[name='search'], input[type='search']");
    private final By firstResult   = By.cssSelector(".product-item:first-child a, .product-name a");


    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(15));
    }


    /** Types the query into the search bar and submits it. */
    public void searchFor(String query) {
        WebElement bar = wait.until(
            ExpectedConditions.elementToBeClickable(searchBar));
        bar.clear();
        bar.sendKeys(query);
        bar.sendKeys(Keys.ENTER);
    }


    /** Clicks the first product in search results. */
    public void clickFirstResult() {
        wait.until(ExpectedConditions.elementToBeClickable(firstResult)).click();
    }
}

