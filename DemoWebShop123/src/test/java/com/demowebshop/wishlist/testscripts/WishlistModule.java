package com.demowebshop.wishlist.testscripts;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.demowebshop.generic.*;
import com.demowebshop.welcome.pages.*;
import com.demowebshop.products.pages.*;
import com.demowebshop.wishlist.pages.*;

@Listeners(ListenerImplementation.class)
public class WishlistModule extends BaseClass{
	@Test
	public void AddToWishlist()
	{

	
	HomePage h = new HomePage(driver);
	h.setShoesLink();
	
	ShoesPage s = new ShoesPage(driver);
	s.setShoeElementLink();
	
	SneakersPage sp = new SneakersPage(driver);
	sp.setAddToWishlistButton();
	sp.setWishlistLink();
	
	WishlistPage w = new WishlistPage(driver);
	boolean displayStatus = w.setSneakerElement_DisplayStatus();
	Assert.assertTrue(displayStatus);
	w.RemoveFromWishlist();
	
	
}
}
