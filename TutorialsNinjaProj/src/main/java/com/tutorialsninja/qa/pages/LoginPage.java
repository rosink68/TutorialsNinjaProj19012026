package com.tutorialsninja.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver driver;
	
	// Objects
	@FindBy(id = "input-email")
	private WebElement emailAdressField;

	@FindBy(id = "input-password")
	private WebElement passwordField;
	
	@FindBy(xpath = "//input[@value='Login']")
	private WebElement loginButton;
	
	@FindBy(xpath = "//div[contains(@class,'alert-dismissible')]")
	private WebElement emailPasswordNoMatchWarning;
	
	public LoginPage(WebDriver driver) {
		
		this.driver = driver;
		
		// 2. Parameter; this entspricht HomePage.class
		// initElements bewirkt, dass die WebElemente initialisiert werden, d.h.
		// das jeweilige Element wird mit dem darüberstehenden Locator verbunden
		PageFactory.initElements(driver, this);
	}
	
	
	// Actions
	public void enterEmailAdress(String emailText) {
		emailAdressField.sendKeys(emailText);
	}

	public void enterPassword(String passwordText) {
		passwordField.sendKeys(passwordText);
	}
	
	public AccountPage clickOnLoginButton() {
		loginButton.click();
		return new AccountPage(driver);
	}
	
	public AccountPage login(String emailText, String passwordText) {
		
		emailAdressField.sendKeys(emailText);
		passwordField.sendKeys(passwordText);

		loginButton.click();
		return new AccountPage(driver);
	}

	public String retrieveEmailPasswordNoMatchWarning() {
		return emailPasswordNoMatchWarning.getText();
	}
}
