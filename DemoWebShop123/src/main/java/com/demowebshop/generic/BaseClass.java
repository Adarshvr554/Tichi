package com.demowebshop.generic;


import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.demowebshop.cart.pages.CartPage;
import com.demowebshop.welcome.pages.*;


	public class BaseClass 
	{
		public static WebDriver driver;
		FileLib f = new FileLib();
		
		@BeforeTest
		public void OpenBrowser() throws IOException
		{
			
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--incognito");
			driver = new ChromeDriver(options);
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			String url = f.ReadPropertyData("url");
			driver.get(url);
			Reporter.log("Opened Browser", true);
		}
		
		@BeforeMethod
		public void login() throws IOException
		{
			DashboardPage d = new DashboardPage(driver);
			d.setLoginLink();
			
			LoginPage l = new LoginPage(driver);
			String uname = f.ReadPropertyData("un");
			String pwd = f.ReadPropertyData("pwd");
			l.setLogin(uname, pwd);
			
			
			Reporter.log("login", true);
		}
		@AfterMethod()
		public void logout()
		{
			CartPage c = new CartPage(driver);
			c.setLogout();
			Reporter.log("Logged out",true);
		}
		@AfterTest()
		public void closeBrowser()
		{
			driver.quit();
			Reporter.log("Browser closed successfully",true);
		}
		

	}
