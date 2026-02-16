package Test;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Base.BaseTest;
import constants.AppConstants;

public class HomePageTest extends BaseTest {
	
	@Test
	public void HomePageTitleTest() {
		String actualTitle = homepage.getHomePageTitle();
		Assert.assertEquals(actualTitle, AppConstants.HOME_PAGE_TITLE);
			
	}
	
	public void HomePageURLTest() {
		String actualURL = homepage.getHomePageURL();
		Assert.assertEquals(actualURL, prop.getProperty("url"));
	}
	
	@DataProvider
	public Object[][] getProductData(){
		return new Object[][] {
			{"Macbook"},
			{"imac"},  //it is a 3 *1 data matrix
			{"Samsung"}
		};
		}
	
	
	@Test(dataProvider="getProductData")
	public void searchTest(String productName) throws InterruptedException {
		Thread.sleep(5000);
		String actualSearchHeader = homepage.doSearch(productName);
		Assert.assertEquals(actualSearchHeader, "Search - " + productName);
		
	}

}
