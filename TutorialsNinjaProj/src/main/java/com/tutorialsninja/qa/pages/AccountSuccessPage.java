package com.tutorialsninja.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AccountSuccessPage {
	
	WebDriver driver;
	
	// Objects
	@FindBy(xpath = "//div[@id='content']/h1")
	private WebElement accountSuccessPageHeading;
	

	public AccountSuccessPage(WebDriver driver) {
		
		this.driver = driver;
		
		// 2. Parameter; this entspricht HomePage.class
		// initElements bewirkt, dass die WebElemente initialisiert werden, d.h.
		// das jeweilige Element wird mit dem darüberstehenden Locator verbunden
		PageFactory.initElements(driver, this);
	}

	
	// Actions
	public String retrieveAccountSuccessPageHeading() {
		return accountSuccessPageHeading.getText();
	}
}
