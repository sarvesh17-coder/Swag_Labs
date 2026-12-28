package TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;


public class demo {
	
	@Test
	public void emptybrowser() {
		WebDriver driver = new ChromeDriver();
//		System.out.println("hiiiii");
		Reporter.log("Test1 passed",true);
		driver.quit();
	}
}
