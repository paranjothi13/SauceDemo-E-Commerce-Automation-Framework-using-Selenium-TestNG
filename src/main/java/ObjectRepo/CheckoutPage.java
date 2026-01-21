package ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
public class CheckoutPage {
	@FindBy(xpath="//button[@id='finish']")
	private WebElement finishBtn;
	@FindBy(xpath="//button[@id='back-to-products']")
	private WebElement backHomeBtn;
	public CheckoutPage(WebDriver d) {
		PageFactory.initElements(d,this);
	}
	public WebElement getFinishBtn() {
		return finishBtn;
	}
	public WebElement getBackHomeBtn() {
		return backHomeBtn;
	}
}
