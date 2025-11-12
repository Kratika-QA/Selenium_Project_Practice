package Grouping;

import org.testng.annotations.Test;

public class SignUpTest 
{
	@Test(priority=1, groups={"regression"})
	void signupPhone()
	{
		System.out.println(("Signup in by Phone"));
	}
	
	@Test(priority=2, groups={"regression"})
	void signupEmail()
	{
		System.out.println("Signup in by email");
	}
	
	@Test(priority=3, groups={"regression"})
	void signupGoogle()
	{
		System.out.println("Signup by google sign in");
	}
	
	@Test(priority=4, groups={"regression"})
	void signupApple()
	{
		System.out.println("Signup in by apple id");
	}


}
