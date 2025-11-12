package POM_Classes;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class pomLogin1 
{
	WebDriver d;
	//Constructor
	pomLogin1(WebDriver d)
	{
		this.d=d;
	}
	
	//Locators
	By uname=By.xpath("//input[@placeholder='Username']");
    By pwd=By.xpath("//input[@placeholder='Password']");
    By lgn=By.xpath("//button[normalize-space()='Login']");
	
	//Action methods
    public void setUname(String name)
    {
    	d.findElement(uname).sendKeys(name);
    }
    
    public void setPwd(String psw)
    {
    	d.findElement(pwd).sendKeys(psw);
    }
    
    public void logi()
    {
    	d.findElement(lgn).click();
    }

}
