package com.amsarmada.qa.automation.hcp.tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.io.IOException;

//import org.apache.log4j.Logger;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.amsarmada.qa.automation.base.TestBase;
import com.amsarmada.qa.automation.hcp.pages.HomePage;
import com.amsarmada.qa.automation.hcp.pages.LoginPage;


/**
 * @author mtulugu
 *
 */
public class LoginPageTest extends TestBase{
	
	//private static final Logger logger = Logger.getLogger(LoginPageTest.class.getName());
	
	LoginPage loginPage;
	HomePage homePage;
	

	public LoginPageTest() {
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
	
	
	@DataProvider
	public Object[][] getData()
	{
	//Rows - Number of times your test has to be repeated.
	//Columns - Number of parameters in test data.
	Object[][] data = new Object[3][2];

	// 1st row
	data[0][0] ="sampleuser1";
	data[0][1] = "abcdef";

	// 2nd row
	data[1][0] ="testuser2";
	data[1][1] = "zxcvb";
	
	// 3rd row
	data[2][0] ="guestuser3";
	data[2][1] = "pass123";

	return data;
	}
	
	
	
	@BeforeMethod
	public void setup(){
	  
		
		//logger.info("Before calling launchBrowser()");
		launchBrowser();
		loginPage = new LoginPage();
		
		
	}
	//TODO: https://www.ontestautomation.com/using-the-extentreports-testng-listener-in-selenium-page-object-tests/ 
	//Use this Retry Logic only if few Test Cases are specifically re-execute. This is not a good approach. better to apprroach at Test Suite Level (Run Time)
	//@Test(priority = 1, retryAnalyzer = com.amsarmada.qa.qa.automation.retryanalyzer.RetryAnalyzer.class)
	@Test(priority = 1, groups = {"sanity"}, enabled = false)
	public void verifyLoginPageTitleTest() {
		extentTest = extent.startTest("VerifyLoginPageTitleTest");

		assertEquals("Advanced Microgrid Solutions",loginPage.verifyLoginPageTitle(),"Login Page Title Not Matched");
		
	}
	
	@Test(priority = 2, groups = {"sanity"}, enabled = false)
	public void verifyLoginPageEmailTextBoxTest() {
		extentTest = extent.startTest("VerifyLoginPageEmailTextBoxTest");

		assertTrue(loginPage.verifyLoginEmailTextboxIsDisplayed());
		assertTrue(loginPage.verifyLoginEmailTextboxIsEnabled());
		assertTrue(loginPage.verifyLoginEmailTextboxIsEmpty());
	}
	
	@Test(priority = 3, groups = {"sanity"}, enabled = false)
	public void verifyLoginPagePasswordTextBoxTest() {
		extentTest = extent.startTest("verifyLoginPagePasswordTextBoxTest");

		assertTrue(loginPage.verifyLoginPasswordTextboxIsDisplayed());
		assertTrue(loginPage.verifyLoginPasswordTextboxIsEnabled());
		assertTrue(loginPage.verifyLoginPasswordTextboxIsEmpty());
	}
	
	@Test(priority = 4, groups = {"sanity"}, enabled = true)
	public void verifyLoginButtonTest() {
		extentTest = extent.startTest("verifyLoginButtonTest");

		assertTrue(loginPage.verifyLoginButtonIsDisplayed());
		assertTrue(loginPage.verifyLoginButtonIsEnabled());
		assertTrue(loginPage.verifyLoginPasswordTextboxIsEmpty());
		assertEquals("Login", loginPage.verifyLoginButtonText());
	}
	
	@Test(priority = 5, groups = {"sanity"}, enabled = false)
	public void verifyForgotPasswordLink() {
		extentTest = extent.startTest("verifyForgotPasswordLink");

		assertTrue(loginPage.isForgotPasswordLinkDisplayed());
		assertTrue(loginPage.isForgotPasswordLinkEnabled());
	}
	
	@Test(priority = 6, groups = {"sanity", "regression"}, enabled = false)
	public void verifyLoginToHCPTest() {
		extentTest = extent.startTest("verifyLoginToHCPTest");

		homePage = loginPage.login(prop.getProperty("email"), prop.getProperty("password"));
		assertTrue(homePage.isHomePageImageDisplayed());		
	}
	

	
	@AfterMethod
	public void tearDown(ITestResult result) throws IOException {
		takeScreenshotOnTestFailure(result);
		driver.quit();	
	}
	

}
