===================================================================
 SWAG LABS MOBILE APP - APPIUM AUTOMATION TESTING PROJECT
===================================================================

PROJECT OVERVIEW
-----------------
This project contains automated UI tests for the Swag Labs
(SauceLabs sample) Android mobile application, built using:

    - Java
    - Appium Java Client (io.appium.java_client)
    - Selenium WebDriver
    - TestNG
    - Page Object Model (POM) design pattern

The test suite automates the full end-to-end shopping flow:
Login -> Browse Products -> Add to Cart -> Checkout -> Order
Confirmation.


PROJECT STRUCTURE
-----------------
src/
 |-- base/
 |     BaseTest.java              -> Appium driver setup/teardown,
 |                                    initializes page objects
 |
 |-- pages/
 |     HomePage.java              -> Login screen
 |     ProductPage.java           -> Product listing screen
 |     ProductDetailsPage.java    -> Single product details screen
 |     CartPage.java              -> Shopping cart screen
 |     CheckOutInformationPage.java -> Checkout - shipping info form
 |     CheckOutOverviewPage.java  -> Checkout - order summary screen
 |     CheckoutCompletePage.java  -> Order confirmation screen
 |
 |-- tests/
       TestCases.java             -> Test scenarios (TestNG)


PREREQUISITES
-----------------
1. Java JDK 11+ installed
2. Node.js and Appium Server installed
   (npm install -g appium)
3. Appium UiAutomator2 driver installed
   (appium driver install uiautomator2)
4. Android SDK + emulator (or physical device) configured
   - Example used in this project: Pixel 9 API 35, Android 16
5. Swag Labs demo APK downloaded
   (available from the Sauce Labs sample app GitHub repo)
6. Maven or Gradle for dependency management
7. TestNG installed/configured in the IDE (IntelliJ recommended)


SETUP INSTRUCTIONS
-----------------
1. Clone/copy this project into your workspace.
2. Update the APK path and device capabilities in BaseTest.java
   to match your local environment, e.g.:
       appium:app            -> local path to the .apk file
       appium:deviceName     -> your emulator/device name
       appium:platformVersion-> your Android version
3. Start the Appium server:
       appium
4. Start your Android emulator (or connect a physical device).
5. Run the test(s) via your IDE's TestNG runner, or via Maven:
       mvn test


TEST SCENARIO: addFirstProductToCartAndCheckout
-----------------
Steps automated:
 1. Log in with standard_user / secret_sauce
 2. Verify the Products page loads
 3. Open the first product's details page
 4. Scroll to and tap "ADD TO CART"
 5. Open the cart and verify "YOUR CART" banner
 6. Proceed to checkout and fill in shipping info
 7. Verify "CHECKOUT: OVERVIEW" banner
 8. Scroll to and tap "FINISH"
 9. Verify the order confirmation message contains "THANK YOU"


KEY IMPLEMENTATION NOTES
-----------------
- UiScrollable/UiSelector (androidUIAutomator) locators are used
  to scroll long screens (Product Details, Checkout Overview)
  until the target element (Add to Cart / Finish button) is
  visible before interacting with it.
- WebDriverWait + ExpectedConditions are used on pages where
  elements may take time to render (Checkout Overview banner,
  Finish button, Thank You message) to avoid flaky
  NoSuchElementException failures.
- Each page's WebDriverWait instance MUST be initialized in its
  constructor (this.wait = new WebDriverWait(driver,
  Duration.ofSeconds(10));) - a missing initialization will cause
  a NullPointerException when .until() is called.
- Avoid calling .click() twice on the same locator across a page
  navigation - once an action navigates to a new screen, the old
  element no longer exists and a second wait/click on it will
  time out.


TROUBLESHOOTING
-----------------
- NoSuchElementException on FINISH button:
    Ensure scrollToFinishButton() is called before clicking, and
    that the screen is not already fully visible (in which case
    wrap the scroll call in a try/catch).

- NullPointerException on "wait":
    Confirm the WebDriverWait field is initialized inside the
    page class constructor.

- Assertion fails on confirmation text:
    Use textContains() rather than an exact text() match to avoid
    failures from minor text/whitespace differences, and print
    the actual page text once via getText() to confirm exact
    wording before asserting.


AUTHOR / MAINTENANCE
-----------------
Maintained as a learning/demo project for Appium mobile test
automation using the Page Object Model.
===================================================================
 Automation Software Testing
