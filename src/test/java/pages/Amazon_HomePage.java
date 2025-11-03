package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Amazon_HomePage {

    @FindBy(id = "twotabsearchtextbox")
    public WebElement SearchBox_TXT;

    @FindBy(id = "nav-search-submit-button")
    public WebElement Search_BTN;

    @FindBy(id = "nav-link-accountList")
    public WebElement SignIn_BTN;

    @FindBy(xpath = "//input[@id='sp-cc-accept' or @name='accept']")
    public WebElement AcceptCookies_BTN;
}
