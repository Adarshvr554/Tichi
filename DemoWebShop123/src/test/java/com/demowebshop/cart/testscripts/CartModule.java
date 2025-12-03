package com.demowebshop.cart.testscripts;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.demowebshop.generic.BaseClass;
import com.demowebshop.generic.ListenerImplementation;
import com.demowebshop.welcome.pages.*;
import com.demowebshop.products.pages.*;
import com.demowebshop.cart.pages.*;


@Listeners(ListenerImplementation.class)
public class CartModule extends BaseClass {
	@Test
	public void AddtoCart()
	{
	
	HomePage h = new HomePage(driver);
	h.setElectronicsLink();
	
	ElectronicsPage e = new ElectronicsPage(driver);
	e.setMobileProductLink();
	
	
	CellphonesPage c = new CellphonesPage(driver);
	c.setAddtoCardButton_mobile();
	JavascriptExecutor js = (JavascriptExecutor) driver;
	
	js.executeScript("window.scrollTo(0,0)");
	c.setShoppingcartLink();
	
	CartPage cp= new CartPage(driver);
	boolean displayedStatus = cp.setMobileLink_displayStatus();
	Assert.assertTrue(displayedStatus);
	cp.removeItem();
	
	
	
}
}
