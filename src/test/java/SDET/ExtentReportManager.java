package SDET;



import org.openqa.selenium.OutputType;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager implements ITestListener
{

	public ExtentSparkReporter sr; // UI of the report
	public ExtentReports er; // Populate common info of the report
	public ExtentTest et; // Staus of the the test
	
	public void onStart(ITestContext context)
	{
		sr =new ExtentSparkReporter(System.getProperty("user.dir")+ "/Reports/myReport.html");
		
		sr.config().setDocumentTitle("Automation Report1");
		sr.config().setReportName("Functional testing");
		sr.config().setTheme(Theme.DARK);
		
		er=new ExtentReports();
		er.attachReporter(sr);
		
		er.setSystemInfo("Computer Name", "localhost");
		er.setSystemInfo("Environment", "QA");
		er.setSystemInfo("Tester Name", "Kratika");
		er.setSystemInfo("os", "Windows11");
		er.setSystemInfo("Browser name", "Chrome");
	}
	
	
	public void onTestSuccess(ITestResult result)
	{
		et=er.createTest(result.getName());
		et.log(Status.PASS, "Test Case PASSED is: "+result.getName());	
	}
	
	public void onTestFailure(ITestResult result)
	{
		et=er.createTest(result.getName());
		et.log(Status.FAIL, "Test Case FAILED is: "+result.getName());	
		et.log(Status.FAIL, "Test Case FAILED cause is: "+result.getThrowable());
	}
	
	public void onTestSkipped(ITestResult result)
	{
		et=er.createTest(result.getName());
		et.log(Status.SKIP, "Test Case SKIPPED is: "+result.getName());		
	}
	
	public void onFinish(ITestContext context)
	{
		er.flush();
	}
	
}
