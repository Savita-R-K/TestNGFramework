package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProductPage;
import testComponents.BaseTest;

public class ITestAnnotationClass2 extends BaseTest {

    @Test()
    public void invalidProductForITestAnnotationGlobalRetry() throws InterruptedException {
        String productName = "IPHONE123";

        //login using username and password and navigate to product page
        ProductPage productPage = getLandingPage().login(getProp("username"), getProp("password"));

        //add product to cart, verify alert

        Assert.assertEquals(productPage.addProductToCart(productName), "Product Added To Cart");

    }
}
