package listeners;

import org.testng.IClassListener;
import org.testng.ISuite;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyTest_Listener implements ITestListener,IClassListener{

	public void onStart(ISuite suite)
	{
		System.out.println("Suite Started: "+ suite.getName());
	}
	
	public void onFinish(ISuite suite)
	{
		System.out.println("Suite Finished: "+ suite.getName());
	}
	
	
	public void onStart(ITestContext context)
	{
		System.out.println("Suite Started: "+ context.getName());
	}
	
	public void onFinish(ITestContext context)
	{
		System.out.println("Suite Finished: "+ context.getName());
	}
	
	//Execute before each @Test method
		public void onTestStart(ITestResult result)
		{
			System.out.println("Test Started: " +result.getMethod().getMethodName());
		}
		
		//Execute when a test method passes
		public void onTestSuccess(ITestResult result)
		{
			System.out.println("Test Passed: " +result.getMethod().getMethodName());
		}
		
		//Execute when test method fails
		public void onTestFailure(ITestResult result)
		{
			System.out.println("Test Failed: " +result.getMethod().getMethodName());
		}
		
		//Execute when a test method is skipped
		public void onTestSkipped(ITestResult result)
		{
			System.out.println("Test Skipped: " +result.getMethod().getMethodName());
		}
}
