package SDET;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Day1_RealApp 
{
	WebDriver d;
	
	@Test(priority=1)
	void openApp()
	{
		d=new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	
	@Test(priority=2)
	void testLogo() throws InterruptedException
	{
		Thread.sleep(2000);
		boolean status=d.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
		System.out.println("Logo displayed: "+status);
	}
	
	@Test(priority=3)
	void login()
	{
		d.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		d.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
		d.findElement(By.xpath("//button[@type='submit']")).click();
		System.out.println("Logged in");
	}
	
	@Test(priority=4)
	void logout()
	{
		d.findElement(By.xpath("//i[@class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']")).click();
		d.findElement(By.xpath("//a[text()='Logout']")).click();
		System.out.println("Logged out");
		d.quit();
	}

}
