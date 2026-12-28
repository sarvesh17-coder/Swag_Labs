package com.comCast.swagLabs.genericUtility;

import java.io.File;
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

public class webDriverUtility {
	
	public void tomaximize(WebDriver driver) {
		driver.manage().window().maximize();
	}
	
	public void toGoBack(WebDriver driver) {
		driver.navigate().back();
	}
	
	public void toGoForward(WebDriver driver) {
		driver.navigate().forward();
	}
	
	public void toRefresh(WebDriver driver) {
		driver.navigate().refresh();
	}
	
	public void switchToFrame(WebDriver driver,int index) {
		driver.switchTo().frame(index);
	}
	
	public void switchToFrame(WebDriver driver, String nameorid) {
		driver.switchTo().frame(nameorid);
	}
	
	public void switchToFrame(WebDriver driver,WebElement FrameElements) {
		driver.switchTo().frame(FrameElements);
	}
	
	public void switchToAlertAndAccept(WebDriver driver) {
		driver.switchTo().alert().accept();
	}
	
	public void switchToAlertAndDecline(WebDriver driver) {
		driver.switchTo().alert().dismiss();
	}
	
	public String switchToAlertGetText(WebDriver driver) {
		String text = driver.switchTo().alert().getText();
		return text;
	}
	
	public void switchToAlertAndSendKeys(WebDriver driver,String text) {
		driver.switchTo().alert().sendKeys(text);
	}
	
	public void select(WebElement element,int index) {
		Select sel = new Select(element);
		sel.selectByIndex(index);
	}
	
	public void select(WebElement element,String value) {
		Select sel = new Select(element);
		sel.selectByValue(value);
	}
	
	public void WaitForVisibilityOfElement(WebDriver driver,WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	public void elementToBeClickable(WebDriver driver,WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	
	public void implicitwait(WebDriver driver,int time) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(time));
	}
	
	public void select(String text,WebElement element) {
		Select sel = new Select(element);
		sel.selectByVisibleText(text);
	}
	public void mouseHoverOnWebelement(WebDriver driver, WebElement element) {
		Actions act=new Actions(driver);
		act.moveToElement(element).perform();
	}
	public void clickOnWebelement(WebDriver driver,WebElement element) {
		Actions act=new Actions(driver);
		act.click(element).perform();
	}
	public void doubleclickOnWebelement(WebDriver driver,WebElement element) {
		Actions act=new Actions(driver);
		act.doubleClick(element).perform();
	}
	public void rightclickOnWebelement(WebDriver driver,WebElement element) {
		Actions act=new Actions(driver);
		act.contextClick(element).perform();
	}
	public void scrollToWebelement(WebDriver driver, WebElement element) {
		Actions act=new Actions(driver);
		act.scrollToElement(element).perform();
	}
	public void drageAndDropWebelement(WebDriver driver, WebElement src,WebElement target) {
		Actions act=new Actions(driver);
		act.dragAndDrop(src, target).perform();
	}
	public void switchToParentWindow(WebDriver driver, String parentid) {
		driver.switchTo().window(parentid);
	}
	public void switchToWindow(WebDriver driver) {
		Set<String> allids=driver.getWindowHandles();
		for(String id:allids) {
			driver.switchTo().window(id);
		}
	}
	public void switchToWindowByTitle(WebDriver driver,String partialTitle) {
		Set<String> allWindows=driver.getWindowHandles();
		for(String win:allWindows) {
			driver.switchTo().window(win);
			if(driver.getTitle().contains(partialTitle)) {
				break;
			}
		}
	}
	public void switchToChildWindow(WebDriver driver) {
		String parentid=driver.getWindowHandle();
		Set<String> allids=driver.getWindowHandles();
		for(String id:allids) {
			if(!id.equals(parentid)) {
				driver.switchTo().window(id);
				break;
			}
		}
	}
	public String takeScreenshotofWebPage(WebDriver driver,String screenshotname) throws Throwable {
		TakesScreenshot ts=(TakesScreenshot) driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File des=new File("./Screenshot/"+screenshotname+".png");
		FileHandler.copy(src, des);
		return des.getAbsolutePath();
 	}
}

