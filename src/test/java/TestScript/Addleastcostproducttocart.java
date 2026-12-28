package TestScript;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.Select;

import com.comCast.swagLabs.genericUtility.excelFileUtility;
import com.comCast.swagLabs.genericUtility.propertyFileUtility;
import com.comCast.swagLabs.genericUtility.webDriverUtility;

public class Addleastcostproducttocart {

	public static void main(String[] args) throws Throwable {
		
		webDriverUtility wlib = new webDriverUtility();
		
		propertyFileUtility prop = new propertyFileUtility();
		String BROWSER = prop.readDataFromPropertyfile("Browser");
		String URL = prop.readDataFromPropertyfile("url");
		String USER = prop.readDataFromPropertyfile("Username");
		String PWD = prop.readDataFromPropertyfile("Password");
		
		excelFileUtility elib = new excelFileUtility();
		String ProductName = elib.readDataFromexcel("Sheet 1", 3, 2);
		String Validation = elib.readDataFromexcel("Sheet 1", 3, 3);
		String DropDown = elib.readDataFromexcel("Sheet 1", 3, 4);
		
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
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		wlib.tomaximize(driver);
		wlib.implicitwait(driver, 30);
		driver.get(URL);
		driver.findElement(By.id("user-name")).sendKeys(USER);
		driver.findElement(By.id("password")).sendKeys(PWD);
		driver.findElement(By.id("login-button")).click();
		Thread.sleep(3000);
		WebElement ref = driver.findElement(By.className("product_sort_container"));
//		Select sel = new Select(ref);
//		sel.selectByValue(DropDown);
		wlib.select(ref, DropDown);
		Thread.sleep(3000);
		driver.findElement(By.xpath("//div[text()='"+ProductName+"']")).click();
		driver.findElement(By.id("add-to-cart")).click();
		driver.findElement(By.xpath("//a[@data-test='shopping-cart-link']")).click();
		String valid = driver.findElement(By.className("inventory_item_name")).getText();
		if(valid.equals(Validation)) {
			System.out.println("Product added Successfully!!");
		}
		else {
			System.out.println("Product id Not added");
		}
		driver.findElement(By.id("react-burger-menu-btn")).click();
		driver.findElement(By.id("logout_sidebar_link")).click();
		driver.quit();


	}

}
