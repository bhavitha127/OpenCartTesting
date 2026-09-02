package TestCase;

import org.testng.annotations.Test;

import PageObjects.HomePage;
import PageObjects.SearchPage;

import org.testng.Assert;

import TestBase.BaseClass;


public class TC03SearchProduct extends BaseClass{
	
	@Test
	public void searchProduct() {
		logger.info("starting TC03SearchProduct");
		
		try {
			HomePage homepage = new HomePage(driver);
			homepage.findsearch(p.getProperty("searchproduct1"));
			homepage.clicksearch();
			
			SearchPage searchpage = new SearchPage(driver);
			Assert.assertTrue(searchpage.isSearchPageDisplayed(), "Search page is not displayed");
			Assert.assertTrue(searchpage.isProducctDisplayed(), "Mac book not displayed");
			searchpage.clickMacBookProduct();
			
			logger.info("TC03 - product search test passed");
			
		}catch(Exception e) {
			logger.error("Product search test failed");
			Assert.fail(e.getMessage());
		}
	}
}
