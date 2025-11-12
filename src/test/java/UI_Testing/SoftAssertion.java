package UI_Testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertion 
{
	@Test
	public void SoftAsser()
	{
		SoftAssert sa= new SoftAssert();
		WebDriver d= new ChromeDriver();
		d.get("https://testautomationpractice.blogspot.com/");
		d.manage().window().maximize();
		
		System.out.println("Verifying Title");
		String Expected = "Automation Testing Practice in Java";
		String Actual=d.getTitle();
		sa.assertEquals(Actual, Expected);
		
		System.out.println("Verifying Text");
		String ActText= "START";
		String ExpText=d.findElement(By.xpath("//button[text()='START']")).getText();
		sa.assertEquals(ActText, ExpText);
		
		System.out.println("Closing window");
		d.quit();
		
		//sa.assertAll();
		
		
	}

}
