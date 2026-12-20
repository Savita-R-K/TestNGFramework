package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProductPage;
import testComponents.BaseTest;

public class ITestAnnotationClass1 extends BaseTest {

//    @Test(enabled = false)
    @Test
    public void invalidLogin() {

        ProductPage productPage = getLandingPage().login("savitaravindra57@gmail.com", "1234");

//        Assert.assertEquals(productPage.getToastMessage(), "Incorrect email or password.");
        Assert.assertEquals(productPage.getToastMessage(), "Successfully Logged In");

    }
}
