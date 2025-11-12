package POM_Classes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class pomLogin2 
{
	WebDriver d;
	
	//Constructor
	pomLogin2(WebDriver d)
	{
		this.d=d;
		PageFactory.initElements(d, this);
	}
	
	//Locators
	@FindBy(xpath="//input[@placeholder='Username']") WebElement uname;
	@FindBy(xpath="//input[@placeholder='Password']") WebElement pwd;
	@FindBy(xpath="//button[normalize-space()='Login']") WebElement lgn;
	
	
	//Action methods
	public void setUname(String name)
    {
    	uname.sendKeys(name);
    }
    
    public void setPwd(String psw)
    {
    	pwd.sendKeys(psw);
    }
    
    public void logi()
    {
    	lgn.click();
    }

}
