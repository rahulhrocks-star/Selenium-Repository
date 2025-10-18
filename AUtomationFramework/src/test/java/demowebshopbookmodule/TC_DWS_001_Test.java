package demowebshopbookmodule;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import genericutility.BaseClass;
import genericutility.Listenerutility;
import objectrepository.HomePage;

@Listeners(Listenerutility.class)// if we did not add this one means then we will get null poiner execption

public class TC_DWS_001_Test extends BaseClass {

	//@Test
	public void clickonBooks() {

		HomePage hp = new HomePage(driver);
		hp.getBookslink().click();
		Assert.assertEquals(driver.getTitle(), "Demo Web Shop. Books", "books page is not displayed");
		test.log(Status.PASS, "Books page is displayed");
		//Testing Purpose

	}

}

