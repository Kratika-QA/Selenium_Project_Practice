package POM_Classes;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class TestClass 
{
	WebDriver d;
	
	@BeforeClass
	void launch()
	{
		d=new ChromeDriver();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		d.manage().window().maximize();
		d.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	
	@Test
	void login()
	{
		pomLogin2 p2=new pomLogin2(d);
		p2.setUname("Admin");
		p2.setPwd("admin123");
		p2.logi();
	}
	
	@AfterClass
	void tearDown()
	{
		d.close();
	}

}
