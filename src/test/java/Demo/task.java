package Demo;

import java.io.Closeable;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class task {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		Thread.sleep(3000);
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("protien");
		driver.findElement(By.id("nav-search-submit-button")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//span[text()='Ronnie Coleman Signature Series Pro-Antium Whey Protein, Double Chocolate (21 Servings, 907g / 2lbs) | Supreme Multifaceted Protein Complex'])[1]/../../../..//input[@name='submit.addToCart']")).click();
		Thread.sleep(5000);
		driver.close();
		driver.quit();
	}

}
