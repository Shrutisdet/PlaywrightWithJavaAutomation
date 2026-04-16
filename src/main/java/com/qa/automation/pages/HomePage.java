package com.qa.automation.pages;
 
import com.microsoft.playwright.Page;
 
public class HomePage {
	
	private Page page;
	
	//1. String Locators
	private String heading = "//h2[text()='Test login']";
	private String username = "//input[@id='username']";
	private String pwd = "input[id='password']";
	private String submitBtn = "button[id='submit']";
	
	
	//2. Page Constructor
	public HomePage(Page page) {
		this.page = page;
	}
	
	//3. Page-actions method
	public String getHomePageTitle() {
		String HomePageTitle = page.title();
		return HomePageTitle;
	}
	
	public String getHomePageURL() {
		String HomePageURL = page.url();
		return HomePageURL;
	}
	
	public String getHeading() {
		String Heading = page.textContent(heading);
		return Heading;
	}
	
	public LoginPage doLogin(String appUsername, String appPassword) {
		page.fill(username, appUsername);
		page.fill(pwd, appPassword);
		page.click(submitBtn);
		return new LoginPage(page);
	}
 
}