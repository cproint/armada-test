package com.amsarmada.qa.automation.hcp.tests;

import static org.testng.Assert.assertEquals;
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
import com.amsarmada.qa.automation.hcp.pages.ProfilePage;
import com.amsarmada.qa.automation.hcp.pages.UserManagementPage;
import com.amsarmada.qa.automation.util.DataFromRestAPI;
/**
 * @author mtulugu
 *
 */
public class UserManagementPageTest extends TestBase{
	
	LoginPage loginPage;
	HomePage homePage;
	ProfilePage profilePage;
	UserManagementPage userManagementPage;
	
	public UserManagementPageTest() {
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
		profilePage.clickUserManagementLink();
		userManagementPage = new UserManagementPage();
	}
	
	@Test(priority = 1, groups = {"sanity"}, enabled = true)
	public void VerifyIfUserManagementTitleIsDispayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(userManagementPage.isUserManagementTitleDisplayed());
	}
	
	@Test(priority = 2, groups = {"sanity"}, enabled = true)
	public void VerifyIfNameHeadingIsDispayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(userManagementPage.isNameHeadingDisplayed());
	}
	
	@Test(priority = 3, groups = {"sanity"}, enabled = true)
	public void VerifyIfEmailHeadingIsDispayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(userManagementPage.isEmailHeadingDisplayed());
	}
	
	@Test(priority = 4, groups = {"sanity"}, enabled = true)
	public void VerifyIfPermssionsHeadingIsDispayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(userManagementPage.isPermssionsHeadingDisplayed());
	}
	
	@Test(priority = 5, groups = {"sanity"}, enabled = true)
	public void VerifyIfStatusHeadingIsDispayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(userManagementPage.isStatusHeadingDisplayed());
	}
	
	@Test(priority = 6, groups = {"sanity"}, enabled = true)
	public void VerifyIfEditLinkIsDispayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(userManagementPage.isEditLinkDisplayed());
	}
	
	@Test(priority = 7, groups = {"sanity"}, enabled = true)
	public void VerifyIfAddUserLinkIsDispayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(userManagementPage.isAddUserLinkDisplayed());
	}
	
	@Test(priority = 8, groups = {"sanity"}, enabled = true)
	public void VerifyIfCloseUserManagementWindowIconIsDispayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(userManagementPage.isCloseUserManagementWindowIconDisplayed());
	}
	
	@Test(priority = 9, groups = {"sanity"}, enabled = true)
	public void VerifyIfActiveUsersCheckboxIsDispayedAndSelected() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(userManagementPage.isActiveUsersCheckboxSelectedAndDisplayed());
	}
	
	@Test(priority = 10, groups = {"sanity"}, enabled = true)
	public void VerifyIfInactiveUsersCheckboxIsDispayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(userManagementPage.isInactiveUsersCheckboxDisplayed());
	}
	
	@Test(priority = 11, groups = {"sanity"}, enabled = true)
	public void VerifyIfActiveUsersCheckboxCanbeSelected() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(userManagementPage.isActiveUsersCheckboxCanbeSelected());
	}
	
	@Test(priority = 12, groups = {"sanity"}, enabled = true)
	public void VerifyIfInActiveUsersCheckboxCanbeSelected() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(userManagementPage.isInActiveUsersCheckboxCanbeSelected());
	}
	
	@Test(priority = 13, enabled = true, groups = { "regression" })
	public void verifyUserCountOnUserManagementPage() throws InterruptedException {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertEquals(userManagementPage.getUserCountFromUIOnUserManagementPage(),
				DataFromRestAPI.getUserCountFromRestAPIForUserManagementPage());

	}
	
	@AfterMethod
	public void tearDown(ITestResult result) throws IOException {
		takeScreenshotOnTestFailure(result);
		driver.quit();	
	}
	

}
