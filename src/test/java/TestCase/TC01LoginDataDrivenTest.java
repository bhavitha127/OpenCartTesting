package TestCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.HomePage;
import PageObjects.LoginPage;
import PageObjects.MyAccountPage;
import TestBase.BaseClass;
import Utilities.DataProviders;

public class TC01LoginDataDrivenTest extends BaseClass {
	
	@Test(dataProvider = "LoginData",dataProviderClass = DataProviders.class,groups = {"Datadriven"}) // getting data from DataProviders class and LoginData method
	public void verifyLogin(String email, String password,String exp) throws InterruptedException {
		logger.info("Starting TC01LoginDataDrivenTest");
		
		try {
			HomePage homePage = new HomePage(driver);
			homePage.clickMyAccount();
			homePage.clicklogin();
			
			LoginPage loginPage = new LoginPage(driver);
			loginPage.enterEmail(email);
			loginPage.enterPassword(password);
			loginPage.clickLoginButton();
			Thread.sleep(4000);
			
			MyAccountPage myAccountPage = new MyAccountPage(driver);
			boolean targetpage = myAccountPage.isMyAccPageExists();
			Assert.assertEquals(targetpage,true,"My Account");
			
			if(exp.equalsIgnoreCase("Valid")) {
				if(targetpage==true) {
					myAccountPage.clickLogoutLink();
					Assert.assertTrue(true);
				}
				else {
					Assert.assertTrue(false);
				}
			}
			if(exp.equalsIgnoreCase("Invalid")) {
				if(targetpage==true) {
					myAccountPage.clickLogoutLink();
					Assert.assertTrue(false);
				}
				else {
					Assert.assertTrue(true);
				}
			}
		}
		catch (Exception e) {
			
			Assert.fail(e.getMessage());
		}
		logger.info("Ending TC01LoginDataDrivenTest");
	}

}
