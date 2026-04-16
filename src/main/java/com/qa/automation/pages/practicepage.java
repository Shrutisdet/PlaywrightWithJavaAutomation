package com.qa.automation.pages;
 
import com.microsoft.playwright.Page;
 
public class practicepage {
	
	private String practicePageHeading = "//h1[normalize-space()='Practice']";
	Page page;
	
	public practicepage (Page page) {
		this.page=page;
	}
	
	public String checkheading() {
		String heading = page.textContent(practicePageHeading);
		return heading;
	}
	
}