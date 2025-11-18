package implementationOfPropertiesAndExcel;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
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

public class CreateProduct {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		ChromeOptions settings = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<String, Object>();
		prefs.put("profile.password_manager_leak_detection", false); 
		settings.setExperimentalOption("prefs", prefs); 
		
		FileInputStream Fis = new FileInputStream("./src\\test\\resources\\commondata.properties");
		Properties prop = new Properties();
		prop.load(Fis);
		String BROWSER = prop.getProperty("browser");
		String URL = prop.getProperty("url");
		String USERNAME = prop.getProperty("username");
		String PASSWORD = prop.getProperty("password");
		
		//read data from excel
		FileInputStream Fis1 = new FileInputStream("C:\\\\Users\\\\DELL\\\\Desktop\\\\Book1.xlsx");
		Workbook wb = WorkbookFactory.create(Fis1);
		Sheet sh = wb.getSheet("product");
		String PRODUCTNAME = sh.getRow(0).getCell(1).getStringCellValue();
		String QUANTITY = sh.getRow(0).getCell(3).getStringCellValue();
		String PRICE = sh.getRow(0).getCell(5).getStringCellValue();
		String PCATEGORY = sh.getRow(0).getCell(7).getStringCellValue();
		String VENDORID = sh.getRow(0).getCell(9).getStringCellValue();
		
		Random ran = new Random();
		int randomNumber = ran.nextInt(1000);

		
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
		driver.findElement(By.name("productName")).sendKeys(PRODUCTNAME+randomNumber);
		WebElement category = driver.findElement(By.name("productCategory"));
		Select productcategory = new Select(category);
		productcategory.selectByVisibleText(PCATEGORY);
		WebElement quantity = driver.findElement(By.name("quantity"));
		quantity.clear();
		quantity.sendKeys(QUANTITY);
		WebElement price = driver.findElement(By.name("price"));
		price.clear();
		price.sendKeys(PRICE);
		WebElement vendor = driver.findElement(By.name("vendorId"));
		Select produtvendor = new Select(vendor);
		produtvendor.selectByVisibleText(VENDORID);
		driver.findElement(By.xpath("//button[text()='Add']")).click();
		WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(toastmsg));
		String msg = toastmsg.getText();

		if(msg.contains(PRODUCTNAME))
			System.out.println("Product is created");
		else
			System.out.println("Product is not created");
		WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		Actions act = new Actions(driver);
		act.moveToElement(icon).click().perform();
		driver.findElement(By.xpath("//div[contains(text(), 'Logout ')]")).click();
		driver.close();
	}

}
