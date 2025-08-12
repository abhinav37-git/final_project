package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class ProductPage {
	
	WebDriver driver;
	
    // Add to Cart button on the product details page
    @FindBy(css = "a.Button[href*='addItemToCart']")
    WebElement addToCartBtn;

    @FindBy(css = "#Cart a.Button[href*='newOrderForm']")
    WebElement proceedToCheckoutBtn;
	
	public ProductPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void addToCart() {
		addToCartBtn.click();
	}

	public void checkout() {
		proceedToCheckoutBtn.click();
	}
}
