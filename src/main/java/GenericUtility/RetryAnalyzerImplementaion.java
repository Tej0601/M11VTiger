package GenericUtility;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzerImplementaion implements IRetryAnalyzer {
	
	int count=1;
	int maxCount=5;
	
	public boolean retry(ITestResult reult) {
		while(count<=maxCount) {
			count++;
			return true;
		}
		return false;
		
	}

}
