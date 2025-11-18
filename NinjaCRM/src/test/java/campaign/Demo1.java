package campaign;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Demo1 {
	@Test
	public void sample1() {
	
	WebDriver driver= new ChromeDriver();
	driver.get("https://www.amazon.in/");
	}
}
