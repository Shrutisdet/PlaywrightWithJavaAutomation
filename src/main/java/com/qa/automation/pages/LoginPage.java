package com.qa.automation.pages;
 
import com.microsoft.playwright.Page;
 
public class LoginPage {
	
	Page page;
	
	private String loginPageHeading = "//h1[normalize-space() = 'Logged In Successfully']";
	private String successMsg = "//p/strong[contains(text(),'Congratulations student.')]";
	private String logoutBtn = "//a[text()='Log out']";
	private String practiceLink = "//a[text()='Practice']";
	
	
	public LoginPage(Page page) {
		this.page = page;
	}
	
	public String getLoginPageTitle() {
		String actualLoginPageTitle = page.title();
		return actualLoginPageTitle;
	}
	
	public String getLoginPageURL() {
		String actualLoginPageURL = page.url();
		return actualLoginPageURL;
	}
	
	public String isLoginPageHeadingExist() {
		String logoutBtnVisibility = page.textContent(loginPageHeading);
		return logoutBtnVisibility;
		
	}
	
	public String isSuccesMsgExist() {
		String successMsgVisibility = page.textContent(successMsg);
		return successMsgVisibility;
	}
	
	public boolean isLogoutBtnExist() {
		boolean loginPageHeadingVisibility = page.isVisible(logoutBtn);
		return loginPageHeadingVisibility;
	}
	
	public practicepage clickPracticeLink() {
		page.click(practiceLink);
		return new practicepage(page);
	}
 
}