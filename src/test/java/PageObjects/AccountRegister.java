package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class AccountRegister extends BasePage  {

	public AccountRegister(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(id = "input-firstname")
	WebElement FirstName;
	
	@FindBy(id = "input-lastname")
	WebElement LastName;
	
	@FindBy(id = "input-email")
	WebElement Email;
	
	@FindBy(id = "input-telephone")
	WebElement Telephone;
	
	@FindBy(id = "input-password")
	WebElement Password;
	
	@FindBy(id = "input-confirm")
	WebElement ConfirmPassword;
	
	@FindBy(css = ".btn.btn-primary")
	WebElement continueButton;
	
	@FindBy(xpath = "//input[@type='checkbox']")
	WebElement agreecheckbox;
	
    @FindBy(xpath = "//p[contains(text(),'Congratulations! Your new account has been successfully created!')]")
	WebElement ConfirmationMessage;
	
	public void setFirstName(String fname) {
		FirstName.sendKeys(fname);
	}
	
	public void setLastName(String lname) {
		LastName.sendKeys(lname);
	}
	public void setEmail(String email) {
		Email.sendKeys(email);
	}
	public void setTelephone(String telephone) {
		Telephone.sendKeys(telephone);
	}
	public void setPassword(String password) {
		Password.sendKeys(password);
	}
	public void setconfirmPassword(String password) {
		ConfirmPassword.sendKeys(password);
	}
	public void agreecheckbox() {
		Actions action = new Actions(driver);
		action.moveToElement(agreecheckbox).click().build().perform();
	}
	public void continuebutton() {
		continueButton.click();
	}
	
	public String getConfirmationMessage() {
		try {
			return ConfirmationMessage.getText();
		}finally{} //catch (Exception e) {
			//return e.getMessage();
		//}
	}
	
}
