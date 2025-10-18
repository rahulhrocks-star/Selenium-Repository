package demowebshopcomputermodule;

	

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import genericutility.BaseClass;
import genericutility.Listenerutility;
import objectrepository.HomePage;

@Listeners(Listenerutility.class)

public class TC_DWS_002_Test extends BaseClass {
	
	//@Test
	public void clickoncomputer () {
	
	HomePage hp = new HomePage(driver);
	hp.getComputersLink().click();
    Assert.assertEquals(driver.getTitle(), "Demo Web Shop. Computers", "Computer page is not displayed");
    test.log(Status.PASS, "Computer page is displayed");


}


}
