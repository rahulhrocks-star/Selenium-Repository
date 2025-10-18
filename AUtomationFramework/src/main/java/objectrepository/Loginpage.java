package objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {
	
	@FindBy(id="Email")
	private WebElement emailTextfield;
	
	@FindBy(id="Password")
	private WebElement password;
	
	@FindBy(xpath="//input[@value='Log in']")
	private WebElement loginbutton;
	
	public Loginpage(WebDriver driver) {  //Constructor to initialise the data
		PageFactory.initElements(driver, this);//init to initialse the elements
	}

	public WebElement getEmailTextfield() {
		return emailTextfield;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getLoginbutton() {
		return loginbutton;
	}

   
	
	

}
