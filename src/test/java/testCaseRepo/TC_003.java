package testCaseRepo;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import ObjectRepo.CartPage;
import ObjectRepo.CheckoutPage;
import ObjectRepo.CredentialPage;
import ObjectRepo.ProductsPage;
import genericUtily.BaseClass;
@Listeners(genericUtily.ListenersImplementation.class)
public class TC_003 extends BaseClass{
	@Test(groups={"smoke"})
	public void addRemoveProduct () throws IOException {
	     String pro1 = eUtil.getSingleCellValueInExcel("Products", 0,1);
	     String pro2 = eUtil.getSingleCellValueInExcel("Products", 0,3 );
	     String pro3 = eUtil.getSingleCellValueInExcel("Products", 0,4 );
	     ProductsPage pro = new ProductsPage(d);
	     pro.addProductByName(pro1);
	     pro.addProductByName(pro2);
	     pro.addProductByName(pro3);
	     pro.removeProductByName(pro3);
	     CartPage cart = new CartPage(d);
	     cart.goToCart();
	     cart.checkOut();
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
