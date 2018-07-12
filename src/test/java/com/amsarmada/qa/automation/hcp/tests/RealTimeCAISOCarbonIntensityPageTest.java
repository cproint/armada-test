package com.amsarmada.qa.automation.hcp.tests;

import static org.testng.Assert.assertTrue;

import java.awt.AWTException;
import java.io.IOException;
import java.text.ParseException;

import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.amsarmada.qa.automation.base.TestBase;
import com.amsarmada.qa.automation.hcp.pages.HomePage;
import com.amsarmada.qa.automation.hcp.pages.LoginPage;
import com.amsarmada.qa.automation.hcp.pages.RealTimeCAISOCarbonIntensityPage;
/**
 * @author mtulugu
 *
 */
public class RealTimeCAISOCarbonIntensityPageTest extends TestBase{
	
	LoginPage loginPage;
	HomePage homePage;
	RealTimeCAISOCarbonIntensityPage realTimeCAISOCarbonIntensityPage;
	
	public RealTimeCAISOCarbonIntensityPageTest(){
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
		
		launchBrowser();
		loginPage = new LoginPage();
		homePage = loginPage.login(prop.getProperty("email"), prop.getProperty("password"));	
		homePage.clickRealTimeDataPageLink();
		realTimeCAISOCarbonIntensityPage = new RealTimeCAISOCarbonIntensityPage();
		realTimeCAISOCarbonIntensityPage.selectCAISOCarbonIntensityDropDownMenuItem();
	}
	
	@Test(priority = 1, groups = {"sanity"}, enabled = true)
	public void VerifyIfCAISOLabelIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		realTimeCAISOCarbonIntensityPage.isCAISOLabelDisplayed();		
	}
	
	@Test(priority = 2, groups = {"sanity"}, enabled = true)
	public void VerifyIfCAISOChartHeadingIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		realTimeCAISOCarbonIntensityPage.isCAISOChartHeadingDisplayed();		
	}
	
	@Test(priority = 3, groups = {"sanity"}, enabled = true)
	public void VerifyDataPointsOnCAISOCarbonIntensityPage() throws InterruptedException, ParseException, AWTException {				
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(realTimeCAISOCarbonIntensityPage.getDataPointsFromCAISOCarbonPage()
			.equalsIgnoreCase(realTimeCAISOCarbonIntensityPage.getCAISOCarbonIntensityValuesFromRestAPI()));
	}
	
	
	@AfterMethod
	public void tearDown(ITestResult result) throws IOException {
		takeScreenshotOnTestFailure(result);
		driver.quit();	
	}
	

}
