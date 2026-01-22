package GenericUtility;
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

public class ListenersImplementation implements ITestListener {

	
	ExtentReports reports;
	ExtentTest test;
	JavaUtility jUtil=new JavaUtility();
	String dateTimeStamp= jUtil.getCalendarDetails("dd-MM-YYYY hh-mm-ss");
	
	@Override
	public void onTestStart(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName+" On Test start executed");
		
		Reporter.log(methodName+" On Test start executed");
		//creating feilds in generated report for every @Test method executing
		test=reports.createTest(methodName);
		
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName+" On Test success executed");
		
		Reporter.log(methodName+" On Test successfully executed");
		
		test.log(Status.PASS, methodName+"On Test successfully executed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName+" On Test failure executed");
		
		Reporter.log(methodName+" On Test failure executed");
		
		test.log(Status.FAIL,methodName+" On Test failure executed");
		test.log(Status.INFO, result.getThrowable());
		
		
		String screenshotName=methodName+"-"+dateTimeStamp;
		SeleniumUtility sUtil=new SeleniumUtility();
		try {
		String path=sUtil.takeWebpageScreenshot(BaseClass.sDriver, screenshotName);
		test.addScreenCaptureFromPath(path);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName+" On Test skipped executed");
		
		Reporter.log(methodName+" On Test skipped executed");
		
		test.log(Status.SKIP,methodName+" On Test skipped executed");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("On start executed");
		
		Reporter.log(" On start executed");
		
		//configuring the Extent Reports
		ExtentSparkReporter reporter=new ExtentSparkReporter(".\\Extent Reportsl\\report-"+dateTimeStamp+".html");
		reporter.config().setDocumentTitle("VTiger report");
		reporter.config().setTheme(Theme.STANDARD);
		reporter.config().setReportName("VTiger");
		
		//Generating an empty report
		reports=new ExtentReports();
		reports.attachReporter(reporter);
		reports.setSystemInfo("Base URL", "http;//localhost:8888");
		reports.setSystemInfo("Base Platform", "Windows");
		reports.setSystemInfo("Base Browser", "chrome");
		reports.setSystemInfo("Test Engineer", "Tej");

	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("On finish executed");
		
		Reporter.log(" On finish executed");	
		
		//Flushing out the report
		reports.flush();
	}
}
