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
	
	/** Some QA folks favor that each test case should be independant of each other. Means, browser should open and close for every testcase. If so, change BeforeClass to BeforeMethod. 
	 */	
	@BeforeClass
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
	public void VerifyIfRadioButtonToCheckAndUncheckAllSitesIsDisplayed(){
		assertTrue(portfolioTablePage.isRadioButtonToCheckAndUncheckAllSitesDisplayed());
	}
	
	@Test(priority = 2, groups = {"sanity"}, enabled = true)
	public void VerifyIfAddressLabelIsDisplayed(){
		assertTrue(portfolioTablePage.isAddressLabelDisplayed());
	}
	
	
	@Test(priority = 3, groups = {"sanity"}, enabled = true)
	public void VerifyIfBatteryCapacityLabelIsDisplayed(){
		assertTrue(portfolioTablePage.isBatteryCapacityLabelDisplayed());
	}
	
	
	@Test(priority = 4, groups = {"sanity"}, enabled = true)
	public void VerifyIfPeriodLabelIsDisplayed(){
		assertTrue(portfolioTablePage.isPeriodLabelDisplayed());
	}
	
	
	@Test(priority = 5, groups = {"sanity"}, enabled = true)
	public void VerifyIfAveragePeakLabelIsDisplayed(){
		assertTrue(portfolioTablePage.isAveragePeakLabelDisplayed());
	}
	
	
	@Test(priority = 6, groups = {"sanity"}, enabled = true)
	public void VerifyIfAverageReductionLabelIsDisplayed(){
		assertTrue(portfolioTablePage.isAverageReductionLabelDisplayed());
	}
	
	
	@Test(priority = 7, groups = {"sanity"}, enabled = true)
	public void VerifyIfBillLabelIsDisplayed(){
		assertTrue(portfolioTablePage.isBillLabelDisplayed());
	}
	
	
	@Test(priority = 8, groups = {"sanity"}, enabled = true)
	public void VerifyIfBillSavingsLabelIsDisplayed(){
		assertTrue(portfolioTablePage.isBillSavingsLabelDisplayed());
	}
	
	
	@Test(priority = 9, groups = {"sanity"}, enabled = true)
	public void VerifyIfTotalSitesCountIsDisplayed(){
		assertTrue(portfolioTablePage.isTotalSitesCountDisplayed());
	}
	
	
	@Test(priority = 10, groups = {"sanity"}, enabled = true)
	public void VerifyIfTotalBatteryCapacityIsDisplayed(){
		assertTrue(portfolioTablePage.isTotalBatteryCapacityDisplayed());
	}
	
	
	@Test(priority = 11, groups = {"sanity"}, enabled = true)
	public void VerifyIfTotalBillPeriodIsDisplayed(){
		assertTrue(portfolioTablePage.isTotalBillPeriodDisplayed());
	}
	
	
	@Test(priority = 12, groups = {"sanity"}, enabled = true)
	public void VerifyIfTotalAveragePeakIsDisplayed(){
		assertTrue(portfolioTablePage.isTotalAveragePeakDisplayed());
	}
	
	
	@Test(priority = 13, groups = {"sanity"}, enabled = true)
	public void VerifyIfTotalPeakReductionIsDisplayed(){
		assertTrue(portfolioTablePage.isTotalPeakReductionDisplayed());
	}
	
	
	@Test(priority = 14, groups = {"sanity"}, enabled = true)
	public void VerifyIfTotalBillAmountIsDisplayed(){
		assertTrue(portfolioTablePage.isTotalBillAmountDisplayed());
	}
	
	@Test(priority = 15, groups = {"sanity"}, enabled = true)
	public void VerifyIfTotalBillSavingsIsDisplayed(){
		assertTrue(portfolioTablePage.isTotalBillSavingsDisplayed());
	}
	
	@Test(priority = 16, groups = {"sanity"}, enabled = true)
	public void VerifyIfHomePageLinkIsDisplayed(){
		assertTrue(portfolioTablePage.isHomePageLinkDisplayed());
	}
	
	@Test(priority = 17, groups = {"sanity"}, enabled = true)
	public void VerifyIfExportDataAsCSVLinkIsDisplayed(){
		assertTrue(portfolioTablePage.isExportDataAsCSVLinkDisplayed());
	}
	
	@Test(priority = 18, groups = {"regression"}, enabled = true)
	public void VerifyDataPointTotalSiteCount(){
		assertEquals(portfolioTablePage.getTotalSiteCountOnPortfolioTablePage().trim(),
				DataFromRestAPI.getTotalOperationalSitesFromRestAPI());
	}
	
	@Test(priority = 19, groups = {"regression"}, enabled = true)
	public void VerifyDataPointTotalBatteryCapacity(){
		assertEquals(portfolioTablePage.getTotalBatteryCapacityOnPortfolioTablePage(),
				DataFromRestAPI.getTotalBatteryCapacityFromRestAPI());
	}
	
	
	@Test(priority = 20, groups = {"regression"}, enabled = true)
	public void VerifyDataPointTotalBillPeriod(){
		assertEquals(portfolioTablePage.getTotalBillPeriodOnPortfolioTablePage(),
				DataFromRestAPI.getBillPeriodRangeForAllOperationalServiceAccountsFromRestAPI());

	}
	
	
	@Test(priority = 21, groups = {"regression"}, enabled = true)
	public void VerifyDataPointTotalPeakAverage(){
		assertEquals(portfolioTablePage.getTotalPeakAverageOnPortfolioTablePage(),
				DataFromRestAPI.getTotalAveragePeakIncurredForAllServiceAccountsFromRestAPI());

	}
	
	
	@Test(priority = 22, groups = {"regression"}, enabled = true)
	public void VerifyDataPointTotalPeakReductionAverage(){
		assertEquals(portfolioTablePage.getTotalPeakReductionAverageOnPortfolioTablePage(),
				DataFromRestAPI.getTotalPeakReductionForAllServiceAccountsFromRestAPI());

	}
	
	
	@Test(priority = 23, groups = {"regression"}, enabled = true)
	public void VerifyDataPointTotalBillAmount(){
		assertEquals((portfolioTablePage.getTotalBillAmountOnPortfolioTablePage().substring(0, portfolioTablePage.getTotalBillAmountOnPortfolioTablePage().indexOf(".")).replace(",", "")),
				DataFromRestAPI.getTotalBillForAllOperationalServiceAccountsFromRestAPI());

	}
	
	
	@Test(priority = 24, groups = {"regression"}, enabled = true)
	public void VerifyDataPointTotalBillSavings(){
		assertEquals((portfolioTablePage.getTotalBillSavingsOnPortfolioTablePage().replace(",", "")),
				DataFromRestAPI.getTotalBillSavingsForAllOperationalServiceAccountsFromRestAPI());

	}
	
	
	@Test(priority = 25, groups = {"regression"}, enabled = true)
	public void VerifyDataPointPercentBillSavings(){
		assertEquals((portfolioTablePage.getPercentBillSavingsOnPortfolioTablePage()),
				DataFromRestAPI.getPercentageBillSavingsForAllOperationalServiceAccountsFromRestAPI());
	}
	
	@AfterClass
	public void tearDown(){
		driver.quit();
	}
	

}
