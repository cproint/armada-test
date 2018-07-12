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
import com.amsarmada.qa.automation.hcp.pages.AddUserPage;
import com.amsarmada.qa.automation.hcp.pages.HomePage;
import com.amsarmada.qa.automation.hcp.pages.LoginPage;
import com.amsarmada.qa.automation.hcp.pages.ProfilePage;
import com.amsarmada.qa.automation.hcp.pages.UserManagementPage;
/**
 * @author mtulugu
 *
 */
public class AddUserPageTest extends TestBase{
	
	LoginPage loginPage;
	HomePage homePage;
	ProfilePage profilePage;
	UserManagementPage userManagementPage;
	AddUserPage addUserPage;
	
	public AddUserPageTest() {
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
		userManagementPage.clickAddUserLink();
		addUserPage = new AddUserPage();
	}
	
	@Test(priority = 1, groups = {"sanity"}, enabled = true)
	public void VerifyIfUserNameIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(addUserPage.isUserNameDisplayed());
	}
	
	@Test(priority = 2, groups = {"sanity"}, enabled = true)
	public void VerifyIfEmailIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(addUserPage.isEmailDisplayed());
	}
	
	
	@Test(priority = 3, groups = {"sanity"}, enabled = true)
	public void VerifyIfTitleIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(addUserPage.isTitleDisplayed());
	}
	
	
	@Test(priority = 4, groups = {"sanity"}, enabled = true)
	public void VerifyIfPasswordIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(addUserPage.isPasswordDisplayed());
	}
	
	
	@Test(priority = 5, groups = {"sanity"}, enabled = true)
	public void VerifyIfAdminIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(addUserPage.isAdminDisplayed());
	}
	
	
	@Test(priority = 6, groups = {"sanity"}, enabled = true)
	public void VerifyIfSitesLabelIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(addUserPage.isSitesLabelDisplayed());
	}
	
	
	@Test(priority = 7, groups = {"sanity"}, enabled = true)
	public void VerifyIfUserNameTextBoxIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(addUserPage.isUserNameTextBoxDisplayed());
	}
	
	
	@Test(priority = 8, groups = {"sanity"}, enabled = true)
	public void VerifyIfEmailTextBoxIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(addUserPage.isEmailTextBoxDisplayed());
	}
	
	
	@Test(priority = 9, groups = {"sanity"}, enabled = true)
	public void VerifyIfCanAdministerUserCheckboxIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(addUserPage.isCanAdministerUserCheckboxDisplayed());
	}
	
	
	@Test(priority = 10, groups = {"sanity"}, enabled = true)
	public void VerifyIfPasswordTextBoxIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(addUserPage.isPasswordTextBoxDisplayed());
	}
	
	
	@Test(priority = 11, groups = {"sanity"}, enabled = true)
	public void VerifyIfCanAccessAllServiceAccountsCheckboxIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(addUserPage.isCanAccessAllServiceAccountsCheckboxDisplayed());
	}
	
	
	@Test(priority = 12, groups = {"sanity"}, enabled = true)
	public void VerifyIfCreateButtonIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(addUserPage.isCreateButtonDisplayed());
	}
	
	@Test(priority = 13, groups = {"sanity"}, enabled = true)
	public void VerifyIfCloseAddUserWindowIconIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(addUserPage.isCloseAddUserWindowIconDisplayed());
	}
	
	@AfterMethod
	public void tearDown(ITestResult result) throws IOException {
		takeScreenshotOnTestFailure(result);
		driver.quit();	
	}
	

}
