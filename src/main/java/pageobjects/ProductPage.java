package pageobjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {
    WebDriver driver;
    
    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }
    
    public void addToCart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        

        if (!driver.getCurrentUrl().contains("viewProduct")) {
            WebElement firstProduct = driver.findElement(By.cssSelector("#Catalog table tbody tr td a[href*='viewProduct']"));
            firstProduct.click();
            

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        

        WebElement addToCartButton = wait.until(ExpectedConditions.elementToBeClickable(
            By.cssSelector("a.Button[href*='addItemToCart']")));
        
        addToCartButton.click();
    }
}
