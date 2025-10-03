package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SignUpPage extends BaseComponents {

	public SignUpPage(WebDriver driver) {
		super(driver);
	}

	//locators
	
	@FindBy(xpath="//input[@id='first_name']")
	WebElement first_name;
	
	@FindBy(xpath="//input[@id='last_name']")
	WebElement last_name;
	
	@FindBy(xpath="//input[@id='signup-phone-number-field']")
	WebElement mobile_number;
	
	@FindBy(xpath="//input[@placeholder='Email']")
	WebElement email;
	
	@FindBy(xpath="//input[@id='password']")
	WebElement pass;
	
	@FindBy(xpath="//label[@for='agree_checkbox']")
	WebElement termsandconditionscheckbox;
	
	@FindBy(xpath="//button[@class='btn btn-primary btn-lg btn-with-arrow-icon-animation js-btn-with-arrow-icon-animation js-auth-signup-btn signup-btn']//span[@class='btn-label-wrapper js-btn-text-block']")
	WebElement signUpBtn;
	
	//action methods
	
	public void setFirstName(String usersEmail) {
		first_name.sendKeys(usersEmail);
	}
	
	public void setLastName(String usersEmail) {
		last_name.sendKeys(usersEmail);
	}
	
	public void setMobileNumber(String usersEmail) {
		mobile_number.sendKeys(usersEmail);
	}
	
	public void setEmail(String usersEmail) {
		email.sendKeys(usersEmail);
	}
	
	public void setPassword(String usersPass) {
		pass.sendKeys(usersPass);
	}
	
	public void clickTermsAndConditions() {
		termsandconditionscheckbox.click();
	}
	
	public void clickSignUpBtn() {
		signUpBtn.click();
	}
	
	
}
