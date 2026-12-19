package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import testComponents.BaseTest;
import testComponents.RerunOnTestFailure;

public class PlaceOrderTestRerunFailedTest extends BaseTest {

    @Test
    public void placeOrder() throws InterruptedException {
        String productName = "IPHONE 13 PRO";
        String countryName = "India";
        String confirmationMsg = "THANKYOU FOR THE ORDER.";

        //login using username and password and navigate to product page
        ProductPage productPage = getLandingPage().login(getProp("username"), getProp("password"));

        //add product to cart, verify alert
        Assert.assertEquals(productPage.addProductToCart(productName), "Product Added To Cart");

        //navigate to cart page
        CartPage cartPage = productPage.navigateToCartPage();

        //verify cart item
        Assert.assertTrue(cartPage.assertCartItem(productName));

        //navigate to checkout page
        CheckoutPage checkoutPage = cartPage.navigateToCheckoutPage();

        //selectCountry
        checkoutPage.selectCountry(countryName);

        //placeOrder and navigate to ConfirmationPage
        ConfirmationPage confirmationPage = checkoutPage.placeOrder();

        //msg confirmation
        Assert.assertEquals(confirmationPage.assertMsg(), confirmationMsg);
        String orderId=confirmationPage.grabOrderID();

        MyOrdersPage myOrdersPage = productPage.navigateToMyOrdersPage();

        //assert order id
        Assert.assertTrue(myOrdersPage.assertOrderHistory(orderId),String.format("Order Id : %s found in order history",orderId));


    }

    @Test(retryAnalyzer = RerunOnTestFailure.class)
    public void invalidProduct() throws InterruptedException {
        String productName = "IPHONE";
        String countryName = "India";
        String confirmationMsg = "THANKYOU FOR THE ORDER.";


        //login using username and password and navigate to product page
        ProductPage productPage = getLandingPage().login(getProp("username"), getProp("password"));

        //add product to cart, verify alert

        Assert.assertEquals(productPage.addProductToCart(productName), "Product Added To Cart");

        //navigate to cart page
        CartPage cartPage = productPage.navigateToCartPage();

        //verify cart item
        Assert.assertTrue(cartPage.assertCartItem(productName));

        //navigate to checkout page
        CheckoutPage checkoutPage = cartPage.navigateToCheckoutPage();

        //selectCountry
        checkoutPage.selectCountry(countryName);

        //placeOrder and navigate to ConfirmationPage
        ConfirmationPage confirmationPage = checkoutPage.placeOrder();

        //msg confirmation
        Assert.assertEquals(confirmationPage.assertMsg(), confirmationMsg);

    }
}
