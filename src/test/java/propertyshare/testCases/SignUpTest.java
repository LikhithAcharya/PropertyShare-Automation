package propertyshare.testCases;

import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.SignUpPage;
import propertyshare.testBase.Base;

public class SignUpTest extends Base{

	@Test (groups= {"Regression"})
	public void verify_signup() throws InterruptedException {
		logger.info("****Starting SignUp Test****");	
		// homepage 
		HomePage hm=new HomePage(driver);
		logger.info("Clicked on Sign Up on  Navigation bar");	
		hm.clickSignUpNavBtn();
		
		SignUpPage sp = new SignUpPage(driver);
		logger.info("Entered First Name");	
		sp.setFirstName("Likhith" + getRandomString());
		logger.info("Entered Last Name");	
		sp.setLastName(getRandomString());
		logger.info("Entered Mobile Number");	
		sp.setMobileNumber(getRandomNum());
		logger.info("Entered User Email ID");	
		sp.setEmail("likhith.c+"+getRandomString()+"@propertyshare.in"); 
		logger.info("Entered User Password");	
		sp.setPassword("abc1234");
		logger.info("Agreed to Terms & Conditions checkbox");	
		sp.clickTermsAndConditions();
		Thread.sleep(5000);
		logger.info("Clicked on Sign Up button");	
		sp.clickSignUpBtn();
		Thread.sleep(5000);
	}
}
