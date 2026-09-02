package TestCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.HomePage;
import PageObjects.SearchPage;
import PageObjects.productsPage;
import TestBase.BaseClass;

public class TC04ProductAddToCart extends BaseClass {
	@Test
	public void AddtoCart() {
		logger.info("starting TC04Product Adding to cart");
		
		try {
			HomePage homepage = new HomePage(driver);
			homepage.findsearch(p.getProperty("searchproduct1"));
			homepage.clicksearch();
			
			SearchPage searchPage = new SearchPage(driver);
	        Assert.assertTrue(searchPage.isSearchPageDisplayed(),"Search page is not displayed");
	        Assert.assertTrue(searchPage.isProducctDisplayed(),"MacBook product is not displayed");
	        // Click MacBook
	        searchPage.clickMacBookProduct();
			
			productsPage productpage = new productsPage(driver);
			productpage.clickAddtoCartButton();
			productpage.clickShoppingCartButton();
			Assert.assertTrue(driver.getTitle().contains("Shopping Cart"));
			
		}catch(Exception e) {
			logger.error("Product Adding to cart failed");
			Assert.fail(e.getMessage());
		}
	}
}
