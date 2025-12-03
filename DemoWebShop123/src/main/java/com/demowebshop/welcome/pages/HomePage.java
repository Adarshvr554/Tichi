package com.demowebshop.welcome.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	@FindBy(xpath = "//ul[@class='list']//a[contains(text(),'Electronics')]")
	private WebElement ElectronicsLink;
	
	@FindBy(xpath = "//ul[@class='list']//a[contains(text(),'Apparel & Shoes')]")
	private WebElement ShoesLink;
	
	@FindBy(xpath = "//h2[contains(text(),'Welcome to our store')]")
	private WebElement WelcomepageText;
	
	@FindBy(xpath = "//input[@value='Search store']")
	private WebElement SearchInputField;
	
	@FindBy(xpath = "//input[@value='Search']")
	private WebElement SearchButton;
	
	
	
	public HomePage(WebDriver driver) {
	PageFactory.initElements(driver, this);
	}
	
	public void setElectronicsLink()
	{
		ElectronicsLink.click();
	}
	public void setShoesLink()
	{
		ShoesLink.click();
	}
	
	public String setWelcomepageText()
	{
		String welcometext = WelcomepageText.getText();
		return welcometext ;
	}
	
	
	public void SetSearch(String key)
	{
		
		SearchInputField.sendKeys(key);
		SearchButton.click();
	}
	

}
