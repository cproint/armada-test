package com.amsarmada.qa.automation.hcp.tests;

import static org.testng.Assert.assertTrue;

import java.io.IOException;
import java.text.ParseException;

import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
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
		homePage.clickTrendsPageLink();
		trendsPage = new TrendsPage();
	}
	
	@Test(priority = 1, groups = {"sanity"}, enabled = true)
	public void VerifyIfTrendsChartTitleIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		trendsPage.isTrendsChartTitleDisplayed();		
	}
	
	@Test(priority = 2, groups = {"sanity"}, enabled = true)
	public void VerifyIfDropDownFilterByDateRangeIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		trendsPage.isDropDownFilterByDateRangeDisplayed();		
	}
	
	@Test(priority = 3, groups = {"sanity"}, enabled = true)
	public void VerifyIfDateRangeIsDisplayed() throws InterruptedException {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		trendsPage.isDateRangeDispayed();		
	}
	
	@Test(priority = 4, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendForTotalBuildingIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		trendsPage.isLegendForTotalBuildingDisplayed();		
	}
	
	@Test(priority = 5, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendForGridIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		trendsPage.isLegendForGridDisplayed();		
	}
	
	@Test(priority = 6, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendForPeakReductionIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		trendsPage.isLegendForPeakReductionDisplayed();		
	}
	@Test(priority = 7, groups = {"sanity"}, enabled = true)
	public void VerifyIfTotalBuildingMaxValueIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		trendsPage.isTotalBuildingMaxValueDisplayed();		
	}
	@Test(priority = 8, groups = {"sanity"}, enabled = true)
	public void VerifyIfGridMaxValueIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		trendsPage.isGridMaxValueDisplayed();		
	}
	@Test(priority = 9, groups = {"sanity"}, enabled = true)
	public void VerifyIfPeakReductionValueIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		trendsPage.isPeakReductionValueDisplayed();		
	}
	@Test(priority = 10, groups = {"sanity"}, enabled = true)
	public void VerifyIfSetHomePageLinkIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		trendsPage.isSetHomePageLinkDisplayed();		
	}
	@Test(priority = 11, groups = {"sanity"}, enabled = true)
	public void VerifyIfExportDataAsCSVFileIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		trendsPage.isExportDataAsCSVFileDisplayed();		
	}
	
	@Test(priority = 12, enabled = true, groups = { "regression" })
	public void testDataPointsOnTrendsPage() throws InterruptedException, ParseException {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(trendsPage.getDataPointsFromTrendsPage()
				.equalsIgnoreCase(trendsPage.getGridAndFacilityPeakValuesOnTrendsPageFromRestAPI()));

	}

	@AfterMethod
	public void tearDown(ITestResult result) throws IOException {
		takeScreenshotOnTestFailure(result);
		driver.quit();	
	}
	
	

}
