package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class EnterStorePage {
    WebDriver driver;
    
    public EnterStorePage(WebDriver driver) {
        this.driver = driver;
    }
    
    public void clickEnterStore() {
        WebElement enterStoreLink = driver.findElement(By.linkText("Enter the Store"));
        enterStoreLink.click();
    }
}
