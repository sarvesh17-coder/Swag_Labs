package com.comCat.swagLabs.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class homepage {
	WebDriver driver;
	public homepage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath = "//div[text()='Sauce Labs Fleece Jacket']") private WebElement fourthproduct;
	@FindBy(className = "product_sort_container") private WebElement Dropdown;
	@FindBy(xpath = "//div[text()='Test.allTheThings() T-Shirt (Red)']") private WebElement lastproduct;
	@FindBy(xpath = "//div[text()='Sauce Labs Onesie']") private WebElement lowestproduct;
	@FindBy(xpath = "//span[text()='Products']") private WebElement products;
	@FindBy(id = "react-burger-menu-btn") private WebElement burgersymbol;
	@FindBy(id = "logout_sidebar_link") private WebElement logout;
	public WebDriver getDriver() {
		return driver;
	}
	public WebElement getDropdown() {
		return Dropdown;
	}
	public WebElement getFourthproduct() {
		return fourthproduct;
	}
	public WebElement getLastproduct() {
		return lastproduct;
	}
	public WebElement getLowestproduct() {
		return lowestproduct;
	}
	public WebElement getProducts() {
		return products;
	}
	public WebElement getBurgersymbol() {
		return burgersymbol;
	}
	public WebElement getLogout() {
		return logout;
	}
}