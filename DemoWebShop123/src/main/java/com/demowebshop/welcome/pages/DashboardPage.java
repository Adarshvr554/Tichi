package com.demowebshop.welcome.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPage {
	@FindBy(linkText = "Log in")
	private WebElement LoginLink;
	
	@FindBy(linkText = "Register")
	private WebElement RegisterLink;
	
	
	public DashboardPage(WebDriver driver) {
	PageFactory.initElements(driver, this);
	
	}

	public void setLoginLink()
	{
		LoginLink.click();
	}
	public void setRegisterLink()
	{
		RegisterLink.click();
	}


	
}
