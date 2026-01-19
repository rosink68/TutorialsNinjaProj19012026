package com.tutorialsninja.qa.testcases;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.tutorialsninja.qa.base.Base;
import com.tutorialsninja.qa.pages.AccountPage;
import com.tutorialsninja.qa.pages.HomePage;
import com.tutorialsninja.qa.pages.LoginPage;
import com.tutorialsninja.qa.utils.Utilities;

public class LoginTest extends Base {

	public LoginTest() {
		// Laden des Propertiesfiles ist im Konstruktor der Superklasse Base
		super();
	}

	public WebDriver driver;
	
	LoginPage loginPage;
	
	@BeforeMethod
	public void setup() {
		
		// WebDriver initialisieren
		driver = initializeBrowserAndOpenApplicationURL(prop.getProperty("browserName"));
		
		HomePage homePage = new HomePage(driver);
		
        // unter dem Menü "My Account" das Untermenü "Login" auswählen ==> die Login-Seite öffnet sich
        /** bisher
        driver.findElement(By.xpath("//span[normalize-space()='My Account']")).click();
        driver.findElement(By.linkText("Login")).click(); */	
		homePage.clickOnMyAccount();
		loginPage = homePage.selectLoginOption();
	}
	
	@AfterMethod
	public void tearDown() {

        driver.quit();		
	}

	@Test(priority = 1, dataProvider = "validCredentialSupplier")
	public void verifyLoginWithValidCredentials(String email, String password) {

        // gültige E-Mail & gültiges Passwort erfassen und den Login-Button klicken
		/** bisher:
        driver.findElement(By.id("input-email")).sendKeys(email);
        driver.findElement(By.id("input-password")).sendKeys(password);
        driver.findElement(By.xpath("//input[@value='Login']")).click(); */

		AccountPage accountPage = loginPage.login(email, password);
		
        // wenn das Anmelden erfolgreich war, wird auf der nächsten Webseite u. a. der
        // Link "Edit your account information" angezeigt 
		// bisher: WebElement linkTextElement = driver.findElement(By.linkText("Edit your account information"));
        assertTrue(accountPage.getDisplayStatusOfEditYourAccountInformationOption(), "Edit your account information is not displayed.");
	}

	@DataProvider(name = "validCredentialSupplier")
	public Object[][] supplyTestData() {
		
		Object[][] data = Utilities.getTestDataFromExcel("Login");
		return data;
	}

	@Test(priority = 2)
	public void verifyLoginWithInalidCredentials() {

        // ungültige E-Mail & ungültiges Passwort erfassen
		loginPage.login(Utilities.generateEmailWithTimeStamp(), dataProp.getProperty("invalidPassword"));
		
        // wenn das Anmelden nicht erfolgreich war, bleibt man auf der nächsten Webseite und es wird eine Warnung angezeigt
        assertTrue(loginPage.retrieveEmailPasswordNoMatchWarning().contains(dataProp.getProperty("emailPasswordNotMatchWarning")), 
        		"Expected Warning Message is not displayed.");
	}

	@Test(priority = 3)
	public void verifyLoginWithInvalidEmailAndValidPassword() {

        // ungültige E-Mail & gültiges Passwort erfassen
		loginPage.login(Utilities.generateEmailWithTimeStamp(), prop.getProperty("validPassword"));		

        // wenn das Anmelden nicht erfolgreich war, bleibt man auf der Webseite und es wird eine Warnung angezeigt
        assertTrue(loginPage.retrieveEmailPasswordNoMatchWarning().contains(dataProp.getProperty("emailPasswordNotMatchWarning")), 
        		"Expected Warning Message is not displayed.");
	}

	@Test(priority = 4)
	public void verifyLoginWithValidEmailAndInvalidPassword() {
		
        // gültige E-Mail & ungültiges Passwort erfassen
		loginPage.login(prop.getProperty("validEmail"), dataProp.getProperty("invalidPassword"));

        // wenn das Anmelden nicht erfolgreich war, bleibt man auf der nächsten Webseite und es wird eine Warnung angezeigt
        assertTrue(loginPage.retrieveEmailPasswordNoMatchWarning().contains(dataProp.getProperty("emailPasswordNotMatchWarning")), 
        		"Expected Warning Message is not displayed.");
	}

	@Test(priority = 5)
	public void verifyLoginWithoutProvidingCredentials() {

        // keine E-Mail & kein Passwort erfassen, sondern glaich auf den Login-Button klicken
		loginPage.clickOnLoginButton();

        // wenn das Anmelden nicht erfolgreich war, bleibt man auf der nächsten Webseite und es wird eine Warnung angezeigt
        assertTrue(loginPage.retrieveEmailPasswordNoMatchWarning().contains(dataProp.getProperty("emailPasswordNotMatchWarning")), 
        		"Expected Warning Message is not displayed.");
	}

}
