package TestCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.HomePage;
import PageObjects.LoginPage;
import PageObjects.MyAccountPage;
import TestBase.BaseClass;

public class TC02LoginPageTest extends BaseClass {

	@Test(groups = {"Sanity","Master"})
	public void verifyLoginPage() {
		logger.info("Starting TC02LoginPageTest");
		
		try {
			HomePage homePage = new HomePage(driver);
			homePage.clickMyAccount();
			homePage.clicklogin();
			
			LoginPage loginPage = new LoginPage(driver);
			loginPage.enterEmail(p.getProperty("email"));
			loginPage.enterPassword(p.getProperty("pass"));
			loginPage.clickLoginButton();
			Thread.sleep(4000);
			
			MyAccountPage myAccountPage = new MyAccountPage(driver);
			boolean targetpage = myAccountPage.isMyAccPageExists();
			Assert.assertEquals(targetpage,true,"My Account");
		}
		catch (Exception e) {
			
			Assert.fail(e.getMessage());
		}
	}
	
	
	
	
	
	
}
