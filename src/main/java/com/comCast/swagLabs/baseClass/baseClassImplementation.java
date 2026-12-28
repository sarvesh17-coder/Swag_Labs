package com.comCast.swagLabs.baseClass;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.comCast.swagLabs.genericUtility.propertyFileUtility;
import com.comCast.swagLabs.genericUtility.webDriverUtility;
import com.comCat.swagLabs.objectRepository.cartpage;
import com.comCat.swagLabs.objectRepository.loginPage;

public class baseClassImplementation {
	public propertyFileUtility pro = new propertyFileUtility();
	public webDriverUtility wlib  = new webDriverUtility();
	public WebDriver driver;
	public static WebDriver sdriver = null;
	
	@BeforeSuite(groups = {"smoke","integration","regression"})
	public void beforresuite() {
		Reporter.log("DataBase Connected",true);
	}
	@BeforeTest(groups = {"smoke","integration","regression"})
	public void beforetest() {
		Reporter.log("VPN connected",true);
	}
	@BeforeClass(groups = {"smoke","integration","regression"})
	public void beforeclass() throws Throwable {
		Reporter.log("Browser opened",true);
		
		String BROWSER = pro.readDataFromPropertyfile("Browser");
		if(BROWSER.equals("Chrome")) {
			ChromeOptions options=new ChromeOptions();
			Map<String,Object> prefs=new HashMap<>();
			prefs.put("profile.password_manager_leak_detection", false);
			options.setExperimentalOption("prefs", prefs);
			driver=new ChromeDriver(options); 
		}
		else if(BROWSER.equals("Edge")){
			driver=new EdgeDriver();
		}
		else {
			driver=new FirefoxDriver();
		}
		sdriver = driver;
		wlib.tomaximize(driver);
		wlib.implicitwait(driver, 30);
		
	}
	@BeforeMethod(groups = {"smoke","integration","regression"})
	public void beforemethod() throws Throwable {
		String URL = pro.readDataFromPropertyfile("url");
		String UN = pro.readDataFromPropertyfile("Username");
		String PW = pro.readDataFromPropertyfile("Password");
		driver.get(URL);
		loginPage lp=new loginPage(driver);
		lp.getUsernametextfield().sendKeys(UN);
		lp.getPasswordtextfield().sendKeys(PW);
		lp.getLoginbutton().click();
		Reporter.log("Login Pass",true);
	}
	@AfterMethod(groups = {"smoke","integration","regression"})
	public void aftermethod() {
		cartpage cp=new cartpage(driver);
		cp.getBurgersymbol().click();
		cp.getLogout().click();
		Reporter.log("Logout pass",true);
	}
	@AfterClass(groups = {"smoke","integration","regression"})
	public void afetrclass() {
		driver.quit();
		Reporter.log("Browser closed",true);
	}
	@AfterTest(groups = {"smoke","integration","regression"})
	public void aftertest() {
		Reporter.log("VPN disconnected",true);
	}
	@AfterSuite(groups = {"smoke","integration","regression"})
	public void aftersuite() {
		Reporter.log("DataBase Disconnected",true);
	}
}
