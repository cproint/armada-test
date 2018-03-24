package com.amsarmada.qa.automation.hcp.tests;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.amsarmada.qa.automation.base.TestBase;
import com.amsarmada.qa.automation.hcp.pages.HomePage;
import com.amsarmada.qa.automation.hcp.pages.LoginPage;
import com.amsarmada.qa.automation.hcp.pages.AllSitesPage;

/**
 * @author mtulugu
 *
 */

public class AllSitesPageTest extends TestBase {
	
	LoginPage loginPage;
	HomePage homePage;
	AllSitesPage allSitesPage;
	
	public AllSitesPageTest(){
		super();
	}
	
	/** Some QA folks favor that each test case should be independant of each other. Means, browser should open and close for every testcase. If so, change BeforeClass to BeforeMethod. 
	 */	
	@BeforeClass
	public void setup(){
		
		launchBrowser();
		loginPage = new LoginPage();
		homePage = loginPage.login(prop.getProperty("email"), prop.getProperty("password"));
		homePage.clickDropDownArrowForAllSites();
		allSitesPage = new AllSitesPage();
	}
	
	@Test(priority = 1, groups = {"sanity"}, enabled = true)
	public void VerifyIfMapLinkIsDisplayed(){
		assertTrue(allSitesPage.isMapLinkDisplayed());
	}
	
	@Test(priority = 2, groups = {"sanity"}, enabled = true)
	public void VerifyIfTableLinkIsDisplayed(){
		assertTrue(allSitesPage.isTableLinkDisplayed());
	}
	
	@AfterClass
	public void tearDown(){
		driver.quit();
	}
	

}
