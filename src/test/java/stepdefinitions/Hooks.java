package stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import utilities.DriverFactory;
import utilities.ExtentManager;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class Hooks {

    private WebDriver driver;
    private static ExtentReports extent = ExtentManager.getInstance();
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Before
    public void setUp(Scenario scenario) {
        ExtentTest extentTest = extent.createTest(scenario.getName());
        test.set(extentTest);
        driver = DriverFactory.getDriver();
        driver.manage().window().maximize();
        String baseUrl = java.util.Optional.ofNullable(System.getProperty("baseUrl")).orElse("https://www.amazon.in/"); 
        driver.get(baseUrl);
        test.get().info("Navigated to Amazon homepage");
    }

    @After
    public void tearDown(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "Failure Screenshot");
                test.get().fail("Scenario Failed: " + scenario.getName())
                         .addScreenCaptureFromBase64String(
                             ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64),
                             "Failure Screenshot");
            } else {
                test.get().pass("Scenario Passed: " + scenario.getName());
            }
        } catch (Exception e) {
            System.out.println("Error attaching screenshot: " + e.getMessage());
        } finally {
            DriverFactory.quitDriver();
            extent.flush();
            ExtentManager.openReportIfConfigured();
        }
    }
}
