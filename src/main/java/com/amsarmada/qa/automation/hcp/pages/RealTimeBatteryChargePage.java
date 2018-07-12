package com.amsarmada.qa.automation.hcp.pages;


import java.awt.Robot;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.joda.time.LocalTime;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;
import org.openqa.selenium.Point;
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
public class RealTimeBatteryChargePage extends TestBase {
	
	// To MouseOver: Use Selenium's Actions class. 
	//Actions action = new Actions(driver);
	//action.moveToElement(overviewLink).build.perform();
	DateFormat dfIn;
	DateFormat dfOut;
	String startTimeFromUI;
	String endTimeFromUI;
	DateTime startTime;
	DateTime endTime;
	Date date;

	Point coordinates;
	Robot robot;
	
	@FindBy(css = ".dropdown--realtime-routing > .dropdown__toggle > .dropdown__icon")
	private WebElement dropDownArrowForBatteryChargeAndMarketPriceAndCAISOCharts;

	@FindBy(css = ".dropdown__item:nth-of-type(1)")
	private WebElement batteryChargeDropDownListItem;

	@FindBy(css = ".dropdown__item:nth-of-type(2)")
	private WebElement marketPriceDropDownListItem;

	@FindBy(css = ".dropdown__item:nth-of-type(3)")
	private WebElement caisoCarbonIntensityDropDownListItem;

	@FindBy(css = "h1.pr2")
	private WebElement energyUsageTitleText;

	@FindBy(css = ".dropdown--realtime-routing > .dropdown__toggle")
	private WebElement batteryChargeTitleText;

	@FindBy(css = ".dropdown--filter-by-trends> .dropdown__toggle")
	private WebElement dropDownFilterByDateRange;

	@FindBy(css = ".icon-arrow-left5.zoomer-left")
	private WebElement leftArrowZoomerOut;

	@FindBy(css = ".icon-minus3.zoomer-out")
	private WebElement minusZoomer;

	@FindBy(css = ".icon-plus3.zoomer-in")
	private WebElement leftArrowZoomerIn;

	@FindBy(css = ".icon-arrow-right5.zoomer-right")
	private WebElement plusZoomer;

	@FindBy(css = ".chart__stacked--top > .chart > .chart__overlaylabel")
	private WebElement dateRangeDispays;

	@FindBy(css = "div:nth-of-type(1) > div > h3")
	private WebElement dateDisplays;

	@FindBy(css = ".typ--lightblue.mb3")
	private WebElement timeDisplays;

	@FindBy(css = ".statbox__stacked--top > ul > li:nth-of-type(1)> .legend__item")
	private WebElement legendGridIsDisplayed;

	@FindBy(css = "ul > li:nth-of-type(2)> .legend__item")
	private WebElement legendTotalBuildingIsDisplayed;

	@FindBy(css = "ul > li:nth-of-type(3)> .legend__item")
	private WebElement legendBatteryIsDisplayed;

	@FindBy(css = ".statbox__stacked--bottom > ul > li:nth-of-type(1)> .legend__item")
	private WebElement legendBatteryChargingLevelIsDisplayed;

	@FindBy(css = ".statbox__stacked--top > ul > li:nth-of-type(1) > h4 > .legend__value")
	private WebElement legendGridValueIsDisplayed;

	@FindBy(css = ".statbox__stacked--top > ul > li:nth-of-type(2) > h4 > .legend__value")
	private WebElement legendTotalBuildingValueIsDisplayed;

	@FindBy(css = ".statbox__stacked--top > ul > li:nth-of-type(3) > h4 > .legend__value")
	private WebElement legendBatteryValueIsDisplayed;

	@FindBy(css = ".statbox__stacked--bottom > ul > li:nth-of-type(1) > h4 > .legend__value")
	private WebElement legendBatteryChargingLevelPercentageIsDisplayed;

	@FindBy(css = ".chart__stacked--top > .chart")
	private WebElement energyUsageChartDisplays;

	@FindBy(css = ".chart__stacked--top > .chart")
	private WebElement batteryChargeChartDisplays;

	@FindBy(css = ".chart__stacked--top> .chart > .chart__overlaylabel.typ--medium")
	private WebElement energyUsageChartTitle;

	@FindBy(css = ".chart__stacked--bottom> .chart > .chart__overlaylabel.typ--medium")
	private WebElement batteryChargeChartTitle;

	@FindBy(css = ".row>span:nth-of-type(1)")
	private WebElement setHomePageLink;

	@FindBy(css = ".row>span:nth-of-type(2)")
	private WebElement exportDataAsCSVFile;

	@FindBy(css = ".typ--caps>a[href*='trends']")
	private WebElement trendsTab;
	
	@FindBy(css = ".chart__stacked--bottom > .chart > .chart__overlaylabel")
	private WebElement lmpChartHeading;
	
	@FindBy(css = ".chart__stacked--bottom > .chart > .chart__overlaylabel")
	private WebElement caisoChartHeading;
	
	
	@FindBy(css = "h1[class='layout--align-left']")
	private WebElement trendsChartTitleIsDisplayed;
	
	private DataFromRestAPI fromRestAPI = new DataFromRestAPI();
	
	public RealTimeBatteryChargePage(){
		PageFactory.initElements(driver, this);
	}

	public boolean isBatteryChargeDropDownMenuItemPresent() {

		//dropDownArrowForBatteryChargeAndMarketPriceAndCAISOCharts.click();
		if (TestUtil.isElementPresent(driver, batteryChargeDropDownListItem)) {
			return true;
		}
		return false;
	}

	public boolean isMarketPriceDropDownMenuItemPresent() {

		if (TestUtil.isElementPresent(driver, marketPriceDropDownListItem)) {
			return true;
		}
		return false;
	}

	public boolean isCAISOCarbonIntensityMenuItemLinkPresent() {

		if (TestUtil.isElementPresent(driver, caisoCarbonIntensityDropDownListItem)) {
			return true;
		}
		return false;
	}

	public boolean isEnergyUsageTitleTextDisplayed() {

		if (TestUtil.isElementPresent(driver, energyUsageTitleText)) {
			return true;
		}
		return false;
	}

	public boolean isBatteryChargeTitleTextDisplayed() {

		if (TestUtil.isElementPresent(driver, batteryChargeTitleText)) {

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

	public boolean isLeftArrowZoomerOutDisplayed() {

		if (TestUtil.isElementPresent(driver, leftArrowZoomerOut)) {

			return true;
		}
		return false;
	}

	public boolean isMinusZoomerDisplayed() {

		if (TestUtil.isElementPresent(driver, minusZoomer)) {

			return true;
		}
		return false;
	}

	public boolean isLeftArrowZoomerInDisplayed() {

		if (TestUtil.isElementPresent(driver, leftArrowZoomerIn)) {

			return true;
		}
		return false;
	}

	public boolean isPlusZoomerDisplayed() {

		if (TestUtil.isElementPresent(driver, plusZoomer)) {

			return true;
		}
		return false;
	}

	public boolean isDateRangeDisplayed() {

		if (TestUtil.isElementPresent(driver, dateRangeDispays)) {

			return true;
		}
		return false;
	}

	public boolean isTimeDisplayed() {

		if (TestUtil.isElementPresent(driver, timeDisplays)) {

			return true;
		}
		return false;
	}

	public boolean isLegendGridDisplayed() {

		if (TestUtil.isElementPresent(driver, legendGridIsDisplayed)) {

			return true;
		}
		return false;
	}

	public boolean isLegendTotalBuildingDisplayed() {

		if (TestUtil.isElementPresent(driver, legendTotalBuildingIsDisplayed)) {

			return true;
		}
		return false;
	}

	public boolean isLegendBatteryDisplayed() {

		if (TestUtil.isElementPresent(driver, legendBatteryIsDisplayed)) {

			return true;
		}
		return false;
	}

	public boolean isLegendBatteryChargingLevelDisplayed() {

		if (TestUtil.isElementPresent(driver, legendBatteryChargingLevelIsDisplayed)) {

			return true;
		}
		return false;
	}

	public boolean isLegendGridValueDisplayed() {

		if (TestUtil.isElementPresent(driver, legendGridValueIsDisplayed)) {

			return true;
		}
		return false;
	}

	public boolean isLegendTotalBuildingValueDisplayed() {

		if (TestUtil.isElementPresent(driver, legendTotalBuildingValueIsDisplayed)) {

			return true;
		}
		return false;
	}

	public boolean isLegendBatteryValueDisplayed() {

		if (TestUtil.isElementPresent(driver, legendBatteryValueIsDisplayed)) {

			return true;
		}
		return false;
	}

	public boolean isLegendBatteryChargingLevelPercentageDisplayed() {

		if (TestUtil.isElementPresent(driver, legendBatteryChargingLevelPercentageIsDisplayed)) {

			return true;
		}
		return false;
	}

	public boolean isEnergyUsageChartDisplayed() {

		if (TestUtil.isElementPresent(driver, energyUsageChartDisplays)) {

			return true;
		}
		return false;
	}

	public boolean isBatteryChargeChartDisplayed() {
		return batteryChargeChartDisplays.isDisplayed();
	}

	public boolean isEnergyUsageChartTitleDisplayed() {

		if (TestUtil.isElementPresent(driver, energyUsageChartTitle)) {

			return true;
		}
		return false;
	}

	public boolean isBatteryChargeChartTitleDisplayed() {

		if (TestUtil.isElementPresent(driver, batteryChargeChartTitle)) {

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

	public boolean isExportDataAsCSVFileLinkDisplayed() {

		if (TestUtil.isElementPresent(driver, exportDataAsCSVFile)) {

			return true;
		}
		return false;
	}

	public RealTimeBatteryChargePage selectBatteryChargeDropDownLink() throws Exception {

		batteryChargeDropDownListItem.click();

		return PageFactory.initElements(driver, RealTimeBatteryChargePage.class);
	}

	public String getStartTimeInUTCFormat() throws Exception {
		return dateDisplays.getText().trim();
	}

	public String getTime() throws Exception {

		return timeDisplays.getText().trim();
	}

	public void selectBatteryChargeDropDownMenuItem() {

		dropDownArrowForBatteryChargeAndMarketPriceAndCAISOCharts.click();
		TestUtil.explicitWaitForElement(batteryChargeDropDownListItem);
		batteryChargeDropDownListItem.click();
		TestUtil.explicitWaitForElement(batteryChargeChartTitle);
	}



	public TrendsPage clickTrendsTab() throws InterruptedException {

		trendsTab.click();
		TestUtil.explicitWaitForElement(trendsChartTitleIsDisplayed);
		return PageFactory.initElements(driver, TrendsPage.class);
	}

	public String getDataPointsGridValueBatteryValueAndBatteryChargingLevelPercentagefromBatteryChargePage() throws InterruptedException {

		return legendGridValueIsDisplayed.getText() + " " + legendTotalBuildingValueIsDisplayed.getText() + " "
				+ legendBatteryValueIsDisplayed.getText() + " "
				+ legendBatteryChargingLevelPercentageIsDisplayed.getText();

	}

	public String getBatteryChargeValuesFromEndPoint() throws InterruptedException, ParseException {

		

		startTimeFromUI = dateDisplays.getText().trim() + " " + timeDisplays.getText().trim();

		dfIn = new SimpleDateFormat("MM/dd/yy hh:mm aa");

		date = null;
		startTime = null;
		try {

			// Converting the input String to Date
			date = dfIn.parse(startTimeFromUI);
			// Convert Java date to Joda DateTime
			DateTime dateTime = new DateTime(date);
			// Convert Joda DateTime to UTC
			startTime = dateTime.toDateTime(DateTimeZone.UTC);
			
		} catch (ParseException pe) {
			pe.printStackTrace();
		}

		String TimeFromUI = timeDisplays.getText().trim();

		DateTimeFormatter formatter = DateTimeFormat.forPattern("h:mm a");
		LocalTime time = formatter.parseLocalTime(TimeFromUI);
		time = time.plusMinutes(1);

		TimeFromUI = formatter.print(time);
		endTimeFromUI = dateDisplays.getText().trim() + " " + TimeFromUI;

		dfIn = new SimpleDateFormat("MM/dd/yy hh:mm aa");

		date = null;
		endTime = null;
		try {
			// Converting the input String to Date
			date = dfIn.parse(endTimeFromUI);
			// Changing the format of date and storing it in String
			DateTime dateTime = new DateTime(date);
			// Convert Joda DateTime to UTC
			endTime = dateTime.toDateTime(DateTimeZone.UTC);

		} catch (ParseException pe) {
			pe.printStackTrace();
		}
		
		return fromRestAPI.getDataValuesForBatteryChargePage(startTime.toString(),
				endTime.toString());
	}


}
