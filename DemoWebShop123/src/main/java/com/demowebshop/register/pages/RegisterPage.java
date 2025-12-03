package com.demowebshop.register.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.demowebshop.generic.*;

public class RegisterPage {
	FileLib f = new FileLib();
	
	@FindBy(id = "gender-male")
	private WebElement maleRadioButton;
	
	@FindBy(id = "gender-female")
	private WebElement femaleRadioButton;
	
	@FindBy(id = "FirstName")
	private WebElement firstnameTextField;
	
	@FindBy(id = "LastName")
	private WebElement lastnameTextField;
	
	@FindBy(id = "Email")
	private WebElement EmailTextField;
	
	@FindBy(id = "Password")
	private WebElement passwordTextField;
	
	@FindBy(id = "ConfirmPassword")
	private WebElement confirmPasswordTextField;
	
	@FindBy(xpath = "//input[@id='register-button']")
	private WebElement RegisterButton;
	
	@FindBy(xpath = "//input[@value='Continue']")
	private WebElement ContinueButton;
	
	public RegisterPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		
	}

	
	public void SetMaleRadioButton() {
		maleRadioButton.click();
	}
	

	public void setFemaleRadioButton()
	{
		femaleRadioButton.click();
		
	}
	
	public void SetRegister(String fname,String lname,String mail,String pass,String cpass)
	{
		firstnameTextField.sendKeys(fname);
		lastnameTextField.sendKeys(lname);
		EmailTextField.sendKeys(mail);
		passwordTextField.sendKeys(pass);
		confirmPasswordTextField.sendKeys(cpass);
		RegisterButton.click();
		
		
		
		
	}
	public void SetContinueButton()
	{
		ContinueButton.click();
	}
	

	
	

}
