package com.amsarmada.qa.automation.hcp.tests;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.amsarmada.qa.automation.base.TestBase;
import com.amsarmada.qa.automation.hcp.pages.AllSitesPage;
import com.amsarmada.qa.automation.hcp.pages.HomePage;
import com.amsarmada.qa.automation.hcp.pages.LoginPage;
import com.amsarmada.qa.automation.hcp.pages.ProfilePage;
import com.amsarmada.qa.automation.util.DataFromRestAPI;

public class ProfilePageTest extends TestBase{
	
	LoginPage loginPage;
	HomePage homePage;
	AllSitesPage allSitesPage;
	ProfilePage profilePage;
	
	public ProfilePageTest() {
		super();
	}
	
	@BeforeClass
	public void setup(){
		
		launchBrowser();
		loginPage = new LoginPage();
		homePage = loginPage.login(prop.getProperty("email"), prop.getProperty("password"));
		homePage.clickSettingsMenuItem();
		profilePage = new ProfilePage();
	}
	
	@Test(priority = 1, groups = {"sanity"}, enabled = true)
	public void VerifyIfProfileTitleIsDisplayed(){
		assertTrue(profilePage.isProfileTitleDisplayed());
	}
	
	@Test(priority = 2, groups = {"sanity"}, enabled = true)
	public void VerifyIfUserNameIsDisplayed(){
		assertTrue(profilePage.isUserNameDisplayed());
	}
	
	@Test(priority = 3, groups = {"sanity"}, enabled = true)
	public void VerifyIfJobTitleIsDisplayed(){
		assertTrue(profilePage.isJobTitleDisplayed());
	}
	
	@Test(priority = 4, groups = {"sanity"}, enabled = true)
	public void VerifyIfEmailAddressIsDisplayed(){
		assertTrue(profilePage.isEmailAddressDisplayed());
	}
	
	@Test(priority = 5, groups = {"sanity"}, enabled = true)
	public void VerifyIfSiteListIsDisplayed(){
		assertTrue(profilePage.isSiteListDisplayed());
	}
	
	@Test(priority = 6, groups = {"sanity"}, enabled = true)
	public void VerifyDataPointUserDetailsOnProfilePage(){
		assertTrue(profilePage.getDataPointsOnProfilePage()
				.equalsIgnoreCase(DataFromRestAPI.getUserDetailsOnProfilePageFromRestAPI()));
	}
	
	@AfterClass
	public void tearDown(){
		driver.quit();
	}
	

}
