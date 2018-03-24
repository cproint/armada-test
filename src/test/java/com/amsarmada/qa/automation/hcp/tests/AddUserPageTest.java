package com.amsarmada.qa.automation.hcp.tests;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.amsarmada.qa.automation.base.TestBase;
import com.amsarmada.qa.automation.hcp.pages.AddUserPage;
import com.amsarmada.qa.automation.hcp.pages.HomePage;
import com.amsarmada.qa.automation.hcp.pages.LoginPage;
import com.amsarmada.qa.automation.hcp.pages.ProfilePage;
import com.amsarmada.qa.automation.hcp.pages.UserManagementPage;

public class AddUserPageTest extends TestBase{
	
	LoginPage loginPage;
	HomePage homePage;
	ProfilePage profilePage;
	UserManagementPage userManagementPage;
	AddUserPage addUserPage;
	
	public AddUserPageTest() {
		super();
	}
	
	@BeforeClass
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
		assertTrue(addUserPage.isUserNameDisplayed());
	}
	
	@Test(priority = 2, groups = {"sanity"}, enabled = true)
	public void VerifyIfEmailIsDisplayed() {
		assertTrue(addUserPage.isEmailDisplayed());
	}
	
	
	@Test(priority = 3, groups = {"sanity"}, enabled = true)
	public void VerifyIfTitleIsDisplayed() {
		assertTrue(addUserPage.isTitleDisplayed());
	}
	
	
	@Test(priority = 4, groups = {"sanity"}, enabled = true)
	public void VerifyIfPasswordIsDisplayed(){
		assertTrue(addUserPage.isPasswordDisplayed());
	}
	
	
	@Test(priority = 5, groups = {"sanity"}, enabled = true)
	public void VerifyIfAdminIsDisplayed(){
		assertTrue(addUserPage.isAdminDisplayed());
	}
	
	
	@Test(priority = 6, groups = {"sanity"}, enabled = true)
	public void VerifyIfSitesLabelIsDisplayed(){
		assertTrue(addUserPage.isSitesLabelDisplayed());
	}
	
	
	@Test(priority = 7, groups = {"sanity"}, enabled = true)
	public void VerifyIfUserNameTextBoxIsDisplayed(){
		assertTrue(addUserPage.isUserNameTextBoxDisplayed());
	}
	
	
	@Test(priority = 8, groups = {"sanity"}, enabled = true)
	public void VerifyIfEmailTextBoxIsDisplayed(){
		assertTrue(addUserPage.isEmailTextBoxDisplayed());
	}
	
	
	@Test(priority = 9, groups = {"sanity"}, enabled = true)
	public void VerifyIfCanAdministerUserCheckboxIsDisplayed(){
		assertTrue(addUserPage.isCanAdministerUserCheckboxDisplayed());
	}
	
	
	@Test(priority = 10, groups = {"sanity"}, enabled = true)
	public void VerifyIfPasswordTextBoxIsDisplayed(){
		assertTrue(addUserPage.isPasswordTextBoxDisplayed());
	}
	
	
	@Test(priority = 11, groups = {"sanity"}, enabled = true)
	public void VerifyIfCanAccessAllServiceAccountsCheckboxIsDisplayed(){
		assertTrue(addUserPage.isCanAccessAllServiceAccountsCheckboxDisplayed());
	}
	
	
	@Test(priority = 12, groups = {"sanity"}, enabled = true)
	public void VerifyIfCreateButtonIsDisplayed(){
		assertTrue(addUserPage.isCreateButtonDisplayed());
	}
	
	@Test(priority = 13, groups = {"sanity"}, enabled = true)
	public void VerifyIfCloseAddUserWindowIconIsDisplayed(){
		assertTrue(addUserPage.isCloseAddUserWindowIconDisplayed());
	}
	
	@AfterClass
	public void tearDown(){
		driver.quit();
	}
	

}
