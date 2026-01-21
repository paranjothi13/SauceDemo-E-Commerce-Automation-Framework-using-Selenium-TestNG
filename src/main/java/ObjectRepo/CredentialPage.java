package ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CredentialPage {

    WebDriver driver;

    public CredentialPage(WebDriver d) {
        this.driver = d;
        PageFactory.initElements(d, this);
    }

    @FindBy(id = "first-name")
    private WebElement firstNameTxt;

    @FindBy(id = "last-name")
    private WebElement lastNameTxt;

    @FindBy(id = "postal-code")
    private WebElement postalCodeTxt;

    @FindBy(id = "continue")
    private WebElement continueBtn;

    public void enterCheckoutDetails(String firstName, String lastName, String postalCode) {
        firstNameTxt.sendKeys(firstName);
        lastNameTxt.sendKeys(lastName);
        postalCodeTxt.sendKeys(postalCode);
    }

    public void clickContinue() {
        continueBtn.click();
    }
}
