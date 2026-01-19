package com.tutorialsninja.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
	
	WebDriver driver;
	
	// Objects
	@FindBy(id = "input-firstname")
	private WebElement firstNameField;

	@FindBy(id = "input-lastname")
	private WebElement lastNameField;
	
	@FindBy(id = "input-email")
	private WebElement emailAdressField;
	
	@FindBy(id = "input-telephone")
	private WebElement telephoneField;
	
	@FindBy(id = "input-password")
	private WebElement passwordField;
	
	@FindBy(id = "input-confirm")
	private WebElement passwordConfirmField;
	
	@FindBy(xpath = "//input[@name='newsletter'][@value='1']")
	private WebElement newsletterOption;
	
	@FindBy(name = "agree")
	private WebElement privacyPolicyOption;
	
	@FindBy(xpath = "//input[@value='Continue']")
	private WebElement continueButton;
	
	@FindBy(xpath = "//div[contains(@class,'alert-dismissible')]")
	private WebElement duplicateEmailWarning;

	@FindBy(xpath = "//div[contains(@class,'alert-dismissible')]")
	private WebElement privacyPolicyWarning;

	@FindBy(xpath = "//input[@id='input-firstname']//following-sibling::div")
	private WebElement firstNameWarning;

	@FindBy(xpath = "//input[@id='input-lastname']//following-sibling::div")
	private WebElement lastNameWarning;

	@FindBy(xpath = "//input[@id='input-email']//following-sibling::div")
	private WebElement emailWarning;

	@FindBy(xpath = "//input[@id='input-telephone']//following-sibling::div")
	private WebElement telephoneWarning;

	@FindBy(xpath = "//input[@id='input-password']//following-sibling::div")
	private WebElement passwordWarning;
			
	public RegisterPage(WebDriver driver) {
		
		this.driver = driver;
		
		// 2. Parameter; this entspricht HomePage.class
		// initElements bewirkt, dass die WebElemente initialisiert werden, d.h.
		// das jeweilige Element wird mit dem darüberstehenden Locator verbunden
		PageFactory.initElements(driver, this);	
	}
	
	
	// Actions
	public void enterFirstName(String firstNameText) {
		firstNameField.sendKeys(firstNameText);
	}

	public void enterLastName(String lastNameText) {
		lastNameField.sendKeys(lastNameText);
	}

	public void enterEmailAdress(String emailText) {
		emailAdressField.sendKeys(emailText);
	}

	public void enterTelephoneNumber(String telephoneText) {
		telephoneField.sendKeys(telephoneText);
	}

	public void enterPassword(String passwordText) {
		passwordField.sendKeys(passwordText);
	}

	public void enterPasswordConfirmField(String passwordText) {
		passwordConfirmField.sendKeys(passwordText);
	}

	public void selectNewsletterOption() {
		newsletterOption.click();
	}

	public void selectPrivacyPolicyOption() {
		privacyPolicyOption.click();
	}

	public AccountSuccessPage clickOnContinueButton() {
		continueButton.click();
		return new AccountSuccessPage(driver);			
	}

	public String retrieveDuplicateEmailWarning() {
		return duplicateEmailWarning.getText();
	}

	public String retrievePrivacyPolicyWarning() {
		return privacyPolicyWarning.getText();
	}

	public String retrieveFirstNameWarning() {
		return firstNameWarning.getText();
	}

	public String retrieveLastNameWarning() {
		return lastNameWarning.getText();
	}

	public String retrieveEmailWarning() {
		return emailWarning.getText();
	}

	public String retrieveTelephoneWarning() {
		return telephoneWarning.getText();
	}

	public String retrievePasswordWarning() {
		return passwordWarning.getText();
	}
	
	public AccountSuccessPage registerWithMandatoryFields(String firstNameText, String lastNameText, 
					 								  String emailText, String telephoneText, String passwordText) {

		firstNameField.sendKeys(firstNameText);
		lastNameField.sendKeys(lastNameText);
		emailAdressField.sendKeys(emailText);
		telephoneField.sendKeys(telephoneText);
		passwordField.sendKeys(passwordText);
		passwordConfirmField.sendKeys(passwordText);
		privacyPolicyOption.click();
		continueButton.click();
		
		return new AccountSuccessPage(driver);
	}
	
	public AccountSuccessPage registerWithAllFields(String firstNameText, String lastNameText, 
					 								  String emailText, String telephoneText, String passwordText) {

		newsletterOption.click();

//		firstNameField.sendKeys(firstNameText);
//		lastNameField.sendKeys(lastNameText);
//		emailAdressField.sendKeys(emailText);
//		telephoneField.sendKeys(telephoneText);
//		passwordField.sendKeys(passwordText);
//		passwordConfirmField.sendKeys(passwordText);
//		privacyPolicyOption.click();
//		continueButton.click();
		
		return registerWithMandatoryFields(firstNameText, lastNameText, emailText, telephoneText, passwordText);
	}
}
