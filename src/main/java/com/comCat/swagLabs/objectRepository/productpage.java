package com.comCat.swagLabs.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class productpage {
	WebDriver driver;	
	public productpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	public WebDriver getDriver() {
		return driver;
	}
	public WebElement getAddtocart() {
		return addtocart;
	}
	public WebElement getShoppingcart() {
		return shoppingcart;
	}
	@FindBy(id = "add-to-cart") private WebElement addtocart;
	@FindBy(className = "shopping_cart_link") private WebElement shoppingcart;
}
