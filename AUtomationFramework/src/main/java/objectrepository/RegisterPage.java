package objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
	
	@FindBy(id="gender-male")
	private WebElement maleRadioButton;
	
	
	@FindBy(id="FirstName")
	private WebElement firstNameField;
	
	@FindBy(id="LastName")
	private WebElement lastNameField;
	
	@FindBy(id="Email")
	private WebElement email;
	
	@FindBy(id="Password")
	private WebElement password;
	
	@FindBy(id="ConfirmPassword")
	private WebElement ConfirmPassword;
	
	public RegisterPage(WebDriver driver) {  //Constructor to initialise the data
		PageFactory.initElements(driver, this);//init to initialse the elements
	}

	public WebElement getFirstNameField() {
		return firstNameField;
	}

	public WebElement getLastNameField() {
		return lastNameField;
	}

	public WebElement getEmail() {
		return email;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getConfirmPassword() {
		return ConfirmPassword;
	}
	
	public WebElement getMaleRadioButton() {
		return maleRadioButton;
	}

	
	

}
