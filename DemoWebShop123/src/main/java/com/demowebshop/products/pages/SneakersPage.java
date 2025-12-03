package com.demowebshop.products.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SneakersPage {
	@FindBy(xpath = "//h1[contains(text(),'Blue and green Sneaker')]/../..//input[@value='Add to wishlist']")
	private WebElement AddToWishlistButton;
	@FindBy(xpath = "//span[text()='Wishlist']")
	private WebElement WishlistLink;
	
	public SneakersPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public void setAddToWishlistButton()
	{
		AddToWishlistButton.click();
	}
	public void setWishlistLink()
	{
		WishlistLink.click();
	}

}
