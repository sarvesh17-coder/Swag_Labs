package TestNG;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviders {
	@DataProvider
	public Object[][] loginDetails() {
		Object [][] obj = new Object[3][2];
		obj[0][0] = "Admin";
		obj[0][1] = "Admin@123";
		obj[1][0] = "Sample";
		obj[1][1] = "Sample@123";
		obj[2][0] = "User";
		obj[2][1] = "User@123";
		return obj;
	}
	@Test(dataProvider = "loginDetails")
	public void login(String username,String password) {
		System.out.println(username+" : "+password);
	}
}
