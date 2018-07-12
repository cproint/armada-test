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
import com.amsarmada.qa.automation.hcp.pages.LogoutPage;
import com.amsarmada.qa.automation.hcp.pages.ProfilePage;
import com.amsarmada.qa.automation.hcp.pages.UserManagementPage;
/**
 * @author mtulugu
 *
 */
public class LogoutPageTest extends TestBase{
	
	LoginPage loginPage;
	HomePage homePage;
	ProfilePage profilePage;
	UserManagementPage userManagementPage;
	LogoutPage logoutPage;
	
	public LogoutPageTest() {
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
	}
	

	private void setupForLogoutLinkFromHomePage(){		
		launchBrowser();
		loginPage = new LoginPage();
		homePage = loginPage.login(prop.getProperty("email"), prop.getProperty("password"));
		homePage.clickLogoutMenuItem();
		logoutPage = new LogoutPage();
	}
	
	@Test(priority = 1, groups = {"sanity"}, enabled = true)
	public void VerifyIfLoginPageIsDisplayed1() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		setupForLogoutLinkFromHomePage();
		assertTrue(logoutPage.isLoginPageDisplayed());
		driver.quit();
	}
	
	private void setupForLogoutLinkFromProfilePage() {		
		launchBrowser();
		loginPage = new LoginPage();
		homePage = loginPage.login(prop.getProperty("email"), prop.getProperty("password"));
		homePage.clickSettingsMenuItem();
		profilePage = new ProfilePage();
		profilePage.clickLogoutLink();
		logoutPage = new LogoutPage();

	}
	
	@Test(priority = 2, groups = {"sanity"}, enabled = true)
	public void VerifyIfLoginPageIsDisplayed2() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		setupForLogoutLinkFromProfilePage();
		assertTrue(logoutPage.isLoginPageDisplayed());
		driver.quit(); //TODO: Why browser does not close after each test?
	}
		
	@AfterMethod
	public void tearDown(ITestResult result) throws IOException {
		takeScreenshotOnTestFailure(result);
		driver.quit();	
	}
	

}
