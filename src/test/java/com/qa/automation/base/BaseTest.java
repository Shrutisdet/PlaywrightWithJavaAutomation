package com.qa.automation.base;
 
import java.util.Properties;
 
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
 
import com.microsoft.playwright.Page;
import com.qa.automation.factory.PlaywrightFactory;
import com.qa.automation.pages.HomePage;
import com.qa.automation.pages.LoginPage;
import com.qa.automation.pages.practicepage;
 
public class BaseTest {
 
	PlaywrightFactory pf;
	Page page;
	protected HomePage homepage;
	protected LoginPage loginpage;
	protected practicepage practicepage;
	protected Properties prop;  //so that all the child class can use it they can inherit the BaseTest Property(parent class property)
	@BeforeTest
	public void setup() {
		pf = new PlaywrightFactory();
		prop = pf.initProp();
		page = pf.initBrowser(prop);  //instead of passing the browserName here, I'm passing the whole properties of init Prop so whatever value is needed to use, this program can use
		homepage = new HomePage(page);
		loginpage = new LoginPage(page);
		practicepage = new practicepage(page);
	} 
	@AfterTest
	public void tearDown() {
		page.context().browser().close();
	}
 
}
