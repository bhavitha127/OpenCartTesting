package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SearchPage extends BasePage {
		public SearchPage (WebDriver driver) {
			super(driver);
		}
		
		@FindBy(xpath = "//h1[contains(text(),'Search')]")
		WebElement searchpageHeading;
		
		@FindBy(linkText = "MacBook")
		WebElement macBookproduct;
		
		public boolean isSearchPageDisplayed() {
			return searchpageHeading.isDisplayed();
		}
			
		public boolean isProducctDisplayed() {
			return macBookproduct.isDisplayed();
		}
		
		public void clickMacBookProduct() {
			macBookproduct.click();
		}

}
