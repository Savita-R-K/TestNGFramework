package tests;

import data.ExcelDataReader;
import lombok.Data;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.ProductPage;
import testComponents.BaseTest;

import java.io.IOException;

public class ExcelDataDrivenTest extends BaseTest {

    @Test(dataProvider = "loginTestData")
    public void validLogin(String username, String password) {
        ProductPage productPage = getLandingPage().login(username, password);
        //add product to cart, verify alert
        Assert.assertEquals(productPage.getLoginMessage(), "Login Successfully");
    }

    @DataProvider(name = "loginTestData")
    public Object[][] getTestData() throws IOException {
        return ExcelDataReader.getData("src/test/java/data/LoginTestData.xlsx");
    }
}
