package Grouping;

import org.testng.annotations.Test;

public class Login 
{
	@Test(priority=1, groups={"sanity"})
	void loginPhone()
	{
		System.out.println(("Logged in by Phone"));
	}
	
	@Test(priority=2, groups={"sanity"})
	void loginEmail()
	{
		System.out.println("Logged in by email");
	}
	
	@Test(priority=3, groups={"sanity"})
	void loginGoogle()
	{
		System.out.println("Logged by google sign in");
	}
	
	@Test(priority=4, groups={"sanity"})
	void loginApple()
	{
		System.out.println("Logged in by apple id");
	}

}
