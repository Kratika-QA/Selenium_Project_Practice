package SDET;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Day3_DependencyMethod 
{
	@Test(priority=1)
	void openApp()
	{
		Assert.assertTrue(false);
	}
	
	@Test(priority=2, dependsOnMethods= {"openApp"})
	void login()
	{
		Assert.assertTrue(true);
	}
	
	@Test(priority=3, dependsOnMethods= {"login"})
	void search()
	{
		Assert.assertTrue(true);
	}
	
	@Test(priority=4, dependsOnMethods= {"login"})
	void advanceSearch()
	{
		Assert.assertTrue(true);
	}
	
	@Test(priority=5)
	void logout()
	{
		Assert.assertTrue(true);
	}

}
