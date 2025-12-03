package com.demowebshop.register.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterResultPage {
	@FindBy(xpath = "//div[contains(text(),'Your registration completed')]")
	private WebElement RegisterSuccessText;
	public RegisterResultPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public String setRegisterSuccessText()
	{
		String RegSuccessText = RegisterSuccessText.getText();
		return RegSuccessText;
	}

}
