package Suite_Test;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Class1 
{
	@BeforeTest
	void beforeTest()
	{
		System.out.println("Before test...");
	}
	
	@AfterTest
	void afterTest()
	{
		System.out.println("After test...");
	}
	
	@Test
	void test1()
	{
		System.out.println("Test 1 execute");
	}


}
