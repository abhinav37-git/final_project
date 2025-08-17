package pageobjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage {
    WebDriver driver;
    
    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }
    
    public void clickContinue() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement continueButton = wait.until(ExpectedConditions.elementToBeClickable(
            By.name("newOrder")));
        
        continueButton.click();
    }
    
    public void confirmOrder() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement confirmButton = wait.until(ExpectedConditions.elementToBeClickable(
            By.cssSelector("a.Button[href*='confirmed=true']")));
        
        confirmButton.click();
    }
    
    public boolean isThankYouMessageDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement thankYouMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("ul.messages li")));
            return thankYouMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public void returnToMainMenu() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement mainMenuLink = wait.until(ExpectedConditions.elementToBeClickable(
            By.cssSelector("#BackLink a[href*='Catalog.action']")));
        
        mainMenuLink.click();
    }
}
