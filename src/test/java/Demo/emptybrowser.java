package Demo;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.safari.SafariDriver;

public class emptybrowser {

	public static void main(String[] args) throws Throwable {
		
		//ChromeDriver driver=new ChromeDriver();
		//EdgeDriver driver=new EdgeDriver();
		WebDriver driver = new ChromeDriver();
		driver.get("https://instagram.com/");
		
		//driver.manage().window().maximize();
		//driver.manage().window().minimize();
		//driver.manage().window().fullscreen();
		
		Dimension d = driver.manage().window().getSize();
		System.out.println(d.getWidth());
		driver.manage().window().setSize(new Dimension(1000,800));
		Point p = driver.manage().window().getPosition();
		System.out.println(p.getX());
		driver.manage().window().setPosition(new Point(120,120));
		
		
		String title = driver.getTitle();
		System.out.println(title);
		Thread.sleep(5000);
		String url = driver.getCurrentUrl();
		System.out.println(url);
		driver.close();
		driver.quit();
	}

}
