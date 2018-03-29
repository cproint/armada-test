package com.amsarmada.qa.automation.hcp.tests;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.amsarmada.qa.automation.base.TestBase;
import com.amsarmada.qa.automation.hcp.pages.AllSitesPage;
import com.amsarmada.qa.automation.hcp.pages.HomePage;
import com.amsarmada.qa.automation.hcp.pages.LoginPage;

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
	
	@BeforeTest
	public void setExtent(){
		setupExtentReport();
	}
	
	@AfterTest
	public void endReport(){
		teardownExtentReport();	
	}
	

	@BeforeMethod
	public void setup(){
		
		launchBrowser();
		loginPage = new LoginPage();
		homePage = loginPage.login(prop.getProperty("email"), prop.getProperty("password"));
		homePage.clickDropDownArrowForAllSites();
		allSitesPage = new AllSitesPage();
	}
	
	@Test(priority = 1, groups = {"sanity"}, enabled = true)
	public void VerifyIfMapLinkIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(allSitesPage.isMapLinkDisplayed());
	}
	
	@Test(priority = 2, groups = {"sanity"}, enabled = true)
	public void VerifyIfTableLinkIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(allSitesPage.isTableLinkDisplayed());
	}
	
	@AfterMethod
	public void tearDown(){
		driver.quit();
	}
	

}
