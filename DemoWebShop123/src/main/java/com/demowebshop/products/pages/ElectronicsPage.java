package com.demowebshop.products.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ElectronicsPage {
@FindBy(xpath = "//img[@alt='Picture for category Cell phones']")
private WebElement mobileProductLink;
public ElectronicsPage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}
public void setMobileProductLink()
{
	mobileProductLink.click();
}

}
