package campaign;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Demo4 {
	
	@Test
	public void sample4() {
	
	WebDriver driver= new ChromeDriver();
	driver.get("https://www.instagram.com/");
	}

}
