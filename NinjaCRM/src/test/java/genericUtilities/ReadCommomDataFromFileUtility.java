package genericUtilities;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.ninja.genericUtilities.FileUtility;
import com.ninja.genericUtilities.JavaUtility;

public class ReadCommomDataFromFileUtility {

	public static void main(String[] args) throws IOException {
		
		ChromeOptions settings = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<String, Object>();
		prefs.put("profile.password_manager_leak_detection", false); 
		settings.setExperimentalOption("prefs", prefs); 

		JavaUtility jUtil = new JavaUtility();
		int RandomNumber = jUtil.generateRandomNumber();
		
	FileUtility fUtil = new FileUtility();	
	String BROWSER = fUtil.getDataFromProperties("browser");
	String URL = fUtil.getDataFromProperties("url");
	String USERNAME = fUtil.getDataFromProperties("username");
	String PASSWORD = fUtil.getDataFromProperties("password");
	
	WebDriver driver=null;
	if(BROWSER.equals("edge")) {
		driver= new EdgeDriver();
	}
		else
			if(BROWSER.equals("chrome")) {
				driver=new ChromeDriver(settings);
			}
				else
					if(BROWSER.equals("firefox")) {
						driver=new FirefoxDriver();
					}
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get(URL);
	driver.findElement(By.id("username")).sendKeys(USERNAME);
	driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
	driver.findElement(By.xpath("//button[text()='Sign In']")).click();
	driver.findElement(By.linkText("Products")).click();
	driver.findElement(By.xpath("//span[text()='Add Product']")).click();
	driver.findElement(By.name("productName")).sendKeys("Desktop"+RandomNumber);

	
	
	
	
	
	}
	
}
	