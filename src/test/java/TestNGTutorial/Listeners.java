package TestNGTutorial;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listeners implements ITestListener{


	@Override
	public void onTestStart(ITestResult result) {
		
	}
    @Override
    public void onTestSuccess(ITestResult result) {
    	System.out.println("Hello");
    	
    }
    @Override
    public void onTestFailure(ITestResult result) {
    	System.out.println("Hello" + result.getName());
    	
    	
    	
    }
	@Override
	public void onTestSkipped(ITestResult result) {
		
	}
	public void onTestFailedButwithinSuccessPercentage(ITestResult result) {
		
	}
	@Override
	public void onStart(ITestContext result) {
		
	}
	@Override
	public void onFinish(ITestContext context) {
		
	}
	
	
	
	
	
	
}