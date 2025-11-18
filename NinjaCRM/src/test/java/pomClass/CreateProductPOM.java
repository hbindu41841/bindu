package pomClass;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.ninja.genericUtilities.ExcelFileUtility;
import com.ninja.genericUtilities.FileUtility;
import com.ninja.genericUtilities.JavaUtility;
import com.ninja.genericUtilities.WebDriverUtility;

import pom.HomePage;
import pom.LoginPage;
import pom.ProductPage;

public class CreateProductPOM {

	public static void main(String[] args) throws IOException {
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
		LoginPage LP = new LoginPage(driver);
		LP.getUN().sendKeys(USERNAME);
		LP.getPWD().sendKeys(PASSWORD);
		LP.getLOGINBTN().click();
		HomePage HP = new HomePage(driver);
		HP.getProduct().click();
		ProductPage PP = new ProductPage(driver);
		PP.getAddProduct().click();
		PP.getProductName().sendKeys(productName+RandomNumber); 
		WebElement pCategory = PP.getProductCategory();
		wUtil.selectByVisibleText(pCategory, category);
		WebElement qty = PP.getQuantity();
		qty.clear();
		qty.sendKeys(quantity);
		WebElement pPrice = PP.getPrice();
		pPrice.clear();
		pPrice.sendKeys(price);
		WebElement vendorid =PP.getVendorId();
		wUtil.selectByVisibleText(vendorid, vendor);
		PP.getAddProductButton().click();
		WebElement toastmsg = HP.getToastMsg();
		wUtil.explicitwait(driver, toastmsg);
		String msg = toastmsg.getText();

		if(msg.contains(productName))
			System.out.println("Product is created");
		else
			System.out.println("Product is not created");
		WebElement icon = HP.getUserIcon();
		wUtil.clickOnWebElement(driver, icon);
		HP.getLogOut().click();
		driver.close();
	}

	}


