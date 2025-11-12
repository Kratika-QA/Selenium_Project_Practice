package Suite_Test;

import org.testng.annotations.*;
public class AllAnnotation 
{
	@BeforeSuite
	void BeforeSuite()
	{
		System.out.println("Before Suite method executed..");
	}
	
	@BeforeTest
	void BeforeTest()
	{
		System.out.println("Before Test executed..");
	}
	
	@BeforeClass
	void BeforeClass()
	{
		System.out.println("Before class executed..");
	}
	
	@BeforeMethod
	void BeforeMethod()
	{
		System.out.println("Before method executed..");
	}
	
	@Test
	void Test1()
	{
		System.out.println("Test 1 executed..");
	}
	
	@Test
	void Test2()
	{
		System.out.println("Test 2 executed..");
	}
	
	@AfterMethod
	void AfterMethod()
	{
		System.out.println("After method executed..");
	}
	
	@AfterClass
	void AfterClass()
	{
		System.out.println("After class executed..");
	}
	
	@AfterTest
	void AfterTest()
	{
		System.out.println("After Test executed..");
	}
	
	@AfterSuite
	void AfterSuite()
	{
		System.out.println("After Suite method executed..");
	}

}
