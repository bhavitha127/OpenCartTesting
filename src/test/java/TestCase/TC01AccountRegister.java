package TestCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.AccountRegister;
import PageObjects.HomePage;
import TestBase.BaseClass;

public class TC01AccountRegister extends BaseClass{	
		 @Test(groups = {"Regression","Master"})
		 public void verifyAccountRegistration() throws InterruptedException {
			 
			 try {
			 HomePage hp = new HomePage(driver); 
			 logger.info("Home Page Displayed");
			 hp.clickMyAccount();
			 hp.clickRegister();
			 logger.info("Clicked on Register");
			 Thread.sleep(3000);
		 
			 AccountRegister ar = new AccountRegister(driver);
			 logger.info("entering details in registration form");
			 ar.setFirstName(randomString().toLowerCase());
			 ar.setLastName(randomString().toLowerCase());
			 ar.setEmail(randomString().toLowerCase() + "@gmail.com");
			 ar.setTelephone(randomNumber());
			 String pass = randomAlphaNumeric();
			 ar.setPassword(pass);
			 ar.setconfirmPassword(pass);
			 ar.agreecheckbox();
			 ar.continuebutton();
			 logger.info("Clicked on Continue button");
			 Thread.sleep(5000);
			 Assert.assertEquals(ar.getConfirmationMessage(), "Congratulations! Your new account has been successfully created!");
		
			 
			 }catch(Exception e) {
				 logger.error("Account Registration failed");
				 logger.debug("----------Debug logs-------");
				 Assert.fail();
			 }
		 }
		 
}

