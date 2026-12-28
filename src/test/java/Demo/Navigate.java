package Demo;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigate {

	public static void main(String[] args) throws MalformedURLException, InterruptedException {
		// TODO Auto-generated method stub
		//Navigate has 5 abstract method to(string url), to(url url), back(), Forward(), refresh()
		
		WebDriver driver = new ChromeDriver();
		
		//driver.get("https://www.amazon.in");   This will execute without error
		//driver.navigate().to("https://www.amazon.in");  //this will throw error if invalid url is entered.
		
		driver.navigate().to(new URL("https://www.amazon.in"));
		
		Thread.sleep(3000);
		driver.navigate().back();
		
		Thread.sleep(3000);
		driver.navigate().forward();
		
		Thread.sleep(3000);
		driver.navigate().refresh();
		
	}

	
}
