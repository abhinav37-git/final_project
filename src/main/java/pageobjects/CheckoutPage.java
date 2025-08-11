package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage {
	WebDriver driver;
	
    // Payment details
    @FindBy(name = "order.cardType")
    private WebElement cardTypeSelect;
    @FindBy(name = "order.creditCard")
    private WebElement creditCardInput;
    @FindBy(name = "order.expiryDate")
    private WebElement expiryDateInput;
    
    // Billing address fields
    @FindBy(name = "order.billToFirstName")
    private WebElement billFirstName;
    @FindBy(name = "order.billToLastName")
    private WebElement billLastName;
    @FindBy(name = "order.billAddress1")
    private WebElement billAddress1;
    @FindBy(name = "order.billAddress2")
    private WebElement billAddress2;
    @FindBy(name = "order.billCity")
    private WebElement billCity;
    @FindBy(name = "order.billState")
    private WebElement billState;
    @FindBy(name = "order.billZip")
    private WebElement billZip;
    @FindBy(name = "order.billCountry")
    private WebElement billCountry;
	
    // Continue button on billing page
    @FindBy(name = "newOrder")
    private WebElement continueBtn;
	
    // Confirm button on confirm page
    @FindBy(css = "#Catalog a.Button[href*='newOrder&confirmed=true']")
    private WebElement confirmBtn;
    
    // Thank you message on final page
    @FindBy(css = "#Content ul.messages li")
    private WebElement thankYouMessage;
	
	public CheckoutPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
    public void fillBillingDetailsAndContinue(String firstName, String lastName, String address1, String city,
                                              String state, String zip, String country) {
        billFirstName.clear();
        billFirstName.sendKeys(firstName);
        billLastName.clear();
        billLastName.sendKeys(lastName);
        billAddress1.clear();
        billAddress1.sendKeys(address1);
        billCity.clear();
        billCity.sendKeys(city);
        billState.clear();
        billState.sendKeys(state);
        billZip.clear();
        billZip.sendKeys(zip);
        billCountry.clear();
        billCountry.sendKeys(country);
        continueBtn.click();
	}
	
    public void confirmOrder() {
        confirmBtn.click();
    }

	public boolean isThankYouMessageDisplayed() {
		return thankYouMessage.isDisplayed();
	}
}
