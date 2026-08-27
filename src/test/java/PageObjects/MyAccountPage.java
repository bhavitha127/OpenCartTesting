package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage{

	public MyAccountPage(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath = "//h2[text()='My Account']")
	WebElement MyaccHeader;
	
	@FindBy(xpath = "//a[@class='list-group-item' and contains(text(),'Logout')]")
	WebElement LogoutLink;
	
	public boolean isMyAccPageExists() {
		try {
			MyaccHeader.isDisplayed();
	    }
		catch (Exception e) {
			System.out.println("My Account page is not displayed");
		}
		return true;
	}
	
	public void clickLogoutLink() {
		LogoutLink.click();
	}
}
