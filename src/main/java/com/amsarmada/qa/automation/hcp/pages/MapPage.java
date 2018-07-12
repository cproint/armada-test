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
public class MapPage extends TestBase {
	
	@FindBy(css = ".mapboxgl-canvas")
	private WebElement mapIsDisplayed;

	@FindBy(css = ".input__range__control.zoom:nth-of-type(2)")
	private WebElement zoomOutButtonExists;

	@FindBy(css = ".input__range__control.zoom:nth-of-type(1)")
	private WebElement zoomInButtonExists;

	@FindBy(css = "span:nth-of-type(1) > .typ--lightblue")
	private WebElement addressLabelIsDisplayed;

	@FindBy(css = "span:nth-of-type(2) > .typ--lightblue")
	private WebElement batteryCapacityLabelIsDisplayed;

	@FindBy(css = "span:nth-of-type(3) > .typ--lightblue")
	private WebElement periodLabelIsDisplayed;

	@FindBy(css = "span:nth-of-type(4) > .typ--lightblue")
	private WebElement averagePeakLabelIsDisplayed;

	@FindBy(css = "span:nth-of-type(5) > .typ--lightblue")
	private WebElement averageReductionLabelIsDisplayed;

	@FindBy(css = "span:nth-of-type(6) > .typ--lightblue")
	private WebElement billLabelIsDisplayed;

	@FindBy(css = "span> h4 > div.typ--aux.typ--lightblue")
	private WebElement billSavingsLabelIsDisplayed;

	@FindBy(css = ".table__cell:nth-of-type(1)>h4")
	private WebElement totalCountOfSitesIsDisplayed;

	@FindBy(css = ".table__cell:nth-of-type(2)>h4")
	private WebElement totalBatteryCapacityIsDisplayed;

	@FindBy(css = ".table__cell:nth-of-type(3)>h4")
	private WebElement totalBillPeriodIsDisplayed;

	@FindBy(css = ".table__cell:nth-of-type(4)>h4")
	private WebElement totalPeakAverageIsDisplayed;

	@FindBy(css = ".table__cell:nth-of-type(5)>h4")
	private WebElement totalPeakReductionAverageIsDisplayed;

	@FindBy(css = ".table__cell:nth-of-type(6)>h4")
	private WebElement totalBillAmountIsDisplayed;

	@FindBy(css = ".list--itemized__label")
	private WebElement totalBillSavingsIsDisplayed;

	@FindBy(css = ".list--itemized__value")
	private WebElement totalPercentBillSavingsIsDisplayed;
	
	@FindBy(css = ".row>span")
	private WebElement homepageLink;
	
	@FindBy(css = "div:nth-of-type(2) > div > div> div> div:nth-of-type(2)> span:nth-of-type(1)")
	private WebElement radioButtonToCheckAndUncheckAllSitesIsDisplayed;

	public MapPage(){
		PageFactory.initElements(driver, this);
	}

	//Actions
	public boolean isMapWithOperationalSitesDisplayed() {

		if (TestUtil.isElementPresent(driver, mapIsDisplayed)) {
			return true;
		}
		return false;
	}

	public boolean isZoomOutButtonDisplayed() {

		if (TestUtil.isElementPresent(driver, zoomOutButtonExists)) {

			return true;
		}
		return false;
	}

	public boolean isZoomInButtonDisplayed() {

		if (TestUtil.isElementPresent(driver, zoomInButtonExists)) {

			return true;
		}
		return false;
	}

	public boolean isAddressLabelDisplayed() {

		if (TestUtil.isElementPresent(driver, addressLabelIsDisplayed)) {

			return true;
		}
		return false;
	}

	public boolean isBatteryCapacityLabelDisplayed() {

		if (TestUtil.isElementPresent(driver, batteryCapacityLabelIsDisplayed)) {

			return true;
		}
		return false;
	}

	public boolean isPeriodLabelDisplayed() {

		if (TestUtil.isElementPresent(driver, periodLabelIsDisplayed)) {

			return true;
		}
		return false;
	}

	public boolean isAveragePeakLabelDisplayed() {

		if (TestUtil.isElementPresent(driver, averagePeakLabelIsDisplayed)) {

			return true;
		}
		return false;
	}

	public boolean isAverageReductionLabelDisplayed() {

		if (TestUtil.isElementPresent(driver, averageReductionLabelIsDisplayed)) {

			return true;
		}
		return false;
	}

	public boolean isBillLabelDisplayed() {

		if (TestUtil.isElementPresent(driver, billLabelIsDisplayed)) {

			return true;
		}
		return false;
	}

	public boolean isBillSavingsLabelDisplayed() {

		if (TestUtil.isElementPresent(driver, billSavingsLabelIsDisplayed)) {

			return true;
		}
		return false;
	}

	public boolean isTotalSitesCountDisplayed() {

		if (TestUtil.isElementPresent(driver, totalCountOfSitesIsDisplayed)) {

			return true;
		}
		return false;
	}

	public boolean isTotalBatteryCapacityDisplayed() {

		if (TestUtil.isElementPresent(driver, totalBatteryCapacityIsDisplayed)) {

			return true;
		}
		return false;
	}

	public boolean isTotalBillPeriodDisplayed() {

		if (TestUtil.isElementPresent(driver, totalBillPeriodIsDisplayed)) {

			return true;
		}
		return false;
	}

	public boolean isTotalAveragePeakDisplayed() {

		if (TestUtil.isElementPresent(driver, totalPeakAverageIsDisplayed)) {

			return true;
		}
		return false;
	}

	public boolean isTotalPeakReductionDisplayed() {

		if (TestUtil.isElementPresent(driver, totalPeakReductionAverageIsDisplayed)) {

			return true;
		}
		return false;
	}

	public boolean isTotalBillAmountDisplayed() {

		if (TestUtil.isElementPresent(driver, totalBillAmountIsDisplayed)) {

			return true;
		}
		return false;
	}

	public boolean isTotalBillSavingsDisplayed() {

		if (TestUtil.isElementPresent(driver, totalBillSavingsIsDisplayed)) {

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

	public String getTotalSiteCountOnMapPage() throws InterruptedException {

		return totalCountOfSitesIsDisplayed.getText();

	}
	
	public String getTotalBatteryCapacityOnMapPage() throws InterruptedException {

		return totalBatteryCapacityIsDisplayed.getText();

	}
	
	public String getTotalBillPeriodRangeOnMapPage() throws InterruptedException {
		
		return totalBillPeriodIsDisplayed.getText();

	}
	
	public String getTotalPeakAverageOnMapPage() throws InterruptedException {

		return totalPeakAverageIsDisplayed.getText();

	}
	
	public String getTotalPeakReductionAverageOnMapPage() throws InterruptedException {

		return totalPeakReductionAverageIsDisplayed.getText();

	}
	
	public String getTotalBillAmountOnMapPage() throws InterruptedException {

		return totalBillAmountIsDisplayed.getText();

	}
	
	public String getTotalBillSavingsOnMapPage() throws InterruptedException {

		return totalBillSavingsIsDisplayed.getText();

	}
	
	public String getPercentBillSavingsOnMapPage() throws InterruptedException {

		return totalPercentBillSavingsIsDisplayed.getText();

	}

}
