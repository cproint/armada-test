package com.amsarmada.qa.automation.hcp.pages;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.joda.time.LocalTime;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;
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
public class RealTimeCAISOCarbonIntensityPage extends TestBase {
	
	DateFormat dfIn;
	DateFormat dfOut;
	String startTimeFromUI;
	String endTimeFromUI;
	DateTime startTime;
	DateTime endTime;
	Date date;
	
	@FindBy(css = ".dropdown--realtime-routing > .dropdown__toggle > .dropdown__icon")
	private WebElement dropDownArrowForBatteryChargeAndMarketPriceAndCAISOCharts;
	
	@FindBy(css = ".dropdown__item:nth-of-type(3)")
	private WebElement caisoCarbonIntensityDropDownListItem;
	
	@FindBy(css = "div:nth-of-type(1) > div > h3")
	private WebElement dateDisplays;

	@FindBy(css = ".typ--lightblue.mb3")
	private WebElement timeDisplays;

	@FindBy(css = ".statbox__stacked--bottom > ul > li> .legend__item > .legend__label")
	private WebElement caisoLabel;

	@FindBy(css = ".chart__stacked--bottom > .chart > .chart__overlaylabel")
	private WebElement caisoChartHeading;

	@FindBy(css = ".statbox__stacked--bottom > ul > li:nth-of-type(1) > h4 > .legend__value")
	private WebElement CAISOCarbonValue;
	
	private DataFromRestAPI fromRestAPI = new DataFromRestAPI();
	
	public RealTimeCAISOCarbonIntensityPage(){
		PageFactory.initElements(driver, this);
	}
	
	
	public boolean isCAISOLabelDisplayed() {

		if (TestUtil.isElementPresent(driver, caisoLabel) && caisoLabel.getText().trim().equalsIgnoreCase("CAISO carbon intensity")) {

			return true;
		}

		return false;

	}

	public boolean isCAISOChartHeadingDisplayed() {

		if (TestUtil.isElementPresent(driver, caisoChartHeading) && (caisoChartHeading.getText().trim().equalsIgnoreCase("CAISO carbon intensity (lbs CO2 / MWh)"))) {

			return true;
		}

		return false;

	}

	public void selectCAISOCarbonIntensityDropDownMenuItem() {

		dropDownArrowForBatteryChargeAndMarketPriceAndCAISOCharts.click();
		TestUtil.explicitWaitForElement(caisoCarbonIntensityDropDownListItem);
		caisoCarbonIntensityDropDownListItem.click();
		TestUtil.explicitWaitForElement(caisoChartHeading);

	}
	
	public String getDataPointsFromCAISOCarbonPage() throws InterruptedException {

		return CAISOCarbonValue.getText();

	}

	public String getCAISOCarbonIntensityValuesFromRestAPI() throws InterruptedException, ParseException {

		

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

		return fromRestAPI.getDataValuesForCAISOCarbonPage(startTime.toString(),
				endTime.toString());
	}

}
