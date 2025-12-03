package com.demowebshop.wishlist.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WishlistPage {
	@FindBy(linkText = "Blue and green Sneaker")
	private WebElement SneakerElement_DisplayStatus;
	
	@FindBy(xpath = "//tr[contains(.,'Blue and green Sneaker')]//input[@type='checkbox']")
	private WebElement checkbox;
	
	@FindBy(xpath = "//input[@value='Update wishlist']")
	private WebElement UpdateWishlistButton;
	
	public WishlistPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public boolean setSneakerElement_DisplayStatus()
	{
		boolean status = SneakerElement_DisplayStatus.isDisplayed();
		return status;
	}
	public void RemoveFromWishlist()
	{
		checkbox.click();
		UpdateWishlistButton.click();
	}

}
