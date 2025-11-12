package SDET;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class DataProviderDemo 
{
	WebDriver d;
	
	@BeforeClass
	void setUp()
	{
		d=new ChromeDriver();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	@Test(dataProvider="dp")
	void login(String uname, String pwd) throws InterruptedException
	{
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		d.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		d.manage().window().maximize();
		Thread.sleep(2000);
		d.findElement(By.name("username")).sendKeys(uname);
		d.findElement(By.name("password")).sendKeys(pwd);
		d.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);
		
		boolean status=d.findElement(By.xpath("//h6[text()='Dashboard']")).isDisplayed();
		if(status=true)
		{
			d.findElement(By.xpath("//p[@class='oxd-userdropdown-name']")).click();
			d.findElement(By.xpath("//a[text()='Logout']")).click();
		}
		else
		{
			Assert.assertTrue(status, "Status was false");
			//Assert.assertTrue(status);
			//Assert.fail();
			
		}
	}
	
	@AfterClass
	void close()
	{
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		d.close();
	}
	
	
	@DataProvider(name="dp", indices= {0,2})
	Object[][] DataProvide()
	{
		Object data[][] = { {"Kratika", "krati123"},
				      {"Kavya", "kavya123"},
				      {"Admin", "admin123"},
				      {"Niya", "niya123"}
		            };
		
		return data;
		
	}
	
}
	
	
 

