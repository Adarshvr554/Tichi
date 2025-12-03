package com.demowebshop.products.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ShoesPage {
@FindBy(xpath = "//a[contains(text(),'Blue and green Sneaker')]")
private WebElement ShoeElementLink;
public ShoesPage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}
public void setShoeElementLink()
{
	ShoeElementLink.click();
}
}
