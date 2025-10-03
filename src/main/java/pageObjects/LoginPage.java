package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BaseComponents {
	
	public LoginPage (WebDriver driver) {
		super(driver);
		
	}
	
	//locators
	
	@FindBy(xpath="//input[@placeholder='Email']")
	WebElement email;
	
	@FindBy(xpath="//input[@placeholder='Password']")
	WebElement pass;
	
	@FindBy(xpath="(//span[@class='btn-label-text'][normalize-space()='Sign In'])[2]")
	WebElement loginBtn;
	
	//action methods
	
	public void setEmail(String usersEmail) {
		email.sendKeys(usersEmail);
	}
	
	public void setPassword(String usersPass) {
		pass.sendKeys(usersPass);
	}
	
	public void clickLoginBtn() {
		loginBtn.click();
	}
	
	

}
