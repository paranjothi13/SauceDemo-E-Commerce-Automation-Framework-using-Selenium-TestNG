package testCaseRepo;

import java.io.IOException;
import java.util.ArrayList;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import ObjectRepo.CartPage;
import ObjectRepo.CheckoutPage;
import ObjectRepo.CredentialPage;
import ObjectRepo.ProductsPage;
import genericUtily.BaseClass;
@Listeners(genericUtily.ListenersImplementation.class)
public class TC_002 extends BaseClass{
	@Test(groups= {"sanity","regression"})
	public  void addAllProducts() throws IOException {
		ArrayList<String> products =eUtil.getMultipleCellValues("Products", 0, 1);
		System.out.println(products);
		ProductsPage productsPage = new ProductsPage(d);
		productsPage.addProductByNames(products);
		CartPage cp = new CartPage(d);
		cp.goToCart();
		cp.checkOut();
		CredentialPage cr = new CredentialPage(d);
		String fname = eUtil.getSingleCellValueInExcel("Credential", 0, 0);
		String lname = eUtil.getSingleCellValueInExcel("Credential", 0, 1);
		String pin = eUtil.getSingleCellValueInExcel("Credential", 0, 2);
		cr.enterCheckoutDetails(fname,lname, pin);
		cr.clickContinue();
		CheckoutPage cpage = new CheckoutPage(d);
        cpage.getFinishBtn().click();
		cpage.getBackHomeBtn().click();
		
		
	}
}
