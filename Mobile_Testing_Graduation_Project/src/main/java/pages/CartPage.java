package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class CartPage {
    AndroidDriver driver;
    public CartPage(AndroidDriver driver) {
        this.driver = driver;
    }
    //Locators
    private By cartBanner = AppiumBy.androidUIAutomator("new UiSelector().text(\"YOUR CART\")");
    private By checkOutButton = AppiumBy.androidUIAutomator("new UiSelector().text(\"CHECKOUT\")");

    //Actions
    //for cartBanner
    public String getCartBannerText() {
        return driver.findElement(cartBanner).getText();
    }
    //for checkoutbutton
    public CheckOutInformationPage clickCheckoutButton() {
        driver.findElement(checkOutButton).click();
        return new CheckOutInformationPage(driver);
    }
}
