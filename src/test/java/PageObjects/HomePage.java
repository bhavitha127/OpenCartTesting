package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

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
	
	@FindBy(name="search")
	WebElement Searchbox;
	
	@FindBy(css=".btn.btn-default.btn-lg")
	WebElement clickSearch;
	
	
	public void clickMyAccount() {
		LinkMyAccount.click();
		
	}
	
	public void clickRegister()  {
		LinkRegister.click();

	}
	
	public void clicklogin() {
		LinkLogin.click();
	}
	
	public void findsearch(String productname) {
	    wait.until(ExpectedConditions.visibilityOf(Searchbox));
	    Searchbox.clear();
	    Searchbox.sendKeys(productname);
	}
	
	public void clicksearch() {
		wait.until(ExpectedConditions.elementToBeClickable(clickSearch));
		clickSearch.click();
	}
	
	
}
