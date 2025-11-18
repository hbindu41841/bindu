package testNGPrograms;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ThreadPoolSize {
	@Test(invocationCount = 12, threadPoolSize = 4)
	
	public void program()
	{
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		String title = driver.getTitle();
		System.out.println(title);
		driver.close();
	}

}
