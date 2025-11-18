package testNGPrograms;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Sample2 {
	
	@Test
	public void aa() {
		Reporter.log("aa is printed", true);
	}
	
	@Test
	public void ab()
	{
		Reporter.log("ab is printed", true);
	}
	
	@Test
	public void ac()
	{
		Reporter.log("ac is printed", true);
	}
	
@Test
	public void aa1()
	{
		Reporter.log("aa1 is printed", true);
	}

	@Test
	public void ba()
	{
		Reporter.log("ba is printed", true);
	}
	
	@Test
	public void a1()
	{
		Reporter.log("a1 is printed", true);
	}


}
