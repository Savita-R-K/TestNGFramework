
package testComponents;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import pages.LandingPage;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.Properties;

public class BaseTest {

    private static final ThreadLocal<WebDriver> driver =
            new ThreadLocal<>();

    private final ThreadLocal<LandingPage> landingPage =
            new ThreadLocal<>();

    private final ThreadLocal<Properties> prop =
            new ThreadLocal<>();

    @BeforeMethod(alwaysRun = true)
    public void initDriver() {

        Properties properties = new Properties();

        try {
            properties.load(Files.newInputStream(
                    Paths.get(System.getProperty("user.dir")
                            + "/src/main/resources/GlobalData.properties")));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        prop.set(properties);

        String browserName = System.getProperty("browser") != null
                ? System.getProperty("browser")
                : properties.getProperty("browser");

        if (browserName == null) {
            throw new RuntimeException("Browser is not configured");
        }

        if (browserName.toLowerCase().contains("chrome")) {

            ChromeOptions options = new ChromeOptions();

            if (browserName.toLowerCase().contains("headless")) {
                options.addArguments("--headless=new");
            }

            driver.set(new ChromeDriver(options));
            //For headless mode->but still not working
//            getDriver().manage().window().setSize(new Dimension(1920,1080));

        } else if (browserName.equalsIgnoreCase("edge")) {

            driver.set(new EdgeDriver());

        } else {
            throw new RuntimeException(
                    "Unsupported browser: " + browserName);
        }

        getDriver().manage().window().maximize();

        getDriver().manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(5));

        landingPage.set(new LandingPage(getDriver()));

        getLandingPage().goTo(properties);
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public LandingPage getLandingPage() {
        return landingPage.get();
    }

    public String getProp(String key) {
        return prop.get().getProperty(key);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        try {
            if (getDriver() != null) {
                getDriver().quit();
            }
        } finally {
            driver.remove();
            landingPage.remove();
            prop.remove();
        }
    }

    public static String getScreenshotPathForTest(
            String testCaseName, WebDriver driver)
            throws IOException {

        TakesScreenshot screenshot = (TakesScreenshot) driver;

        File src = screenshot.getScreenshotAs(OutputType.FILE);

        File dest = new File(
                System.getProperty("user.dir")
                        + "//reports//"
                        + testCaseName + "_"
                        + Thread.currentThread().getId()
                        + ".png");

        FileUtils.copyFile(src, dest);

        return dest.getAbsolutePath();
    }
}
