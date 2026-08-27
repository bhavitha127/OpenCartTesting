package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
	public LoginPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//input[@id='input-email' and @type='text']")
	WebElement emailInput;
	
	@FindBy(xpath = "//input[@id='input-password' and @type='password']")
	WebElement passwordInput;
	
	@FindBy(xpath = "//input[@class='btn btn-primary' and @type='submit']")
	WebElement loginButton;
	
	public void enterEmail(String email) {
		emailInput.sendKeys(email);
	}
	
	public void enterPassword(String password) {
		passwordInput.sendKeys(password);
	}
	
	public void clickLoginButton() {
		loginButton.click();
	}
	
	
}
