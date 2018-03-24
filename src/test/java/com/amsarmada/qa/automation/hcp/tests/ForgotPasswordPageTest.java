package com.amsarmada.qa.automation.hcp.tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

//import org.apache.log4j.Logger;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.amsarmada.qa.automation.base.TestBase;
import com.amsarmada.qa.automation.hcp.pages.ForgotPasswordPage;
import com.amsarmada.qa.automation.hcp.pages.LoginPage;

public class ForgotPasswordPageTest extends TestBase{
	//private static final Logger logger = Logger.getLogger(LoginPageTest.class.getName());

	LoginPage loginPage;
	ForgotPasswordPage forgotPasswordPage;
	
	public ForgotPasswordPageTest(){
		super();
	}

	@BeforeMethod
	public void setup() throws Exception{
		
		launchBrowser();
		loginPage = new LoginPage();
		forgotPasswordPage = loginPage.clickForgotPasswordLink();
	}
	
	@Test(priority = 1, groups = {"sanity"}, enabled = true)
	public void verifyResetPageEmailTextBoxTest() {
		//extentTest = extent.startTest("verifyResetPageEmailTextBoxTest");

		assertTrue(forgotPasswordPage.verifyResetEmailTextBoxIsDispayed());
		assertTrue(forgotPasswordPage.verifyResetEmailTextBoxIsEnabled());
		assertTrue(forgotPasswordPage.verifyResetEmailTextBoxIsEmpty());
	}
	
	@Test(priority = 2, groups = {"sanity"}, enabled = true)
	public void verifyResetButtonTest() {
		//extentTest = extent.startTest("verifyResetButtonTest");

		assertTrue(forgotPasswordPage.verifyResetButtonIsDisplayed());
		assertTrue(forgotPasswordPage.verifyResetButtonIsEnabled());
		assertEquals("Reset", forgotPasswordPage.verifyResetButtonText());
	}
	
	
	@Test(priority = 3, groups = {"sanity"}, enabled = true)
	public void verifyClickingResetButtonTest() {
		//extentTest = extent.startTest("verifyResetButtonTest");

		assertTrue(forgotPasswordPage.verifyResetButtonIsDisplayed());
		assertTrue(forgotPasswordPage.verifyResetButtonIsEnabled());
		assertEquals("Reset", forgotPasswordPage.verifyResetButtonText());
	}
	
	@Test(priority = 4, groups = {"sanity"}, enabled = true)
	public void verifyErrorMessageWithEmptyResetEmail() {
		forgotPasswordPage.clickResetButtonWithNoResetEmail();
		assertEquals(forgotPasswordPage.getErrorMessageWithEmptyResetEmail(), "Must provide email");
	}
	
	@Test(priority = 5, groups = {"sanity"}, enabled = true)
	public void verifyResetMessageWithResetEmail() {
		forgotPasswordPage.clickResetButtonWithResetEmail();
		assertEquals(forgotPasswordPage.getErrorMessageWithEmptyResetEmail(), "");
		//TODO: How to verify message 'Email Sent' that only appears for few seconds
	}
	
	
	@AfterMethod
	public void tearDown(){
		driver.quit();
	}
	

}
