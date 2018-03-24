package com.amsarmada.qa.automation.hcp.tests;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.amsarmada.qa.automation.base.TestBase;
import com.amsarmada.qa.automation.hcp.pages.HomePage;
import com.amsarmada.qa.automation.hcp.pages.LoginPage;
import com.amsarmada.qa.automation.hcp.pages.OverviewPage;

/**
 * @author mtulugu
 *
 */

public class HomePageTest extends TestBase {
	
	LoginPage loginPage;
	HomePage homePage;
	OverviewPage overviewPage;
	
	public HomePageTest(){
		super();
	}
	
	/** Some QA folks favor that each test case should be independant of each other. Means, browser should open and close for every testcase. If so, change BeforeClass to BeforeMethod. 
	 */	
	@BeforeClass
	public void setup(){
		
		launchBrowser();
		loginPage = new LoginPage();
		homePage = loginPage.login(prop.getProperty("email"), prop.getProperty("password"));
		overviewPage = new OverviewPage();
	}
	
	@Test(priority = 1, groups = {"sanity"}, enabled = false)
	public void VerifyHomePageImageTest(){
		assertTrue(homePage.isHomePageImageDisplayed());
	}
	
	@Test(priority = 2, groups = {"sanity"}, enabled = false)
	public void VerifyOverviewPageLinkdispayedTest(){
		assertTrue(homePage.isOverviewPageLinkdispayed());
	}

	@Test(priority = 3, groups = {"sanity"}, enabled = false)
	public void VerifyRealTimeDataPageLinkDisplayedTest(){
		assertTrue(homePage.isRealTimeDataPageLinkDisplayed());
	}
	
	@Test(priority = 4, groups = {"sanity"}, enabled = false)
	public void VerifyTrendsPageLinkDisplayedTest(){
		assertTrue(homePage.isTrendsPageLinkDisplayed());
	}
	
	@Test(priority = 5, groups = {"sanity"}, enabled = false)
	public void VerifyEnergySupplyPageLinkDisplayedTest(){
		assertTrue(homePage.isEnergySupplyPageLinkDisplayed());
	}
	
	@Test(priority = 6, groups = {"sanity"}, enabled = true)
	public void clickHomePageImageTest(){		
		homePage.clickOverviewPageLink();
		assertTrue(overviewPage.isOverviewPageLinkHighlighted());		
	}
	
	@AfterClass
	public void tearDown(){
		driver.quit();
	}
	

}
