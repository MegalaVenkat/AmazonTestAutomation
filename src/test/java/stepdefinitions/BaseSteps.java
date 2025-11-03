package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.datatable.DataTable;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import utilities.CommonMethods;
import utilities.DriverFactory;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class BaseSteps {

    WebDriver driver = DriverFactory.getDriver();
    CommonMethods common = new CommonMethods(driver);

    @And("I click the {string} on the {string}")
    public void iClickElement(String locatorName, String pageName) {
        WebElement element = common.loadAndFindPageElement(locatorName, pageName);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        element.click();
    }

    @And("I enter the value {string} into the {string} on the {string}")
    public void iEnterValue(String value, String locatorName, String pageName) {
        WebElement element = common.loadAndFindPageElement(locatorName, pageName);
        element.clear();
        element.sendKeys(value);
    }

    @Then("I verify the text of the following fields on the {string}")
    public void iVerifyText(String pageName, DataTable table) {
        String originalWindow = driver.getWindowHandle();
        Set<String> allWindows = driver.getWindowHandles();
        if (allWindows.size() > 1) {
            if (driver.getTitle().equalsIgnoreCase("Amazon.in : iphone")) {
                for (String windowHandle : allWindows) {
                    if (!windowHandle.equals(originalWindow)) {
                        driver.switchTo().window(windowHandle);
                        break;
                    }
                }
            }
        }
        List<Map<String, String>> rows = table.asMaps(String.class, String.class);
        for (Map<String, String> row : rows) {
            String fieldName = row.get("fieldName").trim();
            String expected = row.get("fieldText").trim();

            WebElement element = common.loadAndFindPageElement(fieldName, pageName);
            Assert.assertNotNull(element, "Element for field '" + fieldName + "' not found on page: " + pageName);

            String actual = element.getText().trim().toLowerCase();
            Assert.assertTrue(actual.contains(expected.toLowerCase()),
                    "On page [" + pageName + "], expected text ['" + expected + "'] but found ['" + actual + "'] for field: " + fieldName);
        }
    }

}
