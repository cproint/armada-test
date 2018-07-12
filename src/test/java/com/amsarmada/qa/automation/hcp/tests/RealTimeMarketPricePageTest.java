package com.amsarmada.qa.automation.hcp.tests;

import static org.testng.Assert.assertTrue;

import java.awt.AWTException;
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
import com.amsarmada.qa.automation.hcp.pages.RealTimeMarketPricePage;
/**
 * @author mtulugu
 *
 */
public class RealTimeMarketPricePageTest extends TestBase{
	
	LoginPage loginPage;
	HomePage homePage;
	RealTimeMarketPricePage realTimeMarketPricePage;
	
	public RealTimeMarketPricePageTest(){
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
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		realTimeMarketPricePage.isRealTimeLMPLabelDisplayed();		
	}
	
	@Test(priority = 2, groups = {"sanity"}, enabled = true)
	public void VerifyIfDayAheadLMPLabelIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		realTimeMarketPricePage.isDayAheadLMPLabelDisplayed();		
	}
	
	@Test(priority = 3, groups = {"sanity"}, enabled = true)
	public void VerifyIfLMPChartHeadingIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		realTimeMarketPricePage.isLMPChartHeadingDisplayed();		
	}
	
	@Test(priority = 4, groups = {"sanity"}, enabled = true)
	public void VerifyIfLMPChartHeadingTitleIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		realTimeMarketPricePage.isLMPChartHeadingTitleDisplayed();		
	}
	
	@Test(priority = 5, groups = {"sanity"}, enabled = true)
	public void VerifyDataPointsOnBatteryChargePage() throws InterruptedException, ParseException, AWTException {				
		//TODO: 1. Does not work unless browser is opened. 2. Both DAHR and RT5M should be validated
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(realTimeMarketPricePage.getDataPointsFromMarketPricePage()
			.equalsIgnoreCase(realTimeMarketPricePage.getMarketPriceValuesFromRestAPI()));
	}
	
	@AfterMethod
	public void tearDown(ITestResult result) throws IOException {
		takeScreenshotOnTestFailure(result);
		driver.quit();	
	}
	

}
