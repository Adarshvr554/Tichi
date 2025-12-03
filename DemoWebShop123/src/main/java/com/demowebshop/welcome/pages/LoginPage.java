package com.demowebshop.welcome.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
@FindBy(id = "Email")
private WebElement EmailInputField;
@FindBy(id = "Password")
private WebElement PasswordInputField;
@FindBy(xpath = "//input[@value='Log in']")
private WebElement LoginButton;
public LoginPage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}
public void setLogin(String username,String password)
{
	EmailInputField.sendKeys(username);
	PasswordInputField.sendKeys(password);
	LoginButton.click();
	
}


}
