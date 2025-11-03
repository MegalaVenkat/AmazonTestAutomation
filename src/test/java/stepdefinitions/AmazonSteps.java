package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import utilities.DriverFactory;

public class AmazonSteps {

    WebDriver driver = DriverFactory.getDriver();

    @Given("I am in Amazon main site")
    public void i_am_in_amazon_main_site() {
        String baseUrl = java.util.Optional.ofNullable(System.getProperty("baseUrl")).orElse("https://www.amazon.in/"); 
        driver.get(baseUrl);
        Assert.assertTrue(driver.getTitle().toLowerCase().contains("amazon"));
    }
}
