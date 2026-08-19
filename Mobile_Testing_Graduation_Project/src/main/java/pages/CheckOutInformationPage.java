package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class CheckOutInformationPage {
    AndroidDriver driver;
    public CheckOutInformationPage(AndroidDriver driver) {
        this.driver = driver;
    }

    //Locators
    private By firstNameField = AppiumBy.accessibilityId("test-First Name");
    private By lastNameField = AppiumBy.accessibilityId("test-Last Name");
    private By zipCodeField = AppiumBy.accessibilityId("test-Zip/Postal Code");
    private By continueButton = AppiumBy.androidUIAutomator("new UiSelector().text(\"CONTINUE\")");

    //Actions
    public void enterFirstName(String firstName) {
        driver.findElement(firstNameField).sendKeys(firstName);
    }
    public void enterLastName(String lastName) {
        driver.findElement(lastNameField).sendKeys(lastName);
    }
    public void enterZipCode(String zipCode) {
        driver.findElement(zipCodeField).sendKeys(zipCode);
    }
    // Fills all required checkout details in one call.
    public void fillCheckoutInformation(String firstName, String lastName, String zipCode) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterZipCode(zipCode);
    }
    public CheckOutOverviewPage clickContinueButton() {
        driver.findElement(continueButton).click();
        return new CheckOutOverviewPage(driver);
    }
}
