package com.amsarmada.qa.automation.hcp.tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.amsarmada.qa.automation.base.TestBase;
import com.amsarmada.qa.automation.hcp.pages.HomePage;
import com.amsarmada.qa.automation.hcp.pages.LoginPage;
import com.amsarmada.qa.automation.hcp.pages.ProfilePage;
import com.amsarmada.qa.automation.hcp.pages.UserManagementPage;
import com.amsarmada.qa.automation.util.DataFromRestAPI;

public class UserManagementPageTest extends TestBase{
	
	LoginPage loginPage;
	HomePage homePage;
	ProfilePage profilePage;
	UserManagementPage userManagementPage;
	
	public UserManagementPageTest() {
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
	}
	
	@Test(priority = 1, groups = {"sanity"}, enabled = true)
	public void VerifyIfUserManagementTitleIsDispayed(){
		assertTrue(userManagementPage.isUserManagementTitleDisplayed());
	}
	
	@Test(priority = 2, groups = {"sanity"}, enabled = true)
	public void VerifyIfNameHeadingIsDispayed(){
		assertTrue(userManagementPage.isNameHeadingDisplayed());
	}
	
	@Test(priority = 3, groups = {"sanity"}, enabled = true)
	public void VerifyIfEmailHeadingIsDispayed(){
		assertTrue(userManagementPage.isEmailHeadingDisplayed());
	}
	
	@Test(priority = 4, groups = {"sanity"}, enabled = true)
	public void VerifyIfPermssionsHeadingIsDispayed(){
		assertTrue(userManagementPage.isPermssionsHeadingDisplayed());
	}
	
	@Test(priority = 5, groups = {"sanity"}, enabled = true)
	public void VerifyIfStatusHeadingIsDispayed(){
		assertTrue(userManagementPage.isStatusHeadingDisplayed());
	}
	
	@Test(priority = 6, groups = {"sanity"}, enabled = true)
	public void VerifyIfEditLinkIsDispayed(){
		assertTrue(userManagementPage.isEditLinkDisplayed());
	}
	
	@Test(priority = 7, groups = {"sanity"}, enabled = true)
	public void VerifyIfAddUserLinkIsDispayed(){
		assertTrue(userManagementPage.isAddUserLinkDisplayed());
	}
	
	@Test(priority = 8, groups = {"sanity"}, enabled = true)
	public void VerifyIfCloseUserManagementWindowIconIsDispayed(){
		assertTrue(userManagementPage.isCloseUserManagementWindowIconDisplayed());
	}
	
	@Test(priority = 9, groups = {"sanity"}, enabled = true)
	public void VerifyIfActiveUsersCheckboxIsDispayedAndSelected(){
		assertTrue(userManagementPage.isActiveUsersCheckboxSelectedAndDisplayed());
	}
	
	@Test(priority = 10, groups = {"sanity"}, enabled = true)
	public void VerifyIfInactiveUsersCheckboxIsDispayed(){
		assertTrue(userManagementPage.isInactiveUsersCheckboxDisplayed());
	}
	
	@Test(priority = 11, groups = {"sanity"}, enabled = true)
	public void VerifyIfActiveUsersCheckboxCanbeSelected(){
		assertTrue(userManagementPage.isActiveUsersCheckboxCanbeSelected());
	}
	
	@Test(priority = 12, groups = {"sanity"}, enabled = true)
	public void VerifyIfInActiveUsersCheckboxCanbeSelected(){
		assertTrue(userManagementPage.isInActiveUsersCheckboxCanbeSelected());
	}
	
	@Test(priority = 13, enabled = true, groups = { "regression" })
	public void verifyUserCountOnUserManagementPage() throws InterruptedException {

		assertEquals(userManagementPage.getUserCountFromUIOnUserManagementPage(),
				DataFromRestAPI.getUserCountFromRestAPIForUserManagementPage());

	}
	
	@AfterClass
	public void tearDown(){
		driver.quit();
	}
	

}
