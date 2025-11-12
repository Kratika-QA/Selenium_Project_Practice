package UI_Testing;

import org.testng.annotations.Test;

@Test(groups="AllLogin")
public class GroupTest 
{
	@Test
	public void LoginTest1()
	{
		System.out.println("Login 1 done");
	}
	
	@Test(groups="Unit")
	public void LoginTest2()
	{
		System.out.println("Login 2 done");
	}
	
	@Test(groups="Regression")
	public void LoginTest3()
	{
		System.out.println("Login 3 done");
	}
	
	@Test(groups= {"Regression","Unit"})
	public void LoginTest4()
	{
		System.out.println("Login 4 done");
	}

}
