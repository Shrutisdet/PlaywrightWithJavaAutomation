package com.qa.automation.tests;
 
import org.testng.Assert;
import org.testng.annotations.Test;
 
import com.qa.automation.base.BaseTest;
import com.qa.automation.constants.AppConstants;
 
public class LoginPageTest extends BaseTest {
	@Test
	public void LoginPageNavigationTest() {
		loginpage = homepage.doLogin(prop.getProperty("username"),prop.getProperty("password"));
		String actualLoginPageTitle = loginpage.getLoginPageTitle();
		Assert.assertEquals(actualLoginPageTitle, AppConstants.LOGIN_PAGE_TITLE);
		String actualLoginPageHeading = loginpage.isLoginPageHeadingExist();
		Assert.assertEquals(actualLoginPageHeading, AppConstants.LOGIN_PAGE_HEADING);
		String actualSuccessMsg = loginpage.isSuccesMsgExist();
		Assert.assertEquals(actualSuccessMsg, AppConstants.LOGIN_PAGE_SUCCESS_MSG);
		boolean logoutBtnExist = loginpage.isLogoutBtnExist();
		System.out.println(logoutBtnExist);		
	}

}