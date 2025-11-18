package testNGPrograms;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Sample1 {

	@Test
		public void zepto() {
			Reporter.log("hello zepto",true);
		}
		
		@Test
		public void flipkart() {
			Reporter.log("hello flipkart", true);
		}
		
		@Test
		public void blinkit() {
			Reporter.log("hello blinkit", true);
		}
		
		@Test
		public void amazon()
		{
			Reporter.log("hello amazon", true);
		}

	}
	

