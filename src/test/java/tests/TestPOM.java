package tests;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pageobjects.CheckoutPage;
import pageobjects.ConfigUtil;
import pageobjects.HomePage;
import pageobjects.LoginPage;
import pageobjects.ProductPage;
import pageobjects.SearchPage;

public class TestPOM {
	
		private static final Logger logger = LogManager.getLogger(TestPOM.class);
	WebDriver driver;
	
	@Parameters("browser")
	@BeforeClass
	public void setup(@Optional("chrome")String browser) {
		if(browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}else if(browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}else {
			throw new IllegalArgumentException("Unsupported browser: "+browser);
		}
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.get(ConfigUtil.getUrl());
	}
	
	@DataProvider(name="loginData")
	public Object[][] loginDataProvider() throws Exception{
		String excelPath = "src/test/resources/testdata.xlsx";
		return ExcelDataTest.getTestData(excelPath, "Sheet1");
	}
	
    @Test(dataProvider="loginData")
    public void testFullE2EFlow(String username, String password) {
		logger.info("Test started for user: "+ username);
        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);
        SearchPage search = new SearchPage(driver);
        ProductPage product = new ProductPage(driver);
        CheckoutPage checkout = new CheckoutPage(driver);
		
        home.enterStore();
        logger.debug("Entered the store");
		
        login.login(username, password);
        Assert.assertTrue(login.isLoggedIn(), "Login did not succeed (Sign Out not visible)");
        logger.debug("Login Complete");
		
        search.searchProduct(ConfigUtil.getSearchTerm());
		search.openFirstSearchResultProduct();
		logger.info("Searched and opened first " + ConfigUtil.getSearchTerm() + " product");
		
        product.addToCart();
        logger.info("Added product to cart");

        product.checkout();
        logger.info("Proceed to checkout page");

        // Billing details are prefilled on this app, just continue
        Assert.assertTrue(checkout.isPaymentDetailsVisible(), "Payment Details page not visible after checkout");
        checkout.clickContinueOnBilling();
        logger.info("Billing page continued");

        checkout.confirmOrder();
        logger.info("Order confirmed");

        Assert.assertTrue(checkout.isThankYouMessageDisplayed(), "Thank you confirmation was not displayed");
        logger.info("Order submitted and Thank You message verified");
        
        // Return to main menu after order confirmation
        checkout.returnToMainMenu();
        logger.info("Returned to main menu");
        
        // Sign out
        login.signOut();
        logger.info("User signed out successfully");
	}
	
	@AfterClass
	public void tearDown() {
		if(driver!=null) {
			driver.quit();
		}
	}
}
