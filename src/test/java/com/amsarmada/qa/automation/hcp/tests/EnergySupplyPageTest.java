package com.amsarmada.qa.automation.hcp.tests;

import java.io.IOException;
import java.text.ParseException;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.amsarmada.qa.automation.base.TestBase;
import com.amsarmada.qa.automation.hcp.pages.EnergySupplyPage;
import com.amsarmada.qa.automation.hcp.pages.HomePage;
import com.amsarmada.qa.automation.hcp.pages.LoginPage;
/**
 * @author mtulugu
 *
 */
public class EnergySupplyPageTest extends TestBase{
	
	LoginPage loginPage;
	HomePage homePage;
	EnergySupplyPage energySupplyPage;
	
	
	public EnergySupplyPageTest(){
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
		homePage.clickEnergySupplyPageLink();
		energySupplyPage = new EnergySupplyPage();		
	}
	
	@Test(priority = 1, groups = {"sanity"}, enabled = true)
	public void VerifyIfBatteryChargeChartMenuItemIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		energySupplyPage.isEnergySupplyChartTitleDisplayed();		
	}
	
	@Test(priority = 2, groups = {"sanity"}, enabled = true)
	public void VerifyIfDropDownFilterByDateRangeIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		energySupplyPage.isDropDownFilterByDateRangeDisplayed();		
	}
	
	@Test(priority = 3, groups = {"sanity"}, enabled = true)
	public void VerifyIfDateRangeIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		energySupplyPage.isDateRangeDispayed();		
	}
	
	@Test(priority = 4, groups = {"sanity"}, enabled = true)
	public void VerifyIfDateIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		energySupplyPage.isDateDisplayed();		
	}
	
	@Test(priority = 5, groups = {"sanity"}, enabled = true)
	public void VerifyIfTimeIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		energySupplyPage.isTimeDisplayed();		
	}
	
	@Test(priority = 6, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendNaturalGasIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		energySupplyPage.isLegendNaturalGasDisplayed();		
	}
	
	@Test(priority = 7, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendHydroIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		energySupplyPage.isLegendHydroDisplayed();		
	}
	
	@Test(priority = 8, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendGeothermalIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		energySupplyPage.isLegendGeothermalDisplayed();		
	}
	
	@Test(priority = 9, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendBiofuelIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		energySupplyPage.isLegendBiofuelDisplayed();		
	}
	
	@Test(priority = 10, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendSolarIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		energySupplyPage.isLegendSolarDisplayed();		
	}
	
	@Test(priority = 11, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendWindIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		energySupplyPage.isLegendWindDisplayed();		
	}
	
	@Test(priority = 12, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendNuclearIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		energySupplyPage.isLegendNuclearDisplayed();		
	}
	@Test(priority = 13, groups = {"sanity"}, enabled = true)
	public void VerifyIfNaturalGasEnergyValueIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		energySupplyPage.isNaturalGasEnergyValueDisplayed();		
	}
	@Test(priority = 14, groups = {"sanity"}, enabled = true)
	public void VerifyIfHydroEnergyValueIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		energySupplyPage.isHydroEnergyValueDisplayed();		
	}
	@Test(priority = 15, groups = {"sanity"}, enabled = true)
	public void VerifyIfGeothermalEnergyValueIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		energySupplyPage.isGeothermalEnergyValueDisplayed();		
	}
	
	@Test(priority = 16, groups = {"sanity"}, enabled = true)
	public void VerifyIfBiofuelEnergylValueIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		energySupplyPage.isBiofuelEnergylValueDisplayed();		
	}
	@Test(priority = 17, groups = {"sanity"}, enabled = true)
	public void VerifyIfSolarEnergyValueIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		energySupplyPage.isSolarEnergyValueDisplayed();		
	}
	@Test(priority = 18, groups = {"sanity"}, enabled = true)
	public void VerifyIfWindEnergyValueIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		energySupplyPage.isWindEnergyValueDisplayed();		
	}
	@Test(priority = 19, groups = {"sanity"}, enabled = true)
	public void VerifyIfNuclearEnergyValueIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		energySupplyPage.isNuclearEnergyValueDisplayed();		
	}
	
	@Test(priority = 20, groups = {"sanity"}, enabled = true)
	public void VerifyIfNaturalGasEnergyPercentIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		energySupplyPage.isNaturalGasEnergyPercentDisplayed();		
	}
	
	@Test(priority = 21, groups = {"sanity"}, enabled = true)
	public void VerifyIfGeothermalEnergyPercentIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		energySupplyPage.isGeothermalEnergyPercentDisplayed();		
	}
	
	@Test(priority = 22, groups = {"sanity"}, enabled = true)
	public void VerifyIfBiofuelEnergylPercentIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		energySupplyPage.isBiofuelEnergylPercentDisplayed();		
	}
	
	@Test(priority = 23, groups = {"sanity"}, enabled = true)
	public void VerifyIfSolarEnergyPercentIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		energySupplyPage.isSolarEnergyPercentDisplayed();		
	}
	
	@Test(priority = 24, groups = {"sanity"}, enabled = true)
	public void VerifyIfWindEnergyPercentIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		energySupplyPage.isWindEnergyPercentDisplayed();		
	}
	
	@Test(priority = 25, groups = {"sanity"}, enabled = true)
	public void VerifyIfNuclearEnergyPercentIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		energySupplyPage.isNuclearEnergyPercentDisplayed();		
	}
	
	@Test(priority = 26, groups = {"sanity"}, enabled = true)
	public void VerifyIfSetHomePageLinkIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		energySupplyPage.isSetHomePageLinkDisplayed();		
	}
	
	@Test(priority = 27, groups = {"sanity"}, enabled = true)
	public void VerifyIfDropDownArrowToChooseDateRangeIsDisplayed() {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		energySupplyPage.isDropDownArrowToChooseDateRangeDisplayed();		
	}
	
	//Do not run this TC until AMS-3735 is fixed (Energy Supply Page - Time Range for Energy values appears to be incorrect)
	@Test(priority = 28, enabled = true, groups = { "regression" })
	public void testDataPointsOnEnergySupplyPage() throws InterruptedException, ParseException {
		class Local{};
		extentTest = extent.startTest(Local.class.getEnclosingMethod().getName());
		// TODO: Tried mouse hover not working sometimes.Also, it won't work if browser is minimized. waiting for the fix AMS-3460
		// http://stackoverflow.com/questions/12974488/selenium-webdriver-move-mouse-to-point
		// Energy Supply Page - Time Range for Energy values appears to be incorrect
		
		logger.info("From UI   "+energySupplyPage.getDataPointsFromEnergySupplyPage());
		logger.info("From Datapoint  "+energySupplyPage.getEnergySupplyValuesFromRestAPI());

		/*assertTrue(energySupplyPage.getDataPointsFromEnergySupplyPage()
				.equalsIgnoreCase(energySupplyPage.getEnergySupplyValuesFromRestAPI()));
*/

//TODO: Ask Jason Fry why the endpoint is not returning correct values but Swagger does
	}

	
	@AfterMethod
	public void tearDown(ITestResult result) throws IOException {
		takeScreenshotOnTestFailure(result);
		driver.quit();	
	}
	
	

}
