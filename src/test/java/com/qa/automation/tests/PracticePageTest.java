package com.qa.automation.tests;
 
import org.testng.Assert;
import org.testng.annotations.Test;
import com.qa.automation.constants.AppConstants;
 
import com.qa.automation.base.BaseTest;
 
public class PracticePageTest extends BaseTest {
	@Test
	public void headingTest() {
		loginpage = homepage.doLogin(prop.getProperty("username"), prop.getProperty("password"));
		practicepage = loginpage.clickPracticeLink();
		String actualHeading = practicepage.checkheading();
		Assert.assertEquals(actualHeading, AppConstants.PRACTICE_PAGE_HEADING);
	}
 
}