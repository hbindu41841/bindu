package campaign;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import config.BaseClass;
import pom.CreateCampaignPage;
import pom.HomePage;

@Listeners(listener.ListenerImplementation.class)

public class CreateCampaignTest extends BaseClass {
@Test(groups = "smoke")
	public void CreateCampaignWithMandatoryInfoTest() throws EncryptedDocumentException, IOException
	{
		 String CAMPAIGNNAME = eUtil.getDataFromExcel("campaign", 1, 0);
		 String TARGETSIZE = eUtil.getDataFromExcel("campaign", 1, 1);
		 
		HomePage HP = new HomePage(driver);
		HP.getCampaign().click();
		HP.getCreateCampaign().click();
		CreateCampaignPage CCAMPAIGN = new CreateCampaignPage(driver);
		CCAMPAIGN.getCampaignName().sendKeys(CAMPAIGNNAME);
		WebElement size = CCAMPAIGN.getTargetSize();
		size.clear();
		size.sendKeys(TARGETSIZE);
		CCAMPAIGN.getCreateCampaignbutton().click();
		WebElement TOASTMSG = HP.getToastMsg();
		wUtil.explicitwait(driver, TOASTMSG);
		String msg = TOASTMSG.getText();
		Assert.assertEquals(msg,"Campaign  "+ CAMPAIGNNAME +" Successfully Added");
		//System.out.println(msg);
	}

	@Test
	public void CreateCampaignWithStatusTest() throws EncryptedDocumentException, IOException
	{
		 String CAMPAIGNNAME = eUtil.getDataFromExcel("campaign", 1, 0);
		 String TARGETSIZE = eUtil.getDataFromExcel("campaign", 1, 1);
		String STATUS = eUtil.getDataFromExcel("campaign", 1, 2);
		 
		HomePage HP = new HomePage(driver);
		HP.getCampaign().click();
		HP.getCreateCampaign().click();
		CreateCampaignPage CCAMPAIGN = new CreateCampaignPage(driver);
		CCAMPAIGN.getCampaignName().sendKeys(CAMPAIGNNAME);
		WebElement size = CCAMPAIGN.getTargetSize();
		size.clear();
		size.sendKeys(TARGETSIZE);
		CCAMPAIGN.getCampaignStatus().sendKeys(STATUS);
		CCAMPAIGN.getCreateCampaignbutton().click();
		WebElement TOASTMSG = HP.getToastMsg();
		wUtil.explicitwait(driver, TOASTMSG);
		String msg = TOASTMSG.getText();
		Assert.assertEquals(msg,"Campaign "+ CAMPAIGNNAME +" Successfully Added");

	}
	
	@Test(groups = "smoke")
	public void CreateCampaignWithExpectedDateTest() throws EncryptedDocumentException, IOException
	{
		 String CAMPAIGNNAME = eUtil.getDataFromExcel("campaign", 1, 0);
		 String TARGETSIZE = eUtil.getDataFromExcel("campaign", 1, 1);
		String STATUS = eUtil.getDataFromExcel("campaign", 1, 2);
		 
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
		Assert.assertEquals(msg,"Campaign "+ CAMPAIGNNAME +" Successfully Added");
	}

}
