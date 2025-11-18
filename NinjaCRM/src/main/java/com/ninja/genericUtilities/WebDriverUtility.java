package com.ninja.genericUtilities;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	
	WebDriver driver;
	
	public void maximizeScreen(WebDriver driver)
	{
		driver.manage().window().maximize();
	}

	public void implicityWait(WebDriver driver)
	{
		
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	public void explicitwait(WebDriver driver, WebElement element)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(element));
		
	}
	
	public void switchtoframe(WebDriver driver, int index)
	{
	driver.switchTo().frame(index);	
	}
	
	public void switchtoframe(WebDriver driver, String nameORid)
	{
	driver.switchTo().frame(nameORid);	
	}
	
	public void switchtoframe(WebDriver driver, WebElement Frameelement)
	{
	driver.switchTo().frame(Frameelement);	
	}
	
	public void selectByindex(WebElement element,int index)
	{
		Select sel = new Select(element);
		sel.selectByIndex(index);
	}
	public void selectByValue(WebElement element,int value)
	{
		Select sel = new Select(element);
		sel.selectByIndex(value);
	}
	public void selectByVisibleText(WebElement element,String Text)
	{
		Select sel = new Select(element);
		sel.selectByVisibleText(Text);
	}
	
	public void switchToAlertAndAccept(WebDriver driver)
	{
		driver.switchTo().alert().accept();
	}
	
	public void switchToAlertAndDismiss(WebDriver driver)
	{
		driver.switchTo().alert().dismiss();
	}
	
	public void switchToAlertAndSendKeys(WebDriver driver,String text)
	{
		driver.switchTo().alert().sendKeys(text);
	}
	public String switchToAlertAndgetText(WebDriver driver)
	{
		String text = driver.switchTo().alert().getText();
		return text;
	}
	
	public void mouseHoverOnWebelement(WebDriver driver, WebElement element)
	{
		Actions act = new Actions(driver);
		act.moveToElement(element).perform();
	}
	
	public void clickOnWebElement(WebDriver driver, WebElement element)
	{
		Actions act = new Actions(driver);
		act.moveToElement(element).click().perform();
	}
	
	public void DoubleClick(WebDriver driver, WebElement element)
	{
		Actions act = new Actions(driver);
		act.doubleClick(element).perform();
	}
	
	public void ContextClick(WebDriver driver, WebElement element)
	{
		Actions act = new Actions(driver);
		act.contextClick(element).perform();
	}
	
	public void swithToWindow(WebDriver driver)
	{
		String parent = driver.getWindowHandle();
		Set<String> child = driver.getWindowHandles();
		child.remove(parent);
		for(String id:child)
		{
			driver.switchTo().window(id);
		}
	}
	
	public void takeScreenshot() throws IOException
	{
		TakesScreenshot ts= (TakesScreenshot)driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("./SS1/picture.png");
	    FileHandler.copy(temp, dest);

	}
}
	
	