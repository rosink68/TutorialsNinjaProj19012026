package com.tutorialsninja.qa.testcases;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.tutorialsninja.qa.base.Base;
import com.tutorialsninja.qa.pages.AccountSuccessPage;
import com.tutorialsninja.qa.pages.HomePage;
import com.tutorialsninja.qa.pages.RegisterPage;
import com.tutorialsninja.qa.utils.Utilities;

public class RegisterTest extends Base {

	public RegisterTest() {
		// Laden des Propertiesfiles ist im Konstruktor der Superklasse Base
		super();
	}

	public WebDriver driver;
	RegisterPage registerPage;
	AccountSuccessPage accountSuccessPage;
	
	@BeforeMethod
	public void setup() {
		
		// WebDriver initialisieren
		driver = initializeBrowserAndOpenApplicationURL(prop.getProperty("browserName"));
		
		HomePage homePage = new HomePage(driver);

        // unter dem Menü "My Account" das Untermenü "Register" auswählen ==> die Registrierungsseite öffnet sich
        /** bisher
		driver.findElement(By.xpath("//span[normalize-space()='My Account']")).click();
        driver.findElement(By.linkText("Register")).click(); */
		registerPage = homePage.navigateToRegisterPage();
	}

	@AfterMethod
	public void tearDown() { 

        driver.quit();		
	}

	@Test(priority = 1)
	public void verifyRegisteringAnAccountMandatoryFields() {
		
		/** bisher
        // Daten erfassen
        driver.findElement(By.id("input-firstname")).sendKeys(dataProp.getProperty("firstName"));
        driver.findElement(By.id("input-lastname")).sendKeys(dataProp.getProperty("lastName"));
        driver.findElement(By.id("input-email")).sendKeys(Utilities.generateEmailWithTimeStamp());
        driver.findElement(By.id("input-telephone")).sendKeys(dataProp.getProperty("telephoneNumber"));
        driver.findElement(By.id("input-password")).sendKeys(prop.getProperty("validPassword"));
        driver.findElement(By.id("input-confirm")).sendKeys(prop.getProperty("validPassword"));
        driver.findElement(By.name("agree")).click();

        // den Continue-Button klicken
        driver.findElement(By.xpath("//input[@value='Continue']")).click(); */
		
		accountSuccessPage = registerPage.registerWithMandatoryFields(dataProp.getProperty("firstName"), 
											dataProp.getProperty("lastName"), 
											Utilities.generateEmailWithTimeStamp(), 
											dataProp.getProperty("telephoneNumber"), 
											prop.getProperty("validPassword"));

        // wenn das Registrieren erfolgreich war, wird auf der nächsten Webseite u. a. der
        // Hinweis "Your Account Has Been Created!" angezeigt 
        assertEquals(accountSuccessPage.retrieveAccountSuccessPageHeading(), 
        			 dataProp.getProperty("accountSuccessfullyCreatedHeading"), 
        			 "Account Success page is not displayed.");
	}

	@Test(priority = 2)
	public void verifyRegisteringAccountByProvidingAllFields() {

		accountSuccessPage = registerPage.registerWithAllFields(dataProp.getProperty("firstName"), 
											dataProp.getProperty("lastName"), 
											Utilities.generateEmailWithTimeStamp(), 
											dataProp.getProperty("telephoneNumber"), 
											prop.getProperty("validPassword"));
		
        // wenn das Registrieren erfolgreich war, wird auf der nächsten Webseite u. a. der
        // Hinweis "Your Account Has Been Created!" angezeigt 
        assertEquals(accountSuccessPage.retrieveAccountSuccessPageHeading(), 
        			 dataProp.getProperty("accountSuccessfullyCreatedHeading"), 
        			 "Account Success page is not displayed.");
	}

	@Test(priority = 3)
	public void verifyRegisteringAccountWithExistingEmailAdress() {
		
		registerPage.registerWithMandatoryFields(dataProp.getProperty("firstName"), 
							  dataProp.getProperty("lastName"), 
							  prop.getProperty("validEmail"), 
							  dataProp.getProperty("telephoneNumber"), 
							  prop.getProperty("validPassword"));
		
        // wenn es bereits einen User mit der Emailadresse gibt, bleibt man auf der Webseite und es wird eine Warnung angezeigt
        assertTrue(registerPage.retrieveDuplicateEmailWarning().contains(dataProp.getProperty("duplicateEmailWarning")), 
        			"Warning Message regarding duplicate email adress is not displayed.");
	}

	//@Test(priority = 4)
	public void verifyRegisteringAccountWithoutAnyDetails() {
		
        // KEINE Daten erfassen, sondern gleich auf den Continue-Button klicken
		registerPage.clickOnContinueButton();
		
        assertTrue(registerPage.retrievePrivacyPolicyWarning().contains(dataProp.getProperty("privacyPolicyWarning")), 
        			"Privacy Policy Warning Message is not displayed.");

        assertTrue(registerPage.retrieveFirstNameWarning().contains(dataProp.getProperty("firstNameWarning")), 
        			"First Name Warning Message is not displayed.");

        assertTrue(registerPage.retrieveLastNameWarning().contains(dataProp.getProperty("lastNameWarning")), 
        			"Last Name Warning Message is not displayed.");

        assertTrue(registerPage.retrieveEmailWarning().contains(dataProp.getProperty("emailWarning")), 
        			"Email Warning Message is not displayed.");

        assertTrue(registerPage.retrieveTelephoneWarning().contains(dataProp.getProperty("telephoneWarning")), 
        			"Telephone Warning Message is not displayed.");

        assertTrue(registerPage.retrievePasswordWarning().contains(dataProp.getProperty("passwordWarning")), 
        			"Password Warning Message is not displayed.");
	}
	
}
