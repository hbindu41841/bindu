package testNGPrograms;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Enabled {

	@Test(enabled = true)
	
	public void zepto()
	{
		Reporter.log("hello Zepto", true);
	}
	@Test(enabled = false)
	
	public void flipkart()
	{
		Reporter.log("hellp flipkart", true);
	}
	@Test(enabled = true)
	
	public void blinkit()
	{
		Reporter.log("hello blinkit", true);
	}
}
