package com.tutorialsninja.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AccountPage {
	
	WebDriver driver;
	
	// Objects
	@FindBy(linkText = "Edit your account information")
	private WebElement editYourAccountInformationOption;


	public AccountPage(WebDriver driver) {
		
		this.driver = driver;
		
		// 2. Parameter; this entspricht HomePage.class
		// initElements bewirkt, dass die WebElemente initialisiert werden, d.h.
		// das jeweilige Element wird mit dem darüberstehenden Locator verbunden
		PageFactory.initElements(driver, this);
	}

	
	// Actions
	public boolean getDisplayStatusOfEditYourAccountInformationOption() {
		return editYourAccountInformationOption.isDisplayed();
	}
}
