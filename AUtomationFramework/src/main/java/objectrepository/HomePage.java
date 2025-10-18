package objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	@FindBy(linkText="Log out")
	private WebElement logoutLink;
	
	@FindBy(partialLinkText="BOOKS")  // books is in anchor tag and in lower case but BOOKS title is in Uppercase so we have to use partial link text insetad of linktext
	private WebElement bookslink;
	
	@FindBy(partialLinkText="COMPUTERS")
	private WebElement computersLink;
	
	public HomePage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}

	public WebElement getLogoutLink() {
		return logoutLink;
	}

	public WebElement getBookslink() {
		return bookslink;
	}

	public WebElement getComputersLink() {
		return computersLink;
	}
	
	
	
	
	
	
	
	

}
