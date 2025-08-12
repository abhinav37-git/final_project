package pageobjects;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchPage {
	private static final Logger logger = LogManager.getLogger(SearchPage.class);
	WebDriver driver;
	
    @FindBy(xpath="//*[@id='SearchContent']//descendant::input[@name='keyword']")
	WebElement searchInput;
    
    @FindBy(xpath="//input[@name='keyword']/following-sibling::input[@name='searchProducts']")
    WebElement searchBtn;
    


    @FindBy(css = "#Catalog table tbody tr td a[href*='viewProduct']")
    private WebElement firstProductLink;
	
	public SearchPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void searchProduct(String searchkey) {
		searchInput.clear();
        logger.info("Searching for item: " + searchkey);
		searchInput.sendKeys(searchkey);
		searchBtn.click();
		
		logger.debug("Search item found");
	}

    public void openFirstSearchResultProduct() {
        logger.info("Opening first product from search results");
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", firstProductLink);
    }
}

