package com.tutorialsninja.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchPage {

	WebDriver driver;

	// Objects
	@FindBy(linkText = "HP LP3065")
	private WebElement validHPProduct;

	@FindBy(xpath = "//div[@id='content']/h2/following-sibling::p")
	private WebElement noProductMessage;
	
	public SearchPage(WebDriver driver) {
		
		this.driver = driver;
		
		// 2. Parameter; this entspricht HomePage.class
		// initElements bewirkt, dass die WebElemente initialisiert werden, d.h.
		// das jeweilige Element wird mit dem darüberstehenden Locator verbunden
		PageFactory.initElements(driver, this);	
	}

	// Actions
	public boolean getDisplayStatusOfValidHPProduct() {
		return validHPProduct.isDisplayed();
	}
	
	public String retrieveNoProductMessageText() {
		return noProductMessage.getText();
	}
}
