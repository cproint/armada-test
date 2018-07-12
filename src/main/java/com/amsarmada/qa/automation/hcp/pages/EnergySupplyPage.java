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
public class EnergySupplyPage extends TestBase {
	
	DateFormat dfIn;
	DateFormat dfOut;
	String startTimeFromUI;
	String endTimeFromUI;
	DateTime startTime;
	DateTime endTime;
	Date date;

	@FindBy(css = "h1[class='layout--align-left']")
	private WebElement energySupplyChartTitleIsDisplayed;

	@FindBy(css = ".dropdown--filter-by-trends> .dropdown__toggle")
	private WebElement dropDownFilterByDateRange;

	@FindBy(css = ".dropdown--filter-by-trends> .dropdown__toggle > .dropdown__icon")
	private WebElement dropDownArrowToChooseDateRange;
	
	@FindBy(css = ".chart__overlaylabel.typ--medium")
	private WebElement dateRangeDispays;

	@FindBy(css = ".statbox__heading > .typ--medium")
	private WebElement dateDisplays;

	@FindBy(css = ".typ--lightblue.mb3")
	private WebElement timeDisplays;

	@FindBy(css = "li:nth-of-type(1) > .legend__item")
	private WebElement legendNaturalGasIsDisplayed;

	@FindBy(css = "li:nth-of-type(2) > .legend__item")
	private WebElement legendHydroIsDisplayed;

	@FindBy(css = "li:nth-of-type(3) > .legend__item")
	private WebElement legendGeothermalIsDisplayed;

	@FindBy(css = "li:nth-of-type(4) > .legend__item")
	private WebElement legendBioFuelIsDisplayed;

	@FindBy(css = "li:nth-of-type(5) > .legend__item")
	private WebElement legendSolarIsDisplayed;

	@FindBy(css = "li:nth-of-type(6) > .legend__item")
	private WebElement legendWindIsDisplayed;

	@FindBy(css = "li:nth-of-type(7) > .legend__item")
	private WebElement legendNuclearIsDisplayed;

	@FindBy(css = "li:nth-child(1) > h4 > .legend__value")
	private WebElement naturalGasEnergyValue;

	@FindBy(css = "li:nth-child(2) > h4 > .legend__value")
	private WebElement hydroEnergyValue;

	@FindBy(css = "li:nth-child(3) > h4 > .legend__value")
	private WebElement geoThermalEnergyValue;

	@FindBy(css = "li:nth-child(4) > h4 > .legend__value")
	private WebElement bioFuelEnergylValue;

	@FindBy(css = "li:nth-child(5) > h4 > .legend__value")
	private WebElement solarEnergyValue;

	@FindBy(css = "li:nth-child(6) > h4 > .legend__value")
	private WebElement windEnergyValue;

	@FindBy(css = "li:nth-child(7) > h4 > .legend__value")
	private WebElement nuclearEnergyValue;

	@FindBy(css = "li:nth-child(1) > h4 > .legend__label")
	private WebElement naturalGasEnergyPercent;

	@FindBy(css = "li:nth-child(2) > h4 > .legend__label")
	private WebElement hydroEnergyPercent;

	@FindBy(css = "li:nth-child(3) > h4 > .legend__label")
	private WebElement geoThermalEnergyPercent;

	@FindBy(css = "li:nth-child(4) > h4 > .legend__label")
	private WebElement bioFuelEnergyPercent;

	@FindBy(css = "li:nth-child(5) > h4 > .legend__label")
	private WebElement solarEnergyPercent;

	@FindBy(css = "li:nth-child(6) > h4 > .legend__label")
	private WebElement windEnergyPercent;

	@FindBy(css = "li:nth-child(7) > h4 > .legend__label")
	private WebElement nuclearEnergyPercent;

	@FindBy(css = ".row>span:nth-of-type(1)")
	private WebElement setHomePageLink;


	@FindBy(css = ".dropdown__item:nth-of-type(1)")
	private WebElement clickSettingsTab;
	
	@FindBy(css = ".mb3")
	private WebElement profileTitleIsDisplayed;

	private DataFromRestAPI fromRestAPI = new DataFromRestAPI();
	
	public EnergySupplyPage(){
		PageFactory.initElements(driver, this);
	}
	
	public boolean isEnergySupplyChartTitleDisplayed() {

		if (TestUtil.isElementPresent(driver, energySupplyChartTitleIsDisplayed)) {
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

	public boolean isDateRangeDispayed() {

		if (TestUtil.isElementPresent(driver, dateRangeDispays)) {
			return true;
		}
		return false;
	}

	public boolean isDateDisplayed() {

		if (TestUtil.isElementPresent(driver, dateDisplays)) {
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

	public boolean isLegendNaturalGasDisplayed() {

		if (TestUtil.isElementPresent(driver, legendNaturalGasIsDisplayed)) {

			return true;
		}
		return false;
	}

	public boolean isLegendHydroDisplayed() {

		if (TestUtil.isElementPresent(driver, legendHydroIsDisplayed)) {

			return true;
		}
		return false;
	}

	public boolean isLegendGeothermalDisplayed() {

		if (TestUtil.isElementPresent(driver, legendGeothermalIsDisplayed)) {

			return true;
		}
		return false;
	}

	public boolean isLegendBiofuelDisplayed() {

		if (TestUtil.isElementPresent(driver, legendBioFuelIsDisplayed)) {

			return true;
		}
		return false;
	}

	public boolean isLegendSolarDisplayed() {

		if (TestUtil.isElementPresent(driver, legendBioFuelIsDisplayed)) {

			return true;
		}
		return false;
	}

	public boolean isLegendWindDisplayed() {

		if (TestUtil.isElementPresent(driver, legendBioFuelIsDisplayed)) {

			return true;
		}
		return false;
	}

	public boolean isLegendNuclearDisplayed() {

		if (TestUtil.isElementPresent(driver, legendBioFuelIsDisplayed)) {

			return true;
		}
		return false;
	}

	public boolean isNaturalGasEnergyValueDisplayed() {

		if (TestUtil.isElementPresent(driver, naturalGasEnergyValue)) {

			return true;
		}
		return false;
	}

	public boolean isHydroEnergyValueDisplayed() {

		if (TestUtil.isElementPresent(driver, naturalGasEnergyValue)) {

			return true;
		}
		return false;
	}

	public boolean isGeothermalEnergyValueDisplayed() {

		if (TestUtil.isElementPresent(driver, geoThermalEnergyValue)) {

			return true;
		}
		return false;
	}

	public boolean isBiofuelEnergylValueDisplayed() {

		if (TestUtil.isElementPresent(driver, bioFuelEnergylValue)) {

			return true;
		}
		return false;
	}

	public boolean isSolarEnergyValueDisplayed() {

		if (TestUtil.isElementPresent(driver, solarEnergyValue)) {

			return true;
		}
		return false;
	}

	public boolean isWindEnergyValueDisplayed() {

		if (TestUtil.isElementPresent(driver, windEnergyValue)) {

			return true;
		}
		return false;
	}

	public boolean isNuclearEnergyValueDisplayed() {

		if (TestUtil.isElementPresent(driver, nuclearEnergyValue)) {

			return true;
		}
		return false;
	}

	public boolean isNaturalGasEnergyPercentDisplayed() {

		if (TestUtil.isElementPresent(driver, naturalGasEnergyValue)) {

			return true;
		}
		return false;
	}

	public boolean isHydroEnergyPercentDisplayed() {

		if (TestUtil.isElementPresent(driver, naturalGasEnergyValue)) {

			return true;
		}
		return false;
	}

	public boolean isDropDownArrowToChooseDateRangeDisplayed() {

		if (TestUtil.isElementPresent(driver, dropDownArrowToChooseDateRange)) {

			return true;
		}
		return false;
	}
	
	
	public boolean isGeothermalEnergyPercentDisplayed() {

		if (TestUtil.isElementPresent(driver, geoThermalEnergyValue)) {

			return true;
		}
		return false;
	}

	public boolean isBiofuelEnergylPercentDisplayed() {

		if (TestUtil.isElementPresent(driver, bioFuelEnergylValue)) {

			return true;
		}
		return false;
	}

	public boolean isSolarEnergyPercentDisplayed() {

		if (TestUtil.isElementPresent(driver, solarEnergyValue)) {

			return true;
		}
		return false;
	}

	public boolean isWindEnergyPercentDisplayed() {

		if (TestUtil.isElementPresent(driver, windEnergyValue)) {

			return true;
		}
		return false;
	}

	public boolean isNuclearEnergyPercentDisplayed() {

		if (TestUtil.isElementPresent(driver, nuclearEnergyValue)) {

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


	public String getDataPointsFromEnergySupplyPage() throws InterruptedException {
	
		return naturalGasEnergyPercent.getText() + " " + hydroEnergyPercent.getText() + " "
				+ geoThermalEnergyPercent.getText() + " " + bioFuelEnergyPercent.getText() + " "
				+ solarEnergyPercent.getText() + " " + windEnergyPercent.getText() + " "
				+ nuclearEnergyPercent.getText() + " " + naturalGasEnergyValue.getText() + " "
				+ hydroEnergyValue.getText() + " " + geoThermalEnergyValue.getText() + " "
				+ bioFuelEnergylValue.getText() + " " + solarEnergyValue.getText() + " " + windEnergyValue.getText()
				+ " " + nuclearEnergyValue.getText();

	}

	public String getEnergySupplyValuesFromRestAPI() throws InterruptedException, ParseException {

		String TimeFromUI = timeDisplays.getText().trim();

		DateTimeFormatter formatter = DateTimeFormat.forPattern("h:mm a");
		LocalTime time = formatter.parseLocalTime(TimeFromUI);
		time = time.minusMinutes(30);

		TimeFromUI = formatter.print(time);
		startTimeFromUI = dateDisplays.getText().trim() + " " + TimeFromUI.trim();

		logger.info("StartTime From UI: "+ startTimeFromUI);
		
		// startTimeFromUI = dateDisplays.getText().trim() + " " +
		// timeDisplays.getText().trim();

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

		TimeFromUI = timeDisplays.getText().trim();

		formatter = DateTimeFormat.forPattern("h:mm a");
		time = formatter.parseLocalTime(TimeFromUI);
		//time = time.plusMinutes(15);

		TimeFromUI = formatter.print(time);
		endTimeFromUI = dateDisplays.getText().trim() + " " + TimeFromUI;
		logger.info("EndTime From UI: "+ endTimeFromUI);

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

		return fromRestAPI.getEnergySupplyValuesFromRestAPI(startTime.toString(),
				endTime.toString());

	}
}
