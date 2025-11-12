package SDET;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Assertion 
{
	@Test
	void testTitle()
	{
		String es_title="Opencart";
		String as_title="Opencarte";
		
		if(es_title.equals(as_title))
		{
			System.out.println("test passesd");
			Assert.assertTrue(true);
		}
		else
		{
			System.out.println("test failed");
			Assert.assertTrue(false);
		}
		
		//Assert.assertEquals(es_title, as_title);
	}

}
