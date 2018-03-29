package com.amsarmada.qa.automation.hcp.tests;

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

/**
 * @author mtulugu
 *
 */

public class HomePageTest extends TestBase {
	
	LoginPage loginPage;
	HomePage homePage;
	OverviewPage overviewPage;
	
	public HomePageTest(){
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
		overviewPage = new OverviewPage();
	}
	
	@Test(priority = 1, groups = {"sanity"}, enabled = false)
	public void VerifyHomePageImageTest(){
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(homePage.isHomePageImageDisplayed());
	}
	
	@Test(priority = 2, groups = {"sanity"}, enabled = false)
	public void VerifyOverviewPageLinkdispayedTest(){
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(homePage.isOverviewPageLinkdispayed());
	}

	@Test(priority = 3, groups = {"sanity"}, enabled = false)
	public void VerifyRealTimeDataPageLinkDisplayedTest(){
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(homePage.isRealTimeDataPageLinkDisplayed());
	}
	
	@Test(priority = 4, groups = {"sanity"}, enabled = false)
	public void VerifyTrendsPageLinkDisplayedTest(){
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(homePage.isTrendsPageLinkDisplayed());
	}
	
	@Test(priority = 5, groups = {"sanity"}, enabled = false)
	public void VerifyEnergySupplyPageLinkDisplayedTest(){
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(homePage.isEnergySupplyPageLinkDisplayed());
	}
	
	@Test(priority = 6, groups = {"sanity"}, enabled = true)
	public void clickHomePageImageTest(){		
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		homePage.clickOverviewPageLink();
		assertTrue(overviewPage.isOverviewPageLinkHighlighted());		
	}
	
	@AfterMethod
	public void tearDown(ITestResult result) throws IOException {
		takeScreenshotOnTestFailure(result);
		driver.quit();	
	}
	

}
