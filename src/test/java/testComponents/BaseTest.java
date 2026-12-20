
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

import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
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

    //@Factory used to send browser name through the constructor
    private final String browserName;

    //test classes without @factory or calling with empty constructor
    public BaseTest() {
        this.browserName = null;
    }

    //for the test methods using @Factory
    public BaseTest(String browserName) {
        this.browserName = browserName;
    }
    //--------------------------------------------------------//

    @Parameters("browserName")
    @BeforeMethod(alwaysRun = true)
    public void initDriver(@Optional("null") String xmlBrowser) {

        Properties properties = new Properties();

        try {
            properties.load(Files.newInputStream(
                    Paths.get(System.getProperty("user.dir")
                            + "/src/main/resources/GlobalData.properties")));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        prop.set(properties);

        //xml browser passed from BrowserParameterized.xml
        //@Factory used to send browser name through the constructor
        String selectedBrowser =xmlBrowser!=null
                ?xmlBrowser
                :browserName != null
                ? browserName
                : System.getProperty("browser") != null
                ? System.getProperty("browser")
                : properties.getProperty("browser");

        if (selectedBrowser == null) {
            throw new RuntimeException("Browser is not configured");
        }

        if (selectedBrowser.toLowerCase().contains("chrome")) {

            ChromeOptions options = new ChromeOptions();

            if (selectedBrowser.toLowerCase().contains("headless")) {
                options.addArguments("--headless=new");
            }

            driver.set(new ChromeDriver(options));
            //For headless mode->but still not working
            getDriver().manage().window().setSize(new Dimension(1920, 1080));

        } else if (selectedBrowser.equalsIgnoreCase("edge")) {
            driver.set(new EdgeDriver());
        } else {
            throw new RuntimeException(
                    "Unsupported browser: " + selectedBrowser);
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
