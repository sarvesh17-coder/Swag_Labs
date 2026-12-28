package com.comCat.swagLabs.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class cartpage {
	WebDriver driver;
	public cartpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public WebDriver getDriver() {
		return driver;
	}
	public WebElement getRemovefromcart() {
		return removefromcart;
	}
	
	public WebElement getContinueshopping() {
		return continueshopping;
	}

	public WebElement getValidation() {
		return validation;
	}
	
	public WebElement getInventoryelement() {
		return inventoryelement;
	}

	public WebElement getBurgersymbol() {
		return burgersymbol;
	}
	public WebElement getLogout() {
		return logout;
	}
	@FindBy(id = "remove-test.allthethings()-t-shirt-(red)") private WebElement removefromcart;
	@FindBy(id = "continue-shopping") private WebElement continueshopping;
	@FindBy(xpath = "//div[text()='Sauce Labs Fleece Jacket']") private WebElement validation;
	@FindBy(className = "inventory_item_name") private WebElement inventoryelement;
	@FindBy(id = "react-burger-menu-btn") private WebElement burgersymbol;
	@FindBy(id = "logout_sidebar_link") private WebElement logout;
}
