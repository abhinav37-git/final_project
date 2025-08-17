package pageobjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
    WebDriver driver;
    
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }
    
    public void clickSignIn() {
        WebElement signInLink = driver.findElement(By.linkText("Sign In"));
        signInLink.click();
    }
    
    public void searchProduct(String productName) {
        WebElement searchBox = driver.findElement(By.name("keyword"));
        searchBox.clear();
        searchBox.sendKeys(productName);
        
        WebElement searchButton = driver.findElement(By.name("searchProducts"));
        searchButton.click();
    }
    
    public boolean isLoggedIn() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement signOutLink = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Sign Out")));
            return signOutLink.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public void signOut() {
        WebElement signOutLink = driver.findElement(By.linkText("Sign Out"));
        signOutLink.click();
    }
}
