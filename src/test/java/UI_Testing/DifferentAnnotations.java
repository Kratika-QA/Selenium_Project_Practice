package UI_Testing;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DifferentAnnotations 
{
	@BeforeTest
	public void Login()
	{
		System.out.println("Login successful");
	}
	
	@BeforeMethod  // It wiil execute before every method ex: the methods like Orders() AddedCard()
	public void DataBaseConnect()
	{
		System.out.println("Database is connected");
	}
	
	@AfterMethod // It wiil execute After every method ex: the methods like Orders() AddedCard()
	public void DataBaseDisconnect()
	{
		System.out.println("Database is disconnected");
	}
	
	@Test
	public void AddedCart()
	{
		System.out.println("Product added into cart successfully");
	}
	
	@Test
	public void Order()
	{
		System.out.println("Ordered successfully");
	}
	
	@AfterTest
	public void Logout()
	{
		System.out.println("Logout successfull");
	}

}
