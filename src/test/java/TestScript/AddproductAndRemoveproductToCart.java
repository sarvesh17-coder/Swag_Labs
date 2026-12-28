package TestScript;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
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

public class AddproductAndRemoveproductToCart {

	public static void main(String[] args) throws Throwable {
		
		webDriverUtility wlib = new webDriverUtility();
		
		propertyFileUtility prop = new propertyFileUtility();
		String BROWSER = prop.readDataFromPropertyfile("Browser");
		String URL = prop.readDataFromPropertyfile("url");
		String USER = prop.readDataFromPropertyfile("Username");
		String PWD = prop.readDataFromPropertyfile("Password");
		
		excelFileUtility elib = new excelFileUtility();
		String ProductName = elib.readDataFromexcel("Sheet 1", 4, 2);
		String Validation = elib.readDataFromexcel("Sheet 1", 4, 3);
		String DropDown = elib.readDataFromexcel("Sheet 1", 4, 4);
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
		WebElement ref = driver.findElement(By.className("product_sort_container"));
//		Select sel = new Select(ref);
//		sel.selectByValue(DropDown);
		wlib.select(ref, DropDown);
		driver.findElement(By.xpath("//div[text()='"+ProductName+"']")).click();
		driver.findElement(By.id("add-to-cart")).click();
		driver.findElement(By.xpath("//a[@data-test='shopping-cart-link']")).click();
		driver.findElement(By.id("remove-test.allthethings()-t-shirt-(red)")).click();
		driver.findElement(By.id("continue-shopping")).click();
		String valid = driver.findElement(By.xpath("//span[text()='Products']")).getText();
		
		if(valid.equals(Validation)) {
			System.out.println("Home page is visible");
		}
		else {
			System.out.println("Home page is not visible");
		}
		driver.findElement(By.id("react-burger-menu-btn")).click();
		driver.findElement(By.id("logout_sidebar_link")).click();
		driver.quit();

	}

}