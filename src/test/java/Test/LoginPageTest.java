package Test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.microsoft.playwright.Page;

import Base.BaseTest;
import constants.AppConstants;
import factory.PlaywrightFactory;

public class LoginPageTest extends BaseTest{
	
	
	
	
	
	@Test(priority=1)
	public void LoginNavigationTest() {
		
		loginpage = homepage.navigateToLoginPage();
		String actLoginPageTitle = loginpage.getLoginPageTitle();
		PlaywrightFactory.getPage().waitForTimeout(7000);
		
		System.out.println("Page actual title is " +actLoginPageTitle);
		Assert.assertEquals(actLoginPageTitle, AppConstants.LOGIN_PAGE_TITLE);
	}
	
	@Test(priority=2)
	public void clickLoginButtonDropDown() {
		loginpage.MyAccountDropDown();
		loginpage.clickLoginButton();
	}
	
	@Test(priority=3)
	public void forgotPwdLinkExistTest() {
		Assert.assertTrue(loginpage.isForgotPwdLinkExist());
	}
	
	@Test(priority = 4)
	public void appLoginTest() {
		Assert.assertTrue(loginpage.doLogin(prop.getProperty("username").trim(), prop.getProperty("password").trim()));
	}

}
