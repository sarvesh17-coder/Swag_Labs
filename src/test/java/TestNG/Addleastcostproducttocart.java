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

public class Addleastcostproducttocart extends baseClassImplementation {
	@Test(groups = "smoke")
	public void login() throws Throwable {
		excelFileUtility wb=new excelFileUtility();
		String DROPDOWN=wb.readDataFromexcel("Sheet 1", 3, 4);
		String VALIDATION=wb.readDataFromexcel("Sheet 1", 3, 3);	
		homepage hp=new homepage(driver);
		WebElement ref=hp.getDropdown();
		wlib.select(ref, DROPDOWN);
		hp.getLowestproduct().click();
		productpage pp=new productpage(driver);
		pp.getAddtocart().click();
		pp.getShoppingcart().click();
		cartpage cp=new cartpage(driver);
		String valid=cp.getInventoryelement().getText();
		if(valid.equals(VALIDATION)) {
			Reporter.log("Product added Successfully!!!",true);
		}
		else {
			Reporter.log("Product is not added",true);
		}
	}
}