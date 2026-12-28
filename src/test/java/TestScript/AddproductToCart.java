package TestScript;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.safari.SafariDriver;

import com.comCast.swagLabs.genericUtility.excelFileUtility;
import com.comCast.swagLabs.genericUtility.propertyFileUtility;
import com.comCast.swagLabs.genericUtility.webDriverUtility;
import com.comCat.swagLabs.objectRepository.cartpage;
import com.comCat.swagLabs.objectRepository.homepage;
import com.comCat.swagLabs.objectRepository.loginPage;
import com.comCat.swagLabs.objectRepository.productpage;

public class AddproductToCart {

	public static void main(String[] args) throws Throwable {
		
		webDriverUtility wlib = new webDriverUtility();
		
		propertyFileUtility prop = new propertyFileUtility();
		String BROWSER = prop.readDataFromPropertyfile("Browser");
		String URL = prop.readDataFromPropertyfile("url");
		String USER = prop.readDataFromPropertyfile("Username");
		String PWD = prop.readDataFromPropertyfile("Password");
		
		excelFileUtility elib = new excelFileUtility();
//		String ProductName = elib.readDataFromexcel("Sheet 1", 2, 2);
		String Validation = elib.readDataFromexcel("Sheet 1", 2, 3);
		
		WebDriver driver;
		if(BROWSER.equals("Edge")) {
			driver = new EdgeDriver();
		}
		else if(BROWSER.equals("Chrome")) {
			ChromeOptions options = new ChromeOptions();
			   Map<String, Object> prefs = new HashMap<>();
			   prefs.put("profile.password_manager_leak_detection",false);
			   options.setExperimentalOption("prefs",prefs);
			   driver = new ChromeDriver(options);
		}
		else {
			driver = new SafariDriver();
		}
		
//		driver.manage().window().maximize();
		wlib.tomaximize(driver);
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		wlib.implicitwait(driver, 30);
		driver.get(URL);
//		driver.findElement(By.id("user-name")).sendKeys(USER);
//		driver.findElement(By.id("password")).sendKeys(PWD);
//		driver.findElement(By.id("login-button")).click();
//		driver.findElement(By.xpath("//div[text()='"+ProductName+"']")).click();
//		driver.findElement(By.id("add-to-cart")).click();	
//		driver.findElement(By.className("shopping_cart_badge")).click();
		//login page
		loginPage lp = new loginPage(driver);
		lp.getUsernametextfield().sendKeys(USER);
		lp.getPasswordtextfield().sendKeys(PWD);
		lp.getLoginbutton().click();
		//home page
		homepage hp = new homepage(driver);
		hp.getFourthproduct().click();
		//Product page
		productpage pp = new productpage(driver);
		pp.getAddtocart().click();
		pp.getShoppingcart().click();
		//cart page
		cartpage cp = new cartpage(driver);
		//String validation = driver.findElement(By.className("inventory_item_name")).getText();
		String validation = cp.getInventoryelement().getText();
		if(validation.equals(Validation)) {
			System.out.println("Product is added successful");
		}
		else {
			System.out.println("Product is not added into the cart");
		}
		
//		driver.findElement(By.id("react-burger-menu-btn")).click();
//		driver.findElement(By.id("logout_sidebar_link")).click();
//		Thread.sleep(2000);
		cp.getBurgersymbol().click();
		cp.getLogout().click();
		driver.quit();
	}

}
