package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class sauceLabLogin {
	@DataProvider
	public Object[][] loginDetails() {
		Object [][] obj = new Object[6][2];
		obj[0][0] = "standard_user";
		obj[0][1] = "secret_sauce";
		obj[1][0] = "problem_user";
		obj[1][1] = "secret_sauce";
		obj[2][0] = "performance_glitch_user";
		obj[2][1] = "secret_sauce";
		obj[3][0] = "error_user";
		obj[3][1] = "secret_sauce";
		obj[4][0] = "visual_user";
		obj[4][1] = "secret_sauce";
		obj[5][0] = "locked_out_user";
		obj[5][1] = "secret_sauce";
		return obj;
	}
	@Test(dataProvider = "loginDetails")
	public void login(String user,String pwd) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.findElement(By.id("user-name")).sendKeys(user);
		driver.findElement(By.id("password")).sendKeys(pwd);
		driver.findElement(By.id("login-button")).click();
		String text = driver.getCurrentUrl();
		if(text.equals("https://www.saucedemo.com/inventory.html")){
			Reporter.log("Home page is visible",true);
			
		}
		else {
			Reporter.log("Invalid credentials "+user+" : "+pwd+"\n",true);
		}
		driver.quit();
	}
}
