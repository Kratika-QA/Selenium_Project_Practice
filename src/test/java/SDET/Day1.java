package SDET;

import org.testng.annotations.Test;

public class Day1 
{
	@Test(priority=1)
	void openapp()
	{
		System.out.println("Launch application");
	}
	 
	@Test(priority=2)
	void login()
	{
		System.out.println("Login successful");
	}
	
	@Test(priority=3)
	void logout()
	{
		System.out.println("Logout  successfull");
	}

}
