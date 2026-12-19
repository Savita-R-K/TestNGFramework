package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import testComponents.BaseTest;


public class LoginTest extends BaseTest {

    @Test
    public void invalidLogin() {

        ProductPage productPage = getLandingPage().login("savitaravindra57@gmail.com", "1234");

        Assert.assertEquals(productPage.getToastMessage(), "Incorrect email or password.");

    }

    @Test(groups = "regression")
    public void validLogin() {
        ProductPage productPage = getLandingPage().login(getProp("username"), getProp("password"));
        //add product to cart, verify alert
        Assert.assertEquals(productPage.getLoginMessage(), "Login Successfully");
    }

}