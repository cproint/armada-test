package com.amsarmada.qa.automation.hcp.tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.amsarmada.qa.automation.base.TestBase;
import com.amsarmada.qa.automation.hcp.pages.EditUserPage;
import com.amsarmada.qa.automation.hcp.pages.HomePage;
import com.amsarmada.qa.automation.hcp.pages.LoginPage;
import com.amsarmada.qa.automation.hcp.pages.ProfilePage;
import com.amsarmada.qa.automation.hcp.pages.UserManagementPage;
import com.amsarmada.qa.automation.util.DataFromRestAPI;

public class EditUserPageTest extends TestBase{
	
	LoginPage loginPage;
	HomePage homePage;
	ProfilePage profilePage;
	UserManagementPage userManagementPage;
	EditUserPage editUserPage;

	public EditUserPageTest() {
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
		userManagementPage.clickEditUserLink();
		editUserPage = new EditUserPage();
		
	}
	
	@Test(priority = 1, groups = {"sanity"}, enabled = true)
	public void VerifyIfUserNameIsDispayed(){
		assertTrue(editUserPage.isUserNameDisplayed());
	}
	
	@Test(priority = 2, groups = {"sanity"}, enabled = true)
	public void VerifyIfUserNameTextBoxIsDispayed(){
		assertTrue(editUserPage.isUserNameTextBoxDisplayed());
	}	
	@Test(priority = 3, groups = {"sanity"}, enabled = true)
	public void VerifyIfUserTitleTextBoxIsDispayed(){
		assertTrue(editUserPage.isUserTitleTextBoxDisplayed());
	}	
	@Test(priority = 4, groups = {"sanity"}, enabled = true)
	public void VerifyIfUserNameTextIsDispayed(){
		assertTrue(editUserPage.isUserNameTextDisplayed());
	}	
	@Test(priority = 5, groups = {"sanity"}, enabled = true)
	public void VerifyIfUserTitleTextIsDispayed(){
		assertTrue(editUserPage.isUserTitleTextDisplayed());
	}	
	@Test(priority = 6, groups = {"sanity"}, enabled = true)
	public void VerifyIfAdminTextIsDispayed(){
		assertTrue(editUserPage.isAdminTextDisplayed());
	}	
	@Test(priority = 7, groups = {"sanity"}, enabled = true)
	public void VerifyIfCustomersTextIsDispayed(){
		assertTrue(editUserPage.isCustomersTextDisplayed());
	}	
	@Test(priority = 8, groups = {"sanity"}, enabled = true)
	public void VerifyIfSitesTextIsDispayed(){
		assertTrue(editUserPage.isSitesTextDisplayed());
	}	
	@Test(priority = 9, groups = {"sanity"}, enabled = true)
	public void VerifyIfCanAdministerUserCheckboxIsDispayed(){
		assertTrue(editUserPage.isCanAdministerUserCheckboxDisplayed());
	}	
	@Test(priority = 10, groups = {"sanity"}, enabled = true)
	public void VerifyIfCanAccessAllServiceAccountsCheckboxIsDispayed(){
		assertTrue(editUserPage.isCanAccessAllServiceAccountsCheckboxDisplayed());
	}	
	@Test(priority = 11, groups = {"sanity"}, enabled = true)
	public void VerifyIfSaveUserButtonIsDispayed(){
		assertTrue(editUserPage.isSaveUserButtonDisplayed());
	}	
	@Test(priority = 12, groups = {"sanity"}, enabled = true)
	public void VerifyIfPasswordResetButtonIsDispayed(){
		assertTrue(editUserPage.isPasswordResetButtonDisplayed());
	}	
	@Test(priority = 13, groups = {"sanity"}, enabled = true)
	public void VerifyIfActivateOrDeactivateButtonIsDispayed(){
		assertTrue(editUserPage.isActivateOrDeactivateButtonDisplayed());
	}	
	@Test(priority = 14, groups = {"sanity"}, enabled = true)
	public void VerifyIfCloseEditUserWindowIconIsDispayed(){
		assertTrue(editUserPage.isCloseEditUserWindowIconDisplayed());
	}	

	@Test(priority = 15, groups = {"sanity"}, enabled = true)
	public void VerifyUserActivationAndDeactivationButtons(){
		editUserPage.userActivattionAndDeactivation();
	}
	
	@Test(priority = 16, groups = {"sanity"}, enabled = true)
	public void VerifyClickSaveUserButtonWithValidUserNameAndUserTitle(){
		editUserPage.clickSaveUserButtonWithValidUserNameAndUserTitle(); // TODO - Validation. For some reason Selenium is not capturing "User si Saved message"
	}	
	
	@Test(priority = 17, groups = {"sanity"}, enabled = true)
	public void VerifyClickPasswordResetButton(){
		editUserPage.clickPasswordResetButton();
	}	
	
	@Test(priority = 18, groups = {"sanity"}, enabled = true)
	public void VerifyDatapointUserPermissionsOnEditUserPage(){
		System.out.println("From UI   "+editUserPage.validateUserPermissionsOnEditUserPage());
		System.out.println("From Datapoint  "+DataFromRestAPI.getUserPermissionsForTestUserFromRestAPI());
		
		assertEquals(editUserPage.validateUserPermissionsOnEditUserPage(),
				DataFromRestAPI.getUserPermissionsForTestUserFromRestAPI());
	}	

		
	
	@AfterClass
	public void tearDown(){
		driver.quit();
	}
	
}
