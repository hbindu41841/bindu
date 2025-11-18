 package implementationOfPropertiesAndExcel;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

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
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateCampainWithExpectedDate {

	public static void main(String[] args) throws IOException {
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
		Sheet sh = wb.getSheet("campaign");
		String CAMPAIGNNAME = sh.getRow(1).getCell(0).getStringCellValue();
		String TARGETSIZE = sh.getRow(1).getCell(1).getStringCellValue();
		String STATUS = sh.getRow(1).getCell(2).getStringCellValue();
		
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
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		driver.findElement(By.name("campaignName")).sendKeys(CAMPAIGNNAME);
		driver.findElement(By.name("campaignStatus")).sendKeys(STATUS);
		WebElement Size = driver.findElement(By.name("targetSize"));
		Size.clear();
		Size.sendKeys(TARGETSIZE);
		Date date = new Date();
		SimpleDateFormat simple = new SimpleDateFormat("MM-dd-yyyy");
		simple.format(date);
		Calendar cal = simple.getCalendar();
		cal.add(cal.DAY_OF_MONTH, 15);
		String expecteddate = simple.format(cal.getTime());
		driver.findElement(By.name("expectedCloseDate")).sendKeys(expecteddate);
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		WebElement Toast_msg = driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(Toast_msg));
		String msg = Toast_msg.getText();
		if(msg.contains(CAMPAIGNNAME))
		{
			System.out.println("Campaign is created");
		}
		
		else
			System.out.println("Campaign is not created");
		WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		Actions act = new Actions(driver);
		act.moveToElement(icon).click().perform();
		driver.findElement(By.xpath("//div[contains(text(), 'Logout ')]")).click();
		driver.close();

	}

}
