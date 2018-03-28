package com.amsarmada.qa.automation.hcp.tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.io.IOException;

import org.testng.ITestResult;
import org.testng.Reporter;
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
	
	@DataProvider(name = "invalidCredentials")
	public static Object[][] invalidLoginCredentials() {
	    return new Object[][] {
	    							{"optimization@advmicrogrid.com", "invalidPassword"},
	    							{"optimization@advmicrogrid.com", ""},
	    							{"optimization@advmicrogrid.com", " "},
	    							{"invalidemail@advmicrogrid.com", "25Stillman"},
	    							{"", ""},
	    							{" ", " "},
	    							{"invali<>dem!#$%^&*()@advmicrogrid.com", "25Stillman"},
	    							{"invalidemailformat.com", "25Stillman"}
	    						  };
	}
	
	@BeforeMethod
	public void setup(){
	  
		
		//logger.info("Before calling launchBrowser()");
		launchBrowser();
		loginPage = new LoginPage();
		
		
	}

	//Use the below Retry Logic only if few Test Cases are to specifically re-run 
	//in case of failure. This is not a good approach. better to retest failed testcases
	//at Test Suite Level (Run Time)
	//@Test(priority = 1, retryAnalyzer = com.amsarmada.qa.automation.retryanalyzer.RetryAnalyzer.class)
	@Test(priority = 1, groups = {"sanity"}, enabled = true)
	public void verifyLoginPageTitle() {
		extentTest = extent.startTest("VerifyLoginPageTitleTest");

		assertEquals("Advanced Microgrid Solutions",loginPage.verifyLoginPageTitle(),"Login Page Title Not Matched");
		
	}
	
	@Test(priority = 2, groups = {"sanity"}, enabled = true)
	public void verifyLoginPageEmailTextBox() {
		extentTest = extent.startTest("VerifyLoginPageEmailTextBoxTest");

		assertTrue(loginPage.verifyLoginEmailTextboxIsDisplayed());
		assertTrue(loginPage.verifyLoginEmailTextboxIsEnabled());
		assertTrue(loginPage.verifyLoginEmailTextboxIsEmpty());
	}
	
	@Test(priority = 3, groups = {"sanity"}, enabled = true)
	public void verifyLoginPagePasswordTextBox() {
		extentTest = extent.startTest("verifyLoginPagePasswordTextBoxTest");

		assertTrue(loginPage.verifyLoginPasswordTextboxIsDisplayed());
		assertTrue(loginPage.verifyLoginPasswordTextboxIsEnabled());
		assertTrue(loginPage.verifyLoginPasswordTextboxIsEmpty());
	}
	
	@Test(priority = 4, groups = {"sanity"}, enabled = true)
	public void verifyLoginButton() {
		extentTest = extent.startTest("verifyLoginButtonTest");

		assertTrue(loginPage.verifyLoginButtonIsDisplayed());
		assertTrue(loginPage.verifyLoginButtonIsEnabled());
		assertTrue(loginPage.verifyLoginPasswordTextboxIsEmpty());
		assertEquals("Login", loginPage.verifyLoginButtonText());
	}
	
	@Test(priority = 5, groups = {"sanity"}, enabled = true)
	public void verifyForgotPasswordLink() {
		extentTest = extent.startTest("verifyForgotPasswordLink");

		assertTrue(loginPage.isForgotPasswordLinkDisplayed());
		assertTrue(!loginPage.isForgotPasswordLinkEnabled());
	}	
	
	@Test(priority = 6, groups = {"regression"}, enabled = true, dataProvider = "invalidCredentials")
	public void verifyLoginToHCPWithInValidCredentials(String email, String password) {
		extentTest = extent.startTest("verifyLoginToHCPWithInValidCredentials");

		try {
			homePage = loginPage.login(email, password);
			assertTrue(loginPage.isInvalidCredentialsErrorMessageDisplayed());
		}
		catch(Exception exception) {
			logger.info("Should not be able to login with invalid credentials: " + exception.getMessage());
			Reporter.getCurrentTestResult().setStatus(ITestResult.FAILURE);	
		}
	}
	
	@Test(priority = 7, groups = {"sanity", "regression"}, enabled = true)
	public void verifyLoginToHCPWithValidCredentials() {
		extentTest = extent.startTest("verifyLoginToHCPWithValidCredentials");

		homePage = loginPage.login(prop.getProperty("email"), prop.getProperty("password"));
		assertTrue(homePage.isHomePageImageDisplayed());		
	}
	

	@AfterMethod
	public void tearDown(ITestResult result) throws IOException {
		takeScreenshotOnTestFailure(result);
		driver.quit();	
	}
	

}
