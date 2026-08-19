package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class TestCases extends BaseTest {
    @Test
    // Step 1: Login
    public void addFirstProductToCartAndCheckout(){
        homePage.insertUserName("standard_user");
        homePage.insertPassword("secret_sauce");
        ProductPage productPage = homePage.clickLoginButton();
        Assert.assertTrue(productPage.getText().contains("PRODUCTS"));
        //Click the first product
        ProductDetailsPage productDetailsPage = productPage.clickFirstProduct();
        //Scroll to and click ADD TO CART
        productDetailsPage.clickAddToCartButton();
        //Click the cart icon
        CartPage cartPage = productDetailsPage.clickCartIcon();
        Assert.assertTrue(cartPage.getCartBannerText().contains("YOUR CART"));
        //Continue to checkout
        CheckOutInformationPage checkOutInformationPage = cartPage.clickCheckoutButton();
        //Fill in all required checkout details
        checkOutInformationPage.fillCheckoutInformation("John", "Doe", "12345");
        CheckOutOverviewPage checkoutOverviewPage = checkOutInformationPage.clickContinueButton();
        Assert.assertTrue(checkoutOverviewPage.getCheckOutOverviewBannerText()
                .contains("CHECKOUT: OVERVIEW"));
        //Finish the order
        CheckoutCompletePage checkoutCompletePage = checkoutOverviewPage.clickFinishButton();
        //Verify order confirmation
        String actualResult = checkoutCompletePage.getThankYouMessage();
        String expectedResult = "THANK YOU";
        Assert.assertTrue(actualResult.contains(expectedResult),
                "Expected order confirmation message not found. Actual: " + actualResult);
    }
}
