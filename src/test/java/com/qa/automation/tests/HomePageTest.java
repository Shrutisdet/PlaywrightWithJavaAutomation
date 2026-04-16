package com.qa.automation.tests;
import org.testng.Assert;
import org.testng.annotations.Test;
 
import com.qa.automation.base.BaseTest;
import com.qa.automation.constants.AppConstants;
public class HomePageTest extends BaseTest {
	@Test
	public void HomePageTitleTest() {
		String actualTitle = homepage.getHomePageTitle();
		Assert.assertEquals(actualTitle,AppConstants.HOME_PAGE_TITLE);
	}
	@Test
	public void HomepageURLTest() {
		String actualURL = homepage.getHomePageURL();
		Assert.assertEquals(actualURL,prop.getProperty("url"));
	}
	@Test
	public void doLoginTest() {
		homepage.doLogin(prop.getProperty("username"), prop.getProperty("password"));
	}
 
}