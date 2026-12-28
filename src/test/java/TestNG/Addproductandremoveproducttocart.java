package TestNG;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;

import com.comCat.swagLabs.objectRepository.productpage;
import com.comCat.swagLabs.objectRepository.cartpage;
import com.comCat.swagLabs.objectRepository.homepage;
import com.comCast.swagLabs.baseClass.baseClassImplementation;
import com.comCast.swagLabs.genericUtility.excelFileUtility;

public class Addproductandremoveproducttocart extends baseClassImplementation{
	@Test(groups = "regression")
	public void login() throws Throwable {
		excelFileUtility wb=new excelFileUtility();
		String DROPDOWN=wb.readDataFromexcel("Sheet 1", 4, 4);
		String VALIDATION=wb.readDataFromexcel("Sheet 1", 4, 3);
		homepage hp=new homepage(driver);
		productpage pp=new productpage(driver);
		cartpage cp=new cartpage(driver);
		WebElement ref= hp.getDropdown();
		wlib.select(ref, DROPDOWN);
		hp.getLastproduct().click();
		pp.getAddtocart().click();
		pp.getShoppingcart().click();
		cp.getRemovefromcart().click();
		cp.getContinueshopping().click();
		String valid=hp.getProducts().getText();
		if(valid.equals(VALIDATION)) {
			Reporter.log("Home page is visible",true);
		}
		else {
			Reporter.log("Home page is not visible",true);
		}
	}
}