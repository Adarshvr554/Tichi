package com.demowebshop.search.testscripts;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.demowebshop.generic.*;
import com.demowebshop.welcome.pages.*;
import com.demowebshop.search.pages.SearchResultsPage;

@Listeners(ListenerImplementation.class)
public class SearchModule {
	
		
	WebDriver driver;
	FileLib fl = new FileLib();
	@Test
	public void Search() throws IOException
	
	{
	
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");
		driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		String username = fl.ReadPropertyData("un");
		String password = fl.ReadPropertyData("pwd");
		
		DashboardPage d = new DashboardPage(driver);
		d.setLoginLink();
		
		LoginPage l = new LoginPage(driver);
		l.setLogin(username, password);
		
		
		Actions a = new Actions(driver);
		HomePage h = new HomePage(driver);
		h.SetSearch("gift");
		
		SearchResultsPage sr = new SearchResultsPage(driver);
		int count = sr.setAddToCartButton();
		
		if(count>1)
		{
			Reporter.log("Search results are displayed",true);
		}
		else
		{
			Reporter.log("No search results",true);
		}
		//use assertions
		driver.close();
	}

	}

