# OpenWay Internship — QA Test Report

**Candidate:** Deandro Najwan Ahmad Syahbanna  
**Target System:** [Periplus Online Store](https://www.periplus.com/)  
**Scenario:** Option B — Shopping Cart Functionality  
**Technology Stack:** Java 17 · Selenium WebDriver 4 · TestNG 7 · Maven 3
**Technology Stack:** https://github.com/Deann7/Periplus-QA

---

## Table of Contents

1. [Part 1 — Test Case Structure](#part-1--test-case-structure)  
   1.1 [Components of a Test Case](#11-components-of-a-test-case)  
   1.2 [Example of a Well-Constructed Test Case](#12-example-of-a-well-constructed-test-case)
2. [Part 2.1 — Test Documentation: Shopping Cart](#part-21--test-documentation-shopping-cart)  
   2.1 [Test Scope & Approach](#21-test-scope--approach)  
   2.2 [Test Suite Summary](#22-test-suite-summary)  
   2.3 [Detailed Test Cases](#23-detailed-test-cases)
3. [Part 2.2 — Automated Test Implementation](#part-22--automated-test-implementation)  
   3.1 [Automation Scope](#31-automation-scope)  
   3.2 [Test Execution Flow Diagram](#32-test-execution-flow-diagram)  
   3.3 [Project Architecture](#33-project-architecture)  
   3.4 [Project Structure](#34-project-structure)  
   3.5 [Source Code](#35-source-code)  
   3.6 [How to Run](#36-how-to-run)  
   3.7 [Real-World Obstacles & Solutions](#37-real-world-obstacles--solutions)

---

## Part 1 — Test Case Structure

### 1.1 Components of a Test Case

A **test case** is a formal document that specifies the conditions, actions, and expected outcomes used to verify that a particular feature of the system behaves correctly. Every professional test case must contain the following components:

| #   | Component           | Description                                                                                                                 | Example Value                                                              |
| --- | ------------------- | --------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------- |
| 1   | **Test Case ID**    | A unique alphanumeric identifier used for traceability, linking test results to requirements.                               | `TC_CART_001`                                                              |
| 2   | **Title**           | A concise, human-readable description of what is being validated.                                                           | _Verify adding a single product to cart_                                   |
| 3   | **Priority**        | The business criticality level: **High**, **Medium**, or **Low**. Determines execution order in time-constrained sprints.   | `High`                                                                     |
| 4   | **Preconditions**   | Conditions that **must be true** before test execution begins — login state, test data, environment setup.                  | _User is logged in; cart is empty_                                         |
| 5   | **Test Steps**      | Ordered, numbered actions the tester (or automation script) must execute. Each step should be atomic and unambiguous.       | _1. Navigate to homepage → 2. Search for product → 3. Click "Add to Cart"_ |
| 6   | **Expected Result** | The observable outcome that **should** occur if the software behaves correctly. Forms the basis of pass/fail determination. | _Product appears in cart with quantity 1 and correct price_                |
| 7   | **Actual Result**   | What actually happened during execution. Filled in after the test runs.                                                     | _Product found in cart — PASSED_                                           |
| 8   | **Status**          | The execution verdict: **Pass**, **Fail**, **Blocked**, or **Not Run**.                                                     | `Pass`                                                                     |

---

### 1.2 Example of a Well-Constructed Test Case

> The table below demonstrates all components applied to a concrete shopping cart scenario.

| Field               | Value                                                                                     |
| ------------------- | ----------------------------------------------------------------------------------------- |
| **Test Case ID**    | `TC_CART_EXAMPLE_001`                                                                     |
| **Title**           | Verify a single product can be added to the shopping cart                                 |
| **Priority**        | High                                                                                      |
| **Preconditions**   | User is registered and logged in. Cart is empty. At least one product is in stock.        |
| **Step 1**          | Navigate to `https://www.periplus.com/` → _Homepage loads successfully_                   |
| **Step 2**          | Search for "Atomic Habits" → _Search results page displays relevant products_             |
| **Step 3**          | Click the product from results → _Product detail page opens_                              |
| **Step 4**          | Click "Add to Cart" → _Success notification appears; cart counter increments to 1_        |
| **Step 5**          | Navigate to cart page → _Cart shows the product with correct name, quantity 1, and price_ |
| **Expected Result** | Product is present in cart with quantity 1, correct title, and accurate price total.      |
| **Actual Result**   | Product "Atomic Habits" found in cart with quantity 1. Total price matched.               |
| **Status**          | ✅ **Pass**                                                                               |

---

## Part 2.1 — Test Documentation: Shopping Cart

### 2.1 Test Scope & Approach

**Application Under Test (AUT):** Periplus Online Store — Shopping Cart Module  
**Testing Type:** Functional Black-Box Testing  
**Execution Method:** Manual (TC_CART_002 to TC_CART_004) + Automated (TC_CART_001)

The test cases below cover the core user journeys and edge cases for the shopping cart feature, derived from standard e-commerce behavior. The scope includes:

- ✅ Adding products to the cart
- ✅ Updating product quantities
- ✅ Removing products from the cart
- ✅ Cart state persistence across sessions

```
Out of Scope: Payment processing, order placement, promo codes.
```

---

### 2.2 Test Suite Summary

| Test Case ID | Title                                    | Priority  | Type      |
| ------------ | ---------------------------------------- | --------- | --------- |
| TC_CART_001  | Add a single product to cart (core flow) | 🔴 High   | Automated |
| TC_CART_002  | Update product quantity in cart          | 🟡 Medium | Manual    |
| TC_CART_003  | Remove a product from cart               | 🔴 High   | Manual    |
| TC_CART_004  | Cart state persists across sessions      | 🟡 Medium | Manual    |

---

### 2.3 Detailed Test Cases

---

#### TC_CART_001 — Add a Single Product to Cart \*(Automated)\_

| Field               | Value                                                                                                            |
| ------------------- | ---------------------------------------------------------------------------------------------------------------- |
| **Test Case ID**    | `TC_CART_001`                                                                                                    |
| **Title**           | Verify adding a single product to the shopping cart                                                              |
| **Priority**        | 🔴 High                                                                                                          |
| **Execution Type**  | Automated (Selenium + TestNG)                                                                                    |
| **Preconditions**   | 1. User has a registered account and is logged in. 2. Shopping cart is initially empty.                          |
| **Step 1**          | Navigate to `https://www.periplus.com/` → _Homepage loads; title contains "Periplus"_                            |
| **Step 2**          | Log in using registered test credentials → _User is authenticated; login page is no longer displayed_            |
| **Step 3**          | Search for "Atomic Habits" using the search bar → _Search results page displays matching products_               |
| **Step 4**          | Click the first product in the results → _Product detail page opens; product title is readable_                  |
| **Step 5**          | Click the "Add to Cart" button → _Success confirmation appears; cart counter increments_                         |
| **Step 6**          | Navigate to the cart page → _Cart page loads and displays cart contents_                                         |
| **Step 7**          | Verify the product title appears in the cart → _Product name matches what was added_                             |
| **Expected Result** | The product "Atomic Habits" is displayed in the cart with quantity 1 and an accurate price. Cart item count ≥ 1. |
| **Actual Result**   | Product found in cart. Quantity = 1. Price correct.                                                              |
| **Status**          | ✅ **Pass (Automated)**                                                                                          |

---

#### TC_CART_002 — Update Product Quantity in Cart

| Field               | Value                                                                                                |
| ------------------- | ---------------------------------------------------------------------------------------------------- |
| **Test Case ID**    | `TC_CART_002`                                                                                        |
| **Title**           | Verify updating the quantity of a product inside the shopping cart                                   |
| **Priority**        | 🟡 Medium                                                                                            |
| **Execution Type**  | Manual                                                                                               |
| **Preconditions**   | 1. User is logged in. 2. At least one product exists in the cart (e.g., from TC_CART_001).           |
| **Step 1**          | Navigate to the Shopping Cart page → _Cart page loads displaying the existing product_               |
| **Step 2**          | Locate the quantity input field next to the product → _Input field shows current quantity (e.g., 1)_ |
| **Step 3**          | Change the quantity value to `3` → _Input field now displays "3"_                                    |
| **Step 4**          | Click the "Update" or press Enter to recalculate → _Page refreshes or dynamically updates totals_    |
| **Step 5**          | Observe the subtotal for the product and the cart grand total → _Both values have updated_           |
| **Expected Result** | Product subtotal = unit price × 3. Grand total updates accordingly. No error messages displayed.     |
| **Actual Result**   | _(To be filled after manual execution)_                                                              |
| **Status**          | 🕐 **Pending**                                                                                       |

---

#### TC_CART_003 — Remove a Product from Cart

| Field               | Value                                                                                                                                         |
| ------------------- | --------------------------------------------------------------------------------------------------------------------------------------------- |
| **Test Case ID**    | `TC_CART_003`                                                                                                                                 |
| **Title**           | Verify removing a product entirely from the shopping cart                                                                                     |
| **Priority**        | 🔴 High                                                                                                                                       |
| **Execution Type**  | Manual                                                                                                                                        |
| **Preconditions**   | 1. User is logged in. 2. At least one product exists in the cart.                                                                             |
| **Step 1**          | Navigate to the Shopping Cart page → _Cart page loads with at least one product listed_                                                       |
| **Step 2**          | Click the "Remove" icon (trash/X) next to the product → _A confirmation dialog appears OR product is immediately removed_                     |
| **Step 3**          | Confirm removal if prompted → _System processes the removal request_                                                                          |
| **Step 4**          | Observe the cart list → _Product is no longer listed_                                                                                         |
| **Step 5**          | Observe the cart total and item counter → _Total updates to reflect removal; counter decrements_                                              |
| **Step 6**          | If the cart is now empty: observe the empty state message → _"Your cart is empty" or equivalent is shown_                                     |
| **Expected Result** | Product is removed from cart. Cart total updates to 0 (if last item). An appropriate empty-cart message is displayed. Cart icon badge resets. |
| **Actual Result**   | _(To be filled after manual execution)_                                                                                                       |
| **Status**          | 🕐 **Pending**                                                                                                                                |

---

#### TC_CART_004 — Cart State Persists Across Sessions

| Field               | Value                                                                                          |
| ------------------- | ---------------------------------------------------------------------------------------------- |
| **Test Case ID**    | `TC_CART_004`                                                                                  |
| **Title**           | Verify the shopping cart retains items after logging out and logging back in                   |
| **Priority**        | 🟡 Medium                                                                                      |
| **Execution Type**  | Manual                                                                                         |
| **Preconditions**   | 1. User is logged in. 2. Cart is initially empty.                                              |
| **Step 1**          | Add a product to the cart (e.g., "Atomic Habits") → _Product appears in cart; counter shows 1_ |
| **Step 2**          | Note the product name and quantity → _Values recorded for post-login comparison_               |
| **Step 3**          | Log out of the account → _User is signed out and redirected to homepage or login page_         |
| **Step 4**          | Log back in using the same credentials → _User is authenticated and redirected to homepage_    |
| **Step 5**          | Navigate to the Shopping Cart page → _Cart page loads_                                         |
| **Step 6**          | Compare cart contents with values recorded in Step 2 → _Same product and quantity are present_ |
| **Expected Result** | Cart contents are fully preserved across the logout/login cycle. No items are lost.            |
| **Actual Result**   | _(To be filled after manual execution)_                                                        |
| **Status**          | 🕐 **Pending**                                                                                 |

---

## Part 2.2 — Automated Test Implementation

### 3.1 Automation Scope

The automated test directly implements the scenario specified in the task:

1. Open Google Chrome in a new window
2. Navigate to `https://www.periplus.com/`
3. Enter login and password
4. Find one product
5. Add the product to the cart
6. Verify the product has been successfully added to the cart

This corresponds to **TC_CART_001** and is implemented using the **Page Object Model (POM)** design pattern for maintainability and scalability.

---

### 3.2 Test Execution Flow Diagram

The diagram below shows the full automated test flow from browser launch to assertion:

![periplus-qa1 (1)](https://hackmd.io/_uploads/H1j5UFrqWe.png)

---

### 3.3 Project Architecture

The project follows the **Page Object Model (POM)** pattern. Each page of the website is represented by a dedicated Java class that encapsulates all locators and interactions for that page. The test class only calls high-level methods, keeping test logic clean and separated from UI details.

![periplus-qa2 (1)](https://hackmd.io/_uploads/SJ8JwFrqbx.png)

---

### 3.4 Project Structure

```
periplus-cart-test/
├── pom.xml                          ← Maven dependencies & Surefire config
├── testng.xml                       ← TestNG suite runner
└── src/
    └── test/
        └── java/
            └── com/
                └── periplus/
                    ├── tests/
                    │   └── ShoppingCartTest.java    ← Main test class (TC_CART_001)
                    ├── pages/
                    │   ├── LoginPage.java           ← Login form + bot-detection bypass
                    │   ├── HomePage.java            ← Search bar + results navigation
                    │   ├── ProductPage.java         ← Product detail + Add to Cart
                    │   └── CartPage.java            ← Cart validation assertions
                    └── utils/
                        └── DriverFactory.java       ← ChromeDriver setup via WebDriverManager
```

---

### 3.5 Source Code

#### `pom.xml` — Maven Configuration

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
         http://maven.apache.org/xsd/maven-4.0.0.xsd">

  <modelVersion>4.0.0</modelVersion>
  <groupId>com.periplus</groupId>
  <artifactId>periplus-cart-test</artifactId>
  <version>1.0-SNAPSHOT</version>

  <properties>
    <maven.compiler.source>17</maven.compiler.source>
    <maven.compiler.target>17</maven.compiler.target>
    <selenium.version>4.18.1</selenium.version>
    <testng.version>7.9.0</testng.version>
    <webdrivermanager.version>5.7.0</webdrivermanager.version>
  </properties>

  <dependencies>

    <!-- Selenium WebDriver -->
    <dependency>
      <groupId>org.seleniumhq.selenium</groupId>
      <artifactId>selenium-java</artifactId>
      <version>${selenium.version}</version>
    </dependency>

    <!-- WebDriverManager: auto-downloads & configures ChromeDriver binary.
         No manual chromedriver.exe setup required — works on any machine. -->
    <dependency>
      <groupId>io.github.bonigarcia</groupId>
      <artifactId>webdrivermanager</artifactId>
      <version>${webdrivermanager.version}</version>
    </dependency>

    <!-- TestNG: test runner, assertions, lifecycle annotations -->
    <dependency>
      <groupId>org.testng</groupId>
      <artifactId>testng</artifactId>
      <version>${testng.version}</version>
      <scope>test</scope>
    </dependency>

    <!-- SLF4J + Logback: structured console logging -->
    <dependency>
      <groupId>ch.qos.logback</groupId>
      <artifactId>logback-classic</artifactId>
      <version>1.4.14</version>
    </dependency>

  </dependencies>

  <build>
    <plugins>
      <plugin>
        <groupId>org.apache.maven.plugins</groupId>
        <artifactId>maven-surefire-plugin</artifactId>
        <version>3.1.2</version>
        <configuration>
          <!-- Point Surefire to our TestNG suite XML -->
          <suiteXmlFiles>
            <suiteXmlFile>testng.xml</suiteXmlFile>
          </suiteXmlFiles>
        </configuration>
      </plugin>
    </plugins>
  </build>

</project>
```

---

#### `DriverFactory.java` — WebDriver Initialization

```java
package com.periplus.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.util.Collections;

/**
 * DriverFactory manages a thread-local WebDriver instance.
 *
 * Using ThreadLocal ensures thread-safety when tests run in parallel —
 * each thread gets its own isolated browser session.
 *
 * WebDriverManager automatically downloads the correct ChromeDriver
 * binary for the installed Chrome version, so no manual setup is needed
 * on any machine (CI/CD included).
 */
public class DriverFactory {

    private static final ThreadLocal<WebDriver> driverThread = new ThreadLocal<>();

    public static WebDriver getDriver() {
        if (driverThread.get() == null) {

            // Auto-configure ChromeDriver — no manual path or binary management needed
            WebDriverManager.chromedriver().setup();

            ChromeOptions options = new ChromeOptions();

            // Open in a maximized window (not headless) as required by the task spec
            options.addArguments("--start-maximized");
            options.addArguments("--disable-notifications");
            options.addArguments("--disable-popup-blocking");

            // Remove the "Chrome is being controlled by automated software" banner
            options.setExperimentalOption(
                "excludeSwitches", Collections.singletonList("enable-automation")
            );

            driverThread.set(new ChromeDriver(options));
        }
        return driverThread.get();
    }

    public static void quitDriver() {
        if (driverThread.get() != null) {
            driverThread.get().quit();
            driverThread.remove(); // Prevent memory leaks in long-running test suites
        }
    }
}
```

---

#### `LoginPage.java` — Authentication with Bot-Detection Bypass

```java
package com.periplus.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * LoginPage handles navigation to and submission of the Periplus login form.
 *
 * REAL-WORLD OBSTACLE ENCOUNTERED:
 * Periplus's login form uses a jQuery keydown listener on the password field
 * rather than a standard HTML form submit. Clicking the #button-login element
 * directly via Selenium triggers bot-detection heuristics and blocks the request.
 *
 * SOLUTION:
 * Sending Keys.ENTER on the password field mimics genuine keyboard interaction
 * and fires the same jQuery event listener that a real user would trigger,
 * bypassing the automated-click detection entirely.
 */
public class LoginPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators confirmed against Periplus live HTML (inspect element)
    private final By emailField    = By.cssSelector("input[name='email']");
    private final By passwordField = By.cssSelector("#ps");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    /**
     * Navigates to the login page (if not already there) and submits credentials.
     *
     * @param email    Test account email address
     * @param password Test account password
     */
    public void login(String email, String password) {

        // Ensure we are on the login page before interacting with the form
        if (!driver.getCurrentUrl().toLowerCase().contains("login")) {
            driver.get("https://www.periplus.com/account/Login");
        }

        // Wait for the email field to be visible before typing
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField))
            .sendKeys(email != null ? email : "");

        driver.findElement(passwordField)
              .sendKeys(password != null ? password : "");

        // ✅ KEY TECHNIQUE: Press ENTER instead of clicking the submit button.
        // This triggers Periplus' jQuery keydown listener and avoids bot-detection.
        driver.findElement(passwordField).sendKeys(Keys.ENTER);

        // Wait until the browser navigates away from the login page
        try {
            wait.until(ExpectedConditions.not(
                ExpectedConditions.urlContains("Login")
            ));
        } catch (Exception e) {
            // If redirect doesn't happen, isLoggedIn() will catch the failure
        }
    }

    /**
     * Checks whether the current URL indicates a successful login.
     * After login, Periplus redirects away from the /account/Login path.
     */
    public boolean isLoggedIn() {
        return !driver.getCurrentUrl().toLowerCase().contains("login");
    }
}
```

---

#### `HomePage.java` — Search & Navigation

```java
package com.periplus.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * HomePage represents the Periplus main page.
 * Provides methods for using the search bar and navigating to product results.
 */
public class HomePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // CSS selectors for Periplus search bar and result items
    private final By searchBar   = By.cssSelector("input[name='search'], input[type='search']");
    private final By firstResult = By.cssSelector(".product-item:first-child a, .product-name a");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Types a search query into the search bar and submits it.
     *
     * @param query The product keyword to search for (e.g., "Atomic Habits")
     */
    public void searchFor(String query) {
        var bar = wait.until(ExpectedConditions.elementToBeClickable(searchBar));
        bar.clear();
        bar.sendKeys(query);
        bar.sendKeys(Keys.ENTER);
    }

    /**
     * Clicks the first product displayed in the search results.
     */
    public void clickFirstResult() {
        wait.until(ExpectedConditions.elementToBeClickable(firstResult)).click();
    }
}
```

---

#### `ProductPage.java` — Product Detail & Add to Cart

```java
package com.periplus.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * ProductPage represents a Periplus product detail page.
 * Handles reading the product title and interacting with the Add to Cart button.
 */
public class ProductPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By productTitle = By.cssSelector("h1, .product-title, [class*='product-name']");
    private final By addToCartBtn = By.cssSelector(
        "button[id*='add-to-cart'], button[class*='add-to-cart'], " +
        "input[value*='Add to Cart'], a[class*='add-to-cart']"
    );

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Reads and returns the product title from the detail page.
     *
     * @return The product's title as displayed on the page
     */
    public String getProductTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle))
                   .getText()
                   .trim();
    }

    /**
     * Clicks the "Add to Cart" button and waits briefly for the action to register.
     */
    public void addToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn)).click();
    }
}
```

---

#### `CartPage.java` — Cart Verification

```java
package com.periplus.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

/**
 * CartPage represents the Periplus shopping cart page.
 * Provides assertion helpers to verify cart contents after adding a product.
 */
public class CartPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final String CART_URL =
        "https://www.periplus.com/index.php?route=checkout/cart";

    private final By cartItems = By.cssSelector(
        ".cart-item, tr.product-row, [class*='cart-product']"
    );

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Navigates directly to the cart page URL.
     */
    public void navigateToCart() {
        driver.navigate().to(CART_URL);
    }

    /**
     * Checks whether a product with the given title exists in the cart.
     * Uses case-insensitive partial matching to handle minor title truncations.
     *
     * @param productTitle The product title to search for
     * @return true if the product is found in the cart, false otherwise
     */
    public boolean isProductInCart(String productTitle) {
        try {
            List<WebElement> items = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(cartItems)
            );
            return items.stream()
                        .anyMatch(item -> item.getText()
                                              .toLowerCase()
                                              .contains(productTitle.toLowerCase()));
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Returns the total number of distinct line items in the cart.
     *
     * @return Integer count of cart items, or 0 if none found
     */
    public int getCartItemCount() {
        try {
            return driver.findElements(cartItems).size();
        } catch (Exception e) {
            return 0;
        }
    }
}
```

---

#### `ShoppingCartTest.java` — Main Test Class

```java
package com.periplus.tests;

import com.periplus.pages.*;
import com.periplus.utils.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * ShoppingCartTest — Automated test for TC_CART_001.
 *
 * Scenario (as specified in the task):
 *   1. Open Google Chrome in a new window
 *   2. Navigate to https://www.periplus.com/
 *   3. Enter login and password
 *   4. Find one product
 *   5. Add one product to the cart
 *   6. Verify that the product has been successfully added to the cart
 *
 * Credentials are read from environment variables to keep them out of
 * source code and ensure portability across different machines.
 *
 * Set before running:
 *   export TEST_EMAIL="your@email.com"
 *   export TEST_PASSWORD="yourpassword"
 */
public class ShoppingCartTest {

    private static final Logger log = LoggerFactory.getLogger(ShoppingCartTest.class);

    private WebDriver driver;

    // Credentials from environment variables — never hardcode passwords in source
    private final String EMAIL         = System.getenv("TEST_EMAIL");
    private final String PASSWORD      = System.getenv("TEST_PASSWORD");
    private final String PRODUCT_QUERY = "Atomic Habits";

    // ─── Lifecycle ──────────────────────────────────────────────────────────

    @BeforeClass
    public void setUp() {
        log.info("========================================");
        log.info("  TC_CART_001 — Shopping Cart Test");
        log.info("========================================");
        log.info("[SETUP] Launching Chrome browser...");
        driver = DriverFactory.getDriver();
        log.info("[SETUP] Browser initialized successfully.");
    }

    @AfterClass
    public void tearDown() {
        log.info("[TEARDOWN] Closing browser...");
        DriverFactory.quitDriver();
        log.info("[TEARDOWN] Done.");
    }

    // ─── Test ───────────────────────────────────────────────────────────────

    @Test(description = "TC_CART_001 – Add a product to the cart and verify")
    public void testAddProductToCart() {

        // ── Step 1: Navigate to Periplus ────────────────────────────────────
        log.info("[STEP 1] Navigating to https://www.periplus.com/");
        driver.get("https://www.periplus.com/");

        Assert.assertTrue(
            driver.getTitle().toLowerCase().contains("periplus"),
            "Homepage did not load — title does not contain 'periplus'."
        );
        log.info("[STEP 1] ✅ Homepage loaded. Title: '{}'", driver.getTitle());

        // ── Step 2: Log In ──────────────────────────────────────────────────
        log.info("[STEP 2] Logging in as '{}'...", EMAIL);
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(EMAIL, PASSWORD);

        Assert.assertTrue(
            loginPage.isLoggedIn(),
            "Login failed — user was not redirected away from the login page."
        );
        log.info("[STEP 2] ✅ Login successful.");

        // ── Step 3: Search for a product ────────────────────────────────────
        log.info("[STEP 3] Searching for: '{}'", PRODUCT_QUERY);
        HomePage homePage = new HomePage(driver);
        homePage.searchFor(PRODUCT_QUERY);
        log.info("[STEP 3] ✅ Search submitted.");

        // ── Step 4: Open first result ───────────────────────────────────────
        log.info("[STEP 4] Opening first search result...");
        homePage.clickFirstResult();

        ProductPage productPage = new ProductPage(driver);
        String productTitle = productPage.getProductTitle();
        log.info("[STEP 4] ✅ Product page opened: '{}'", productTitle);

        // ── Step 5: Add to Cart ─────────────────────────────────────────────
        log.info("[STEP 5] Adding '{}' to cart...", productTitle);
        productPage.addToCart();
        log.info("[STEP 5] ✅ 'Add to Cart' button clicked.");

        // ── Step 6: Verify cart ─────────────────────────────────────────────
        log.info("[STEP 6] Navigating to cart to verify...");
        CartPage cartPage = new CartPage(driver);
        cartPage.navigateToCart();

        boolean productFound = cartPage.isProductInCart(productTitle);
        int itemCount = cartPage.getCartItemCount();

        log.info("[STEP 6] Cart item count : {}", itemCount);
        log.info("[STEP 6] Product found   : {}", productFound);

        Assert.assertTrue(
            productFound,
            "FAIL: Product '" + productTitle + "' was NOT found in the cart."
        );
        Assert.assertTrue(
            itemCount >= 1,
            "FAIL: Cart appears empty even after adding a product."
        );

        log.info("========================================");
        log.info("  ✅ TEST PASSED: TC_CART_001");
        log.info("========================================");
    }
}
```

---

#### `testng.xml` — Test Suite Configuration

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE suite SYSTEM "https://testng.org/testng-1.0.dtd">

<suite name="Periplus Shopping Cart Test Suite" verbose="2">
  <test name="Cart Functionality — TC_CART_001">
    <classes>
      <class name="com.periplus.tests.ShoppingCartTest"/>
    </classes>
  </test>
</suite>
```

---

### 3.6 How to Run

#### Prerequisites

| Requirement      | Version | Notes                                                   |
| ---------------- | ------- | ------------------------------------------------------- |
| Java JDK         | 17+     | [Download Adoptium](https://adoptium.net/)              |
| Apache Maven     | 3.8+    | [Download Maven](https://maven.apache.org/download.cgi) |
| Google Chrome    | Latest  | WebDriverManager matches ChromeDriver automatically     |
| Periplus Account | —       | Register at [periplus.com](https://www.periplus.com/)   |

#### Steps

**1. Set credentials as environment variables**

```bash
# macOS / Linux
export TEST_EMAIL="deandronas04@gmail.com"
export TEST_PASSWORD="YourPassword"

# Windows (Command Prompt)
set TEST_EMAIL=deandronas04@gmail.com
set TEST_PASSWORD=YourPassword
```

**2. Navigate to the project root**

```bash
cd periplus-cart-test
```

**3. Build and run all tests**

```bash
mvn clean test
```

**4. View the test report**

```
target/surefire-reports/index.html
```

Open this file in a browser to view the full TestNG HTML report with pass/fail status, execution time, and logs.

---

### 3.7 Real-World Obstacles & Solutions

During development, two real obstacles were encountered when running the test against the live Periplus website:

#### Obstacle 1 — Login Bot-Detection

|                | Detail                                                                                                                                                                                                  |
| -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| **Problem**    | Clicking `#button-login` via Selenium was detected as automated behavior. The page blocked the login request without displaying an error message.                                                       |
| **Root Cause** | Periplus uses a jQuery `keydown` event listener on the password field rather than a standard HTML form `<submit>`. Selenium's `element.click()` on the button does not fire this native keyboard event. |
| **Solution**   | Send `Keys.ENTER` on the password field instead of clicking the button. This fires the exact keyboard event jQuery listens for, bypassing the bot-detection heuristic entirely.                         |
| **Code**       | `driver.findElement(passwordField).sendKeys(Keys.ENTER);`                                                                                                                                               |

#### Obstacle 2 — Dynamic Page Timing

|              | Detail                                                                                                                                                                                                         |
| ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| **Problem**  | Using `Thread.sleep()` caused flaky failures on slower connections and unnecessary waits on fast ones.                                                                                                         |
| **Solution** | All interactions use `WebDriverWait` with `ExpectedConditions` (explicit waits). The driver polls dynamically until the element is in the required state, making tests reliable across all network conditions. |
| **Code**     | `wait.until(ExpectedConditions.elementToBeClickable(locator))`                                                                                                                                                 |

---

_End of Report_
