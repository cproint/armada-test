package com.amsarmada.qa.automation.hcp.pages;


import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.amsarmada.qa.automation.base.TestBase;
import com.amsarmada.qa.automation.util.DataFromRestAPI;
import com.amsarmada.qa.automation.util.TestUtil;
/**
 * @author mtulugu
 *
 */
public class TrendsPage extends TestBase {
	

	DateFormat dfIn;
	DateFormat dfOut;
	String startTimeFromUI;
	String endTimeFromUI;
	DateTime startTime;
	DateTime endTime;
	Date date;

	private DataFromRestAPI fromRestAPI = new DataFromRestAPI();

	@FindBy(css = "h1[class='layout--align-left']")
	private WebElement trendsChartTitleIsDisplayed;

	@FindBy(css = ".dropdown--filter-by-trends> .dropdown__toggle")
	private WebElement dropDownFilterByDateRange;

	@FindBy(css = ".chart__overlaylabel")
	private WebElement dateRangeDispays;

	@FindBy(css = ".statbox > .pb3:nth-of-type(1) > .legend__group-label.typ--caps")
	private WebElement legendTotalBuildingIsDisplayed;

	@FindBy(xpath = "//div[2]/strong")
	private WebElement legendGridIsDisplayed;

	@FindBy(css = ".peak-reduction-statbox > .pb3:nth-of-type(1) > .legend__group-label.typ--caps")
	private WebElement legendPeakReductionIsDisplayed;

	@FindBy(css = ".statbox > .pb3:nth-of-type(1) > .legend__item > .legend__value")
	private WebElement totalBuildingMaxValueIsDisplayed;

	@FindBy(css = ".statbox > .pb3:nth-of-type(2) > .legend__item > .legend__value")
	private WebElement gridMaxValueIsDisplayed;

	@FindBy(css = ".peak-reduction-statbox > .pb3 > .legend__item  > .legend__value")
	private WebElement peakReductionValueIsDisplayed;

	@FindBy(css = ".row>span:nth-of-type(1)")
	private WebElement setHomePageLink;

	@FindBy(css = ".row>span:nth-of-type(2)")
	private WebElement exportDataAsCSVFile;

	@FindBy(css = ".typ--caps>a[href*='energy']")
	private WebElement energySupplyTab;
	
	@FindBy(css = ".dropdown--filter-by-trends> .dropdown__toggle > .dropdown__icon")
	private WebElement dropDownArrowToChooseDateRange;
	
	@FindBy(css = ".dropdown__item:nth-of-type(2)")
	private WebElement last14DaysDisplay;
	
	@FindBy(css = ".icon-arrow-left5.zoomer-left")
	private WebElement leftZoomArrowLocation;
		
	public TrendsPage(){
		PageFactory.initElements(driver, this);
	}
	
	public boolean isTrendsChartTitleDisplayed() {

		if (TestUtil.isElementPresent(driver, trendsChartTitleIsDisplayed)) {
			return true;
		}
		return false;
	}

	public boolean isDropDownFilterByDateRangeDisplayed() {

		if (TestUtil.isElementPresent(driver, dropDownFilterByDateRange)) {
			return true;
		}
		return false;
	}

	public boolean isDateRangeDispayed() throws InterruptedException {
		//Notsure why wait is required but this verification is now working without failing :)
		//TestUtil.waitForElement(dateRangeDispays);

		if (TestUtil.isElementPresent(driver, dateRangeDispays)) {
			
			return true;
		}
		return false;
	}

	public boolean isLegendForTotalBuildingDisplayed() {

		if (TestUtil.isElementPresent(driver, legendTotalBuildingIsDisplayed)) {
			return true;
		}
		return false;
	}

	public boolean isLegendForGridDisplayed() {

		if (TestUtil.isElementPresent(driver, legendGridIsDisplayed)) {

			return true;
		}
		return false;
	}

	public boolean isLegendForPeakReductionDisplayed() {

		if (TestUtil.isElementPresent(driver, legendPeakReductionIsDisplayed)) {

			return true;
		}
		return false;
	}

	public boolean isTotalBuildingMaxValueDisplayed() {

		if (TestUtil.isElementPresent(driver, totalBuildingMaxValueIsDisplayed)) {
			return true;
		}
		return false;
	}

	public boolean isGridMaxValueDisplayed() {

		if (TestUtil.isElementPresent(driver, gridMaxValueIsDisplayed)) {

			return true;
		}
		return false;
	}

	public boolean isPeakReductionValueDisplayed() {

		if (TestUtil.isElementPresent(driver, peakReductionValueIsDisplayed)) {

			return true;
		}
		return false;
	}

	public boolean isSetHomePageLinkDisplayed() {

		if (TestUtil.isElementPresent(driver, setHomePageLink)) {

			return true;
		}
		return false;
	}

	public boolean isExportDataAsCSVFileDisplayed() {

		if (TestUtil.isElementPresent(driver, exportDataAsCSVFile)) {

			return true;
		}
		return false;
	}

	public String getDataPointsFromTrendsPage() throws InterruptedException {

		return totalBuildingMaxValueIsDisplayed.getText() + " " + gridMaxValueIsDisplayed.getText();

	}

	public String getGridAndFacilityPeakValuesOnTrendsPageFromRestAPI() throws InterruptedException, ParseException {

		String billPeriodRange = dateRangeDispays.getText().trim();

		String[] billPeriod = billPeriodRange.split("-");
		startTimeFromUI = billPeriod[0].trim();
		endTimeFromUI = billPeriod[1].trim();

		dfIn = new SimpleDateFormat("MM/dd/yyyy");

		date = null;
		startTime = null;
		try {

			// Converting the input String to Date
			date = dfIn.parse(startTimeFromUI);
			// Convert Java date to Joda DateTime
			DateTime dateTime = new DateTime(date);
			// Convert Joda DateTime to UTC
			startTime = dateTime.toDateTime(DateTimeZone.UTC);

			// Converting the input String to Date
			date = dfIn.parse(endTimeFromUI);
			// Convert Java date to Joda DateTime
			dateTime = new DateTime(date);
			// Convert Joda DateTime to UTC
			endTime = dateTime.toDateTime(DateTimeZone.UTC);

		} catch (ParseException pe) {
			pe.printStackTrace();
		}

		return fromRestAPI.getTotalBuildingMaxAndGridMaxOnTrendsPageFromRestAPI(startTime.toString(),
				endTime.toString());
	}
	

}
