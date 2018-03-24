package com.amsarmada.qa.automation.hcp.tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.amsarmada.qa.automation.base.TestBase;
import com.amsarmada.qa.automation.hcp.pages.HomePage;
import com.amsarmada.qa.automation.hcp.pages.LoginPage;
import com.amsarmada.qa.automation.hcp.pages.AllSitesPage;
import com.amsarmada.qa.automation.hcp.pages.MapPage;
import com.amsarmada.qa.automation.util.DataFromRestAPI;


/**
 * @author mtulugu
 *
 */

public class MapPageTest extends TestBase {
	
	LoginPage loginPage;
	HomePage homePage;
	AllSitesPage allSitesPage;
	MapPage mapPage;
	
	public MapPageTest(){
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
		allSitesPage.clickMapLink();
		mapPage = new MapPage();
	}
	
	@Test(priority = 1, groups = {"sanity"}, enabled = true)
	public void VerifyIfMapWithSitesIsDisplayed(){
		assertTrue(mapPage.isMapWithOperationalSitesDisplayed());
	}
	
	@Test(priority = 2, groups = {"sanity"}, enabled = true)
	public void VerifyIfZoomOutButtonIsDisplayed(){
		assertTrue(mapPage.isZoomOutButtonDisplayed());
	}
	@Test(priority = 3, groups = {"sanity"}, enabled = true)
	public void VerifyIfZoomInButtonIsDisplayed(){
		assertTrue(mapPage.isZoomInButtonDisplayed());
	}
	@Test(priority = 4, groups = {"sanity"}, enabled = true)
	public void VerifyIfAddressLabelIsDisplayed(){
		assertTrue(mapPage.isAddressLabelDisplayed());
	}
	@Test(priority = 5, groups = {"sanity"}, enabled = true)
	public void VerifyIfBatteryCapacityLabelIsDisplayed(){
		assertTrue(mapPage.isBatteryCapacityLabelDisplayed());
	}
	@Test(priority = 6, groups = {"sanity"}, enabled = true)
	public void VerifyIfPeriodLabelIsDisplayed(){
		assertTrue(mapPage.isPeriodLabelDisplayed());
	}
	@Test(priority = 7, groups = {"sanity"}, enabled = true)
	public void VerifyIfAveragePeakLabelIsDisplayed(){
		assertTrue(mapPage.isAveragePeakLabelDisplayed());
	}
	@Test(priority = 8, groups = {"sanity"}, enabled = true)
	public void VerifyIfAverageReductionLabelIsDisplayed(){
		assertTrue(mapPage.isAverageReductionLabelDisplayed());
	}
	@Test(priority = 9, groups = {"sanity"}, enabled = true)
	public void VerifyIfBillLabelIsDisplayed(){
		assertTrue(mapPage.isBillLabelDisplayed());
	}
	@Test(priority = 10, groups = {"sanity"}, enabled = true)
	public void VerifyIfBillSavingsLabelIsDisplayed(){
		assertTrue(mapPage.isBillSavingsLabelDisplayed());
	}
	@Test(priority = 11, groups = {"sanity"}, enabled = true)
	public void VerifyIfTotalSitesCountIsDisplayed(){
		assertTrue(mapPage.isTotalSitesCountDisplayed());
	}
	@Test(priority = 12, groups = {"sanity"}, enabled = true)
	public void VerifyIfTotalBatteryCapacityIsDisplayed(){
		assertTrue(mapPage.isTotalBatteryCapacityDisplayed());
	}
	@Test(priority = 13, groups = {"sanity"}, enabled = true)
	public void VerifyIfTotalBillPeriodIsDisplayed(){
		assertTrue(mapPage.isTotalBillPeriodDisplayed());
	}
	@Test(priority = 14, groups = {"sanity"}, enabled = true)
	public void VerifyIfTotalAveragePeakIsDisplayed(){
		assertTrue(mapPage.isTotalAveragePeakDisplayed());
	}
	@Test(priority = 15, groups = {"sanity"}, enabled = true)
	public void VerifyIfTotalPeakReductionIsDisplayed(){
		assertTrue(mapPage.isTotalPeakReductionDisplayed());
	}
	@Test(priority = 16, groups = {"sanity"}, enabled = true)
	public void VerifyIfTotalBillAmountIsDisplayed(){
		assertTrue(mapPage.isTotalBillAmountDisplayed());
	}
	@Test(priority = 17, groups = {"sanity"}, enabled = true)
	public void VerifyIfTotalBillSavingsIsDisplayed(){
		assertTrue(mapPage.isTotalBillSavingsDisplayed());
	}
	@Test(priority = 18, groups = {"sanity"}, enabled = true)
	public void VerifyIfHomePageLinkIsDisplayed(){
		assertTrue(mapPage.isHomePageLinkDisplayed());
	}
	
	@Test(priority = 19, enabled = true, groups = { "regression" })
	public void testDataPointTotalOperationalSites() throws Exception {
		assertEquals(mapPage.getTotalSiteCountOnMapPage(),
				DataFromRestAPI.getTotalOperationalSitesFromRestAPI());
	}
	
	@Test(priority = 20, enabled = true, groups = { "regression" })
	public void testDataPointTotalBatteryCapacity() throws Exception {
		assertEquals(mapPage.getTotalBatteryCapacityOnMapPage(),
				DataFromRestAPI.getTotalBatteryCapacityFromRestAPI());
	}
	
	@Test(priority = 21, enabled = true, groups = { "regression" })
	public void testDataPointTotalBillPeriodRange() throws Exception {		
		assertEquals(mapPage.getTotalBillPeriodRangeOnMapPage(),
				DataFromRestAPI.getBillPeriodRangeForAllOperationalServiceAccountsFromRestAPI());	
	}
	
	@Test(priority = 22, enabled = true, groups = { "regression" })
	public void testDataPointTotalPeakAverage() throws Exception {
		assertEquals(mapPage.getTotalPeakAverageOnMapPage(),
				DataFromRestAPI.getTotalAveragePeakIncurredForAllServiceAccountsFromRestAPI());	
	}
	
	@Test(priority = 23, enabled = true, groups = { "regression" })
	public void testDataPointTotalPeakReductionAverage() throws Exception {
		assertEquals(mapPage.getTotalPeakReductionAverageOnMapPage(),
				DataFromRestAPI.getTotalPeakReductionForAllServiceAccountsFromRestAPI());
	}
	
	@Test(priority = 24, enabled = true, groups = { "regression" })
	public void testDataPointTotalBillAmount() throws Exception {
		assertEquals((mapPage.getTotalBillAmountOnMapPage().substring(0, mapPage.getTotalBillAmountOnMapPage().indexOf(".")).replace(",", "")),
				DataFromRestAPI.getTotalBillForAllOperationalServiceAccountsFromRestAPI());
	}
	
	@Test(priority = 25, enabled = true, groups = { "regression" })
	public void testDataPointTotalBillSavings() throws Exception {
		assertEquals((mapPage.getTotalBillSavingsOnMapPage().replace(",", "")),
				DataFromRestAPI.getTotalBillSavingsForAllOperationalServiceAccountsFromRestAPI());
	}
	
	@Test(priority = 26, enabled = true, groups = { "regression" })
	public void testDataPointPercentBillSavings() throws Exception {
		assertEquals(mapPage.getPercentBillSavingsOnMapPage(),
				DataFromRestAPI.getPercentageBillSavingsForAllOperationalServiceAccountsFromRestAPI());
	}

	
	@AfterClass
	public void tearDown(){
		driver.quit();
	}
	

}
