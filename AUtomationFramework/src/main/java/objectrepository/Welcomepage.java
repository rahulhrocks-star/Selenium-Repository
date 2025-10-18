package objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Welcomepage {
	
	@FindBy(linkText="Register")
	private WebElement registerLink;
	
	@FindBy(linkText="Log in")
	private WebElement loginLink;
	
	public Welcomepage(WebDriver driver)  {
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getRegisterLink() { // from 20th line till 28th line we have use getters by right click in mouse and click on sourse. We have to use getter to initialize the data. Same in "HomePage and Logipage"
		return registerLink;
		

	}
	
	public WebElement getLoginLink() {
		
		return loginLink;
	}
	
	
 
}
