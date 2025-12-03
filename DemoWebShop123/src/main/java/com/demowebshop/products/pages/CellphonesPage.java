package com.demowebshop.products.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CellphonesPage {
	@FindBy(xpath = "//a[text()='Smartphone']/../..//input[@value='Add to cart']")
	private WebElement AddtocartButton_mobile;
	
	@FindBy(xpath = "//span[text()='Shopping cart']")
	private WebElement ShoppingcartLink;
	
	public CellphonesPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public void setAddtoCardButton_mobile()
	{
		AddtocartButton_mobile.click();
		
	}
	public void setShoppingcartLink()
	{
		ShoppingcartLink.click();
	}
}
