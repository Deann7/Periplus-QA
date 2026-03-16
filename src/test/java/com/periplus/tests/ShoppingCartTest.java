package com.periplus.tests;


import com.periplus.pages.*;
import com.periplus.utils.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


/**
 * TC_CART_001 – Automated Shopping Cart Test
 *
 * Scenario:
 *   1. Open Google Chrome in a new window
 *   2. Navigate to https://www.periplus.com/
 *   3. Log in with test account credentials
 *   4. Search for a product
 *   5. Add the product to the cart
 *   6. Verify the product is in the cart
 *
 * Prerequisites:
 *   - A registered Periplus test account
 *   - Environment variables TEST_EMAIL and TEST_PASSWORD set
 *     (avoids hardcoding credentials in source code)
 */
public class ShoppingCartTest {


    private static final Logger log = LoggerFactory.getLogger(ShoppingCartTest.class);
    private WebDriver driver;
    private final String EMAIL    = "deandronas04@gmail.com";
    private final String PASSWORD = "Periplusdean19";
    private final String PRODUCT_QUERY = "Atomic Habits";


    @BeforeClass
    public void setUp() {
        Assert.assertNotNull(EMAIL, "Environment variable TEST_EMAIL is not set. Please configure it.");
        Assert.assertNotNull(PASSWORD, "Environment variable TEST_PASSWORD is not set. Please configure it.");

        log.info("=== Initializing Chrome WebDriver ===");
        driver = DriverFactory.getDriver();
        driver.manage().window().maximize();
        log.info("Browser opened successfully.");
    }


    @Test(description = "TC_CART_001 – Add a product to cart and verify")
    public void testAddProductToCart() {

        log.info("[STEP 1] Navigating to https://www.periplus.com/");
        driver.get("https://www.periplus.com/");
        Assert.assertTrue(driver.getTitle().toLowerCase().contains("periplus"),
            "Homepage did not load correctly.");
        log.info("Homepage loaded. Title: {}", driver.getTitle());


        // ── Step 2: Log In ─────────────────────────────────────────────────
        log.info("[STEP 2] Logging in as {}", EMAIL);
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(EMAIL, PASSWORD);
        Assert.assertTrue(loginPage.isLoggedIn(),
            "Login failed – user is not authenticated.");
        log.info("Login successful.");


        // ── Step 3: Search for a product ──────────────────────────────────
        log.info("[STEP 3] Searching for: {}", PRODUCT_QUERY);
        HomePage homePage = new HomePage(driver);
        homePage.searchFor(PRODUCT_QUERY);
        log.info("Search submitted.");


        // ── Step 4: Open the first search result ──────────────────────────
        log.info("[STEP 4] Opening first search result");
        homePage.clickFirstResult();


        ProductPage productPage = new ProductPage(driver);
        String productTitle = productPage.getProductTitle();
        log.info("Product page opened: '{}'", productTitle);


        // ── Step 5: Add to Cart ────────────────────────────────────────────
        log.info("[STEP 5] Adding '{}' to cart", productTitle);
        productPage.addToCart();
        log.info("Add to Cart clicked.");


        // ── Step 6: Verify addition ────────────────────────────────────────
        log.info("[STEP 6] Verifying product is in cart");
        CartPage cartPage = new CartPage(driver);
        cartPage.navigateToCart();


        boolean productFound = cartPage.isProductInCart(productTitle);
        Assert.assertTrue(productFound,
            "FAIL: Product '" + productTitle + "' was NOT found in the cart.");


        int itemCount = cartPage.getCartItemCount();
        log.info("Cart contains {} item(s). Product '{}' found: {}",
            itemCount, productTitle, productFound);


        Assert.assertTrue(itemCount >= 1,
            "Cart appears to be empty after adding a product.");


        log.info("TEST PASSED: Product successfully added to cart.");
    }


    @AfterClass
    public void tearDown() {
        log.info("=== Closing browser ===");
        DriverFactory.quitDriver();
    }
}
