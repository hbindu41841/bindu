package testNGPrograms;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertion {
	@Test
	public void sample()
	{
		String expectedresult = "instagram";
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		String title = driver.getTitle();
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(title, expectedresult);
		System.out.println("step1");
		System.out.println("step2");
		soft.assertAll();
		driver.close();
	}

}
