package com.amsarmada.qa.automation.hcp.tests;


import static org.testng.Assert.assertTrue;

import java.io.IOException;
import java.text.ParseException;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.amsarmada.qa.automation.base.TestBase;
import com.amsarmada.qa.automation.hcp.pages.HomePage;
import com.amsarmada.qa.automation.hcp.pages.LoginPage;
import com.amsarmada.qa.automation.hcp.pages.RealTimeBatteryChargePage;
/**
 * @author mtulugu
 *
 */
public class RealTimeBatteryChargePageTest extends TestBase{
	
	LoginPage loginPage;
	HomePage homePage;
	RealTimeBatteryChargePage realTimeBatteryChargePage;
	
	public RealTimeBatteryChargePageTest(){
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
		homePage.clickRealTimeDataPageLink();
		realTimeBatteryChargePage = new RealTimeBatteryChargePage();
		realTimeBatteryChargePage.selectBatteryChargeDropDownMenuItem();
	}
	
	@Test(priority = 1, groups = {"sanity"}, enabled = true)
	public void VerifyIfBatteryChargeChartMenuItemIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		realTimeBatteryChargePage.isBatteryChargeDropDownMenuItemPresent();		
	}
	
	@Test(priority = 2, groups = {"sanity"}, enabled = true)
	public void VerifyIfMarketPriceDropDownMenuItemIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		realTimeBatteryChargePage.isMarketPriceDropDownMenuItemPresent();		
	}
	
	@Test(priority = 3, groups = {"sanity"}, enabled = true)
	public void VerifyIfCAISOCarbonIntensityMenuItemIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		realTimeBatteryChargePage.isCAISOCarbonIntensityMenuItemLinkPresent();		
	}
	
	@Test(priority = 4, groups = {"sanity"}, enabled = true)
	public void VerifyIfEnergyUsageTitleTextIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());	
		realTimeBatteryChargePage.isEnergyUsageTitleTextDisplayed();		
	}
		
	@Test(priority = 5, groups = {"sanity"}, enabled = true)
	public void VerifyIfBatteryChargeTitleTextIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		realTimeBatteryChargePage.isBatteryChargeTitleTextDisplayed();		
	}
	
	@Test(priority = 6, groups = {"sanity"}, enabled = true)
	public void VerifyIfDropDownFilterByDateRangeIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		realTimeBatteryChargePage.isDropDownFilterByDateRangeDisplayed();		
	}
		
	@Test(priority = 7, groups = {"sanity"}, enabled = true)
	public void VerifyIfLeftArrowZoomerOutIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		realTimeBatteryChargePage.isLeftArrowZoomerOutDisplayed();		
	}
	
	@Test(priority = 8, groups = {"sanity"}, enabled = true)
	public void VerifyIfMinusZoomerIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		realTimeBatteryChargePage.isMinusZoomerDisplayed();		
	}
	
	@Test(priority = 9, groups = {"sanity"}, enabled = true)
	public void VerifyIfLeftArrowZoomerInIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		realTimeBatteryChargePage.isLeftArrowZoomerInDisplayed();		
	}
	
	@Test(priority = 10, groups = {"sanity"}, enabled = true)
	public void VerifyIfPlusZoomerIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		realTimeBatteryChargePage.isPlusZoomerDisplayed();		
	}
	
	@Test(priority = 11, groups = {"sanity"}, enabled = true)
	public void VerifyIfDateRangeIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		realTimeBatteryChargePage.isDateRangeDisplayed();		
	}
	
	@Test(priority = 12, groups = {"sanity"}, enabled = true)
	public void VerifyIfTimeIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		realTimeBatteryChargePage.isTimeDisplayed();		
	}
	
	@Test(priority = 13, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendGridIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		realTimeBatteryChargePage.isLegendGridDisplayed();		
	}
	
	@Test(priority = 14, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendTotalBuildingIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		realTimeBatteryChargePage.isLegendTotalBuildingDisplayed();		
	}
	
	@Test(priority = 15, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendBatteryIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		realTimeBatteryChargePage.isLegendBatteryDisplayed();		
	}
	
	@Test(priority = 16, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendBatteryChargingLevelIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		realTimeBatteryChargePage.isLegendBatteryChargingLevelDisplayed();		
	}
	

	@Test(priority = 17, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendGridValueIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		realTimeBatteryChargePage.isLegendGridValueDisplayed();		
	}

	@Test(priority = 18, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendTotalBuildingValueIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		realTimeBatteryChargePage.isLegendTotalBuildingValueDisplayed();		
	}

	@Test(priority = 19, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendBatteryValueIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		realTimeBatteryChargePage.isLegendBatteryValueDisplayed();		
	}

	@Test(priority = 20, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendBatteryChargingLevelPercentageIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		realTimeBatteryChargePage.isLegendBatteryChargingLevelPercentageDisplayed();		
	}

	@Test(priority = 21, groups = {"sanity"}, enabled = true)
	public void VerifyIfEnergyUsageChartIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		realTimeBatteryChargePage.isEnergyUsageChartDisplayed();		
	}

	@Test(priority = 22, groups = {"sanity"}, enabled = true)
	public void VerifyIfBatteryChargeChartIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		realTimeBatteryChargePage.isBatteryChargeChartDisplayed();		
	}

	@Test(priority = 23, groups = {"sanity"}, enabled = true)
	public void VerifyIfEnergyUsageChartTitleIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		realTimeBatteryChargePage.isEnergyUsageChartTitleDisplayed();		
	}

	@Test(priority = 24, groups = {"sanity"}, enabled = true)
	public void VerifyIfBatteryChargeChartTitleIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		realTimeBatteryChargePage.isBatteryChargeChartTitleDisplayed();		
	}

	@Test(priority = 25, groups = {"sanity"}, enabled = true)
	public void VerifyIfSetHomePageLinkIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		realTimeBatteryChargePage.isSetHomePageLinkDisplayed();		
	}

	@Test(priority = 26, groups = {"sanity"}, enabled = true)
	public void VerifyIfExportDataAsCSVFileLinkIsDisplayed() throws InterruptedException {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		realTimeBatteryChargePage.isExportDataAsCSVFileLinkDisplayed();	
	}

	@Test(priority = 27, groups = {"sanity"}, enabled = true)
	public void VerifyDataPointsOnBatteryChargePage() throws InterruptedException, ParseException {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(realTimeBatteryChargePage.getDataPointsGridValueBatteryValueAndBatteryChargingLevelPercentagefromBatteryChargePage()
			.equalsIgnoreCase(realTimeBatteryChargePage.getBatteryChargeValuesFromEndPoint()));
	}

	@AfterMethod
	public void tearDown(ITestResult result) throws IOException {
		takeScreenshotOnTestFailure(result);
		driver.quit();
	}
	

}
