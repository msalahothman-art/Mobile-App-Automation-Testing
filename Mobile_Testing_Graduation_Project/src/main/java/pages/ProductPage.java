package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class ProductPage {
    AndroidDriver driver;
    public ProductPage(AndroidDriver driver) {
        this.driver = driver;
    }

    //Locators
    private By productsBanner = AppiumBy.androidUIAutomator("new UiSelector().text(\"PRODUCTS\")");

    //Locator for 1st product
    private By productItems = AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.ImageView\").instance(6)");


    //Actions
    public String getText() {
        return driver.findElement(productsBanner).getText();
    }

    //Action for press on product card to get product details page
    public ProductDetailsPage clickFirstProduct() {
        driver.findElement(productItems).click();
        return new ProductDetailsPage(driver);
    }

}
