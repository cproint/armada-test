package com.amsarmada.qa.automation.hcp.pages;

import java.awt.AWTException;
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
import org.openqa.selenium.By;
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
public class RealTimeMarketPricePage extends TestBase {
	
	DateFormat dfIn;
	DateFormat dfOut;
	String startTimeFromUI;
	String endTimeFromUI;
	DateTime startTime;
	DateTime endTime;
	Date date;
	
	Point coordinates;
	Robot robot;
	
	private DataFromRestAPI fromRestAPI = new DataFromRestAPI();
	
	
	@FindBy(css = ".dropdown--realtime-routing > .dropdown__toggle > .dropdown__icon")
	private WebElement dropDownArrowForBatteryChargeAndMarketPriceAndCAISOCharts;
	
	@FindBy(css = ".dropdown__item:nth-of-type(2)")
	private WebElement marketPriceDropDownListItem;
	
	@FindBy(css = "div:nth-of-type(1) > div > h3")
	private WebElement dateDisplays;

	@FindBy(css = ".typ--lightblue.mb3")
	private WebElement timeDisplays;

	@FindBy(css = ".statbox__stacked--bottom > ul > li:nth-of-type(1)> .legend__item > .legend__label")
	private WebElement realTimeLMPLabel;

	@FindBy(css = ".statbox__stacked--bottom > ul > li:nth-of-type(2)> .legend__item > .legend__label")
	private WebElement dayAheadLMPLabel;

	@FindBy(css = ".chart__stacked--bottom > .chart > .chart__overlaylabel")
	private WebElement lmpChartHeading;

	@FindBy(css = ".statbox__stacked--bottom > ul > li:nth-of-type(1) > h4 > .legend__value")
	private WebElement RT5MValue;

	@FindBy(css = ".statbox__stacked--bottom > ul > li:nth-of-type(2) > h4 > .legend__value")
	private WebElement DAHRValue;

	
	public RealTimeMarketPricePage(){
		PageFactory.initElements(driver, this);
	}
	
	//Actions
	public boolean isRealTimeLMPLabelDisplayed() {

		if (TestUtil.isElementPresent(driver, realTimeLMPLabel) && realTimeLMPLabel.getText().trim().equalsIgnoreCase("Real-time LMP")) {

			return true;
		}

		return false;

	}

	public boolean isDayAheadLMPLabelDisplayed() {

		if (TestUtil.isElementPresent(driver, dayAheadLMPLabel) && dayAheadLMPLabel.getText().trim().equalsIgnoreCase("Day-ahead LMP")) {

			return true;
		}

		return false;

	}

	public boolean isLMPChartHeadingDisplayed() {

		if (TestUtil.isElementPresent(driver, lmpChartHeading)) {

			return true;
		}

		return false;

	}

	public boolean isLMPChartHeadingTitleDisplayed() {

		if (lmpChartHeading.getText().trim().equalsIgnoreCase("Market price ($ / kWh)")) {

			return true;
		}

		return false;

	}

	public void selectMarketPriceDropDownMenuItem() throws InterruptedException, AWTException {

		dropDownArrowForBatteryChargeAndMarketPriceAndCAISOCharts.click();
		TestUtil.explicitWaitForElement(marketPriceDropDownListItem);
		marketPriceDropDownListItem.click();
		TestUtil.explicitWaitForElement(lmpChartHeading);
		Thread.sleep(5000);
		
		coordinates = driver.findElement(By.cssSelector(".statbox__stacked--bottom > ul > li:nth-of-type(1)> .legend__item > .legend__label")).getLocation();

		  robot = new Robot();

		  robot.mouseMove(coordinates.getX()-550,coordinates.getY());
		  
		  Thread.sleep(5000);
		  

	}
	
	
	public String getDataPointsFromMarketPricePage() throws InterruptedException {
		
		//return RT5MValue.getText() + " " + DAHRValue.getText();
		return RT5MValue.getText();
	}
	
	public String getMarketPriceValuesFromRestAPI() throws InterruptedException, ParseException, AWTException {

		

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

		return fromRestAPI.getDataValuesForMarketPricePage(startTime.toString(),
				endTime.toString());
	}
	
	

}
