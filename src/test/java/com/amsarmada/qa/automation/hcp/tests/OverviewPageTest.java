package com.amsarmada.qa.automation.hcp.tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotSame;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.amsarmada.qa.automation.base.TestBase;
import com.amsarmada.qa.automation.hcp.pages.HomePage;
import com.amsarmada.qa.automation.hcp.pages.LoginPage;
import com.amsarmada.qa.automation.hcp.pages.OverviewPage;
import com.amsarmada.qa.automation.util.DataFromRestAPI;

public class OverviewPageTest extends TestBase{
	
	LoginPage loginPage;
	HomePage homePage;
	OverviewPage overviewPage;
	
	public OverviewPageTest(){
		super();
	}
	
	@BeforeClass
	public void setup(){
		
		launchBrowser();
		loginPage = new LoginPage();
		homePage = loginPage.login(prop.getProperty("email"), prop.getProperty("password"));	
		homePage.clickOverviewPageLink();
		overviewPage = new OverviewPage();
	}
	
	@Test(priority = 1, groups = {"sanity"}, enabled = false)
	public void VerifyOverviewPageLinkIsHighlighted(){
		assertTrue(overviewPage.isOverviewPageLinkHighlighted());
	}
	
	@Test(priority = 2, groups = {"sanity"}, enabled = false)
	public void VerifySiteAddressIsDisplayed(){
		assertTrue(overviewPage.isSiteAddressDisplayed());
	}
	
	@Test(priority = 3, groups = {"sanity"}, enabled = false)
	public void VerifyOperationalDateIsDisplayed(){
		assertTrue(overviewPage.isOperationalDateDisplayed());		
	}
	
	@Test(priority = 4, groups = {"sanity"}, enabled = false)
	public void VerifyCurrentStatusImageIsDisplayed(){
		assertTrue(overviewPage.isCurrentStatusImageDisplayed());
	}
	
	@Test(priority = 5, groups = {"sanity"}, enabled = false)
	public void VerifyAntsFlowFromGridIsDisplayed(){
		assertTrue(overviewPage.isAntsFlowFromGridDisplayed());
	}
	
	@Test(priority = 6, groups = {"sanity"}, enabled = false)
	public void VerifyAntsFlowFromBatteryIsDisplayed(){
		assertTrue(overviewPage.isAntsFlowFromBatteryDisplayed());
	}
	
	@Test(priority = 7, groups = {"sanity"}, enabled = false)
	public void VerifyAntsFlowFromOnsiteGenIsDisplayed(){
		//TODO: Enhance to ignore for 20Pac and include for RP5
		assertFalse(overviewPage.isAntsFlowFromOnsiteGenDisplayed());
	}
	@Test(priority = 8, groups = {"sanity"}, enabled = false)
	public void VerifyBuildingImageIsDisplayed(){
		assertTrue(overviewPage.isBuildingImageDisplayed());
	}
	@Test(priority = 9, groups = {"sanity"}, enabled = false)
	public void VerifyImageLinkToRealTimeDataPageIsDisplayed(){
		assertTrue(overviewPage.isImageLinkToRealTimeDataPageDisplayed());
	}
	@Test(priority = 10, groups = {"sanity"}, enabled = false)
	public void VerifyImageLinkToTrendsPageIsDisplayed(){
		assertTrue(overviewPage.isImageLinkToTrendsPageDisplayed());
	}

	@Test(priority = 11, groups = {"sanity"}, enabled = false)
	public void VerifyImageLinkToEnergyPageIsDisplayed(){
		assertTrue(overviewPage.isImageLinkToEnergyPageDisplayed());
	}
	@Test(priority = 12, groups = {"sanity"}, enabled = false)
	public void VerifyDropDownLinkForSiteSelectionIsDisplayed(){
		assertTrue(overviewPage.isDropDownLinkForSiteSelectionDisplayed());
	}
	@Test(priority = 13, groups = {"sanity"}, enabled = false)
	public void VerifyCompanyTitleIsDisplayed(){
		assertTrue(overviewPage.isCompanyTitleDisplayed());
	}
	@Test(priority = 14, groups = {"sanity"}, enabled = false)
	public void VerifyDropDownLinkForSettingsIsDisplayed(){
		assertTrue(overviewPage.isDropDownLinkForSettingsDisplayed());
	}
	
	@Test(priority = 15, groups = {"sanity"}, enabled = false)
	public void VerifyDropDownLinkForBillSavingsIsDisplayed(){
		assertTrue(overviewPage.isDropDownLinkForBillSavingsDisplayed());
}

	@Test(priority = 16, groups = {"sanity"}, enabled = true)
	public void VerifyOperationalServiceAddressDataValidation(){
		assertEquals(overviewPage.getOperationalServiceAddressDataPoint(), DataFromRestAPI.getOperationalServiceAddress());
	}
	
	@Test(priority = 17, groups = {"sanity"}, enabled = true)
	public void VerifyOperationalDateDataValidation(){
		assertEquals(overviewPage.getOperationalDateDataPoint(), DataFromRestAPI.getOperationalDate());
	}

	@Test(priority = 18, groups = {"sanity"}, enabled = true)
	public void VerifyMonthlyBillSavingsDataValidation(){
		assertEquals(overviewPage.getBillSavingsDataPoint(), DataFromRestAPI.getMonthlyBillSavings());
	}
	
	@Test(priority = 19, groups = {"sanity"}, enabled = true)
	public void VerifyPeakReductionDataValidation(){
		assertEquals(overviewPage.getPeakReductionKWDataPoint(), DataFromRestAPI.getMonthlyPeakReduction());
	}
	
	@Test(priority = 20, groups = {"sanity"}, enabled = true)
	public void VerifyPeakIncurredDataValidation(){
		assertEquals(overviewPage.getPeakIncurredKWDataPoint(), DataFromRestAPI.getMonthlyPeakIncurred());
	}
	
	@Test(priority = 21, groups = {"sanity"}, enabled = true)
	public void VerifyBatteryCapacityDataValidation(){
		assertEquals(overviewPage.getBatteryCapacityDataPoint(), DataFromRestAPI.getBatteryCapacity());
	}
	
	@Test(priority = 22, groups = {"sanity"}, enabled = true)
	public void VerifySelectingDifferentBillingMonth() throws InterruptedException{
		String currentBillMonth = overviewPage.getBillMonthDataPoint();
		overviewPage.selectDifferentBillingMonth();
		String previousBillMonth = overviewPage.getBillMonthDataPoint();
		assertNotSame(currentBillMonth, previousBillMonth);		
	}
	
	@AfterClass
	public void tearDown(){
		driver.quit();
	}
	

}
