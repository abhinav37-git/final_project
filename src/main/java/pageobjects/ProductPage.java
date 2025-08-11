package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class ProductPage {
	
	WebDriver driver;
	
    // After opening a product (e.g., Goldfish), the item table shows "Add to Cart" links
    @FindBy(css = "#Catalog a.Button[href*='addItemToCart']")
    WebElement addToCartBtn;
	
    // In Cart page
    @FindBy(css = "#Cart a.Button[href*='newOrderForm']")
    WebElement proceedToCheckoutBtn;
	
	public ProductPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void checkout() {
        proceedToCheckoutBtn.click();
	}
	
	public void addToCart() {
		addToCartBtn.click();
	}
}
