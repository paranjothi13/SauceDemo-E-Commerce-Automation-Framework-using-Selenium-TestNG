package genericUtily;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzerImplementation implements IRetryAnalyzer{
	public int retryCount = 0;
    public static final int maxCount=3;
    
public boolean retry(ITestResult result) {
	while(retryCount<=maxCount) {
		  if (retryCount < maxCount) {
	            retryCount++;
	            System.out.println("Retrying test: " + result.getName() + " | Retry count: " + retryCount);
	        }
	        return true; 
}
	return false;
}
}