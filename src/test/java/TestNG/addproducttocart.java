package TestNG;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.Reporter;
import org.testng.annotations.Test;
import com.comCat.swagLabs.objectRepository.productpage;
import com.comCat.swagLabs.objectRepository.cartpage;
import com.comCat.swagLabs.objectRepository.homepage;
import com.comCast.swagLabs.baseClass.baseClassImplementation;
import com.comCast.swagLabs.genericUtility.excelFileUtility;

public class addproducttocart extends baseClassImplementation{	
	@Test(groups = "smoke")
	public void details() throws Throwable {
		excelFileUtility wb=new excelFileUtility();
		String VALIDATION=wb.readDataFromexcel("Sheet 1", 2, 3);
		homepage hp=new homepage(driver);
		hp.getFourthproduct().click();
		productpage pp=new productpage(driver);
		pp.getAddtocart().click();
		pp.getShoppingcart().click();
		cartpage cp=new cartpage(driver);
		String validation=cp.getInventoryelement().getText();
		if(validation.equals(VALIDATION)) {
			Reporter.log("Product is added successful",true);
		}
		else {
			Reporter.log("Product is not added into the cart",true);
		}
		Reporter.log("Test Pass",true);
	}
	
}