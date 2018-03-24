package com.amsarmada.qa.automation.hcp.tests;

import static org.testng.Assert.assertTrue;

import java.text.ParseException;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.amsarmada.qa.automation.base.TestBase;
import com.amsarmada.qa.automation.hcp.pages.HomePage;
import com.amsarmada.qa.automation.hcp.pages.LoginPage;
import com.amsarmada.qa.automation.hcp.pages.TrendsPage;

public class TrendsPageTest extends TestBase{
	
	LoginPage loginPage;
	HomePage homePage;
	TrendsPage trendsPage;
	
	public TrendsPageTest(){
		super();
	}
	
	@BeforeClass
	public void setup(){
		
		launchBrowser();
		loginPage = new LoginPage();
		homePage = loginPage.login(prop.getProperty("email"), prop.getProperty("password"));	
		homePage.clickTrendsPageLink();
		trendsPage = new TrendsPage();
	}
	
	@Test(priority = 1, groups = {"sanity"}, enabled = true)
	public void VerifyIfTrendsChartTitleIsDisplayed() {
		trendsPage.isTrendsChartTitleDisplayed();		
	}
	
	@Test(priority = 2, groups = {"sanity"}, enabled = true)
	public void VerifyIfDropDownFilterByDateRangeIsDisplayed() {
		trendsPage.isDropDownFilterByDateRangeDisplayed();		
	}
	
	@Test(priority = 3, groups = {"sanity"}, enabled = true)
	public void VerifyIfDateRangeIsDisplayed() throws InterruptedException {
		trendsPage.isDateRangeDispayed();		
	}
	
	@Test(priority = 4, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendForTotalBuildingIsDisplayed() {
		trendsPage.isLegendForTotalBuildingDisplayed();		
	}
	
	@Test(priority = 5, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendForGridIsDisplayed() {
		trendsPage.isLegendForGridDisplayed();		
	}
	
	@Test(priority = 6, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendForPeakReductionIsDisplayed() {
		trendsPage.isLegendForPeakReductionDisplayed();		
	}
	@Test(priority = 7, groups = {"sanity"}, enabled = true)
	public void VerifyIfTotalBuildingMaxValueIsDisplayed() {
		trendsPage.isTotalBuildingMaxValueDisplayed();		
	}
	@Test(priority = 8, groups = {"sanity"}, enabled = true)
	public void VerifyIfGridMaxValueIsDisplayed() {
		trendsPage.isGridMaxValueDisplayed();		
	}
	@Test(priority = 9, groups = {"sanity"}, enabled = true)
	public void VerifyIfPeakReductionValueIsDisplayed() {
		trendsPage.isPeakReductionValueDisplayed();		
	}
	@Test(priority = 10, groups = {"sanity"}, enabled = true)
	public void VerifyIfSetHomePageLinkIsDisplayed() {
		trendsPage.isSetHomePageLinkDisplayed();		
	}
	@Test(priority = 11, groups = {"sanity"}, enabled = true)
	public void VerifyIfExportDataAsCSVFileIsDisplayed() {
		trendsPage.isExportDataAsCSVFileDisplayed();		
	}
	
	@Test(priority = 12, enabled = true, groups = { "regression" })
	public void testDataPointsOnTrendsPage() throws InterruptedException, ParseException {
		
		assertTrue(trendsPage.getDataPointsFromTrendsPage()
				.equalsIgnoreCase(trendsPage.getGridAndFacilityPeakValuesOnTrendsPageFromRestAPI()));

	}
	@AfterClass
	public void tearDown(){
		driver.quit();
	}
	

}
