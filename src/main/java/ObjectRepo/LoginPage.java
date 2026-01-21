package ObjectRepo;
import java.awt.print.PageFormat;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
public class LoginPage {
@FindBy(xpath="//input[@placeholder='Username']")
private WebElement usernameTxt;
@FindBy(xpath="//input[@placeholder='Password']")
private WebElement passwordTxt;
@FindBy(xpath="//input[@value='Login']")
private WebElement loginBtn;
public LoginPage(WebDriver d) {
	PageFactory.initElements(d,this);
}
public WebElement getUsernameTxt() {
	return usernameTxt;
}
public WebElement getpasswordTxt() {
	return passwordTxt;
}
public WebElement getloginBtn() {
	return loginBtn;
}

public void loginOperation(String username,String password){
	getUsernameTxt().sendKeys(username);
	getpasswordTxt().sendKeys(password);
	getloginBtn().click();
}
}
