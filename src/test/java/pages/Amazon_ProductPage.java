package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Amazon_ProductPage {

    @FindBy(css = "h1 span")
    public WebElement Amazon_ProductTitle;

    @FindBy(xpath = "//div[@id='desktop_qualifiedBuyBox']//input[@id='add-to-cart-button']/following-sibling::span")
    public WebElement Amazon_AddToCart_BTN_TXT;

    @FindBy(xpath = "//div[@id='desktop_qualifiedBuyBox']//input[@id='add-to-cart-button']")
    public WebElement Amazon_AddToCart_BTN;
}
