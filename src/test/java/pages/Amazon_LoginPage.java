package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Amazon_LoginPage {

    @FindBy(xpath = "//h1")
    public WebElement Amazon_LoginHeader;

    @FindBy(id = "ap_email_login")
    public WebElement Username_TXT;

    @FindBy(id = "continue")
    public WebElement Continue_BTN;

    @FindBy(id = "ap_password")
    public WebElement Password_TXT;

    @FindBy(id = "signInSubmit")
    public WebElement Login_BTN;
}
