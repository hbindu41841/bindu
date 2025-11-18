package testNGPrograms;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssert {
	@Test
	public void smaple()
	{
		String expectedresult = "instagram";
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		String title = driver.getTitle();
		Assert.assertEquals(title, expectedresult);
		System.out.println("step1");
		System.out.println("step2");
		driver.close();
	}

}
