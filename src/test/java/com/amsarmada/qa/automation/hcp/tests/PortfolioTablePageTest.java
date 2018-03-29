package com.amsarmada.qa.automation.hcp.tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.io.IOException;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.amsarmada.qa.automation.base.TestBase;
import com.amsarmada.qa.automation.hcp.pages.AllSitesPage;
import com.amsarmada.qa.automation.hcp.pages.HomePage;
import com.amsarmada.qa.automation.hcp.pages.LoginPage;
import com.amsarmada.qa.automation.hcp.pages.PortfolioTablePage;
import com.amsarmada.qa.automation.util.DataFromRestAPI;


/**
 * @author mtulugu
 *
 */

public class PortfolioTablePageTest extends TestBase {
	
	LoginPage loginPage;
	HomePage homePage;
	AllSitesPage allSitesPage;
	PortfolioTablePage portfolioTablePage;
	
	public PortfolioTablePageTest(){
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
	
	/** Some QA folks favor that each test case should be independant of each other. Means, browser should open and close for every testcase. If so, change BeforeClass to BeforeMethod. 
	 */	
	@BeforeMethod
	public void setup(){
		
		launchBrowser();
		loginPage = new LoginPage();
		homePage = loginPage.login(prop.getProperty("email"), prop.getProperty("password"));
		homePage.clickDropDownArrowForAllSites();
		allSitesPage = new AllSitesPage();
		allSitesPage.clickTableLink();
		portfolioTablePage = new PortfolioTablePage();
	}
	
	@Test(priority = 1, groups = {"sanity"}, enabled = true)
	public void VerifyIfRadioButtonToCheckAndUncheckAllSitesIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(portfolioTablePage.isRadioButtonToCheckAndUncheckAllSitesDisplayed());
	}
	
	@Test(priority = 2, groups = {"sanity"}, enabled = true)
	public void VerifyIfAddressLabelIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(portfolioTablePage.isAddressLabelDisplayed());
	}
	
	
	@Test(priority = 3, groups = {"sanity"}, enabled = true)
	public void VerifyIfBatteryCapacityLabelIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(portfolioTablePage.isBatteryCapacityLabelDisplayed());
	}
	
	
	@Test(priority = 4, groups = {"sanity"}, enabled = true)
	public void VerifyIfPeriodLabelIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(portfolioTablePage.isPeriodLabelDisplayed());
	}
	
	
	@Test(priority = 5, groups = {"sanity"}, enabled = true)
	public void VerifyIfAveragePeakLabelIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(portfolioTablePage.isAveragePeakLabelDisplayed());
	}
	
	
	@Test(priority = 6, groups = {"sanity"}, enabled = true)
	public void VerifyIfAverageReductionLabelIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(portfolioTablePage.isAverageReductionLabelDisplayed());
	}
	
	
	@Test(priority = 7, groups = {"sanity"}, enabled = true)
	public void VerifyIfBillLabelIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(portfolioTablePage.isBillLabelDisplayed());
	}
	
	
	@Test(priority = 8, groups = {"sanity"}, enabled = true)
	public void VerifyIfBillSavingsLabelIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(portfolioTablePage.isBillSavingsLabelDisplayed());
	}
	
	
	@Test(priority = 9, groups = {"sanity"}, enabled = true)
	public void VerifyIfTotalSitesCountIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(portfolioTablePage.isTotalSitesCountDisplayed());
	}
	
	
	@Test(priority = 10, groups = {"sanity"}, enabled = true)
	public void VerifyIfTotalBatteryCapacityIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(portfolioTablePage.isTotalBatteryCapacityDisplayed());
	}
	
	
	@Test(priority = 11, groups = {"sanity"}, enabled = true)
	public void VerifyIfTotalBillPeriodIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(portfolioTablePage.isTotalBillPeriodDisplayed());
	}
	
	
	@Test(priority = 12, groups = {"sanity"}, enabled = true)
	public void VerifyIfTotalAveragePeakIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(portfolioTablePage.isTotalAveragePeakDisplayed());
	}
	
	
	@Test(priority = 13, groups = {"sanity"}, enabled = true)
	public void VerifyIfTotalPeakReductionIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(portfolioTablePage.isTotalPeakReductionDisplayed());
	}
	
	
	@Test(priority = 14, groups = {"sanity"}, enabled = true)
	public void VerifyIfTotalBillAmountIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(portfolioTablePage.isTotalBillAmountDisplayed());
	}
	
	@Test(priority = 15, groups = {"sanity"}, enabled = true)
	public void VerifyIfTotalBillSavingsIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(portfolioTablePage.isTotalBillSavingsDisplayed());
	}
	
	@Test(priority = 16, groups = {"sanity"}, enabled = true)
	public void VerifyIfHomePageLinkIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(portfolioTablePage.isHomePageLinkDisplayed());
	}
	
	@Test(priority = 17, groups = {"sanity"}, enabled = true)
	public void VerifyIfExportDataAsCSVLinkIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(portfolioTablePage.isExportDataAsCSVLinkDisplayed());
	}
	
	@Test(priority = 18, groups = {"regression"}, enabled = true)
	public void VerifyDataPointTotalSiteCount() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertEquals(portfolioTablePage.getTotalSiteCountOnPortfolioTablePage().trim(),
				DataFromRestAPI.getTotalOperationalSitesFromRestAPI());
	}
	
	@Test(priority = 19, groups = {"regression"}, enabled = true)
	public void VerifyDataPointTotalBatteryCapacity() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertEquals(portfolioTablePage.getTotalBatteryCapacityOnPortfolioTablePage(),
				DataFromRestAPI.getTotalBatteryCapacityFromRestAPI());
	}
	
	
	@Test(priority = 20, groups = {"regression"}, enabled = true)
	public void VerifyDataPointTotalBillPeriod() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertEquals(portfolioTablePage.getTotalBillPeriodOnPortfolioTablePage(),
				DataFromRestAPI.getBillPeriodRangeForAllOperationalServiceAccountsFromRestAPI());

	}
	
	
	@Test(priority = 21, groups = {"regression"}, enabled = true)
	public void VerifyDataPointTotalPeakAverage() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertEquals(portfolioTablePage.getTotalPeakAverageOnPortfolioTablePage(),
				DataFromRestAPI.getTotalAveragePeakIncurredForAllServiceAccountsFromRestAPI());

	}
	
	
	@Test(priority = 22, groups = {"regression"}, enabled = true)
	public void VerifyDataPointTotalPeakReductionAverage() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertEquals(portfolioTablePage.getTotalPeakReductionAverageOnPortfolioTablePage(),
				DataFromRestAPI.getTotalPeakReductionForAllServiceAccountsFromRestAPI());

	}
	
	
	@Test(priority = 23, groups = {"regression"}, enabled = true)
	public void VerifyDataPointTotalBillAmount() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertEquals((portfolioTablePage.getTotalBillAmountOnPortfolioTablePage().substring(0, portfolioTablePage.getTotalBillAmountOnPortfolioTablePage().indexOf(".")).replace(",", "")),
				DataFromRestAPI.getTotalBillForAllOperationalServiceAccountsFromRestAPI());

	}
	
	
	@Test(priority = 24, groups = {"regression"}, enabled = true)
	public void VerifyDataPointTotalBillSavings() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertEquals((portfolioTablePage.getTotalBillSavingsOnPortfolioTablePage().replace(",", "")),
				DataFromRestAPI.getTotalBillSavingsForAllOperationalServiceAccountsFromRestAPI());

	}
	
	
	@Test(priority = 25, groups = {"regression"}, enabled = true)
	public void VerifyDataPointPercentBillSavings() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertEquals((portfolioTablePage.getPercentBillSavingsOnPortfolioTablePage()),
				DataFromRestAPI.getPercentageBillSavingsForAllOperationalServiceAccountsFromRestAPI());
	}
	
	@AfterMethod
	public void tearDown(ITestResult result) throws IOException {
		takeScreenshotOnTestFailure(result);
		driver.quit();	
	}
	

}
