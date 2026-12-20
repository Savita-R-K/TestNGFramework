package tests;

import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;
import pages.*;
import testComponents.BaseTest;


public class BrowserNameFactoryLoginTest extends BaseTest {

    //@Factory sends browser name from constructor to the super constructor
    private String browserName;

    public BrowserNameFactoryLoginTest(String browserName) {
        super(browserName);
    }

    @Test(groups = "regression")
    public void validLogin() {
        ProductPage productPage = getLandingPage().login(getProp("username"), getProp("password"));
        //add product to cart, verify alert
        Assert.assertEquals(productPage.getLoginMessage(), "Login Successfully");
    }

    //@Factory used to send browser name and run test in multiple instance not parallel
    @Factory
    public Object[] createInstances() {
        return new Object[] {
                new BrowserNameFactoryLoginTest("Chrome"),
                new BrowserNameFactoryLoginTest("Edge")
        };
    }

}