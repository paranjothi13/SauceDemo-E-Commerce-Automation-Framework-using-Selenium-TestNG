package Practice;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import ObjectRepo.CartPage;
import ObjectRepo.CredentialPage;
import ObjectRepo.LoginPage;
import ObjectRepo.Logout;
import ObjectRepo.ProductsPage;
import genericUtily.ExcelUtility;
import genericUtily.PropertiesUtility;
import genericUtily.SeleniumUtility;

public class practice1 {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver d = new ChromeDriver();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		PropertiesUtility putil = new PropertiesUtility();
		ExcelUtility eutil = new ExcelUtility();
	    SeleniumUtility sutil = new SeleniumUtility();
		String url = putil.getDatafromPropertiesFile("url");
		String username = putil.getDatafromPropertiesFile("username");
		String password = putil.getDatafromPropertiesFile("password");
		d.get(url);
		LoginPage l = new LoginPage(d);
		l.loginOperation(username, password);
		ProductsPage p = new ProductsPage(d);
		String cell = eutil.getSingleCellValueInExcel("Products", 0, 1);
		System.out.println(cell);
		p.addProductByName(cell);
	CartPage c = new CartPage(d);
	        c.goToCart();
	        c.checkOut();
	        System.out.println("Current URL: " + d.getCurrentUrl());
	        System.out.println("Page Title: " + d.getTitle());
     CredentialPage cr = new CredentialPage(d);
     String fname = eutil.getSingleCellValueInExcel("Credential", 0, 0);
     String lname = eutil.getSingleCellValueInExcel("Credential", 0, 1);
     String postal = eutil.getSingleCellValueInExcel("Credential", 0, 2);
     cr.enterCheckoutDetails(fname,lname,postal);
     cr.clickContinue();
     Logout lo = new Logout(d);
     lo.logout();
     d.quit();
	}

}
