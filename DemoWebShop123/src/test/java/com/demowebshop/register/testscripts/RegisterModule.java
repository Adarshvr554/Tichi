package com.demowebshop.register.testscripts;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.demowebshop.generic.*;
import com.demowebshop.welcome.pages.*;
import com.demowebshop.register.pages.*;

@Listeners(ListenerImplementation.class)

public class RegisterModule
{
		
	
	@Test
	public void Register() throws IOException
	{

		WebDriver driver;
		FileLib fl = new FileLib();
		
	driver=new ChromeDriver();
	String url = fl.ReadPropertyData("url");
	driver.get(url);
	DashboardPage d = new DashboardPage(driver);
	d.setRegisterLink();
	String firstname = fl.ReadExcelData("Register", 1, 0);
	String lastname = fl.ReadExcelData("Register", 1, 1);
	String email = fl.ReadExcelData("Register", 1, 2);
	String password = fl.ReadExcelData("Register", 1, 3);
	String confirm_password = fl.ReadExcelData("Register", 1, 4);
	
	
	RegisterPage r = new RegisterPage(driver);
	r.SetMaleRadioButton();
	
	
	
	r.SetRegister(firstname,lastname,email,password,confirm_password);
	
	RegisterResultPage rr = new RegisterResultPage(driver);
	String successMessage = rr.setRegisterSuccessText();
	String expMessage="Your registration completed";
	Assert.assertEquals(successMessage, expMessage);
	r.SetContinueButton();
	
	driver.quit();
	}
}

	


