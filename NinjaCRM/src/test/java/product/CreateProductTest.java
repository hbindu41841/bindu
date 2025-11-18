package product;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import config.BaseClass;
import pom.HomePage;
import pom.ProductPage;

public class CreateProductTest extends BaseClass {
	@Test
	public void CreateProductWithmandatoryInfoTest() throws EncryptedDocumentException, IOException
	{
		String productName = eUtil.getDataFromExcel("product", 0, 1);
		String quantity = eUtil.getDataFromExcel("product", 0, 3);
		String price = eUtil.getDataFromExcel("product", 0, 5);
		String category = eUtil.getDataFromExcel("product", 0,7);
		String vendor = eUtil.getDataFromExcel("product", 0, 9);
		
		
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
		Assert.assertEquals(msg,"Product "+productName+" Successfully Added" );
		//System.out.println(msg);
		}

}
