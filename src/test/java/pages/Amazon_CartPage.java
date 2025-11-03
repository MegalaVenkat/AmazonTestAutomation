package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Amazon_CartPage {

    @FindBy(css = "h1.a-text-bold")
    public WebElement Amazon_CartHeader;

    @FindBy(css = "span.a-truncate-cut")
    public WebElement Amazon_CartItemName;

    @FindBy(id="nav-cart-count-container")
    public WebElement Amazon_CartIcon;
}
