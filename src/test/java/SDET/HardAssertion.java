package SDET;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertion 
{
	@Test
	void test()
	{
		Assert.assertEquals("XYZ", "XYZ1"); // fail
		Assert.assertNotEquals("XYZ", "XYZ"); // fail
		
		Assert.assertTrue(true);// Pass
		Assert.assertTrue(false);//fail
		Assert.assertTrue(1==1);//pass
		Assert.assertTrue(1==2);//fail
		
		Assert.assertFalse(true);// fail
		Assert.assertFalse(false);// pass
		
		Assert.fail();// to fail the execution
		
		
	}

}
