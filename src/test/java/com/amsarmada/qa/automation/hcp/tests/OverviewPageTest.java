package com.amsarmada.qa.automation.hcp.tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotSame;
import static org.testng.Assert.assertTrue;

import java.io.IOException;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.amsarmada.qa.automation.base.TestBase;
import com.amsarmada.qa.automation.hcp.pages.HomePage;
import com.amsarmada.qa.automation.hcp.pages.LoginPage;
import com.amsarmada.qa.automation.hcp.pages.OverviewPage;
import com.amsarmada.qa.automation.util.DataFromRestAPI;
/**
 * @author mtulugu
 *
 */
public class OverviewPageTest extends TestBase{
	
	LoginPage loginPage;
	HomePage homePage;
	OverviewPage overviewPage;
	
	public OverviewPageTest(){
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
		homePage.clickOverviewPageLink();
		overviewPage = new OverviewPage();
	}
	
	@Test(priority = 1, groups = {"sanity"}, enabled = true)
	public void VerifyOverviewPageLinkIsHighlighted(){
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(overviewPage.isOverviewPageLinkHighlighted());
	}
	
	@Test(priority = 2, groups = {"sanity"}, enabled = true)
	public void VerifySiteAddressIsDisplayed(){
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(overviewPage.isSiteAddressDisplayed());
	}
	
	@Test(priority = 3, groups = {"sanity"}, enabled = true)
	public void VerifyOperationalDateIsDisplayed(){
		extentTest = extent.startTest(this.getClass().getEnclosingMethod().getName());

		assertTrue(overviewPage.isOperationalDateDisplayed());		
	}
	
	@Test(priority = 4, groups = {"sanity"}, enabled = true)
	public void VerifyCurrentStatusImageIsDisplayed(){
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(overviewPage.isCurrentStatusImageDisplayed());
	}
	
	@Test(priority = 5, groups = {"sanity"}, enabled = true)
	public void VerifyAntsFlowFromGridIsDisplayed(){
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(overviewPage.isAntsFlowFromGridDisplayed());
	}
	
	@Test(priority = 6, groups = {"sanity"}, enabled = true)
	public void VerifyAntsFlowFromBatteryIsDisplayed(){
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(overviewPage.isAntsFlowFromBatteryDisplayed());
	}
	
	@Test(priority = 7, groups = {"sanity"}, enabled = true)
	public void VerifyAntsFlowFromOnsiteGenIsDisplayed(){
		//TODO: Enhance to ignore for 20Pac and include for RP5
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertFalse(overviewPage.isAntsFlowFromOnsiteGenDisplayed());
	}
	@Test(priority = 8, groups = {"sanity"}, enabled = true)
	public void VerifyBuildingImageIsDisplayed(){
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(overviewPage.isBuildingImageDisplayed());
	}
	@Test(priority = 9, groups = {"sanity"}, enabled = true)
	public void VerifyImageLinkToRealTimeDataPageIsDisplayed(){
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(overviewPage.isImageLinkToRealTimeDataPageDisplayed());
	}
	@Test(priority = 10, groups = {"sanity"}, enabled = true)
	public void VerifyImageLinkToTrendsPageIsDisplayed(){
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(overviewPage.isImageLinkToTrendsPageDisplayed());
	}

	@Test(priority = 11, groups = {"sanity"}, enabled = true)
	public void VerifyImageLinkToEnergyPageIsDisplayed(){
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(overviewPage.isImageLinkToEnergyPageDisplayed());
	}
	@Test(priority = 12, groups = {"sanity"}, enabled = true)
	public void VerifyDropDownLinkForSiteSelectionIsDisplayed(){
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(overviewPage.isDropDownLinkForSiteSelectionDisplayed());
	}
	@Test(priority = 13, groups = {"sanity"}, enabled = true)
	public void VerifyCompanyTitleIsDisplayed(){
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(overviewPage.isCompanyTitleDisplayed());
	}
	@Test(priority = 14, groups = {"sanity"}, enabled = true)
	public void VerifyDropDownLinkForSettingsIsDisplayed(){
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(overviewPage.isDropDownLinkForSettingsDisplayed());
	}
	
	@Test(priority = 15, groups = {"sanity"}, enabled = true)
	public void VerifyDropDownLinkForBillSavingsIsDisplayed(){
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(overviewPage.isDropDownLinkForBillSavingsDisplayed());
}

	@Test(priority = 16, groups = {"sanity"}, enabled = true)
	public void VerifyOperationalServiceAddressDataValidation(){
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertEquals(overviewPage.getOperationalServiceAddressDataPoint(), DataFromRestAPI.getOperationalServiceAddress());
	}
	
	@Test(priority = 17, groups = {"sanity"}, enabled = true)
	public void VerifyOperationalDateDataValidation(){
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
assertEquals(overviewPage.getOperationalDateDataPoint(), DataFromRestAPI.getOperationalDate());
	}

	@Test(priority = 18, groups = {"sanity"}, enabled = true)
	public void VerifyMonthlyBillSavingsDataValidation(){
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertEquals(overviewPage.getBillSavingsDataPoint(), DataFromRestAPI.getMonthlyBillSavings());
	}
	
	@Test(priority = 19, groups = {"sanity"}, enabled = true)
	public void VerifyPeakReductionDataValidation(){
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertEquals(overviewPage.getPeakReductionKWDataPoint(), DataFromRestAPI.getMonthlyPeakReduction());
	}
	
	@Test(priority = 20, groups = {"sanity"}, enabled = true)
	public void VerifyPeakIncurredDataValidation(){
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertEquals(overviewPage.getPeakIncurredKWDataPoint(), DataFromRestAPI.getMonthlyPeakIncurred());
	}
	
	@Test(priority = 21, groups = {"sanity"}, enabled = true)
	public void VerifyBatteryCapacityDataValidation(){
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertEquals(overviewPage.getBatteryCapacityDataPoint(), DataFromRestAPI.getBatteryCapacity());
	}
	
	@Test(priority = 22, groups = {"sanity"}, enabled = true)
	public void VerifySelectingDifferentBillingMonth() throws InterruptedException{
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		String currentBillMonth = overviewPage.getBillMonthDataPoint();
		overviewPage.selectDifferentBillingMonth();
		String previousBillMonth = overviewPage.getBillMonthDataPoint();
		assertNotSame(currentBillMonth, previousBillMonth);		
	}
	
	@AfterMethod
	public void tearDown(ITestResult result) throws IOException {
		takeScreenshotOnTestFailure(result);
		driver.quit();
	}
	

}
