package com.amsarmada.qa.automation.datavalidation.tests;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.fail;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.joda.time.Duration;
import org.joda.time.Interval;
import org.joda.time.LocalDate;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;
import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.amsarmada.qa.automation.util.TestUtil;

import io.restassured.response.Response;



public class OperationalServiceAccountsDataValidationTester extends TestUtil {

	//JSONArray jsonArray;
	//JSONObject jsonObj;
	Response resp;




	DateFormat simpleDateFormat;
	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
	Calendar calendar;

	String sqlQuery;
	String latestHistoricalWeatherData;
	String latestLMPData;
	String latestGreenHouseEmissionData;
	String latestUtilityAPIData;
	String serviceAccountId;
	String svcAccountNumber;
	String svcAccountName;
	double latitude;
	String operationalServiceAccountId;
	String operationalGatewayId;
	String serviceAccountName;
	String utilityServiceAccountNumber;
	String organizationId;
	String organizationName;
	String balancingAuthorityId;
	String market;
	String node;
	String latestmeasurementTimeFromGateway;
	Date latestBillDate;
	String getDateStringFromEndPoint;
	Date DateFromEndPoint;
	DateTime currentDateInJodaTime;
	String interval_Data_Start_Date;
	String intervalStartDate;
	String intervalEndDate;
	String interval_Data_End_Date;
	DateTime parsedIntervalStartDate;
	DateTime parsedIntervalEndDate;
	DateTime getDateFromEndPoint;
	LocalDate localDate;
	Date today = new Date();
	LocalDate yesterday;
	double firstBillCost;
	double lastBillCost;

	String first_Bill_End_Date;
	String firstBillEndDate;
	DateTime parsedFirstBillEndDate;

	String last_Bill_End_Date;
	String lastBillEndDate;
	DateTime parsedLastBillEndDate;
	DateTime intervalendDate, billEndDate;

	DateTimeFormatter dtf;
	String currentDate;
	Interval interval;
	Duration duration;

	String headerValue;

	String clientId;
	String adminUserName;
	String adminPassword;
	String connection;
	String grantType;
	String scope;
	int total_Days_Solar_Interval_data_Available;
	int counter_For_Latest_Data_Exists;
	int counter_For_Data_Exists_But_Not_Latest;
	int counter_For_No_Data_Exists;

	List<Integer> operationalGateWayIds = null;

	String environment;
	
	@BeforeClass(alwaysRun = true)
	public void setUp() {
		TestUtil.getDataPointsForDataValidationTester();
	}

	@Test(priority = 1, enabled = false, groups = { "datavalidation" })
	public void testForLatestWeatherDataForAllServiceAccounts() throws ParseException {

		counter_For_Latest_Data_Exists = 0;
		counter_For_Data_Exists_But_Not_Latest = 0;
		counter_For_No_Data_Exists = 0;

		
		for (String serviceAccountIdExistsBothInUtilityAPIAndDB : listOfServiceAccountIdsThatExistBothInUtilityAPIAndDB) {
			
			response = givenContentTypeAndHeader()
					.get(getBaseURI() + "/serviceAccounts/" + serviceAccountIdExistsBothInUtilityAPIAndDB);
			jsonObject = new JSONObject(response.asString());

			svcAccountNumber = jsonObject.getString("accountNumber");
			svcAccountName = jsonObject.getString("name");

			response = givenContentTypeAndHeader()
					.get(getBaseURI() + "/weather/daily/" + serviceAccountIdExistsBothInUtilityAPIAndDB);

			jsonArray = new JSONArray(response.asString());

			if (jsonArray.length() > 0) {

				getDateStringFromEndPoint = jsonArray.getJSONObject(jsonArray.length() - 1).getString("date");
				DateFromEndPoint = sdf.parse(getDateStringFromEndPoint);

				if (today.compareTo(DateFromEndPoint) < 0) {
					counter_For_Latest_Data_Exists++;
					logger.info("For Service Account Number:" + svcAccountNumber + " / " + svcAccountName
							+ " latest weather data exists");
				} else {
					counter_For_Data_Exists_But_Not_Latest++;

					logger.info("For Service Account Number:" + svcAccountNumber + " / " + svcAccountName
							+ " some data exists but NOT latest weather data");
				}

			} else {
				counter_For_No_Data_Exists++;

				logger.info("For Service Account Number:" + svcAccountNumber + " / " + svcAccountName
						+ " NO weather data exists");

			}

		}

		// Print number of service accounts that has (no) data
		
		logger.info("***** Latest weather data Exists for " + counter_For_Latest_Data_Exists
				+ " Operational Service Accounts *****");
	
		if (counter_For_Data_Exists_But_Not_Latest > 0){
			logger.info("***** Partial weather data Exists for " + counter_For_Data_Exists_But_Not_Latest
					+ " Operational Service Accounts *****");
		}
		
		if (counter_For_No_Data_Exists > 0){
			logger.info("***** No weather data Exists for " + counter_For_No_Data_Exists
					+ " Operational Service Accounts *****");
		}

	}

	@Test(priority = 2, enabled = false, groups = { "datavalidation" })
	public void testForLatestLMPDataForAllBalancingAuthoritiesAndMarketsAndNodes() throws ParseException {

		DateTimeFormatter formatter = DateTimeFormat.forPattern("yyyy-MM-dd'T'HH:mm:ss.SSSZZ").withLocale(Locale.ROOT)
				.withChronology(ISOChronology.getInstanceUTC());

		DateTime now = new DateTime(DateTimeZone.UTC);
		DateTime getDateFromEndPoint = null;

		counter_For_Latest_Data_Exists = 0;
		counter_For_Data_Exists_But_Not_Latest = 0;
		counter_For_No_Data_Exists = 0;

		try {
			// Connect to Postgress DB
			
    		getDBConnection();
    		
            if (dbConnection == null) {
                fail("Unable to connect to Database");
            } else {
            	
   
				// Get unique balancing_authority_id, marketType, and nodeType

				sqlQuery = "select distinct b.balancing_authority_id as balancing_authority_id, lmp.market as marketType, lmp.node as nodeType from balancing_authority b join locational_marginal_price lmp on b.balancing_authority_id = lmp.balancing_authority_id where b.balancing_authority_id in (1) order by b.balancing_authority_id asc";

				pstmt = dbConnection.prepareStatement(sqlQuery);
				rs = pstmt.executeQuery();
				
				while (rs.next()) {

					balancingAuthorityId = rs.getString("balancing_authority_id");
					market = rs.getString("marketType");
					node = rs.getString("nodeType");

					response = givenContentTypeAndHeader().and()
							.param("balancingAuthorityId", balancingAuthorityId).param("market", market)
							.param("node", node).param("startTime", startDate).param("type", "WattTime")
							.get(getBaseURI() + "/locationalMarginalPrices");

					jsonArray = new JSONArray(response.asString());
					if (jsonArray.length() > 0) {

						getDateFromEndPoint = formatter
								.parseDateTime(jsonArray.getJSONObject(jsonArray.length() - 1).getString("endTime"));

						if (getDateFromEndPoint.isAfterNow()) {
							interval = new Interval(now, getDateFromEndPoint);

						} else {
							interval = new Interval(getDateFromEndPoint, now);
						}

						// Difference between Date from endpoint and currenttime
						duration = interval.toDuration();

						if (duration.getStandardDays() <= 1) {
							counter_For_Latest_Data_Exists++;
							logger.info("As of " + today + " For Balancing Authority Id :" + balancingAuthorityId
									+ " , for market type " + market + " and node type " + node
									+ " latest LMP data exists***** ");
						} else {
							counter_For_Data_Exists_But_Not_Latest++;
							logger.info("As of " + today + " For Balancing Authority Id :" + balancingAuthorityId
									+ " , for market type " + market + " and node type " + node
									+ " some data exists but NOT the latest LMP data***** ");
						}

					} else {
						counter_For_No_Data_Exists++;
						logger.info("As of " + today + " For Balancing Authority Id :" + balancingAuthorityId
								+ " , for market type " + market + " and node type " + node
								+ " latest LMP data does NOT exists***** ");
					}
				}

			}
			// Print number of LMP data points that has data and no data
			logger.info("***** Latest LMP Data Exists for " + counter_For_Latest_Data_Exists + " combinations *****");
			if (counter_For_Data_Exists_But_Not_Latest > 0){
			logger.info("***** Partial LMP Data Exists for " + counter_For_Data_Exists_But_Not_Latest
					+ " combinations***** ");
			}
			if (counter_For_No_Data_Exists > 0){
			logger.info("***** No LMP Data does Exist for " + counter_For_No_Data_Exists + " combinations***** ");
			}

		} catch (SQLException ex) {
			ex.printStackTrace();
		} finally {
			try {
				if (stmt != null) {
					stmt.close();
				}
				if (dbConnection != null && !dbConnection.isClosed()) {
					dbConnection.close();
				}

			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		}

	}

	@Test(priority = 3, enabled = false, groups = { "datavalidation" })
	public void testForSolarIntervalDataForAllServiceAccountsThatExistBothInUtilityAPIAndDB() throws ParseException {

		counter_For_Latest_Data_Exists = 0;
		counter_For_No_Data_Exists = 0;

		for (String serviceAccountIdExistsBothInUtilityAPIAndDB : listOfServiceAccountIdsThatExistBothInUtilityAPIAndDB) {

			response = givenContentTypeAndHeader()
					.get(getBaseURI() + "/serviceAccounts/" + serviceAccountIdExistsBothInUtilityAPIAndDB);
			jsonObject = new JSONObject(response.asString());
			
			svcAccountNumber = jsonObject.getString("accountNumber");
			svcAccountName = jsonObject.getString("name");

			// Validate that there are year long solar intervals (365 days and
			// eevery 5 min of the day) = 365 * 24 * 60 /5 = 105120
			// select count(*) as total_Days_Solar_Interval_data_Available from
			// (select count(*) from solar_interval where latitude = (select
			// utility_customer_latitude from service_account where
			// service_account_id in (409)) group by
			// date_trunc('day',start_time) having count(*) = 24) as foo
			// Note: if 5 min data from NREL does not exist then get 1 hour data (365 * 24 = 8760) from Wattime will display

			response = givenContentTypeAndHeader()
					.get(getBaseURI() + "/solarIntervals/" + serviceAccountIdExistsBothInUtilityAPIAndDB);
			jsonArray = new JSONArray(response.asString());
			
			if (jsonArray.length() == 105120 || jsonArray.length() == 8760) {
				counter_For_Latest_Data_Exists++;
				logger.info("Latest Solar Interval data exist for Service Account Number:" + svcAccountNumber + " / "+svcAccountName
						+ ". Total Number of solar intervals: " + jsonArray.length());
			} else {
				counter_For_No_Data_Exists++;
				logger.info("Latest Solar Interval data does not exist for Service Account Number:" + svcAccountNumber + " / "+svcAccountName
						+ ". Total Number of solar intervals: " + jsonArray.length());
			}

		}
		
		if (jsonArray.length() == 105120 && counter_For_Latest_Data_Exists > 0) {

			logger.info("***** 5 Min Solar Interval Data for a year from RHEL Exists for " + counter_For_Latest_Data_Exists + " Operational Service Accounts***** ");
		} else if (jsonArray.length() == 8760 && counter_For_Latest_Data_Exists > 0) {
			logger.info("***** Hourly Solar Interval Data for a Year from PVWATTS Exists for " + counter_For_Latest_Data_Exists + " Operational Service Accounts***** ");
			
		}
		if (counter_For_No_Data_Exists > 0){
		logger.info("***** Solar Interval Data Exists for " + counter_For_No_Data_Exists + " Operational Service Accounts***** ");
		}
	}

	@Test(priority = 4, enabled = false, groups = { "datavalidation" })
	public void testForLatestRT5MGreenHouseGasEmissionDataForAllBalancingAuthorities() throws ParseException {

		DateTimeFormatter formatter = DateTimeFormat.forPattern("yyyy-MM-dd'T'HH:mm:ss.SSSZZ").withLocale(Locale.ROOT)
				.withChronology(ISOChronology.getInstanceUTC());

		DateTime now = new DateTime(DateTimeZone.UTC);
		DateTime getDateFromEndPoint = null;

		counter_For_Latest_Data_Exists = 0;
		counter_For_Data_Exists_But_Not_Latest = 0;
		counter_For_No_Data_Exists = 0;

		for (String balancingAuthorityIDFromDB : listOfBalancingAuthorityIDsFromDB) {

			response = givenContentTypeAndHeader().and()
					.param("balancingAuthorityId", balancingAuthorityIDFromDB).param("market", "RT5M")
					.param("type", "Marginal").get(getBaseURI() + "/carbonEmissions/latest");

			jsonObject = new JSONObject(response.asString());

			if (jsonObject.length() > 0) {

				getDateFromEndPoint = formatter.parseDateTime(jsonObject.getString("endTime"));

				if (getDateFromEndPoint.isAfterNow()) {
					interval = new Interval(now, getDateFromEndPoint);

				} else {
					interval = new Interval(getDateFromEndPoint, now);
				}

				// Difference between Date from endpoint and currenttime
				duration = interval.toDuration();

				if (duration.getStandardDays() <= 1) {
					counter_For_Latest_Data_Exists++;
					logger.info("As of " + today + "For Balancing Authority Id :" + balancingAuthorityIDFromDB
							+ " and for type Average latest Carbon Emission data exists");
				} else {
					counter_For_Data_Exists_But_Not_Latest++;
					logger.info("As of " + today + "For Balancing Authority Id :" + balancingAuthorityIDFromDB
							+ " and for type Average some Carbon Emission data exists but NOT latest");

				}
			}

			else {
				counter_For_No_Data_Exists++;
				logger.info("As of " + today + "For Balancing Authority Id :" + balancingAuthorityIDFromDB
						+ " and for type Average latest Carbon Emission data NOT exists");
			}
		}
		// Print number of LMP data points that has data and no data
		logger.info("***** RT5M Carbon Emission Data Exists for " + counter_For_Latest_Data_Exists
				+ " Balancing Authorities***** ");
		if (counter_For_Data_Exists_But_Not_Latest > 0){
		logger.info("***** Partial RT5M Carbon Emission Data Exists for "
				+ counter_For_Data_Exists_But_Not_Latest + " Balancing Authorities***** ");
		}
		if (counter_For_No_Data_Exists > 0){
		logger.info("***** No RT5M Carbon Emission Data does Not Exist for " + counter_For_No_Data_Exists
				+ " Balancing Authorities***** ");
		}
	}
	
	@Test(priority = 5, enabled = false, groups = { "datavalidation" })
	public void testForLatestDAHRGreenHouseGasEmissionDataForAllBalancingAuthorities() throws ParseException {

		DateTimeFormatter formatter = DateTimeFormat.forPattern("yyyy-MM-dd'T'HH:mm:ss.SSSZZ").withLocale(Locale.ROOT)
				.withChronology(ISOChronology.getInstanceUTC());

		DateTime now = new DateTime(DateTimeZone.UTC);
		DateTime getDateFromEndPoint = null;

		counter_For_Latest_Data_Exists = 0;
		counter_For_Data_Exists_But_Not_Latest = 0;
		counter_For_No_Data_Exists = 0;

		for (String balancingAuthorityIDFromDB : listOfBalancingAuthorityIDsFromDB) {

			response = givenContentTypeAndHeader().and()
					.param("balancingAuthorityId", balancingAuthorityIDFromDB).param("market", "DAHR")
					.param("type", "Marginal").get(getBaseURI() + "/carbonEmissions/latest");

			jsonObject = new JSONObject(response.asString());

			if (jsonObject.length() > 0) {

				getDateFromEndPoint = formatter.parseDateTime(jsonObject.getString("endTime"));

				if (getDateFromEndPoint.isAfterNow()) {
					interval = new Interval(now, getDateFromEndPoint);

				} else {
					interval = new Interval(getDateFromEndPoint, now);
				}

				// Difference between Date from endpoint and currenttime
				duration = interval.toDuration();

				if (duration.getStandardDays() <= 1) {
					counter_For_Latest_Data_Exists++;
					logger.info("As of " + today + "For Balancing Authority Id :" + balancingAuthorityIDFromDB
							+ " and for type Average latest Carbon Emission data exists");
				} else {
					counter_For_Data_Exists_But_Not_Latest++;
					logger.info("As of " + today + "For Balancing Authority Id :" + balancingAuthorityIDFromDB
							+ " and for type Average some Carbon Emission data exists but NOT latest");

				}
			}

			else {
				counter_For_No_Data_Exists++;
				logger.info("As of " + today + "For Balancing Authority Id :" + balancingAuthorityIDFromDB
						+ " and for type Average latest Carbon Emission data NOT exists");
			}
		}
		// Print number of LMP data points that has data and no data
		logger.info("***** DAHR Carbon Emission Data Exists for " + counter_For_Latest_Data_Exists
				+ " Balancing Authorities***** ");
		if (counter_For_Data_Exists_But_Not_Latest > 0){
		logger.info("***** Partial DAHR Carbon Emission Data Exists but NOT latest for "
				+ counter_For_Data_Exists_But_Not_Latest + " Balancing Authorities***** ");
		}
		if (counter_For_No_Data_Exists > 0){
		logger.info("***** No DAHR Carbon Emission Data does Not Exist for " + counter_For_No_Data_Exists
				+ " Balancing Authorities***** ");
		}

	}


	@Test(priority = 6, enabled = false, groups = { "datavalidation" })
	public void testForLatestUtilityAPIDataForServiceAccountsThatExistBothInUtilityAPIAndDB() {

		// JasonF, Kate and I discussed that a valid test case is that for any
		// given service_account, data should be there as latest as 30 days ago +
		// 7 days lag ~ 38 days since we refresh the data from UtilityAPI
		// monthly (not daily as it is $1 per refresh)
		DateTimeFormatter formatter = DateTimeFormat.forPattern("yyyy-MM-dd'T'HH:mm:ss.SSSZZ").withLocale(Locale.ROOT)
				.withChronology(ISOChronology.getInstanceUTC());

		DateTime now = new DateTime(DateTimeZone.UTC);

		counter_For_Latest_Data_Exists = 0;
		counter_For_Data_Exists_But_Not_Latest = 0;
		counter_For_No_Data_Exists = 0;

		for (String serviceAccountIdExistsBothInUtilityAPIAndDB : listOfServiceAccountIdsThatExistBothInUtilityAPIAndDB) {

			// Get Service Account Number from each Service Account ID
			response = givenContentTypeAndHeader()
					.get(getBaseURI() + "/serviceAccounts/" + serviceAccountIdExistsBothInUtilityAPIAndDB);
			
			jsonObject = new JSONObject(response.asString());

			svcAccountNumber = jsonObject.getString("accountNumber");
			svcAccountName = jsonObject.getString("name");

			// Get Latest Billing Date for each Service Account ID
			response = givenContentTypeAndHeader().and()
						.param("isActual", "true")
						.get(getBaseURI() + "/serviceAccounts/" + serviceAccountIdExistsBothInUtilityAPIAndDB + "/bills");

			jsonArray = new JSONArray(response.asString());

			if (jsonArray.length() > 0) {

				billEndDate = formatter
						.parseDateTime(jsonArray.getJSONObject(jsonArray.length() - 1).getString("endDate"));

			}

			response = givenContentTypeAndHeader().and()
						.param("source", "UtilityAPI").param("tag", "power.grid")
						.get(getBaseURI() + "/serviceAccounts/" + serviceAccountIdExistsBothInUtilityAPIAndDB + "/intervals/last");

			jsonObject = new JSONObject(response.asString());

			if (jsonObject.getDouble("value") > 0) {

				intervalendDate = formatter.parseDateTime(jsonObject.getString("endTime"));
				

				// Difference between last Bill end Date and current date
				interval = new Interval(intervalendDate, now);
				duration = interval.toDuration();

				if (duration.getStandardDays() < 38) {
					counter_For_Latest_Data_Exists++;
					// logger.info("Latest Utility API data as of
					// "+now.minusDays(38)+" (i.e 38 days ago) exist for Service
					// Account
					// Id:"+serviceAccountIdExistsBothInUtilityAPIAndDB+". The
					// last interval date is: "+intervalendDate+". The last
					// Billing date is:"+billEndDate);
					logger.info("Latest Utility API data as of " + now.minusDays(38)
							+ " (i.e 38 days ago) exist for Service Account Number:" + svcAccountNumber + " / " + svcAccountName
							+ ". The last interval date is: " + intervalendDate + ". The last Billing date is:"
							+ billEndDate);
				} else {
					counter_For_Data_Exists_But_Not_Latest++;
					// logger.info("For Service Account ID:
					// "+serviceAccountIdExistsBothInUtilityAPIAndDB+", the last
					// interval date is: "+intervalendDate+" and the last
					// Billing date is:"+billEndDate+". This means the DB do NOT
					// have interval data from Utility API as of
					// "+now.minusDays(38)+" (i.e today - 38 days)");
					logger.info("For Service Account Number: " + svcAccountNumber + " / " + svcAccountName + ", the last interval date is: "
							+ intervalendDate + " and the last Billing date is:" + billEndDate
							+ ". This means the DB do NOT have interval data from Utility API as of "
							+ now.minusDays(38) + " (i.e today - 38 days)");
				}
			} else {
				counter_For_No_Data_Exists++;
				// logger.info("No Utility API data exist for Service Account
				// Id: "+serviceAccountIdExistsBothInUtilityAPIAndDB+" The last
				// Billing EndDate for this service Account ID is:
				// "+billEndDate);
				logger.info("No Utility API data exist for Service Account Number: " + svcAccountNumber + " / " + svcAccountName
						+ " The last Billing EndDate for this service Account ID is: " + billEndDate);

			}
		}
		// Print number of service accounts that has (no) data
		logger.info("***** As of " + now.minusDays(38) + " (i.e. 38 days ago) Interval Data Exist for "
				+ counter_For_Latest_Data_Exists + " Service Accounts***** ");
		if (counter_For_Data_Exists_But_Not_Latest > 0) {
		logger.info("***** As of " + now.minusDays(38) + " (i.e. 38 days ago), some Interval Data (but not latest) Exist for "
				+ counter_For_Data_Exists_But_Not_Latest + " Service Accounts***** ");
		}
		if(counter_For_No_Data_Exists > 0){
		logger.info("***** As of " + now.minusDays(38) + " (i.e. 38 days ago) Interval Data Not Exist for "
				+ counter_For_No_Data_Exists + " Service Accounts***** ");
		}

	}

	@Test(priority = 7, enabled = false, groups = { "datavalidation" })
	public void testForLatestTelemetriesDataForAllOperatinalGateways() {

		//TODO:Failing org.json.JSONException: JSONObject["LoadMeter.Power"] not found.
		counter_For_Latest_Data_Exists = 0;
		counter_For_Data_Exists_But_Not_Latest = 0;
		counter_For_No_Data_Exists = 0;

		DateTimeFormatter formatter = DateTimeFormat.forPattern("yyyy-MM-dd'T'HH:mm:ss.SSSZZ").withLocale(Locale.ROOT)
				.withChronology(ISOChronology.getInstanceUTC());

		
		response = givenContentTypeAndHeader()
				.get(getBaseURI() + "/serviceAccounts/operational");
		
		operationalGateWayIds = response.path("gatewayId");
		
		
		
		for (int i = 0; i < operationalGateWayIds.size(); i++) {
			
			if (operationalGateWayIds.get(i) != null && operationalGateWayIds.get(i) != 999999
					&& operationalGateWayIds.get(i) != 9999999 && operationalGateWayIds.get(i) != 8888888) {	

			response = givenContentTypeAndHeader()
					.get(getBaseURI() + "/telemetries/" + operationalGateWayIds.get(i) + "/latest");

			jsonObject = new JSONObject(response.asString());

			if (jsonObject.getJSONObject("values").getInt("LoadMeter.Power") > 0) {

				DateTime fromGateWay = formatter.parseDateTime(jsonObject.getString("measurementTime"));

				DateTime now = new DateTime(DateTimeZone.UTC);

				// Difference between gatewayTime and currenttime

				interval = new Interval(fromGateWay, now);
				duration = interval.toDuration();
			}

			if (duration.getStandardSeconds() < 120) {
				counter_For_Latest_Data_Exists++;
				logger.info(
						"Database has latest Telemetry Data at least 120 seconds ago for Operational Gateway Id:"
								+ operationalGateWayIds.get(i));
			}

			else {
				counter_For_Data_Exists_But_Not_Latest++;
				logger.info(
						"Database does NOT have latest Telemetry Data for more than 120 seconds for Operational Gateway Id:"
								+ operationalGateWayIds.get(i));
				}
			}
		}	
		// Print number of service accounts that has (no) data
		logger.info("***** Database has latest Telemetry Data Exist for " + counter_For_Latest_Data_Exists
				+ " Opearional Gateways***** ");
		if (counter_For_Data_Exists_But_Not_Latest > 0) {
		logger.info("***** Database has Partial Telemetry Data (i.e not latest) Exist for "
				+ counter_For_Data_Exists_But_Not_Latest + " Operational Gateways***** ");
		}
		if (counter_For_No_Data_Exists > 0) {
		logger.info("***** Database has NO Telemetry Data Exist for " + counter_For_No_Data_Exists + " Operational Gateways***** ");
		}
	}

	@Test(priority = 8, enabled = false, groups = { "datavalidation" })
	public void testForLatestUtilityAPIBillsForOperationalServiceAccounts() {

		DateTimeFormatter formatter = DateTimeFormat.forPattern("yyyy-MM-dd'T'HH:mm:ss.SSSZZ").withLocale(Locale.ROOT)
				.withChronology(ISOChronology.getInstanceUTC());

		counter_For_Latest_Data_Exists = 0;
		counter_For_Data_Exists_But_Not_Latest = 0;
		counter_For_No_Data_Exists = 0;

		List<Integer> operationalServiceAccountIds = null;

		response = givenContentTypeAndHeader()
				.get(getBaseURI() + "/serviceAccounts/operational");

		// advanced usage
		operationalServiceAccountIds = response.path("serviceAccountId");

		for (int operationalServiceAccountId : operationalServiceAccountIds) {

			// Get Service Account Number from each Service Account ID
			response = givenContentTypeAndHeader()
					.get(getBaseURI() + "/serviceAccounts/" + operationalServiceAccountId);
			jsonObject = new JSONObject(response.asString());

			svcAccountName = jsonObject.getString("name");

			response = givenContentTypeAndHeader().and()
						.param("isActual", "true").when()
						.get(getBaseURI() + "/serviceAccounts/" + operationalServiceAccountId + "/bills");

			jsonArray = new JSONArray(response.asString());

			if (jsonArray.length() > 0 && operationalServiceAccountId != 9999999) {

				DateTime billStartDate = formatter
						.parseDateTime(jsonArray.getJSONObject(jsonArray.length() - 1).getString("startDate"));

				DateTime billEndDate = formatter
						.parseDateTime(jsonArray.getJSONObject(jsonArray.length() - 1).getString("endDate"));
				DateTime now = new DateTime(DateTimeZone.UTC);

				// Difference between last Bill end Date and current date
				interval = new Interval(billEndDate, now);
				duration = interval.toDuration();

				if (duration.getStandardDays() < 30) {
					counter_For_Latest_Data_Exists++;
					logger.info(svcAccountName + " has latest Bill. The last Utility bill is: " + billStartDate + " - "
							+ billEndDate);
				} else {
					counter_For_Data_Exists_But_Not_Latest++;
					logger.info(svcAccountName + " does not have latest Utility Bill. The last Utility bill is: " + billStartDate
							+ " - " + billEndDate);
				}
			}

		}
		// Print number of service accounts that has latest data
		logger.info("\n" + "***** "+ counter_For_Latest_Data_Exists + " Service Accounts have latest Utility bill(s) ***** ");
		if (counter_For_Data_Exists_But_Not_Latest > 0) {
		logger.info("***** "+ counter_For_Data_Exists_But_Not_Latest + " Service Accounts do not have latest Utility bill(s) ***** ");
		}
	}

	

	@Test(priority = 9, enabled = false, groups = { "datavalidation" })
	public void testForLatestOperationalBillsForOperationalServiceAccounts() {

		DateTimeFormatter formatter = DateTimeFormat.forPattern("yyyy-MM-dd'T'HH:mm:ss.SSSZZ").withLocale(Locale.ROOT)
				.withChronology(ISOChronology.getInstanceUTC());

		counter_For_Latest_Data_Exists = 0;
		counter_For_Data_Exists_But_Not_Latest = 0;
		counter_For_No_Data_Exists = 0;

		List<Integer> operationalServiceAccountIds = null;

		response = givenContentTypeAndHeader()
				.get(getBaseURI() + "/serviceAccounts/operational");

		// advanced usage
		operationalServiceAccountIds = response.path("serviceAccountId");

		for (int operationalServiceAccountId : operationalServiceAccountIds) {

			// Get Service Account Number from each Service Account ID
			response = givenContentTypeAndHeader()
					.get(getBaseURI() + "/serviceAccounts/" + operationalServiceAccountId);
			jsonObject = new JSONObject(response.asString());

			svcAccountName = jsonObject.getString("name");

			response = givenContentTypeAndHeader().and()
						.param("isActual", "false").param("tag", "power.grid").param("source", "Operational")
						.get(getBaseURI() + "/serviceAccounts/" + operationalServiceAccountId + "/bills");

			jsonArray = new JSONArray(response.asString());

			if (jsonArray.length() > 0 && operationalServiceAccountId != 9999999 && operationalServiceAccountId != 999999 && operationalServiceAccountId != 8888889 && operationalServiceAccountId != 9999998) {

				DateTime billStartDate = formatter
						.parseDateTime(jsonArray.getJSONObject(jsonArray.length() - 1).getString("startDate"));

				DateTime billEndDate = formatter
						.parseDateTime(jsonArray.getJSONObject(jsonArray.length() - 1).getString("endDate"));
				DateTime now = new DateTime(DateTimeZone.UTC);

				// Difference between last Bill end Date and current date
				interval = new Interval(now, billEndDate);
				duration = interval.toDuration();

				if (duration.getStandardDays() < 30) {
					counter_For_Latest_Data_Exists++;
					logger.info(svcAccountName + " has latest Operational Bill. The last Operational bill is: " + billStartDate + " - "
							+ billEndDate);
				} else {
					counter_For_Data_Exists_But_Not_Latest++;
					logger.info(svcAccountName + " does not have latest Utility Bill. The last Operational bill is: " + billStartDate
							+ " - " + billEndDate);
				}
			}

		}
		// Print number of service accounts that has latest data
		logger.info("\n" + "***** "+ counter_For_Latest_Data_Exists + " Service Accounts have latest Operational bill(s) ***** ");
		if (counter_For_Data_Exists_But_Not_Latest > 0) {
		logger.info("***** "+ counter_For_Data_Exists_But_Not_Latest + " Service Accounts do not have latest Operational bill(s) ***** ");
		}
	}
	
	
	
	@Test(priority = 10, enabled = false, groups = { "datavalidation" })
	public void testForLatestGenabilityData() throws ParseException {

		// latest_Bill_Date
		// simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
		// startDate =
		// simpleDateFormat.format(latestGenabilityCalendarEventStartDate);
		// System.out.println(latestGenabilityCalendarEventStartDate);

		// As of 04/2018, the latest Genability Calendar Event StartDate(genability_calendar_date.starttime) is
		// 2218-10-29. Hence, it is assumed that future event dates should be
		// either equal to 2218-10-29 or more than 2218-10-29. If this
		// condition
		// satisfies then we can safely assume that we have latest Genability
		// data.??

		String hardCodedDateTime = "2218-10-29";
		// Format for input
		DateTimeFormatter dtf = DateTimeFormat.forPattern("yyyy-MM-dd");
		// Parsing the hard coded date
		DateTime formattedHardCodedDateTime = dtf.parseDateTime(hardCodedDateTime);

		dtf = DateTimeFormat.forPattern("yyyy-MM-dd");
		DateTime latestBillDateInJodaTime = dtf.parseDateTime(latestGenabilityCalendarEventStartDate.toString());
		// Difference between gatewayTime and currenttime
		interval = new Interval(formattedHardCodedDateTime, latestBillDateInJodaTime);
		duration = interval.toDuration();

		if (duration.getStandardDays() >= 0) {

			logger.info("***** Database has latest Genability Data***** ");
		}

		else {

			Assert.fail("***** Database does NOT have latest Genability Data***** ");
		}

	}

	@Test(priority = 11, enabled = false, groups = { "datavalidation" })
	public void testServiceAccountIntervalsForecast() throws Exception {
		//TODO: Not working for most accounts
		counter_For_Latest_Data_Exists = 0;
		counter_For_No_Data_Exists = 0;
		
		
		// 3 weeks from today
		// ALso, should have latest 15 min interval data

		// select service_account_id, max(start_time),max (updated_on) from
		// service_account_interval where optimization_id is null and
		// interval_tag_id = 10 and interval_source_id = 4 and
		// service_account_id =171 group by service_account_id

		// select max(start_time) from service_account_interval where
		// optimization_id is null and interval_source_id in (1,2,3) and
		// service_account_id = 171;

		int foreCastValue;

		
		//Java 8 Date manipulation/calculation
		java.time.LocalDate today = java.time.LocalDate.now();
 
		//Add 20 and 21 days to the current date
		java.time.LocalDate startTime20Days = today.plus(20, ChronoUnit.DAYS);
		java.time.LocalDate endTime21Days = today.plus(21, ChronoUnit.DAYS);		
		
		response = givenContentTypeAndHeader()
				.get(getBaseURI() + "/serviceAccounts/operational");
		// advanced usage
		List<Integer> opSAs = response.path("serviceAccountId");

		for (int operational_SA : opSAs) {

			response = givenContentTypeAndHeader().and().param("startTime", startTime20Days.toString())
					.param("endTime", endTime21Days.toString()).param("source", "Forecast")
					.param("tag", "power.pre_battery_grid")
					.get(getBaseURI() + "/serviceAccounts/" + operational_SA + "/intervals");

			jsonArray = new JSONArray(response.asString());

			System.out.println("Service Account: " + operational_SA + " response is:  " + response.asString());

			
			if (operational_SA != 9999999 && operational_SA != 999999 && operational_SA != 8888889 && operational_SA != 9999998) {

				try {

					foreCastValue = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONObject("values")
							.getInt("power.pre_battery_grid");
					counter_For_Latest_Data_Exists++;
					
					System.out.println("For Operaional ServiceAccount " + operational_SA + " , the power.pre_battery_grid value is: " + foreCastValue);
					
					 
				} catch (Exception e) {
					counter_For_No_Data_Exists++;
					System.out.println(e.getMessage() + " for Operaional ServiceAccount " + operational_SA);
					continue; // continue even after exception

				}
			}

			
		}
		
		// Print number of service accounts that has (no) data
		if (counter_For_Latest_Data_Exists > 0){
		logger.info("***** Database has latest Forecast(pre_battery_grid) Data Exist for " + counter_For_Latest_Data_Exists
				+ " Opearional Service Accounts***** ");
		}
		if (counter_For_No_Data_Exists > 0) {
		logger.info("***** Database has NO Forecast(pre_battery_grid) Data for " + counter_For_No_Data_Exists + " Operational Service Accounts***** ");
		}

	}

	@Test(priority = 12, enabled = false, groups = { "datavalidation" })
	public void testForecastDatesInLMP() throws Exception {

		Date max_Start_Time = null;
		String type = null;

		DateTime now = new DateTime(DateTimeZone.UTC);

		DateTime maxStartDateTime = null;

		sdf = new SimpleDateFormat("yyyy-MM-dd");

		counter_For_Latest_Data_Exists = 0;
		counter_For_No_Data_Exists = 0;

		try {
			// Connect to Postgress DB
				
	    		getDBConnection();
	    		
	            if (dbConnection == null) {
	                fail("Unable to connect to Database");
	            } else {

					// Get unique balancing_authority_id, marketType, and nodeType

					sqlQuery = "select node as nodeType, market as marketType, balancing_authority_id as balancing_authority_id, max(start_time) as max_start_time, type as type from locational_marginal_price where type = 'Forecast' group by (node, market, balancing_authority_id),type having balancing_authority_id = 1 order by balancing_authority_id, market,node,type";

					pstmt = dbConnection.prepareStatement(sqlQuery);
					rs = pstmt.executeQuery();
				
				while (rs.next()) {

					balancingAuthorityId = rs.getString("balancing_authority_id");
					market = rs.getString("marketType");
					node = rs.getString("nodeType");
					max_Start_Time = rs.getDate("max_start_time");
					type = rs.getString("type");

					now = new DateTime(DateTimeZone.UTC);

					maxStartDateTime = new DateTime(max_Start_Time);

					interval = new Interval(now, maxStartDateTime);
					duration = interval.toDuration();

					// The forecast date should be 3 weeks from today. Hence,
					// tried with 19 days.
					if (duration.getStandardDays() > 19) {
						counter_For_Latest_Data_Exists++;
						logger.info("Latest LMP" + type + " data is available for " + "Node: " + node + ", Market: "
								+ market + ", Balancing Authority Id: " + balancingAuthorityId + ", and the type: "
								+ type + ". The Forecast data is available until : " + maxStartDateTime);
					} else {
						counter_For_No_Data_Exists++;
						logger.info("Latest LMP" + type + " data is available for " + "Node: " + node + ", Market: "
								+ market + ", Balancing Authority Id: " + balancingAuthorityId + ", and the type: "
								+ type + ". The Forecast data is available until : " + maxStartDateTime);
					}

				}

			}
			// Print number of LMP data points that has latest forecast data and
			// no forecast data
			logger.info("\n***** Latest  LMP Forecast Data Exists for " + counter_For_Latest_Data_Exists + " combinations ***** ");
			if (counter_For_No_Data_Exists > 0) {
			logger.info("***** No LMP Forecast Data does Exist for " + counter_For_No_Data_Exists + " combinations ***** ");
			}

		} catch (SQLException ex) {
			ex.printStackTrace();
		} finally {
			try {
				if (stmt != null) {
					stmt.close();
				}
				if (dbConnection != null && !dbConnection.isClosed()) {
					dbConnection.close();
				}

			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		}

	}

	@Test(priority = 13, enabled = false, groups = { "datavalidation" })
	public void testLatestSchedulesForOperationalGateways() throws Exception {

		counter_For_Latest_Data_Exists = 0;
		counter_For_Data_Exists_But_Not_Latest = 0;
		counter_For_No_Data_Exists = 0;

		DateTimeFormatter formatter = DateTimeFormat.forPattern("yyyy-MM-dd'T'HH:mm:ss.SSSZZ").withLocale(Locale.ROOT)
				.withChronology(ISOChronology.getInstanceUTC());

		//List<Integer> operationalGateWayIds = null;

		response = givenContentTypeAndHeader()
				.get(getBaseURI() + "/serviceAccounts/operational");

		// advanced usage
		operationalGateWayIds = response.path("gatewayId");


		DateTime createdOn = null;
		DateTime now = null;


			for (int i = 0; i < operationalGateWayIds.size(); i++) {
				
				response = givenContentTypeAndHeader()
						.get(getBaseURI() + "/gateways/" + operationalGateWayIds.get(i));
				jsonObject = new JSONObject(response.asString());

				svcAccountName = jsonObject.getString("name");
				
				
	
				if (operationalGateWayIds.get(i) != null && operationalGateWayIds.get(i) != 999999
						&& operationalGateWayIds.get(i) != 9999999 && operationalGateWayIds.get(i) != 8888888) {
	
					response = givenContentTypeAndHeader()
							.get(getBaseURI() + "/schedules/gateway/" + operationalGateWayIds.get(i) + "/created");
					
	
					if (response.getStatusCode() == 200 && operationalGateWayIds.get(i) != 9999999) {
						
						jsonObject = new JSONObject(response.asString());
						now = new DateTime(DateTimeZone.UTC);
						createdOn = formatter.parseDateTime(jsonObject.getString("createdOn"));
	
						interval = new Interval(createdOn, now);
						duration = interval.toDuration();
	
						if (duration.getStandardMinutes() > 30) {
	
							counter_For_Data_Exists_But_Not_Latest++;
							logger.info("gateway Id " + operationalGateWayIds.get(i) + ", and Service Account " +svcAccountName
									+ " have schedules which is not upto date. The last schedule was created on "
									+ createdOn);
						} else {
							counter_For_Latest_Data_Exists++;
							logger.info("gateway Id " + operationalGateWayIds.get(i) + ", and Service Account " +svcAccountName
									+ " has latest schedule. The last schedule was created on " + createdOn);
						}
	
					} else {
						counter_For_No_Data_Exists++;
						logger.info("gateway Id " + operationalGateWayIds.get(i) + ", and Service Account " +svcAccountName
								+ " do not have any schedules. The response Code is " + response.getStatusCode());
					}
	
				}
	
			}

		logger.info("\n***** Latest  Schedule Exists for " + counter_For_Latest_Data_Exists + " gateways ***** ");
		logger.info("***** Partial Schedules(Not latest) Exist for " + counter_For_Data_Exists_But_Not_Latest + " gateways ***** ");
		
		if (counter_For_No_Data_Exists != 0){
			logger.info("***** Schedules do NOT Exist for " + counter_For_No_Data_Exists + " gateways ***** ");
		}
	}


	@AfterClass(alwaysRun = true)
	public void tearDown() throws IOException {
		// write clean up code

	}

}
