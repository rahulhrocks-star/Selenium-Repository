package demowebshopelectronicsmodule;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericutility.BaseClass;
import genericutility.Listenerutility;
import objectrepository.RegisterPage;
import objectrepository.Welcomepage;

@Listeners(Listenerutility.class)

public class TC_DWS_003_Test extends BaseClass {
	
	@Test
	public void Registerpage() {
	
	RegisterPage RP=new RegisterPage(driver);
	
	RP.getMaleRadioButton().click();
	RP.getFirstNameField().sendKeys("Rahul");
	RP.getLastNameField().sendKeys("BB");
	RP.getEmail().sendKeys("mrahul.dec@gmail.com");
	RP.getPassword().sendKeys("password1");
	RP.getConfirmPassword().sendKeys("password1");

}
}
