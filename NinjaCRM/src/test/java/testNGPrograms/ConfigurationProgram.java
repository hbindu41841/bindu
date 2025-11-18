package testNGPrograms;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ConfigurationProgram {
	
	@Test
	public void testscript()
	{
		Reporter.log("hello everyone, here I will write script", true);
	}
	
	@Test
	public void testscript1()
	{
		Reporter.log("hello everyone, here I will write script1", true);
	}
	
	@BeforeSuite
	public void beforsuite()
	{
		Reporter.log("establish database connectivity", true);
	}

	@AfterSuite
	public void aftersuite()
	{
		Reporter.log("closing database connectivity", true);
	}

	@BeforeTest
	public void beforetest()
	{
		Reporter.log("used parallel test", true);
	}

	@AfterTest
	public void aftertest()
	{
		Reporter.log("used parallel test", true);
	}
	
	@BeforeClass
	public void beforeclass()
	{
		Reporter.log("launching the browser", true);
	}
	
	@AfterClass
	public void afterclass()
	{
		Reporter.log("closing the browser", true);
	}
	
	@BeforeMethod
	public void beforemethod()
	{
		Reporter.log("login to app", true);
	}

	@AfterMethod
	public void aftermethod()
	{
		Reporter.log("logout to app", true);
	}


}
