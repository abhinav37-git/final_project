package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pageobjects.CartPage;
import pageobjects.CheckoutPage;
import pageobjects.EnterStorePage;
import pageobjects.HomePage;
import pageobjects.ProductPage;
import pageobjects.SearchResultPage;
import pageobjects.SignInPage;

public class SimplePetStoreTest {
    WebDriver driver;
    
    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        return new Object[][] {
            {"j2ee", "j2ee"}
        };
    }
    
    @BeforeMethod
    @Parameters("browser")
    public void setup(String browser) {
        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        }
        
        driver.manage().window().maximize();
        driver.get("https://petstore.octoperf.com");
    }
    
    @Test(dataProvider = "loginData")
    public void testCompleteShoppingFlow(String username, String password) {
        // Step 1: Enter the store
        EnterStorePage enterStorePage = new EnterStorePage(driver);
        enterStorePage.clickEnterStore();
        
        // Step 2: Sign in
        HomePage homePage = new HomePage(driver);
        homePage.clickSignIn();
        
        SignInPage signInPage = new SignInPage(driver);
        signInPage.login(username, password);
        
        // Verify login was successful
        Assert.assertTrue(homePage.isLoggedIn(), "Login failed for user: " + username);
        
        // Step 3: Search for product
        homePage.searchProduct("Fish");
        
        // Step 4: Click on first product from search results
        SearchResultPage searchResultPage = new SearchResultPage(driver);
        searchResultPage.clickFirstProduct();
        
        // Step 5: Add product to cart
        ProductPage productPage = new ProductPage(driver);
        productPage.addToCart();
        
        // Step 6: Proceed to checkout
        CartPage cartPage = new CartPage(driver);
        cartPage.proceedToCheckout();
        
        // Step 7: Complete checkout process
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.clickContinue();
        checkoutPage.confirmOrder();
        
        // Verify order was successful
        Assert.assertTrue(checkoutPage.isThankYouMessageDisplayed(), "Order confirmation message not displayed");
        
        // Step 8: Return to home page
        checkoutPage.returnToMainMenu();
        
        // Step 9: Sign out
        homePage.signOut();
    }
    
    @AfterMethod
    public void cleanup() {
        if (driver != null) {
            driver.quit();
        }
    }
}
