package com.amsarmada.qa.automation.hcp.tests;

import static org.testng.Assert.assertTrue;

import java.awt.AWTException;
import java.text.ParseException;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.amsarmada.qa.automation.base.TestBase;
import com.amsarmada.qa.automation.hcp.pages.HomePage;
import com.amsarmada.qa.automation.hcp.pages.LoginPage;
import com.amsarmada.qa.automation.hcp.pages.RealTimeMarketPricePage;

public class RealTimeMarketPricePageTest extends TestBase{
	
	LoginPage loginPage;
	HomePage homePage;
	RealTimeMarketPricePage realTimeMarketPricePage;
	
	public RealTimeMarketPricePageTest(){
		super();
	}
	
	@BeforeClass
	public void setup() throws InterruptedException, AWTException{
		
		launchBrowser();
		loginPage = new LoginPage();
		homePage = loginPage.login(prop.getProperty("email"), prop.getProperty("password"));	
		homePage.clickRealTimeDataPageLink();
		realTimeMarketPricePage = new RealTimeMarketPricePage();
		realTimeMarketPricePage.selectMarketPriceDropDownMenuItem();
	}
	
	@Test(priority = 1, groups = {"sanity"}, enabled = true)
	public void VerifyIfRealTimeLMPLabelIsDisplayed() {
		realTimeMarketPricePage.isRealTimeLMPLabelDisplayed();		
	}
	
	@Test(priority = 2, groups = {"sanity"}, enabled = true)
	public void VerifyIfDayAheadLMPLabelIsDisplayed() {
		realTimeMarketPricePage.isDayAheadLMPLabelDisplayed();		
	}
	
	@Test(priority = 3, groups = {"sanity"}, enabled = true)
	public void VerifyIfLMPChartHeadingIsDisplayed() {
		realTimeMarketPricePage.isLMPChartHeadingDisplayed();		
	}
	
	@Test(priority = 4, groups = {"sanity"}, enabled = true)
	public void VerifyIfLMPChartHeadingTitleIsDisplayed() {
		realTimeMarketPricePage.isLMPChartHeadingTitleDisplayed();		
	}
	
	@Test(priority = 5, groups = {"sanity"}, enabled = true)
	public void VerifyDataPointsOnBatteryChargePage() throws InterruptedException, ParseException, AWTException {				
		//TODO: 1. Does not work unless browser is opened. 2. Both DAHR and RT5M should be validated
		
		assertTrue(realTimeMarketPricePage.getDataPointsFromMarketPricePage()
			.equalsIgnoreCase(realTimeMarketPricePage.getMarketPriceValuesFromRestAPI()));
	}
	
	@AfterClass
	public void tearDown(){
		driver.quit();
	}
	

}
