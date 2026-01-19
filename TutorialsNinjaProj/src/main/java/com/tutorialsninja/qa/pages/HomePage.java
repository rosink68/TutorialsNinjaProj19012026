package com.tutorialsninja.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	WebDriver driver;
	
	// Objects
	@FindBy(xpath = "//span[normalize-space()='My Account']")
	private WebElement myAccountDropMenu;
	
	@FindBy(linkText = "Login")
	private WebElement loginOption;

	@FindBy(linkText = "Register")
	private WebElement registerOption;

	@FindBy(name = "search")
	private WebElement searchBoxField;

	@FindBy(xpath = "//div[@id='search']/descendant::button")
	private WebElement searchButton;

	public HomePage(WebDriver driver) {
		
		this.driver = driver;
		
		// 2. Parameter; this entspricht HomePage.class
		// initElements bewirkt, dass die WebElemente initialisiert werden, d.h.
		// das jeweilige Element wird mit dem darüberstehenden Locator verbunden
		PageFactory.initElements(driver, this);
	}
	
	
	// Actions
	public void clickOnMyAccount() {
		myAccountDropMenu.click();
	}
	
	public LoginPage selectLoginOption() {
		loginOption.click();
		return new LoginPage(driver);
	}
	
	public LoginPage navigateToLoginPage() {
		
		// um die LoginPage zu öffnen, wird erst im DopdownMenü "My Account"
		// ausgewählt und dann auf das Untermenü "Login" geklickt 
		myAccountDropMenu.click();
		loginOption.click();
		return new LoginPage(driver);
	}
	
	public RegisterPage selectRegisterOption() {
		registerOption.click();
		return new RegisterPage(driver);
	}
	
	public RegisterPage navigateToRegisterPage() {
		
		// um die RegisterPage zu öffnen, wird erst im DopdownMenü "My Account"
		// ausgewählt und dann auf das Untermenü "Register" geklickt 
		myAccountDropMenu.click();
		registerOption.click();
		return new RegisterPage(driver);
	}

	public void enterProductIntoSearchBoxField(String searchText) {
		searchBoxField.sendKeys(searchText);
	}
	
	public SearchPage clickOnSearchButton() {
		searchButton.click();
		return new SearchPage(driver);
	}
	
	public SearchPage searchForAProduct(String searchText) {
		
		searchBoxField.sendKeys(searchText);
		
		searchButton.click();
		return new SearchPage(driver);
	}
}
