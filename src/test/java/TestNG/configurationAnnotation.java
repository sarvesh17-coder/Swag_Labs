package TestNG;

import java.util.HashMap;
import java.util.Map;

import org.apache.commons.math3.stat.descriptive.summary.Product;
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
import org.testng.annotations.Test;

import com.comCat.swagLabs.objectRepository.productpage;
import com.comCat.swagLabs.objectRepository.cartpage;
import com.comCat.swagLabs.objectRepository.homepage;
import com.comCat.swagLabs.objectRepository.loginPage;
import com.comCast.swagLabs.genericUtility.excelFileUtility;
import com.comCast.swagLabs.genericUtility.webDriverUtility;
import com.comCast.swagLabs.genericUtility.propertyFileUtility;

public class configurationAnnotation {
	WebDriver driver;
	public webDriverUtility wlib=new webDriverUtility();
	public propertyFileUtility pro=new propertyFileUtility();
	public excelFileUtility wb=new excelFileUtility(); 

	
	
	@BeforeSuite
	public void beforresuite() {
		Reporter.log("DataBase Connected",true);
	}
	@BeforeTest
	public void beforetest() {
		Reporter.log("VPN connected",true);
	}
	
	@BeforeClass
	public void beforeclass() throws Throwable {
		String BROWSER = pro.readDataFromPropertyfile("browser");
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
		wlib.tomaximize(driver);
		wlib.implicitwait(driver, 30);
		Reporter.log("Browser opened",true);
	}
	
	@BeforeMethod
	public void beforemethod() throws Throwable {
		String URL = pro.readDataFromPropertyfile("url");
		String UN = pro.readDataFromPropertyfile("un");
		String PW = pro.readDataFromPropertyfile("pw");
		driver.get(URL);
		loginPage lp=new loginPage(driver);
		lp.getUsernametextfield().sendKeys(UN);
		lp.getPasswordtextfield().sendKeys(PW);
		lp.getLoginbutton().click();
		Reporter.log("Login Pass",true);
	}
	
	@Test
	public void details() throws Throwable {
		String VALIDATION=wb.readDataFromexcel("Sheet1", 1, 3);
		homepage hp=new homepage(driver);
		hp.getFourthproduct().click();
		productpage pp=new productpage(driver);
		pp.getAddtocart().click();
		pp.getShoppingcart().click();
		cartpage cp=new cartpage(driver);
		String validation=cp.getInventoryelement().getText();
		if(validation.equals(VALIDATION)) {
			Reporter.log("Product is added successful",true);
		}
		else {
			Reporter.log("Product is not added into the cart",true);
		}
		Reporter.log("Test Pass",true);
	}
	
	@AfterMethod
	public void aftermethod() {
		cartpage cp=new cartpage(driver);
		cp.getBurgersymbol().click();
		cp.getLogout().click();
		Reporter.log("Logout pass",true);
	}
	@AfterClass
	public void afterclass() {
		driver.quit();
		Reporter.log("Browser closed",true);
	}
	@AfterTest
	public void aftertest() {
		Reporter.log("VPN disconnected",true);
	}
	@AfterSuite
	public void aftersuite() {
		Reporter.log("DataBase Disconnected",true);
	}
}