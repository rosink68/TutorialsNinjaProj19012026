package com.tutorialsninja.qa.testcases;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.tutorialsninja.qa.base.Base;
import com.tutorialsninja.qa.pages.HomePage;
import com.tutorialsninja.qa.pages.SearchPage;

public class SearchTest extends Base {
	
	public SearchTest() {
		// Laden des Propertiesfiles ist im Konstruktor der Superklasse Base
		super();
	}

	public WebDriver driver;
	HomePage homePage;
	SearchPage searchPage;
	
	@BeforeMethod
	public void setup() {
		
		// WebDriver initialisieren
		driver = initializeBrowserAndOpenApplicationURL(prop.getProperty("browserName"));
		
		homePage = new HomePage(driver);
	}
	
	@AfterMethod
	public void tearDown() {

        driver.quit();		
	}

	@Test(priority = 1)
	public void verifySearchWithValidProduct() {

		/** bisher:
        // ins Suchfeld eine gültige Produktbezeichnung eintragen und auf den Suchenbutton klicken
        driver.findElement(By.name("search")).sendKeys(dataProp.getProperty("validProduct"));
        //driver.findElement(By.cssSelector("button[class='btn btn-default btn-lg']")).click();
        driver.findElement(By.xpath("//div[@id='search']/descendant::button")).click();
	
        // Prüfen, ob "HP LP3065" angezeigt wird
        assertTrue(driver.findElement(By.linkText("HP LP3065")).isDisplayed(), "Valid product HP is not displayed in the search results."); */
		searchPage = homePage.searchForAProduct(dataProp.getProperty("validProduct"));
		
        // Prüfen, ob "HP LP3065" angezeigt wird
		assertTrue(searchPage.getDisplayStatusOfValidHPProduct(), "Valid product HP is not displayed in the search results."); 
	}
	
	@Test(priority = 2)
	public void verifySearchWithInvalidProduct() {

        // ins Suchfeld eine ungültige Produktbezeichnung eintragen und auf den Suchenbutton klicken
		searchPage = homePage.searchForAProduct(dataProp.getProperty("invalidProduct"));
	
        // Prüfen, ob "There is no product that matches the search criteria." angezeigt wird
        // damit der Test fehlschlägt, füge ich am 2. Parameter eine Text zu 
        assertEquals(searchPage.retrieveNoProductMessageText(), 
        			 dataProp.getProperty("noProductTextInSearchResults")+" XXXXXXX", 
        			 "No product message in search results is displayed.");
	}

	// wenn eine der Methoden fehlschlägt, soll dieser Test übersprungen werden
	@Test(priority = 3, dependsOnMethods = {"verifySearchWithValidProduct", "verifySearchWithInvalidProduct"})
	public void verifySearchWithoutAnyProduct() {

        // NICHTS ins Suchfeld eintragen und auf den Suchenbutton klicken
		searchPage = homePage.clickOnSearchButton();
	
        // Prüfen, ob "There is no product that matches the search criteria." angezeigt wird
        assertEquals(searchPage.retrieveNoProductMessageText(), 
        			 dataProp.getProperty("noProductTextInSearchResults"), 
        			 "No product message in search results is displayed.");
	}
}
