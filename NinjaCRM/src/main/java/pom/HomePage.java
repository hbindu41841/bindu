package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	WebDriver driver;
	
	public HomePage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(linkText="Campaigns")
	private WebElement campaign;
	
	@FindBy(xpath= "//span[text()= 'Create Campaign']")
	private WebElement createCampaign;
	
	@FindBy(linkText = "Products")
	private WebElement product;
		
	@FindBy(linkText = "Contacts")
	private WebElement contact;
	
	@FindBy(xpath = "//span[text()= 'Create Contact']")
	private WebElement createContact;
	
	@FindBy(xpath = "//div[@role='alert']")
	private WebElement toastMsg;
	
	@FindBy(xpath = "//div[@class='user-icon']")
	private WebElement userIcon;
	
	@FindBy(xpath = "//div[contains(text(), 'Logout ')]")
	private WebElement logOut;

	public WebElement getCampaign() {
		return campaign;
	}

	public WebElement getUserIcon() {
		return userIcon;
	}

	public WebElement getLogOut() {
		return logOut;
	}

	public WebElement getCreateCampaign() {
		return createCampaign;
	}

	public WebElement getProduct() {
		return product;
	}

	public WebElement getContact() {
		return contact;
	}

	public WebElement getCreateContact() {
		return createContact;
	}

	public WebElement getToastMsg() {
		return toastMsg;
	}
	
	
	
	

}
