package config;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import com.ninja.genericUtilities.ExcelFileUtility;
import com.ninja.genericUtilities.FileUtility;
import com.ninja.genericUtilities.JavaUtility;
import com.ninja.genericUtilities.WebDriverUtility;

import pom.HomePage;
import pom.LoginPage;


public class BaseClass {
	
	public WebDriver driver=null;
	public static WebDriver sdriver=null;
	public FileUtility  fUtil= new FileUtility();
	public ExcelFileUtility eUtil=  new ExcelFileUtility();
	public WebDriverUtility wUtil= new WebDriverUtility();
	public JavaUtility jUtil= new JavaUtility();
	public int RandomNumber = jUtil.generateRandomNumber();

	
	
	@BeforeSuite(groups = "smoke")
	public void beforsuite()
	{
		Reporter.log("establish database connectivity", true);
	}

	@AfterSuite(groups = "smoke")
	public void aftersuite()
	{
		Reporter.log("closing database connectivity", true);
	}

	@BeforeTest(groups = "smoke")
	public void beforetest()
	{
		Reporter.log("used parallel test", true);
	}

	@AfterTest(groups = "smoke")
	public void aftertest()
	{
		Reporter.log("used parallel test", true);
	}
	
	//@Parameters("BROWSER")
	@BeforeClass(groups = "smoke")
	public void beforeclass() throws IOException
	{
		String BROWSER = fUtil.getDataFromProperties("browser");
		//String BROWSER = browser;
		
		if(BROWSER.equals("edge")) {
			driver= new EdgeDriver();
		}
			else
				if(BROWSER.equals("chrome")) {
					ChromeOptions settings = new ChromeOptions();
					Map<String, Object> prefs = new HashMap<String, Object>();
					prefs.put("profile.password_manager_leak_detection", false); 
					settings.setExperimentalOption("prefs", prefs); 

					driver=new ChromeDriver(settings);
				}
					else
						if(BROWSER.equals("firefox")) {
							driver=new FirefoxDriver();
						}
		sdriver=driver;
		wUtil.maximizeScreen(driver);
		wUtil.implicityWait(driver);
	}
	
	@AfterClass(groups = "smoke")
	public void afterclass()
	{
		driver.close();
	}
	
	@BeforeMethod(groups = "smoke")
	public void beforemethod() throws IOException
	{
		 String URL = fUtil.getDataFromProperties("url");
		 String USERNAME = fUtil.getDataFromProperties("username");
		 String PASSWORD = fUtil.getDataFromProperties("password");

		driver.get(URL);
		LoginPage LP = new LoginPage(driver);
		LP.getUN().sendKeys(USERNAME);
		LP.getPWD().sendKeys(PASSWORD);
		LP.getLOGINBTN().click();

	}

	@AfterMethod(groups = "smoke")
	public void aftermethod()
	{
		HomePage HP = new HomePage(driver);
		WebElement icon = HP.getUserIcon();
		wUtil.clickOnWebElement(driver, icon);
		HP.getLogOut().click();

	}


}
