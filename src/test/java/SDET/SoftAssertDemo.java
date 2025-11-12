package SDET;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertDemo 
{
	@Test
	void softAsser()
	{
		System.out.println("Hi Testing..");
		SoftAssert sa=new SoftAssert();
		sa.assertEquals(1, 2);
		System.out.println("Hello Testing..");
		sa.assertAll();
		
	}

}
