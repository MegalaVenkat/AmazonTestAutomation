package utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.lang.reflect.Field;
import java.util.Set;

public class CommonMethods {

    WebDriver driver;

    public CommonMethods(WebDriver driver) {
        this.driver = driver;
    }

    private Object loadPageObject(String pageName) {
        try {
            Class<?> clazz = Class.forName("pages." + pageName);
            Object obj = clazz.getDeclaredConstructor().newInstance();
            PageFactory.initElements(driver, obj);
            return obj;
        } catch (Exception e) {
            throw new RuntimeException("Failed to load page class: " + pageName, e);
        }
    }

    public WebElement loadAndFindPageElement(String locatorName, String pageName) {
        try {
            Object pageObject = loadPageObject(pageName);
            Field field = pageObject.getClass().getDeclaredField(locatorName);
            field.setAccessible(true);
            return (WebElement) field.get(pageObject);
        } catch (Exception e) {
            throw new RuntimeException("Failed to find element: " + locatorName, e);
        }
    }

    public void switchToWindowByUrl(String expectedUrl) {
        Set<String> allWindows = driver.getWindowHandles();
        for (String windowHandle : allWindows) {
            driver.switchTo().window(windowHandle);
            if (driver.getCurrentUrl().contains(expectedUrl)) {
                System.out.println("Switched to window with URL containing: " + expectedUrl);
                return;
            }
        }
        throw new RuntimeException("Window with URL '" + expectedUrl + "' not found!");
    }

}
