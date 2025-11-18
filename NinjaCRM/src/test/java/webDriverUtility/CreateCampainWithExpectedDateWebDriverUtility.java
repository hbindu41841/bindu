 package webDriverUtility;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.ninja.genericUtilities.ExcelFileUtility;
import com.ninja.genericUtilities.FileUtility;
import com.ninja.genericUtilities.JavaUtility;
import com.ninja.genericUtilities.WebDriverUtility;

public class CreateCampainWithExpectedDateWebDriverUtility {

	public static void main(String[] args) throws IOException {
		ChromeOptions settings = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<String, Object>();
		prefs.put("profile.password_manager_leak_detection", false); 
		settings.setExperimentalOption("prefs", prefs); 
		
		
		FileUtility fUtil = new FileUtility();
		ExcelFileUtility eutil = new ExcelFileUtility();
		WebDriverUtility wUtil = new WebDriverUtility();
		JavaUtility jUtil = new JavaUtility();
	
		String BROWSER = fUtil.getDataFromProperties("browser");
		String URL = fUtil.getDataFromProperties("url");
		String USERNAME = fUtil.getDataFromProperties("username");
		String PASSWORD = fUtil.getDataFromProperties("password");
		
		String campaignName = eutil.getDataFromExcel("campaign", 1, 0);
		String targetsize = eutil.getDataFromExcel("campaign", 1, 1);
		String status =eutil.getDataFromExcel("campaign", 1, 2);
		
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
		wUtil.maximizeScreen(driver);
		wUtil.implicityWait(driver);
		driver.get(URL);
		driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		driver.findElement(By.name("campaignName")).sendKeys(campaignName);
		WebElement Target_Size = driver.findElement(By.name("targetSize"));
		Target_Size.clear();
		Target_Size.sendKeys(targetsize);
		driver.findElement(By.name("campaignStatus")).sendKeys(status);
		driver.findElement(By.name("expectedCloseDate")).sendKeys(jUtil.getExpectedDate());
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		WebElement Toast_msg = driver.findElement(By.xpath("//div[@role='alert']"));
		wUtil.explicitwait(driver, Toast_msg);
		String msg = Toast_msg.getText();
		if(msg.contains(campaignName))
		{
			System.out.println("Campaign is created");
		}
		else
			System.out.println("Campaign is not created");
		WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		wUtil.clickOnWebElement(driver, icon);
		driver.findElement(By.xpath("//div[contains(text(), 'Logout ')]")).click();
		driver.close();
}
	
}