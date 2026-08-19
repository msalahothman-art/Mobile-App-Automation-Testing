package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class HomePage {
    AndroidDriver driver;
    public HomePage(AndroidDriver driver) {
        this.driver = driver;
    }
    //Locators
    private By userNameBox = AppiumBy.accessibilityId("test-Username");
    private By passwordBox = AppiumBy.accessibilityId("test-Password");
    private By loginButton = AppiumBy.accessibilityId("test-LOGIN");

    //Actions
    public void insertUserName(String username){
        driver.findElement(userNameBox).sendKeys(username);
    }
    public void insertPassword(String password){
        driver.findElement(passwordBox).sendKeys(password);
    }
    public ProductPage clickLoginButton(){
        driver.findElement(loginButton).click();
        return new ProductPage(driver);
    }
}
