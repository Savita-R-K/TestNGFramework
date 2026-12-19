package pages;

import abstractComponents.AbstractComponent;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ProductPage extends AbstractComponent {

    @FindBy(xpath = "//div[contains(@aria-label,'Incorrect email')]")
    WebElement alert;

    @FindBy(xpath = "//div[contains(@aria-label,'Product Added To Cart')]")
    WebElement addedToCartAlert;


    @FindBy(css = "[aria-label='Login Successfully']")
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
        List<WebElement> productList = driver.findElements(By.cssSelector("div[class='card']"));
        return productList;
    }

    public WebElement getProduct(String prodName) {
        for (int attempt = 0; attempt < 3; attempt++) {
            try {
                return getProductList().stream()
                        .filter(ele -> ele.findElement(By.cssSelector("h5 b"))
                                .getText().trim().equals(prodName))
                        .findFirst()
                        .orElse(null);

            } catch (StaleElementReferenceException e) {
                System.out.println("Stale element occurred. Retrying...");
            }
        }
        return null;
    }

    public String addProductToCart(String prodName) {
        boolean productClicked = false;
        for (int attempt = 0; attempt < 3; attempt++) {
            try {
                WebElement product = getProduct(prodName);
                if (product == null) {
                    throw new NoSuchElementException(
                            "Product not found: " + prodName);
                }
                jsClick(product.findElement(By.cssSelector("div.card-body button:last-of-type")));
                productClicked = true;
                break;
            } catch (StaleElementReferenceException e) {
                System.out.println("Stale element. Retrying click...");
            }
        }
        if (!productClicked) {
            throw new RuntimeException(
                    "Unable to click product after 3 attempts");
        }
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@aria-label,'Product Added To Cart')]")));
        return addedToCartAlert.getText();
    }

    public CartPage navigateToCartPage() {
        jsClick(cartBtn);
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
