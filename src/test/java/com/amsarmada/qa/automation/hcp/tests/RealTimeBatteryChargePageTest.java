package com.amsarmada.qa.automation.hcp.tests;


import static org.testng.Assert.assertTrue;

import java.text.ParseException;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.amsarmada.qa.automation.base.TestBase;
import com.amsarmada.qa.automation.hcp.pages.HomePage;
import com.amsarmada.qa.automation.hcp.pages.LoginPage;
import com.amsarmada.qa.automation.hcp.pages.RealTimeBatteryChargePage;

public class RealTimeBatteryChargePageTest extends TestBase{
	
	LoginPage loginPage;
	HomePage homePage;
	RealTimeBatteryChargePage realTimeBatteryChargePage;
	
	public RealTimeBatteryChargePageTest(){
		super();
	}
	
	@BeforeClass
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
	realTimeBatteryChargePage.isBatteryChargeDropDownMenuItemPresent();		
	}
	
	@Test(priority = 2, groups = {"sanity"}, enabled = true)
	public void VerifyIfMarketPriceDropDownMenuItemIsDisplayed() {
	realTimeBatteryChargePage.isMarketPriceDropDownMenuItemPresent();		
	}
	
	@Test(priority = 3, groups = {"sanity"}, enabled = true)
	public void VerifyIfCAISOCarbonIntensityMenuItemIsDisplayed() {
	realTimeBatteryChargePage.isCAISOCarbonIntensityMenuItemLinkPresent();		
	}
	
	@Test(priority = 4, groups = {"sanity"}, enabled = true)
	public void VerifyIfEnergyUsageTitleTextIsDisplayed() {
	realTimeBatteryChargePage.isEnergyUsageTitleTextDisplayed();		
	}
		
	@Test(priority = 5, groups = {"sanity"}, enabled = true)
	public void VerifyIfBatteryChargeTitleTextIsDisplayed() {
	realTimeBatteryChargePage.isBatteryChargeTitleTextDisplayed();		
	}
	
	@Test(priority = 6, groups = {"sanity"}, enabled = true)
	public void VerifyIfDropDownFilterByDateRangeIsDisplayed() {
	realTimeBatteryChargePage.isDropDownFilterByDateRangeDisplayed();		
	}
		
	@Test(priority = 7, groups = {"sanity"}, enabled = true)
	public void VerifyIfLeftArrowZoomerOutIsDisplayed() {
	realTimeBatteryChargePage.isLeftArrowZoomerOutDisplayed();		
	}
	
	@Test(priority = 8, groups = {"sanity"}, enabled = true)
	public void VerifyIfMinusZoomerIsDisplayed() {
	realTimeBatteryChargePage.isMinusZoomerDisplayed();		
	}
	
	@Test(priority = 9, groups = {"sanity"}, enabled = true)
	public void VerifyIfLeftArrowZoomerInIsDisplayed() {
	realTimeBatteryChargePage.isLeftArrowZoomerInDisplayed();		
	}
	
	@Test(priority = 10, groups = {"sanity"}, enabled = true)
	public void VerifyIfPlusZoomerIsDisplayed() {
	realTimeBatteryChargePage.isPlusZoomerDisplayed();		
	}
	
	@Test(priority = 11, groups = {"sanity"}, enabled = true)
	public void VerifyIfDateRangeIsDisplayed() {
	realTimeBatteryChargePage.isDateRangeDisplayed();		
	}
	
	@Test(priority = 12, groups = {"sanity"}, enabled = true)
	public void VerifyIfTimeIsDisplayed() {
	realTimeBatteryChargePage.isTimeDisplayed();		
	}
	
	@Test(priority = 13, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendGridIsDisplayed() {
	realTimeBatteryChargePage.isLegendGridDisplayed();		
	}
	
	@Test(priority = 14, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendTotalBuildingIsDisplayed() {
	realTimeBatteryChargePage.isLegendTotalBuildingDisplayed();		
	}
	
	@Test(priority = 15, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendBatteryIsDisplayed() {
	realTimeBatteryChargePage.isLegendBatteryDisplayed();		
	}
	
	@Test(priority = 16, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendBatteryChargingLevelIsDisplayed() {
	realTimeBatteryChargePage.isLegendBatteryChargingLevelDisplayed();		
	}
	

	@Test(priority = 17, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendGridValueIsDisplayed() {
	realTimeBatteryChargePage.isLegendGridValueDisplayed();		
	}

	@Test(priority = 18, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendTotalBuildingValueIsDisplayed() {
	realTimeBatteryChargePage.isLegendTotalBuildingValueDisplayed();		
	}

	@Test(priority = 19, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendBatteryValueIsDisplayed() {
	realTimeBatteryChargePage.isLegendBatteryValueDisplayed();		
	}

	@Test(priority = 20, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendBatteryChargingLevelPercentageIsDisplayed() {
	realTimeBatteryChargePage.isLegendBatteryChargingLevelPercentageDisplayed();		
	}

	@Test(priority = 21, groups = {"sanity"}, enabled = true)
	public void VerifyIfEnergyUsageChartIsDisplayed() {
	realTimeBatteryChargePage.isEnergyUsageChartDisplayed();		
	}

	@Test(priority = 22, groups = {"sanity"}, enabled = true)
	public void VerifyIfBatteryChargeChartIsDisplayed() {
	realTimeBatteryChargePage.isBatteryChargeChartDisplayed();		
	}

	@Test(priority = 23, groups = {"sanity"}, enabled = true)
	public void VerifyIfEnergyUsageChartTitleIsDisplayed() {
	realTimeBatteryChargePage.isEnergyUsageChartTitleDisplayed();		
	}

	@Test(priority = 24, groups = {"sanity"}, enabled = true)
	public void VerifyIfBatteryChargeChartTitleIsDisplayed() {
	realTimeBatteryChargePage.isBatteryChargeChartTitleDisplayed();		
	}

	@Test(priority = 25, groups = {"sanity"}, enabled = true)
	public void VerifyIfSetHomePageLinkIsDisplayed() {
	realTimeBatteryChargePage.isSetHomePageLinkDisplayed();		
	}

	@Test(priority = 26, groups = {"sanity"}, enabled = true)
	public void VerifyIfExportDataAsCSVFileLinkIsDisplayed() throws InterruptedException {
	realTimeBatteryChargePage.isExportDataAsCSVFileLinkDisplayed();	
	}

	@Test(priority = 27, groups = {"sanity"}, enabled = true)
	public void VerifyDataPointsOnBatteryChargePage() throws InterruptedException, ParseException {		
		assertTrue(realTimeBatteryChargePage.getDataPointsGridValueBatteryValueAndBatteryChargingLevelPercentagefromBatteryChargePage()
			.equalsIgnoreCase(realTimeBatteryChargePage.getBatteryChargeValuesFromEndPoint()));
	}

	@AfterClass
	public void tearDown(){
		driver.quit();
	}
	

}
