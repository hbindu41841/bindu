package pom;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaleElementWithoutPom {

	public static void main(String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://49.249.28.218:8098/");
		WebElement username = driver.findElement(By.id("username"));
		WebElement pwd = driver.findElement(By.id("inputPassword"));
		WebElement login = driver.findElement(By.xpath("//button[@type='submit']"));
		username.sendKeys("rmgyantra");
		pwd.sendKeys("rmgy@9999");
		login.click();
		driver.navigate().refresh();
		username.sendKeys("rmgyantra");
		pwd.sendKeys("rmgy@9999");
		login.click();

	}

}
