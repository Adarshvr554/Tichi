package com.demowebshop.search.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchResultsPage {
	@FindBy(xpath = "//input[@value='Add to cart']")
	private List<WebElement> AddToCartButton;
	
	
	public SearchResultsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public int setAddToCartButton()
	{
		int count = AddToCartButton.size();
		return count;
	}
}	
