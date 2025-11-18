package pomClass;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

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

import pom.CreateCampaignPage;
import pom.HomePage;
import pom.LoginPage;

public class CreateCampaignWithExpectedDatePOM {

	public static void main(String[] args) throws IOException {
		ChromeOptions settings = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<String, Object>();
		prefs.put("profile.password_manager_leak_detection", false); 
		settings.setExperimentalOption("prefs", prefs); 
		
		FileUtility fUtil = new FileUtility();
		ExcelFileUtility eUtil = new ExcelFileUtility();
		WebDriverUtility wUtil = new WebDriverUtility();
		JavaUtility jUtil = new JavaUtility();
		
		
		
		 String BROWSER = fUtil.getDataFromProperties("browser");
		 String URL = fUtil.getDataFromProperties("url");
		 String USERNAME = fUtil.getDataFromProperties("username");
		 String PASSWORD = fUtil.getDataFromProperties("password");
		 
		 
		 String CAMPAIGNNAME = eUtil.getDataFromExcel("campaign", 1, 0);
		 String TARGETSIZE = eUtil.getDataFromExcel("campaign", 1, 1);
		String STATUS = eUtil.getDataFromExcel("campaign", 1, 2);
		 
		 WebDriver driver=null;
		 
		 if(BROWSER.equals("chrome"))
		 {
			 driver=new ChromeDriver(settings);
		 }
		 else if(BROWSER.equals("edge"))
		 {
			 driver= new EdgeDriver();
		 }
		 else if(BROWSER.equals("firefox"))
		 {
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
		HP.getCampaign().click();
		HP.getCreateCampaign().click();
		CreateCampaignPage CCAMPAIGN = new CreateCampaignPage(driver);
		CCAMPAIGN.getCampaignName().sendKeys(CAMPAIGNNAME);
		WebElement size = CCAMPAIGN.getTargetSize();
		size.clear();
		size.sendKeys(TARGETSIZE);
		CCAMPAIGN.getCampaignStatus().sendKeys(STATUS);
		CCAMPAIGN.getExpectedCloseDate().sendKeys(jUtil.getExpectedDate());
		CCAMPAIGN.getCreateCampaignbutton().click();
		WebElement TOASTMSG = HP.getToastMsg();
		wUtil.explicitwait(driver, TOASTMSG);
		String msg = TOASTMSG.getText();
		if(msg.contains(CAMPAIGNNAME))
		{
			System.out.println("Campaign is created");
		}
		else
			System.out.println("Campaign is not created");
		WebElement icon = HP.getUserIcon();
		wUtil.clickOnWebElement(driver, icon);
		HP.getLogOut().click();
		driver.close();

	}


	}

