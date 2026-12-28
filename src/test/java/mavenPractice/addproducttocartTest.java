package mavenPractice;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import com.comCat.swagLabs.objectRepository.productpage;
import com.comCat.swagLabs.objectRepository.cartpage;
import com.comCat.swagLabs.objectRepository.homepage;
import com.comCast.swagLabs.baseClass.baseClassImplementation;
import com.comCast.swagLabs.genericUtility.excelFileUtility;

public class addproducttocartTest extends baseClassImplementation{	
	@Test(groups = "smoke")
	public void detailsTest() throws Throwable {
		excelFileUtility wb=new excelFileUtility();
		String VALIDATION=wb.readDataFromexcel("Sheet 1", 2, 3);
		homepage hp=new homepage(driver);
		hp.getFourthproduct().click();
		productpage pp=new productpage(driver);
		pp.getAddtocart().click();
		pp.getShoppingcart().click();
		cartpage cp=new cartpage(driver);
		String validation=cp.getInventoryelement().getText();
		SoftAssert ass=new SoftAssert();
		ass.assertEquals(validation, VALIDATION);
		ass.assertAll();
	}
	
}