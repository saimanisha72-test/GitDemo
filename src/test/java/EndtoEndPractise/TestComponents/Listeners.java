package EndtoEndPractise.TestComponents;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
 
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentReporter;

import test123.ExtentReportertest1;

public class Listeners extends BaseTest implements ITestListener{
      ExtentTest test;
      ExtentReports extent= ExtentReportertest1.getReportObject();
      ThreadLocal<ExtentTest> extentTest= new ThreadLocal<ExtentTest>();  //thread safe
	
	@Override
	public void onTestStart(ITestResult result) {
		test= extent.createTest(result.getMethod().getMethodName());
		extentTest.set(test); //assigns unique thread id
		
	}


	@Override
	public void onTestSuccess(ITestResult result) {
		extent.createTest(result.getMethod().getMethodName());
		extentTest.get().log(Status.PASS, "Test Passed");
		
	}
  

	@Override
	public void onTestFailure(ITestResult result) {
		extentTest.get().fail(result.getThrowable());
		try {
			driver= (WebDriver) result.getTestClass().getRealClass().getField("driver")
					.get(result.getInstance());
		} catch (Exception e1) {
			e1.printStackTrace();
		}
		
		
		//screenshot 
		String filePath=null;
		try {
			filePath= getScreenshot(result.getMethod().getMethodName(),driver);
		}
		catch (IOException e) {
			e.printStackTrace();
		}
		extentTest.get().addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());
	}
  

	@Override
	public void onFinish(ITestContext context) {
		extent.flush();
		
	}
  
	
}
