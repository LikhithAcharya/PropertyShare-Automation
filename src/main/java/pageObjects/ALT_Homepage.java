package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ALT_Homepage extends BaseComponents{

	public ALT_Homepage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	//locators
	
	@FindBy(xpath="//input[@id='first_name']")
	WebElement first_name;
	
	
	//action methods
	
	public void setFirstName(String usersEmail) {
		first_name.sendKeys(usersEmail);
	}
		
}
