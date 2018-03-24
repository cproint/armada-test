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
import com.amsarmada.qa.automation.hcp.pages.RealTimeCAISOCarbonIntensityPage;

public class RealTimeCAISOCarbonIntensityPageTest extends TestBase{
	
	LoginPage loginPage;
	HomePage homePage;
	RealTimeCAISOCarbonIntensityPage realTimeCAISOCarbonIntensityPage;
	
	public RealTimeCAISOCarbonIntensityPageTest(){
		super();
	}
	
	@BeforeClass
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
		realTimeCAISOCarbonIntensityPage.isCAISOLabelDisplayed();		
	}
	
	@Test(priority = 2, groups = {"sanity"}, enabled = true)
	public void VerifyIfCAISOChartHeadingIsDisplayed() {
		realTimeCAISOCarbonIntensityPage.isCAISOChartHeadingDisplayed();		
	}
	
	@Test(priority = 3, groups = {"sanity"}, enabled = true)
	public void VerifyDataPointsOnCAISOCarbonIntensityPage() throws InterruptedException, ParseException, AWTException {				

		assertTrue(realTimeCAISOCarbonIntensityPage.getDataPointsFromCAISOCarbonPage()
			.equalsIgnoreCase(realTimeCAISOCarbonIntensityPage.getCAISOCarbonIntensityValuesFromRestAPI()));
	}
	
	
	@AfterClass
	public void tearDown(){
		driver.quit();
	}
	

}
