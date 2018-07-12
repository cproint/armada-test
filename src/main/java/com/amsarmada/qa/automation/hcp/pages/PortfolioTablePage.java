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
public class PortfolioTablePage extends TestBase {

	@FindBy(css = "div:nth-of-type(2) > div > div> div> div:nth-of-type(2)> span:nth-of-type(1)")
	private WebElement radioButtonToCheckAndUncheckAllSites;

	@FindBy(css = "div:nth-of-type(2) > div > div> div> div:nth-of-type(2)> span:nth-of-type(2)")
	private WebElement addressLabel;

	@FindBy(css = "div:nth-of-type(2) > div > div> div> div:nth-of-type(2)> span:nth-of-type(3)")
	private WebElement batteryCapacityLabel;

	@FindBy(css = "div:nth-of-type(2) > div > div> div> div:nth-of-type(2)> span:nth-of-type(4)")
	private WebElement periodLabel;

	@FindBy(css = "div:nth-of-type(2) > div > div> div> div:nth-of-type(2)> span:nth-of-type(5)")
	private WebElement averagePeakLabel;

	@FindBy(css = "div:nth-of-type(2) > div > div> div> div:nth-of-type(2)> span:nth-of-type(6)")
	private WebElement averageReductionLabel;

	@FindBy(css = "div:nth-of-type(2) > div > div> div> div:nth-of-type(2)> span:nth-of-type(7)")
	private WebElement billLabel;

	@FindBy(css = "div:nth-of-type(2) > div > div> div> div:nth-of-type(2)> span:nth-of-type(8)")
	private WebElement billSavingsLabel;

	@FindBy(css = ".table__cell:nth-of-type(1)>h4")
	private WebElement totalCountOfSites;

	@FindBy(css = ".table__cell:nth-of-type(2)>h4")
	private WebElement totalBatteryCapacity;

	@FindBy(css = ".table__cell:nth-of-type(3)>h4")
	private WebElement totalBillPeriod;

	@FindBy(css = ".table__cell:nth-of-type(4)>h4")
	private WebElement totalPeakAverage;

	@FindBy(css = ".table__cell:nth-of-type(5)>h4")
	private WebElement totalPeakReductionAverage;

	@FindBy(css = ".table__cell:nth-of-type(6)>h4")
	private WebElement totalBillAmount;

	@FindBy(css = ".list--itemized__label.list-header")
	private WebElement totalBillSavings;

	@FindBy(css = ".list--itemized__value.list-header")
	private WebElement totalPercentBillSavings;	
	
	@FindBy(css = ".row>span:nth-of-type(1)")
	private WebElement homepageLink;

	@FindBy(css = ".row>span:nth-of-type(2)")
	private WebElement exportDataAsCSVLink;

	public PortfolioTablePage(){
		PageFactory.initElements(driver, this);
	}
	
	public boolean isRadioButtonToCheckAndUncheckAllSitesDisplayed() {

		if (TestUtil.isElementPresent(driver, radioButtonToCheckAndUncheckAllSites)) {
			return true;
		}
		return false;
	}

	public boolean isAddressLabelDisplayed() {

		if (TestUtil.isElementPresent(driver, addressLabel)) {

			return true;
		}
		return false;
	}

	public boolean isBatteryCapacityLabelDisplayed() {

		if (TestUtil.isElementPresent(driver, batteryCapacityLabel)) {

			return true;
		}
		return false;
	}

	public boolean isPeriodLabelDisplayed() {

		if (TestUtil.isElementPresent(driver, periodLabel)) {

			return true;
		}
		return false;
	}

	public boolean isAveragePeakLabelDisplayed() {

		if (TestUtil.isElementPresent(driver, averagePeakLabel)) {

			return true;
		}
		return false;
	}

	public boolean isAverageReductionLabelDisplayed() {

		if (TestUtil.isElementPresent(driver, averageReductionLabel)) {

			return true;
		}
		return false;
	}

	public boolean isBillLabelDisplayed() {

		if (TestUtil.isElementPresent(driver, billLabel)) {

			return true;
		}
		return false;
	}

	public boolean isBillSavingsLabelDisplayed() {

		if (TestUtil.isElementPresent(driver, billSavingsLabel)) {

			return true;
		}
		return false;
	}

	public boolean isTotalSitesCountDisplayed() {

		if (TestUtil.isElementPresent(driver, totalCountOfSites)) {

			return true;
		}
		return false;
	}

	public boolean isTotalBatteryCapacityDisplayed() {

		if (TestUtil.isElementPresent(driver, totalBatteryCapacity)) {

			return true;
		}
		return false;
	}

	public boolean isTotalBillPeriodDisplayed() {

		if (TestUtil.isElementPresent(driver, totalBillPeriod)) {

			return true;
		}
		return false;
	}

	public boolean isTotalAveragePeakDisplayed() {

		if (TestUtil.isElementPresent(driver, totalPeakAverage)) {

			return true;
		}
		return false;
	}

	public boolean isTotalPeakReductionDisplayed() {

		if (TestUtil.isElementPresent(driver, totalPeakReductionAverage)) {

			return true;
		}
		return false;
	}

	public boolean isTotalBillAmountDisplayed() {

		if (TestUtil.isElementPresent(driver, totalBillAmount)) {

			return true;
		}
		return false;
	}

	public boolean isTotalBillSavingsDisplayed() {

		if (TestUtil.isElementPresent(driver, totalBillSavings)) {

			return true;
		}
		return false;
	}

	public boolean isHomePageLinkDisplayed() {

		if (TestUtil.isElementPresent(driver, homepageLink)) {

			return true;
		}
		return false;
	}

	public boolean isExportDataAsCSVLinkDisplayed() {

		if (TestUtil.isElementPresent(driver, exportDataAsCSVLink)) {

			return true;
		}
		return false;
	}
	
	public String getTotalSiteCountOnPortfolioTablePage()  {

		return totalCountOfSites.getText();

	}
	
	public String getTotalBatteryCapacityOnPortfolioTablePage()  {

		return totalBatteryCapacity.getText();

	}
	
	public String getTotalBillPeriodOnPortfolioTablePage()  {

		return totalBillPeriod.getText();

	}
	
	public String getTotalPeakAverageOnPortfolioTablePage()  {

		return totalPeakAverage.getText();

	}
	
	public String getTotalPeakReductionAverageOnPortfolioTablePage()  {

		return totalPeakReductionAverage.getText();

	}
	
	public String getTotalBillAmountOnPortfolioTablePage()  {

		return totalBillAmount.getText();

	}
	
	public String getTotalBillSavingsOnPortfolioTablePage()  {

		return totalBillSavings.getText();

	}
	
	public String getPercentBillSavingsOnPortfolioTablePage()  {

		return totalPercentBillSavings.getText();

	}
	
	

}
