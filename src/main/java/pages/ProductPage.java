package pages;

import abstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class ProductPage extends AbstractComponent {

    @FindBy(xpath = "//div[contains(@aria-label,'Incorrect email')]")
    WebElement alert;

    @FindBy(xpath = "//div[contains(@aria-label,'Product Added To Cart')]")
    WebElement addedToCartAlert;



    @FindBy(css="[aria-label='Login Successfully']")
    WebElement loginMsg;

    @FindBy(css = "button[routerlink*='cart']")
    WebElement cartBtn;

    @FindBy(css = "button[routerlink='/dashboard/myorders']")
    WebElement ordersBtn;

    WebDriver driver;
    public ProductPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    public List<WebElement> getProductList() {
        List<WebElement> productList=driver.findElements(By.cssSelector("div[class='card']"));
        return productList;
    }

    public WebElement getProduct(String prodName) {
        return getProductList().stream().filter(ele -> ele.findElement(By.cssSelector("h5 b")).getText().equals(prodName)).findFirst().orElse(null);
    }

    public String addProductToCart(String prodName) {
        getProduct(prodName).findElement(By.cssSelector("div[class='card-body'] button:last-of-type")).click();

        String alertText=addedToCartAlert.getText();
        waitForTheElementToDisappear(addedToCartAlert);
        return alertText;

    }

    public CartPage navigateToCartPage() {
        cartBtn.click();
        return new CartPage(driver);
    }

    public String getToastMessage() {
        waitForTheElementToAppear(alert);
        return alert.getText().trim();
    }

    public String getLoginMessage() {
        waitForTheElementToAppear(loginMsg);
        return loginMsg.getText().trim();
    }


    public MyOrdersPage navigateToMyOrdersPage() {
        jsClick(ordersBtn);
        return new MyOrdersPage(driver);
    }
}
