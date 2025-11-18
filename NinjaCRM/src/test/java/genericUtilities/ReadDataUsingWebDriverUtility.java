package genericUtilities;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import com.ninja.genericUtilities.ExcelFileUtility;
import com.ninja.genericUtilities.FileUtility;
import com.ninja.genericUtilities.JavaUtility;
import com.ninja.genericUtilities.WebDriverUtility;

public class ReadDataUsingWebDriverUtility {

	public static void main(String[] args) throws IOException {

		ChromeOptions settings = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<String, Object>();
		prefs.put("profile.password_manager_leak_detection", false); 
		settings.setExperimentalOption("prefs", prefs); 

	JavaUtility jUtil = new JavaUtility();
	FileUtility fUtil = new FileUtility();	
	ExcelFileUtility eUtil = new ExcelFileUtility();
	WebDriverUtility wUtil = new WebDriverUtility();
	
	
	int RandomNumber = jUtil.generateRandomNumber();
	
	String URL = fUtil.getDataFromProperties("url");
	String USERNAME = fUtil.getDataFromProperties("username");
	String PASSWORD = fUtil.getDataFromProperties("password");
	
	String productName = eUtil.getDataFromExcel("product", 0, 1);
	String quantity = eUtil.getDataFromExcel("product", 0, 3);
	String price = eUtil.getDataFromExcel("product", 0, 5);
	
	WebDriver driver= new ChromeDriver(settings);
	driver.get(URL);

	
	driver.findElement(By.id("username")).sendKeys(USERNAME);
	driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
	driver.findElement(By.xpath("//button[text()='Sign In']")).click();
	driver.findElement(By.linkText("Products")).click();
	driver.findElement(By.xpath("//span[text()='Add Product']")).click();
	driver.findElement(By.name("productName")).sendKeys(productName+RandomNumber);
	WebElement qty = driver.findElement(By.name("quantity"));
	qty.clear();
	qty.sendKeys(quantity);
	WebElement pPrice = driver.findElement(By.name("price"));
	pPrice.clear();
	pPrice.sendKeys(price);
	WebElement category = driver.findElement(By.name("productCategory"));
	}
}
	

