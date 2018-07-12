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
import com.amsarmada.qa.automation.hcp.pages.EditUserPage;
import com.amsarmada.qa.automation.hcp.pages.HomePage;
import com.amsarmada.qa.automation.hcp.pages.LoginPage;
import com.amsarmada.qa.automation.hcp.pages.ProfilePage;
import com.amsarmada.qa.automation.hcp.pages.UserManagementPage;
import com.amsarmada.qa.automation.util.DataFromRestAPI;
/**
 * @author mtulugu
 *
 */
public class EditUserPageTest extends TestBase{
	
	LoginPage loginPage;
	HomePage homePage;
	ProfilePage profilePage;
	UserManagementPage userManagementPage;
	EditUserPage editUserPage;

	public EditUserPageTest() {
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
		userManagementPage.clickEditUserLink();
		editUserPage = new EditUserPage();
		
	}
	
	@Test(priority = 1, groups = {"sanity"}, enabled = true)
	public void VerifyIfUserNameIsDispayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(editUserPage.isUserNameDisplayed());
	}
	
	@Test(priority = 2, groups = {"sanity"}, enabled = true)
	public void VerifyIfUserNameTextBoxIsDispayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(editUserPage.isUserNameTextBoxDisplayed());
	}	
	@Test(priority = 3, groups = {"sanity"}, enabled = true)
	public void VerifyIfUserTitleTextBoxIsDispayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(editUserPage.isUserTitleTextBoxDisplayed());
	}	
	@Test(priority = 4, groups = {"sanity"}, enabled = true)
	public void VerifyIfUserNameTextIsDispayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(editUserPage.isUserNameTextDisplayed());
	}	
	@Test(priority = 5, groups = {"sanity"}, enabled = true)
	public void VerifyIfUserTitleTextIsDispayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(editUserPage.isUserTitleTextDisplayed());
	}	
	@Test(priority = 6, groups = {"sanity"}, enabled = true)
	public void VerifyIfAdminTextIsDispayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(editUserPage.isAdminTextDisplayed());
	}	
	@Test(priority = 7, groups = {"sanity"}, enabled = true)
	public void VerifyIfCustomersTextIsDispayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(editUserPage.isCustomersTextDisplayed());
	}	
	@Test(priority = 8, groups = {"sanity"}, enabled = true)
	public void VerifyIfSitesTextIsDispayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(editUserPage.isSitesTextDisplayed());
	}	
	@Test(priority = 9, groups = {"sanity"}, enabled = true)
	public void VerifyIfCanAdministerUserCheckboxIsDispayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(editUserPage.isCanAdministerUserCheckboxDisplayed());
	}	
	@Test(priority = 10, groups = {"sanity"}, enabled = true)
	public void VerifyIfCanAccessAllServiceAccountsCheckboxIsDispayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(editUserPage.isCanAccessAllServiceAccountsCheckboxDisplayed());
	}	
	@Test(priority = 11, groups = {"sanity"}, enabled = true)
	public void VerifyIfSaveUserButtonIsDispayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(editUserPage.isSaveUserButtonDisplayed());
	}	
	@Test(priority = 12, groups = {"sanity"}, enabled = true)
	public void VerifyIfPasswordResetButtonIsDispayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(editUserPage.isPasswordResetButtonDisplayed());
	}	
	@Test(priority = 13, groups = {"sanity"}, enabled = true)
	public void VerifyIfActivateOrDeactivateButtonIsDispayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(editUserPage.isActivateOrDeactivateButtonDisplayed());
	}	
	@Test(priority = 14, groups = {"sanity"}, enabled = true)
	public void VerifyIfCloseEditUserWindowIconIsDispayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		assertTrue(editUserPage.isCloseEditUserWindowIconDisplayed());
	}	

	@Test(priority = 15, groups = {"sanity"}, enabled = true)
	public void VerifyUserActivationAndDeactivationButtons() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		editUserPage.userActivattionAndDeactivation();
	}
	
	@Test(priority = 16, groups = {"sanity"}, enabled = true)
	public void VerifyClickSaveUserButtonWithValidUserNameAndUserTitle() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		editUserPage.clickSaveUserButtonWithValidUserNameAndUserTitle(); // TODO - Validation. For some reason Selenium is not capturing "User is Saved message"
	}	
	
	@Test(priority = 17, groups = {"sanity"}, enabled = true)
	public void VerifyClickPasswordResetButton() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		editUserPage.clickPasswordResetButton();
	}	
	
	@Test(priority = 18, groups = {"sanity"}, enabled = true)
	public void VerifyDatapointUserPermissionsOnEditUserPage() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());

		logger.info("From UI   "+editUserPage.validateUserPermissionsOnEditUserPage());
		logger.info("From Datapoint  "+DataFromRestAPI.getUserPermissionsForTestUserFromRestAPI());
		
		assertEquals(editUserPage.validateUserPermissionsOnEditUserPage(),
				DataFromRestAPI.getUserPermissionsForTestUserFromRestAPI());
	}	

		
	
	@AfterMethod
	public void tearDown(ITestResult result) throws IOException {
		takeScreenshotOnTestFailure(result);
		driver.quit();	
	}
	
}
