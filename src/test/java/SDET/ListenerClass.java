package SDET;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListenerClass implements ITestListener
{
	// it will trigger before executing methods
	// It will execute only once  
	public void onStart(ITestContext context) 
	{
		System.out.println("Test Execution isstarted...");
	}
	
	//Before executing any method it will trigger
	// It will execute numbers of equal to test method
	public void onTestStart(ITestResult result) 
	{
		System.out.println("Test Started....");	
	}
	
	public void onTestSuccess(ITestResult result) 
	{
		System.out.println("Test Passed....");	
	}
	
	public void onTestFailure(ITestResult result) 
	{
		System.out.println("Test Failed....");	
	}
	
	public void onTestSkipped(ITestResult result) 
	{
		System.out.println("Test Skipped....");	
	}
	
	public void onFinish(ITestResult result) 
	{
		System.out.println("Test Completed....");	
	}
}
