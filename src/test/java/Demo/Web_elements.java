package Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.errorprone.annotations.ThreadSafe;

public class Web_elements {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		/* WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.id("small-searchterms")).sendKeys("keys");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		driver.findElement(By.id("pollanswers-2")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("pollanswers-3")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("small-searchterms")).sendKeys("keys");
		
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		driver.findElement(By.name("pollanswers-1")).click();
		*/
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		//driver.get("https://www.shoppersstack.com/");
		//Thread.sleep(3000);
		//driver.findElement(By.linkText("Register")).click();
		//driver.findElement(By.partialLinkText("Shopping")).click();
		
		//driver.findElement(By.className("navbar_Loginbutton__O9-64")).click();
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//a[text()='Log in']")).click();
	}

}
