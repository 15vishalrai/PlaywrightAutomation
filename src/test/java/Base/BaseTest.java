package Base;

import java.util.Properties;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import com.microsoft.playwright.Page;


import factory.PlaywrightFactory;
import pages.HomePage;
import pages.LoginPage;

public class BaseTest {
	
	PlaywrightFactory pf;  // this is playwright factory instance we are using
	Page page;  		// taken another Page reference which is given initialized one from factory
	
	protected Properties prop;  
	
	protected HomePage homepage;
	protected LoginPage loginpage;
	
	@Parameters({ "browser" })  // this will come from xml file to override browser name in config file
	@BeforeTest
	public void setup(String browserName) {
		pf = new PlaywrightFactory();
		prop = pf.init_props();  // it will get the properties file data coming from playwright factory
		
		if(browserName != null)
		{
			prop.setProperty("browser", browserName);	
		}
		
		page = pf.initBrowser(prop);  // this is the main page instance which is coming from PW factory
		
		homepage = new HomePage(page); //calling constructor with page instance
		loginpage = new LoginPage(page); // for new pages we will use this framework
	}
	
	@AfterTest
	public void tearDown() {
		page.context().browser().close();
		
	}
	
	
	

}
