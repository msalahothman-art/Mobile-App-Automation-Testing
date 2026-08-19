package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckOutOverviewPage {
    AndroidDriver driver;
    private WebDriverWait wait;
    public CheckOutOverviewPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    //Locators
    private By checkOutOverviewBanner = AppiumBy.androidUIAutomator(
            "new UiSelector().text(\"CHECKOUT: OVERVIEW\")");
    private By finishButton = AppiumBy.accessibilityId("test-FINISH");
    //for scrolling tillfinish button
    private By scrollToFinishButton = AppiumBy.androidUIAutomator(
            "new UiScrollable(new UiSelector().scrollable(true))" +
                    ".scrollIntoView(new UiSelector().description(\"test-FINISH\"))");

    //Actions
    //Scrolling till finish
    public void scrollToFinishButton() {
        driver.findElement(scrollToFinishButton);
    }
    //other actions
    public String getCheckOutOverviewBannerText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(checkOutOverviewBanner)).getText();
    }
    public CheckoutCompletePage clickFinishButton() {
        scrollToFinishButton();
        wait.until(ExpectedConditions.elementToBeClickable(finishButton)).click();
        return new CheckoutCompletePage(driver);
    }
}
