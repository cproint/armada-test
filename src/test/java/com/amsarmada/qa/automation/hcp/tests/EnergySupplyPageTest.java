package com.amsarmada.qa.automation.hcp.tests;

import java.text.ParseException;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.amsarmada.qa.automation.base.TestBase;
import com.amsarmada.qa.automation.hcp.pages.HomePage;
import com.amsarmada.qa.automation.hcp.pages.LoginPage;
import com.amsarmada.qa.automation.hcp.pages.EnergySupplyPage;

public class EnergySupplyPageTest extends TestBase{
	
	LoginPage loginPage;
	HomePage homePage;
	EnergySupplyPage energySupplyPage;
	
	
	public EnergySupplyPageTest(){
		super();
	}
	
	@BeforeClass
	public void setup(){
		
		launchBrowser();
		loginPage = new LoginPage();
		homePage = loginPage.login(prop.getProperty("email"), prop.getProperty("password"));	
		homePage.clickEnergySupplyPageLink();
		energySupplyPage = new EnergySupplyPage();		
	}
	
	@Test(priority = 1, groups = {"sanity"}, enabled = true)
	public void VerifyIfBatteryChargeChartMenuItemIsDisplayed() {
		energySupplyPage.isEnergySupplyChartTitleDisplayed();		
	}
	
	@Test(priority = 2, groups = {"sanity"}, enabled = true)
	public void VerifyIfDropDownFilterByDateRangeIsDisplayed() {
		energySupplyPage.isDropDownFilterByDateRangeDisplayed();		
	}
	
	@Test(priority = 3, groups = {"sanity"}, enabled = true)
	public void VerifyIfDateRangeIsDisplayed() {
		energySupplyPage.isDateRangeDispayed();		
	}
	
	@Test(priority = 4, groups = {"sanity"}, enabled = true)
	public void VerifyIfDateIsDisplayed() {
		energySupplyPage.isDateDisplayed();		
	}
	
	@Test(priority = 5, groups = {"sanity"}, enabled = true)
	public void VerifyIfTimeIsDisplayed() {
		energySupplyPage.isTimeDisplayed();		
	}
	
	@Test(priority = 6, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendNaturalGasIsDisplayed() {
		energySupplyPage.isLegendNaturalGasDisplayed();		
	}
	
	@Test(priority = 7, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendHydroIsDisplayed() {
		energySupplyPage.isLegendHydroDisplayed();		
	}
	
	@Test(priority = 8, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendGeothermalIsDisplayed() {
		energySupplyPage.isLegendGeothermalDisplayed();		
	}
	
	@Test(priority = 9, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendBiofuelIsDisplayed() {
		energySupplyPage.isLegendBiofuelDisplayed();		
	}
	
	@Test(priority = 10, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendSolarIsDisplayed() {
		energySupplyPage.isLegendSolarDisplayed();		
	}
	
	@Test(priority = 11, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendWindIsDisplayed() {
		energySupplyPage.isLegendWindDisplayed();		
	}
	
	@Test(priority = 12, groups = {"sanity"}, enabled = true)
	public void VerifyIfLegendNuclearIsDisplayed() {
		energySupplyPage.isLegendNuclearDisplayed();		
	}
	@Test(priority = 13, groups = {"sanity"}, enabled = true)
	public void VerifyIfNaturalGasEnergyValueIsDisplayed() {
		energySupplyPage.isNaturalGasEnergyValueDisplayed();		
	}
	@Test(priority = 14, groups = {"sanity"}, enabled = true)
	public void VerifyIfHydroEnergyValueIsDisplayed() {
		energySupplyPage.isHydroEnergyValueDisplayed();		
	}
	@Test(priority = 15, groups = {"sanity"}, enabled = true)
	public void VerifyIfGeothermalEnergyValueIsDisplayed() {
		energySupplyPage.isGeothermalEnergyValueDisplayed();		
	}
	
	@Test(priority = 16, groups = {"sanity"}, enabled = true)
	public void VerifyIfBiofuelEnergylValueIsDisplayed() {
		energySupplyPage.isBiofuelEnergylValueDisplayed();		
	}
	@Test(priority = 17, groups = {"sanity"}, enabled = true)
	public void VerifyIfSolarEnergyValueIsDisplayed() {
		energySupplyPage.isSolarEnergyValueDisplayed();		
	}
	@Test(priority = 18, groups = {"sanity"}, enabled = true)
	public void VerifyIfWindEnergyValueIsDisplayed() {
		energySupplyPage.isWindEnergyValueDisplayed();		
	}
	@Test(priority = 19, groups = {"sanity"}, enabled = true)
	public void VerifyIfNuclearEnergyValueIsDisplayed() {
		energySupplyPage.isNuclearEnergyValueDisplayed();		
	}
	
	@Test(priority = 20, groups = {"sanity"}, enabled = true)
	public void VerifyIfNaturalGasEnergyPercentIsDisplayed() {
		energySupplyPage.isNaturalGasEnergyPercentDisplayed();		
	}
	
	@Test(priority = 21, groups = {"sanity"}, enabled = true)
	public void VerifyIfGeothermalEnergyPercentIsDisplayed() {
		energySupplyPage.isGeothermalEnergyPercentDisplayed();		
	}
	
	@Test(priority = 22, groups = {"sanity"}, enabled = true)
	public void VerifyIfBiofuelEnergylPercentIsDisplayed() {
		energySupplyPage.isBiofuelEnergylPercentDisplayed();		
	}
	
	@Test(priority = 23, groups = {"sanity"}, enabled = true)
	public void VerifyIfSolarEnergyPercentIsDisplayed() {
		energySupplyPage.isSolarEnergyPercentDisplayed();		
	}
	
	@Test(priority = 24, groups = {"sanity"}, enabled = true)
	public void VerifyIfWindEnergyPercentIsDisplayed() {
		energySupplyPage.isWindEnergyPercentDisplayed();		
	}
	
	@Test(priority = 25, groups = {"sanity"}, enabled = true)
	public void VerifyIfNuclearEnergyPercentIsDisplayed() {
		energySupplyPage.isNuclearEnergyPercentDisplayed();		
	}
	
	@Test(priority = 26, groups = {"sanity"}, enabled = true)
	public void VerifyIfSetHomePageLinkIsDisplayed() {
		energySupplyPage.isSetHomePageLinkDisplayed();		
	}
	
	@Test(priority = 27, groups = {"sanity"}, enabled = true)
	public void VerifyIfDropDownArrowToChooseDateRangeIsDisplayed() {
		energySupplyPage.isDropDownArrowToChooseDateRangeDisplayed();		
	}
	
	//Do not run this TC until AMS-3735 is fixed (Energy Supply Page - Time Range for Energy values appears to be incorrect)
	@Test(priority = 28, enabled = true, groups = { "regression" })
	public void testDataPointsOnEnergySupplyPage() throws InterruptedException, ParseException {

		// TODO: Tried mouse hover not working sometimes.Also, it won't work if browser is minimized. waiting for the fix AMS-3460
		// http://stackoverflow.com/questions/12974488/selenium-webdriver-move-mouse-to-point
		// Energy Supply Page - Time Range for Energy values appears to be incorrect
		
System.out.println("From UI   "+energySupplyPage.getDataPointsFromEnergySupplyPage());
System.out.println("From Datapoint  "+energySupplyPage.getEnergySupplyValuesFromRestAPI());

		/*assertTrue(energySupplyPage.getDataPointsFromEnergySupplyPage()
				.equalsIgnoreCase(energySupplyPage.getEnergySupplyValuesFromRestAPI()));
*/

//TODO: Ask Jason Fry why the endpoint is not returning 
	}

	
	@AfterClass
	public void tearDown(){
		driver.quit();
	}
	

}
