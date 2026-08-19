package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class ProductDetailsPage {
    AndroidDriver driver;
    public ProductDetailsPage(AndroidDriver driver) {
        this.driver = driver;
    }
    //Locators
    private By addToCartButton = AppiumBy.androidUIAutomator("new UiSelector().text(\"ADD TO CART\")");
    private By cartIcon = AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.ImageView\").instance(3)");
    // UiScrollable locator used to scroll the screen down until the "ADD TO CART"
    // element becomes visible (product description can push it off-screen).
    private By scrollToAddToCart = AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))"+".scrollIntoView(new UiSelector().text(\"ADD TO CART\"))");

    //Actions
    //Scrolling product details till add to cart

    public void scrollToAddToCartButton() {
        driver.findElement(addToCartButton);
    }
    //Action click add to cart button
    public void clickAddToCartButton() {
        driver.findElement(scrollToAddToCart).click();
    }
    //Action Clicks the cart icon
    public CartPage clickCartIcon() {
        driver.findElement(cartIcon).click();
        return new CartPage(driver);
    }
}