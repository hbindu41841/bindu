package webDriverUtility;

import java.io.IOException;
import java.time.Duration;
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
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.ninja.genericUtilities.ExcelFileUtility;
import com.ninja.genericUtilities.FileUtility;
import com.ninja.genericUtilities.JavaUtility;
import com.ninja.genericUtilities.WebDriverUtility;

public class CreateProductWebDriverUtility {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		ChromeOptions settings = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<String, Object>();
		prefs.put("profile.password_manager_leak_detection", false); 
		settings.setExperimentalOption("prefs", prefs); 
		
		
		JavaUtility jUtil = new JavaUtility();
		FileUtility fUtil = new FileUtility();	
		ExcelFileUtility eutil = new ExcelFileUtility();
		WebDriverUtility wUtil = new WebDriverUtility();

		
		int RandomNumber = jUtil.generateRandomNumber();
		
		String BROWSER = fUtil.getDataFromProperties("browser");
		String URL = fUtil.getDataFromProperties("url");
		String USERNAME = fUtil.getDataFromProperties("username");
		String PASSWORD = fUtil.getDataFromProperties("password");
		
		String productName = eutil.getDataFromExcel("product", 0, 1);
		String quantity = eutil.getDataFromExcel("product", 0, 3);
		String price = eutil.getDataFromExcel("product", 0, 5);
		String category = eutil.getDataFromExcel("product", 0,7);
		String vendor = eutil.getDataFromExcel("product", 0, 9);
		
		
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
		driver.findElement(By.linkText("Products")).click();
		driver.findElement(By.xpath("//span[text()='Add Product']")).click();
		driver.findElement(By.name("productName")).sendKeys(productName+RandomNumber);
		WebElement pCategory = driver.findElement(By.name("productCategory"));
		wUtil.selectByVisibleText(pCategory, category);
		WebElement qty = driver.findElement(By.name("quantity"));
		qty.clear();
		qty.sendKeys(quantity);
		WebElement pPrice = driver.findElement(By.name("price"));
		pPrice.clear();
		pPrice.sendKeys(price);
		WebElement vendorid = driver.findElement(By.name("vendorId"));
		wUtil.selectByVisibleText(vendorid, vendor);
		driver.findElement(By.xpath("//button[text()='Add']")).click();
		WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
		wUtil.explicitwait(driver, toastmsg);
		String msg = toastmsg.getText();

		if(msg.contains(productName))
			System.out.println("Product is created");
		else
			System.out.println("Product is not created");
		WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		wUtil.clickOnWebElement(driver, icon);
		driver.findElement(By.xpath("//div[contains(text(), 'Logout ')]")).click();
		driver.close();
	}

}
