package com.demowebshop.cart.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {
	@FindBy(xpath = "//table[@class='cart']//img[@alt='Picture of Smartphone']")
	private WebElement MobileLink_displayStatus;
	@FindBy(xpath = "//tr[contains(.,'Smartphone')]//input[@type='checkbox']")
	private WebElement Checkbox_mobile;
	@FindBy(xpath = "//input[@name='updatecart']")
	private WebElement UpdateCartButton;
	@FindBy(linkText = "Log out")
	private WebElement LogoutButton;
	public CartPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public boolean setMobileLink_displayStatus()
	{
		boolean displayStatus = MobileLink_displayStatus.isEnabled();
		return displayStatus;
	}
	public void removeItem()
	{
		Checkbox_mobile.click();
		UpdateCartButton.click();
	}
	public void setLogout()
	{
		LogoutButton.click();
	}
	

}
