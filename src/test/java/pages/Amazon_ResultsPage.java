package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Amazon_ResultsPage {

    @FindBy(css = "span.a-color-state")
    public WebElement Amazon_ResultHeader;

    @FindBy(xpath = "//div[@role='listitem']//h2/span")
    public WebElement Amazon_ResultItem;


    @FindBy(xpath = "//div[@role='listitem']//span/parent::h2/parent::a")
    public WebElement FirstProduct_LNK;

}
