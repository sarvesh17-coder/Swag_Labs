package TestNG;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class dataProviderWithExcel {
	
	@DataProvider
	public Object[][] logindetails() throws Throwable {
		FileInputStream fis = new FileInputStream("./src/test/resources/Data/TestScriptData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet 2");
		int lastrow = sh.getLastRowNum();
		System.out.println(lastrow);
		Object[][] obj = new Object[lastrow+1][2];
		for(int i = 0;i<lastrow;i++) {
			obj[i][0]=sh.getRow(i).getCell(0).getStringCellValue();
			obj[i][1]=sh.getRow(i).getCell(1).getStringCellValue();
		}
		return obj;
	}
	@Test(dataProvider = "logindetails")
	public void login(String user,String pwd) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().minimize();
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
