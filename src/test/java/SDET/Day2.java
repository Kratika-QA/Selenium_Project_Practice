package SDET;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Day2 
{
	@BeforeMethod
	void login()
	{
		System.out.println("Login done");
	}
	
	@Test
	void search()
	{
		System.out.println("Searching............");
	}
	
	@Test
	void advanceSearch()
	{
		System.out.println("Advance searching..........");
	}
	
	@AfterMethod
	void logout()
	{
		System.out.println("Logout done");
	}

}
