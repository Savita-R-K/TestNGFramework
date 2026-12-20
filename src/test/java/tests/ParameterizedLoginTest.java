package tests;

import org.testng.Assert;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import pages.ProductPage;
import testComponents.BaseTest;

public class ParameterizedLoginTest extends BaseTest {
    @Test
    @Parameters({"username","password"})
    public void validLogin(@Optional("savitaravindra57@gmail.com") String username, @Optional("Pass@123") String password) {
        ProductPage productPage = getLandingPage().login(username, password);
        //add product to cart, verify alert
        Assert.assertEquals(productPage.getLoginMessage(), "Login Successfully");
    }
}
