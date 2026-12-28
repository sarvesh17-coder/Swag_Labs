package mavenPractice;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class demoTest {
	@Test
	public void loginTest() throws Throwable {
		
		String BROWSER=System.getProperty("Browser");
		String URL=System.getProperty("Url");
		String USERNAME=System.getProperty("Username");
		String PASSWORD=System.getProperty("Password");
		WebDriver driver;
		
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
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
		driver.get(URL);
		driver.findElement(By.id("user-name")).sendKeys(USERNAME);
		driver.findElement(By.id("password")).sendKeys(PASSWORD);
		driver.findElement(By.id("login-button")).click();
		Thread.sleep(3000);
		String  url = driver.getCurrentUrl();
		SoftAssert ass = new SoftAssert();
		ass.assertEquals(url, "https://www.saucedemo.com/inventory.html");
		Reporter.log("Login Successful",true);
		driver.quit();
	}
}
