package UI_Testing;

import org.testng.annotations.Test;

public class Login 
{
	// TestNG will execute test in alphabetic order if user wants to change it then usercan specify priority for test
	
	@Test(priority=1)
	public void bloginTest()
	{
		System.out.println("Login B successful");
	}
	
	@Test(priority=2)
	public void aloginTest()
	{
		System.out.println("Login A successful");
	}

}
 