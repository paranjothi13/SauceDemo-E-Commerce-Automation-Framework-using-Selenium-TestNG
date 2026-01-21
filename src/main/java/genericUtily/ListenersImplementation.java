package genericUtily;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListenersImplementation implements ITestListener{
ExtentReports reports;
ExtentTest test;
JavaUtitlity jUtil=new JavaUtitlity();
String datestamp=jUtil.getCalendarDetails("dd-MM-YYYY hh-mm-ss");
	@Override
	public void onTestStart(ITestResult result) {
        	   String methodName = result.getMethod().getMethodName();
        	   System.out.println(methodName+"On Test  start executed");
	        Reporter.log(methodName+"On test start executed");
	        
	        //creating fields in generated report for every test method
	        test =reports.createTest(methodName);
	}
	@Override
	public void onTestSuccess(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
	   System.out.println(methodName+"on Test Success executed");
	   Reporter.log(methodName+"on Test Success Executed");
	   test.log(Status.PASS, methodName+"successfully executed");
	}
	@Override
	public void onTestFailure(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName+"on Test failure executed");
		Reporter.log(methodName+"on Test failure executed");
		String screenshotname=methodName+"."+datestamp;
		SeleniumUtility sutil = new SeleniumUtility();
		try {
			String path = sutil.takeWebpageScreenshot(BaseClass.sDriver, screenshotname);
			test.addScreenCaptureFromPath(path);
		}
		catch(IOException e){
			e.printStackTrace();
		}
		test.log(Status.FAIL,methodName+"on Test failure executed");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
String methodName = result.getMethod().getMethodName();
System.out.println(methodName+"on Test Success executed");
Reporter.log(methodName+"on Test Success executed");
test.log(Status.SKIP,methodName+"on Test skipped");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
	}

	@Override
	public void onStart(ITestContext context) {

		System.out.println("on start executed");
		Reporter.log("On start executed");
		
		//configuring the Extent Reports
		ExtentSparkReporter reporter = new ExtentSparkReporter(".\\Extent Reports\\report.html");
		reporter.config().setDocumentTitle("VTiger report");
		reporter.config().setTheme(Theme.STANDARD);
		reporter.config().setReportName("VTiger");
		
		reports = new ExtentReports();
		reports.attachReporter(reporter);
		reports.setSystemInfo("BaseUrl","http;//localhost:8888");
		reports.setSystemInfo("Base Platform","Windows");
		reports.setSystemInfo("Base browser", "chrome");
		reports.setSystemInfo("Test Engineer","paranjothi");
		
		ITestListener.super.onStart(context);
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("On finish executed");
		Reporter.log("On finish executed");
		
		//Flushing out the reporter
		reports.flush();
	}

}

