package com.amsarmada.qa.automation.hcp.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.amsarmada.qa.automation.base.TestBase;
import com.amsarmada.qa.automation.util.TestUtil;

/**
 * @author mtulugu
 *
 */
public class OverviewPage extends TestBase{
	
	// //li[@class='typ--caps is-active']/a[contains(text(),'Overview')] 
	// In Chrome, after launching Dev Tool, choose Elements  and then click Cmd + F to check xpath etc
	@FindBy(css = ".is-active>a[href*='overview']")
	private WebElement overviewPageLinkHighlighted;
	

	@FindBy(css = "div > .typ--lightblue")
	private WebElement operationalDate;

	@FindBy(css = "div > .layout--relative")
	private WebElement currentStatusImage;

	@FindBy(css = "#path-info-0")
	private WebElement antsFlowFromGrid;

	@FindBy(css = "#path-info-1")
	private WebElement antsFlowFromBattery;

	@FindBy(css = "#path-info-2")
	private WebElement antsFlowFromOnsiteGen;

	@FindBy(css = "span.info-building")
	private WebElement buildingImage;

	@FindBy(css = ".typ--lightblue.typ--aux")
	private WebElement batteryCapacity;

	@FindBy(css = ".borderbox__status__links>a[href$='battery']")
	private WebElement imageLinkToRealTimeDataPage;

	@FindBy(css = ".borderbox__status__links>a[href$='trends']")
	private WebElement imageLinkToTrendsPage;

	@FindBy(css = ".borderbox__status__links>a[href$='energy']")
	private WebElement imageLinkToEnergyPage;

	@FindBy(css = ".dropdown--header>.dropdown__toggle>span[class$='icon']")
	private WebElement dropDownArrowForSiteSelection;

	@FindBy(css = ".dropdown--header--right > .dropdown__toggle > .dropdown__title")
	private WebElement companyTitle;

	@FindBy(css = ".dropdown--header--right>.dropdown__toggle>span[class$='icon']")
	private WebElement dropDownArrowForSettings;

	@FindBy(css = ".dropdown--single>.dropdown__toggle>span[class$='icon']")
	private WebElement dropDownArrowForBillMonth;

	@FindBy(css = ".mt2>strong")
	private WebElement currentBillMonth;

	@FindBy(css = "li:nth-of-type(1) >.list--itemized__value")
	private WebElement billSaving$;

	@FindBy(css = "li:nth-of-type(2)>.list--itemized__value")
	private WebElement peakReductionkW;

	@FindBy(css = "li:nth-of-type(3)>.list--itemized__value")
	private WebElement peakIncurredkW;

	@FindBy(css = ".row>span")
	private WebElement setAsHomePageLink;

	@FindBy(css = ".cf.infotitle>div>h1")
	private WebElement operationalServiceAddress;
	
	@FindBy(css = "li:nth-of-type(2).dropdown__item")
	private WebElement previousBillMonth;


	public OverviewPage(){
		PageFactory.initElements(driver, this);
	}
	
	//Actions
	
	public boolean isOverviewPageLinkHighlighted(){
		return overviewPageLinkHighlighted.isDisplayed();
	}
	
	public boolean isSiteAddressDisplayed() {
		return operationalServiceAddress.isDisplayed();

	}
	
	public boolean isOperationalDateDisplayed() {
		if (TestUtil.isElementPresent(driver, operationalDate)) {
			return true;
		}
		return false;
	}

	public boolean isCurrentStatusImageDisplayed() {
		if (TestUtil.isElementPresent(driver, currentStatusImage)) {
			return true;
		}
		return false;
	}

	public boolean isAntsFlowFromGridDisplayed() {
		if (TestUtil.isElementPresent(driver, antsFlowFromGrid)) {
			return true;
		}
		return false;
	}

	public boolean isAntsFlowFromBatteryDisplayed() {
		if (TestUtil.isElementPresent(driver, antsFlowFromBattery)) {
			return true;
		}
		return false;
	}

	public boolean isAntsFlowFromOnsiteGenDisplayed() {
		if (TestUtil.isElementPresent(driver, antsFlowFromOnsiteGen)) {
			return true;
		}
		return false;
	}

	public boolean isBuildingImageDisplayed() {
		if (TestUtil.isElementPresent(driver, buildingImage)) {
			return true;
		}
		return false;
	}

	public boolean isImageLinkToRealTimeDataPageDisplayed() {
		if (TestUtil.isElementPresent(driver, imageLinkToRealTimeDataPage)) {
			return true;
		}
		return false;
	}

	public boolean isImageLinkToTrendsPageDisplayed() {
		if (TestUtil.isElementPresent(driver, imageLinkToTrendsPage)) {
			return true;
		}
		return false;
	}

	public boolean isImageLinkToEnergyPageDisplayed() {
		if (TestUtil.isElementPresent(driver, imageLinkToEnergyPage)) {
			return true;
		}
		return false;
	}

	public boolean isDropDownLinkForSiteSelectionDisplayed() {
		if (TestUtil.isElementPresent(driver, dropDownArrowForSiteSelection)) {
			return true;
		}
		return false;
	}

	public boolean isCompanyTitleDisplayed() {
		if (TestUtil.isElementPresent(driver, companyTitle)) {
			return true;
		}
		return false;
	}

	public boolean isDropDownLinkForSettingsDisplayed() {
		if (TestUtil.isElementPresent(driver, dropDownArrowForSettings)) {
			return true;
		}
		return false;
	}

	public boolean isDropDownLinkForBillSavingsDisplayed() {
		if (TestUtil.isElementPresent(driver, dropDownArrowForBillMonth)) {
			return true;
		}
		return false;
	}

	public String getOperationalServiceAddressDataPoint() {

		return operationalServiceAddress.getText();
	}
	
	public String getOperationalDateDataPoint() {

		return operationalDate.getText();
	}
	
	public String getBillMonthDataPoint() {

		return currentBillMonth.getText();
	}
	
	
	public String getBillSavingsDataPoint() {

		return billSaving$.getText().replace("$", "").replace(",", "").trim();
	}

	public String getPeakReductionKWDataPoint() {

		return peakReductionkW.getText().replace("kW", "").replace(",", "").trim();
	}

	public String getPeakIncurredKWDataPoint() {

		return peakIncurredkW.getText().replace("kW", "").replace(",", "").trim();
	}

	public String getBatteryCapacityDataPoint() {

		return batteryCapacity.getText();
	}


	
	public boolean isBillDateRangeDisplayed() {
		if (TestUtil.isElementPresent(driver, currentBillMonth)) {
			return true;
		}
		return false;
	}

	public boolean isBillSaving$Displayed() {
		if (TestUtil.isElementPresent(driver, billSaving$)) {
			return true;
		}
		return false;
	}

	public boolean isPeakReductionKWDisplayed() {
		if (TestUtil.isElementPresent(driver, peakReductionkW)) {
			return true;
		}
		return false;
	}

	public boolean isPeakIncurredKWDisplayed() {
		if (TestUtil.isElementPresent(driver, peakIncurredkW)) {
			return true;
		}
		return false;
	}

	public boolean isSetAsHomePageLinkDisplayed() {
		if (TestUtil.isElementPresent(driver, setAsHomePageLink)) {
			return true;
		}
		return false;
	}

	public void selectDifferentBillingMonth() {
		dropDownArrowForBillMonth.click();
		previousBillMonth.click();
		//TODO: Improve this logic to select custom bill month
	}

	

}



