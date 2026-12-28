package com.comCat.swagLabs.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class loginPage {
	
	WebDriver driver;

	public loginPage(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "user-name") private WebElement usernametextfield;
	@FindBy(id = "password") private WebElement passwordtextfield;
	@FindBy(id = "login-button") private WebElement loginbutton;

	public WebDriver getDriver() {
		return driver;
	}
	public WebElement getUsernametextfield() {
		return usernametextfield;
	}
	public WebElement getPasswordtextfield() {
		return passwordtextfield;
	}
	public WebElement getLoginbutton() {
		return loginbutton;
	}
	
}
