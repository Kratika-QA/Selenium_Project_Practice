package SDET;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Day_2_1 
{
	@BeforeClass
	void login()
	{
		System.out.println("Login done");
	}
	
	@Test
	void search()
	{
		System.out.println("Searching");
	}
	
	@Test
	void advanceSearch()
	{
		System.out.println("Advance searching");
	}
	
	@AfterClass
	void logout()
	{
		System.out.println("Logout done");
	}

}
