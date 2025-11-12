package UI_Testing;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertion 
{
	@Test
	public void TitleTest()
	{
		WebDriver d= new ChromeDriver();
		d.get("https://testautomationpractice.blogspot.com/");
		d.manage().window().maximize();
		
		String Expected = "Automation Testing Practice";
		String Actual=d.getTitle();
		
		Assert.assertEquals(Actual, Expected);
	}
	

}
