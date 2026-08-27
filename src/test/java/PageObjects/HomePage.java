package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
	
	public HomePage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(linkText = "My Account")
	WebElement LinkMyAccount;

	@FindBy(linkText = "Register")
	WebElement LinkRegister;
	
	@FindBy(linkText = "Login")
	WebElement LinkLogin;
	
	
	public void clickMyAccount() {
		LinkMyAccount.click();
		
	}
	
	public void clickRegister()  {
		LinkRegister.click();

	}
	
	public void clicklogin() {
		LinkLogin.click();
	}
	
	
}
