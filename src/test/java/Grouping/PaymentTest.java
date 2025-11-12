package Grouping;

import org.testng.annotations.Test;

public class PaymentTest 
{
	@Test(priority=1, groups={"regression","sanity","functional"})
	void paymentByCash()
	{
		System.out.println("Payement done by cash");
	}
	
	@Test(priority=2, groups={"regression","sanity","functional"})
	void paymentByScanner()
	{
		System.out.println("Payement done by scanner");
	}

}
