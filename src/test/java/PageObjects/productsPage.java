package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class productsPage extends BasePage {
	public productsPage(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath = "//h1[contains(text(),'MacBook')]")
	WebElement searchproductHeading;
	
	public boolean isProductNameDisplayed() {
		return searchproductHeading.isDisplayed();
	}
	
	@FindBy(id = "button-cart")
	WebElement addtocartbutton;
	
	public void clickAddtoCartButton() {
		addtocartbutton.click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(
			    By.cssSelector("div.alert.alert-success")
			));
	}
	
	@FindBy(linkText = "Shopping Cart")
	WebElement shoppingcartbutton;
	
	public void clickShoppingCartButton() {
		shoppingcartbutton.click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(
			    By.xpath("//h1[contains(text(),'Shopping Cart')]")
			));
	}
}
