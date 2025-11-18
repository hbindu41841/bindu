package pom;

import java.util.jar.Attributes.Name;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {
	
	WebDriver driver;
	
	public ProductPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//span[text()= 'Add Product']")
	private WebElement addProduct;
	
	@FindBy(name="productName")
private	WebElement productName;
	
	@FindBy(name="productCategory")
private	WebElement productCategory;
	
	@FindBy(name="quantity")
private	WebElement quantity;
	
	@FindBy(name="price")
private	WebElement price;
	
	@FindBy(name="vendorId")
private	WebElement vendorId;
	
	@FindBy(xpath = "//button[text()='Add']")
	private WebElement addProductButton;

	public WebElement getAddProduct() {
		return addProduct;
	}

	public WebElement getAddProductButton() {
		return addProductButton;
	}

	public WebElement getProductName() {
		return productName;
	}

	public WebElement getProductCategory() {
		return productCategory;
	}

	public WebElement getQuantity() {
		return quantity;
	}

	public WebElement getPrice() {
		return price;
	}

	public WebElement getVendorId() {
		return vendorId;
	}

}
