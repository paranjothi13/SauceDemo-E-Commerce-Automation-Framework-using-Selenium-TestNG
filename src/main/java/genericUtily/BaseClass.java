package genericUtily;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import ObjectRepo.LoginPage;
import ObjectRepo.Logout;

public class BaseClass {
	public SeleniumUtility sUtil=  new SeleniumUtility();
	public PropertiesUtility pUtil=new PropertiesUtility();
	public  ExcelUtility eUtil= new ExcelUtility();
	public  WebDriver d;
	public static WebDriver sDriver;
	@BeforeSuite
public void createDatabase() {
	System.out.println("create DB connection");
}
	@BeforeClass
	public void browserLaunch() throws IOException {
		String url = pUtil.getDatafromPropertiesFile("url");
		System.setProperty("webdriver.edge.driver",
			    ".\\src\\main\\resources\\drivers\\msedgedriver.exe");
		d= new EdgeDriver();
		sDriver=d;
		sUtil.implicitWait(d,10);
		sUtil.accessApplication(d,url);
		System.out.println("Browser is launched");
	}
	@BeforeMethod
	public void loginOpr() throws IOException {
		LoginPage login = new LoginPage(d);
		String uname = pUtil.getDatafromPropertiesFile("username");
		String password = pUtil.getDatafromPropertiesFile("password");
		login.loginOperation(uname,password);
		System.out.println("login is done");
	}
	@AfterMethod
	public void logoutOpr(ITestResult result) {
	    System.out.println("Test Status = " + result.getStatus());
	    System.out.println("FAILURE CODE = " + ITestResult.FAILURE);
	    if (result.getStatus() == ITestResult.FAILURE) {
	        System.out.println("TEST FAILED → Taking Screenshot");
	        screenShotUtility.takeScreenshot(d, result.getName());
	    } else {
	        System.out.println("TEST PASSED → No Screenshot");
	    }
	    Logout l = new Logout(d);
	    l.logout();
	}

	@AfterClass
	public void browserClosed() {
		d.quit();
		System.out.println("Browser is closed");
	}
@AfterSuite
public void closeDatabase() {
	System.out.println("Database is closed");
}
}
