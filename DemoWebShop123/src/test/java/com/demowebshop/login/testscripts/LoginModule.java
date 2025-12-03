package com.demowebshop.login.testscripts;

import static org.testng.Assert.fail;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.demowebshop.generic.*;
import com.demowebshop.welcome.pages.*;

@Listeners(ListenerImplementation.class)

public class LoginModule
{
WebDriver driver;
FileLib fl = new FileLib();


	@Test
	public void login() throws EncryptedDocumentException, IOException
	{
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");
		driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		String url = fl.ReadPropertyData("url");
		driver.get(url);
		
		
		DashboardPage d = new DashboardPage(driver);
		d.setLoginLink();
		
		
		String username = fl.ReadExcelData("Register", 5, 0);
		String password = fl.ReadExcelData("Register", 5, 1);
		
		LoginPage l = new LoginPage(driver);
		
		l.setLogin(username, password);
		
		HomePage h = new HomePage(driver);
		String welcomeText = h.setWelcomepageText();
		String expecteText="Welcome to our store";
		Assert.assertEquals(welcomeText, expecteText);
		
		
	}

}
