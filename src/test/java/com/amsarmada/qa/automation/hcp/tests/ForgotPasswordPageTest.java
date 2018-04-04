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
import com.amsarmada.qa.automation.hcp.pages.ForgotPasswordPage;
import com.amsarmada.qa.automation.hcp.pages.LoginPage;

public class ForgotPasswordPageTest extends TestBase{

	LoginPage loginPage;
	ForgotPasswordPage forgotPasswordPage;
	
	public ForgotPasswordPageTest(){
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
	public void setup() throws Exception{
		
		launchBrowser();
		loginPage = new LoginPage();
		forgotPasswordPage = loginPage.clickForgotPasswordLink();
	}
	
	@Test(priority = 1, groups = {"sanity"}, enabled = true)
	public void verifyResetPageEmailTextBoxTest() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(forgotPasswordPage.verifyResetEmailTextBoxIsDispayed());
		assertTrue(forgotPasswordPage.verifyResetEmailTextBoxIsEnabled());
		assertTrue(forgotPasswordPage.verifyResetEmailTextBoxIsEmpty());
	}
	
	@Test(priority = 2, groups = {"sanity"}, enabled = true)
	public void verifyResetButtonTest() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(forgotPasswordPage.verifyResetButtonIsDisplayed());
		assertTrue(forgotPasswordPage.verifyResetButtonIsEnabled());
		assertEquals("Reset", forgotPasswordPage.verifyResetButtonText());
	}
	
	@Test(priority = 3, groups = {"sanity"}, enabled = true)
	public void verifyClickingResetButtonTest() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		assertTrue(forgotPasswordPage.verifyResetButtonIsDisplayed());
		assertTrue(forgotPasswordPage.verifyResetButtonIsEnabled());
		assertEquals("Reset", forgotPasswordPage.verifyResetButtonText());
	}
	
	@Test(priority = 4, groups = {"sanity"}, enabled = true)
	public void verifyErrorMessageWithEmptyResetEmail() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		forgotPasswordPage.clickResetButtonWithNoResetEmail();
		assertEquals(forgotPasswordPage.getErrorMessageWithEmptyResetEmail(), "Must provide email");
	}
	
	@Test(priority = 5, groups = {"sanity"}, enabled = true)
	public void verifyResetMessageWithResetEmail() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		forgotPasswordPage.clickResetButtonWithResetEmail();
		System.out.println("getEmailSentConfirmationMessage: "+ forgotPasswordPage.getEmailSentConfirmationMessage());
		assertEquals(forgotPasswordPage.getErrorMessageWithEmptyResetEmail(), "");
		//TODO: How to verify message 'Email Sent' that only appears for few seconds
		//https://stackoverflow.com/questions/34890395/selenium-wait-for-element-to-appear-and-dissapear
	}
		
	@AfterMethod
	public void tearDown(ITestResult result) throws IOException {
		takeScreenshotOnTestFailure(result);
		driver.quit();
	}
	
}