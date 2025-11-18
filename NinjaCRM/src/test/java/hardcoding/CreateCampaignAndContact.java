package hardcoding;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateCampaignAndContact {

	public static void main(String[] args) {
		ChromeOptions settings = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<String, Object>();
		prefs.put("profile.password_manager_leak_detection", false); 
		settings.setExperimentalOption("prefs", prefs); 
		
		
		ChromeDriver driver = new ChromeDriver(settings);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://49.249.28.218:8098/");
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		driver.findElement(By.name("campaignName")).sendKeys("Xyz");
		driver.findElement(By.name("campaignStatus")).sendKeys("Open");
		WebElement Target_Size = driver.findElement(By.name("targetSize"));
		Target_Size.clear();
		Target_Size.sendKeys("7");
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		WebElement Toast_msg = driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(Toast_msg));
		String msg = Toast_msg.getText();
		if(msg.contains("Xyz"))
		{
			System.out.println("Campaign is created");
		}
		
		else
			System.out.println("Campaign is not created");
		driver.findElement(By.linkText("Contacts")).click();
		driver.findElement(By.xpath("//span[text()='Create Contact']")).click();
		driver.findElement(By.name("organizationName")).sendKeys("Yantra");
		driver.findElement(By.name("title")).sendKeys("TeachForChange");
		driver.findElement(By.name("contactName")).sendKeys("Hima");
		driver.findElement(By.name("mobile")).sendKeys("1234567890");
		driver.findElement(By.name("email")).sendKeys("hima@gmail.com");
		driver.findElement(By.xpath("//*[name()='svg' and @data-icon='plus']")).click();
		WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		Actions act = new Actions(driver);
		act.moveToElement(icon).click().perform();
		driver.findElement(By.xpath("//div[contains(text(), 'Logout ')]")).click();
		driver.close();

	}

}
