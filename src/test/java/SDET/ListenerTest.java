package SDET;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

//@Listeners(SDET.ListenerClass.class)

public class ListenerTest 
{
	WebDriver d;
	
	@BeforeClass
	void SetUp() throws InterruptedException
	{
		d=new ChromeDriver();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		d.manage().window().maximize();
		d.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(3000);
	}
	
	@Test(priority=1)
	void testLogo()
	{
		//d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		boolean status=d.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
		Assert.assertEquals(status, true);
		
	}
	
	@Test(priority=2)
	void testTitle()
	{
		Assert.assertEquals(d.getTitle(), "OrangeHRMtt");
		System.out.println("Title is pass");
	}
	
	@Test(priority=3, dependsOnMethods="testTitle")
	void testUrl()
	{
		Assert.assertEquals(d.getCurrentUrl(), "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		System.out.println("Title URL pass");
	}
	
	@AfterClass
	void teardown()
	{
		d.close();
	}
	
	

}
