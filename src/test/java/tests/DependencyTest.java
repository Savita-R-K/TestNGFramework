package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import testComponents.BaseTest;

public class DependencyTest extends BaseTest{

    String productName = "ZARA COAT 3";
    String orderId;
    @Test
    public void placeOrder()  {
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

        //grab order id
        orderId=confirmationPage.grabOrderID();
    }

    @Test(dependsOnMethods = {"placeOrder"})
    public void orderHistory(){

        //login using username and password and navigate to product page
        ProductPage productPage = getLandingPage().login(getProp("username"), getProp("password"));

        //navigate to orders page
        MyOrdersPage myOrdersPage=productPage.navigateToMyOrdersPage();

        //check for recent order
        Assert.assertTrue(myOrdersPage.assertOrderHistory(orderId),String.format("Order Id : %s found in order history",orderId));
    }
}
