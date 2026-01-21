package testCaseRepo;

import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import ObjectRepo.CartPage;
import ObjectRepo.CheckoutPage;
import ObjectRepo.CredentialPage;
import ObjectRepo.ProductsPage;
import genericUtily.BaseClass;
@Listeners(genericUtily.ListenersImplementation.class)
@Test(groups= {"smoke"})
public class TC_001 extends BaseClass {
	public void addProduct() throws IOException {
	ProductsPage p = new ProductsPage(d);
	String product= eUtil.getSingleCellValueInExcel("Products", 0, 1);
	p.addProductByName(product);
	System.out.println("Cart badge: " +
		    d.findElements(By.className("shopping_cart_badge")).size());
	CartPage cp = new CartPage(d);
	cp.goToCart();
	cp.checkOut();
	CredentialPage cr = new CredentialPage(d);
	String  fname= eUtil.getSingleCellValueInExcel("Credential", 0, 0);
	String lname = eUtil.getSingleCellValueInExcel("Credential", 0, 1);
	String pin = eUtil.getSingleCellValueInExcel("Credential", 0, 2);
	cr.enterCheckoutDetails(fname,lname, pin);
	cr.clickContinue();
	CheckoutPage check = new CheckoutPage(d);
	check.getBackHomeBtn();
	}
}