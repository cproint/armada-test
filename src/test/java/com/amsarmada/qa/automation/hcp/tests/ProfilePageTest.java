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
import com.amsarmada.qa.automation.hcp.pages.AllSitesPage;
import com.amsarmada.qa.automation.hcp.pages.HomePage;
import com.amsarmada.qa.automation.hcp.pages.LoginPage;
import com.amsarmada.qa.automation.hcp.pages.ProfilePage;
import com.amsarmada.qa.automation.util.DataFromRestAPI;
/**
 * @author mtulugu
 *
 */
public class ProfilePageTest extends TestBase{
	
	LoginPage loginPage;
	HomePage homePage;
	AllSitesPage allSitesPage;
	ProfilePage profilePage;
	
	public ProfilePageTest() {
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
		homePage.clickSettingsMenuItem();
		profilePage = new ProfilePage();
	}
	
	@Test(priority = 1, groups = {"sanity"}, enabled = true)
	public void VerifyIfProfileTitleIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(profilePage.isProfileTitleDisplayed());
	}
	
	@Test(priority = 2, groups = {"sanity"}, enabled = true)
	public void VerifyIfUserNameIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(profilePage.isUserNameDisplayed());
	}
	
	@Test(priority = 3, groups = {"sanity"}, enabled = true)
	public void VerifyIfJobTitleIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(profilePage.isJobTitleDisplayed());
	}
	
	@Test(priority = 4, groups = {"sanity"}, enabled = true)
	public void VerifyIfEmailAddressIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(profilePage.isEmailAddressDisplayed());
	}
	
	@Test(priority = 5, groups = {"sanity"}, enabled = true)
	public void VerifyIfSiteListIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(profilePage.isSiteListDisplayed());
	}
	
	@Test(priority = 6, groups = {"sanity"}, enabled = true)
	public void VerifyDataPointUserDetailsOnProfilePage() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(profilePage.getDataPointsOnProfilePage()
				.equalsIgnoreCase(DataFromRestAPI.getUserDetailsOnProfilePageFromRestAPI()));
	}
	
	@AfterMethod
	public void tearDown(ITestResult result) throws IOException {
		takeScreenshotOnTestFailure(result);
		driver.quit();	
	}
	

}
