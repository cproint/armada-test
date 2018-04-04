package com.amsarmada.qa.automation.util;


import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Properties;
import java.util.Random;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.joda.time.LocalTime;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;
import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.annotations.Test;

import com.amsarmada.qa.automation.base.TestBase;

import io.restassured.RestAssured;
import io.restassured.parsing.Parser;

public class DataFromRestAPI extends TestUtil {

	protected static final Logger logger = Logger.getLogger(DataFromRestAPI.class.getName());


	static String baseURI;
	static String serviceAccountId;
	static String testUserId;

	static String startTime;
	static String endTime;
	static double monthlyBillSavings;
	static double monthlyPreBatteryBilling;
	static double monthlyPostBatteryBilling;
	static double monthlyPeakReduction;
	static double monthlyPeakIncurred;
	static String batteryCapacity;
	static DecimalFormat df;
	private static String hcpLoginUserId;

	String environment;
	
	
	public DataFromRestAPI() {
			String log4jConfPath = System.getProperty("user.dir")+"/src/main/resources/log4j.properties";
			PropertyConfigurator.configure(log4jConfPath);
	}
	
    public static String getServiceAccountId() {

        try {
        		getDBConnection();
            if (dbConnection == null) {

                logger.info("Unable to connect to Database");

            } else {

                // Get service_account_id from service_account_name
                sqlQuery = "select service_account_id as service_account_id FROM service_account where service_account_name = ?";
                pstmt = dbConnection.prepareStatement(sqlQuery);

                pstmt.setString(1, prop.getProperty("ServiceAccountName"));
                rs = pstmt.executeQuery();

                while (rs.next()) {
                    serviceAccountId = rs.getString("service_account_id");
                }


            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        } finally {
            try {
                if (pstmt != null) {
                    pstmt.close();
                }
                if (dbConnection != null && !dbConnection.isClosed()) {
                    dbConnection.close();
                }

            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
        return serviceAccountId;
    }
    
    public static String getHCPLoginUserId() {

        try {
        		getDBConnection();
            if (dbConnection == null) {

                logger.info("Unable to connect to Database");

            } else {

                // Get service_account_id from service_account_name
                sqlQuery = "select user_id as hcpLoginUserId from users where email = ?";
                pstmt = dbConnection.prepareStatement(sqlQuery);
                pstmt.setString(1, prop.getProperty("email"));
                rs = pstmt.executeQuery();

                while (rs.next()) {
                	hcpLoginUserId = rs.getString("hcpLoginUserId");
                }


            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        } finally {
            try {
                if (pstmt != null) {
                    pstmt.close();
                }
                if (dbConnection != null && !dbConnection.isClosed()) {
                    dbConnection.close();
                }

            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
        return hcpLoginUserId;
    }
    
    public static String getTestUserIdForEditUserPage() {

        try {
        		getDBConnection();
            if (dbConnection == null) {

                logger.info("Unable to connect to Database");

            } else {

                // Get service_account_id from service_account_name
                sqlQuery = "select user_id as testUserId from users where email = 'test@advmicrogrid.com'";
                pstmt = dbConnection.prepareStatement(sqlQuery);
                //pstmt.setString(1, prop.getProperty("email"));
                rs = pstmt.executeQuery();

                while (rs.next()) {
                	testUserId = rs.getString("testUserId");
                }


            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        } finally {
            try {
                if (pstmt != null) {
                    pstmt.close();
                }
                if (dbConnection != null && !dbConnection.isClosed()) {
                    dbConnection.close();
                }

            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
        return testUserId;
    }
	
	public static String getOperationalDate() {

		DateTimeFormatter dtf=null;
		
		// Step 1: Get Start Time and End Time from billPeriods endpoint
		response = givenContentTypeAndHeader()
				.get(getBaseURI() + "/serviceAccounts/" + getServiceAccountId());
		
		jsonObject = new JSONObject(response.asString());

		String operationalDate = jsonObject.getJSONArray("constructionProjects").getJSONObject(0).getString("commercialOperationDate");
		
		//		1.	Declare desired output datetime format eg: yyyy-mm-dd
		dtf = DateTimeFormat.forPattern("M/d/yyyy");
	
	// 		 2. Convert String date in UTC Format to Joda DateTime 
	
	DateTime parsedOperationalDate = DateTime.parse(operationalDate); 

	// 		3. Use print() method to print datetime in new format

		return "Operational since "+dtf.print(parsedOperationalDate);	
	}
	
	public static String getOperationalServiceAddress() {
		
		response = givenContentTypeAndHeader()
				.get(getBaseURI() + "/serviceAccounts/" + getServiceAccountId());
		
		jsonObject = new JSONObject(response.asString());

		return jsonObject.getJSONObject("address").getString("address")+ ","+" "
				+jsonObject.getJSONObject("address").getString("city")+" "
				+jsonObject.getJSONObject("address").getString("state");	
	}
	
	
	public static String getMonthlyBillSavings() {

		// Step 1: Get Start Time and End Time from billPeriods endpoint
		response = givenContentTypeAndHeader()
				.get(getBaseURI() + "/serviceAccounts/" + getServiceAccountId() + "/billPeriods/display");

		jsonArray = new JSONArray(response.asString());

		// advanced usage...
		startTime = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months")
				.getJSONObject(jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months").length() - 1)
				.getString("startTime");
		endTime = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months")
				.getJSONObject(jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months").length() - 1)
				.getString("endTime");

		// Step 2: Get billing.post_battery and billing.pre_battery from
		// intervals endpoint using the above start and end times. Difference
		// between pre - post gives the bill
		// savings

		response = givenContentTypeAndHeader()
				.param("startTime", startTime).param("endTime", endTime)
				.get(getBaseURI() + "/serviceAccounts/" + getServiceAccountId() + "/intervals/monthly");

		jsonArray = new JSONArray(response.asString());
		
		monthlyPreBatteryBilling = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONObject("values")
				.getDouble("billing.pre_battery");
		monthlyPostBatteryBilling = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONObject("values")
				.getDouble("billing.post_battery");
		monthlyBillSavings = monthlyPreBatteryBilling - monthlyPostBatteryBilling;
		
		return new BigDecimal(monthlyBillSavings).setScale(2, BigDecimal.ROUND_HALF_UP)+"";
	}

	public static String getMonthlyPeakReduction() {
		getAuthToken();

		// Step 1: Get Start Time and End Time from billPeriods endpoint
		response = givenContentTypeAndHeader()
				.get(getBaseURI() + "/serviceAccounts/" + getServiceAccountId() + "/billPeriods/display");

		jsonArray = new JSONArray(response.asString());

		// advanced usage...
		startTime = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months")
				.getJSONObject(jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months").length() - 1)
				.getString("startTime");
		endTime = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months")
				.getJSONObject(jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months").length() - 1)
				.getString("endTime");

		// Step 2: Get billing.post_battery and billing.pre_battery from
		// intervals endpoint using the above start and end times. Difference
		// between pre - post gives the bill
		// savings

		response = givenContentTypeAndHeader()
				.params("startTime", startTime).params("endTime", endTime)
				.get(getBaseURI() + "/serviceAccounts/" + getServiceAccountId() + "/intervals/monthly");

		jsonArray = new JSONArray(response.asString());

		monthlyPeakReduction = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONObject("values")
				.getDouble("power.reduction");

		return new BigDecimal(monthlyPeakReduction).setScale(0, BigDecimal.ROUND_HALF_UP )+"";


	}

	public static String getMonthlyPeakIncurred() {
		getAuthToken();

		// Step 1: Get Start Time and End Time from billPeriods endpoint
		response = givenContentTypeAndHeader()
				.get(getBaseURI() + "/serviceAccounts/" + getServiceAccountId() + "/billPeriods/display");

		jsonArray = new JSONArray(response.asString());

		// advanced usage...
		startTime = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months")
				.getJSONObject(jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months").length() - 1)
				.getString("startTime");
		endTime = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months")
				.getJSONObject(jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months").length() - 1)
				.getString("endTime");

		// Step 2: Get billing.post_battery and billing.pre_battery from
		// intervals endpoint using the above start and end times. Difference
		// between pre - post gives the bill
		// savings

		response = givenContentTypeAndHeader()
				.params("startTime", startTime).params("endTime", endTime)
				.get(getBaseURI() + "/serviceAccounts/" + getServiceAccountId() + "/intervals/monthly");

		jsonArray = new JSONArray(response.asString());

		monthlyPeakIncurred = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONObject("values")
				.getDouble("power.grid.peak");
	
		return new BigDecimal(monthlyPeakIncurred).setScale(0, BigDecimal.ROUND_HALF_UP )+"";

	}

	public static String getBatteryCapacity() {
		getAuthToken();

		// Step 1: Get Start Time and End Time from billPeriods endpoint
		response = givenContentTypeAndHeader()
				.get(getBaseURI() + "/serviceAccounts/" + getServiceAccountId());

		jsonObject = new JSONObject(response.asString());

		Object batteryPower = jsonObject.getJSONArray("constructionProjects").getJSONObject(0).get("batteryPower");
		Object batteryEnergy = jsonObject.getJSONArray("constructionProjects").getJSONObject(0).get("batteryEnergy");

		return batteryPower.toString().replace(".0", "").trim() + " kW / "
				+ batteryEnergy.toString().replace(".0", "").trim() + " kWh";
	}

	public static String testBatteryChargeValues(String startTime, String endTime) {

		getAuthToken();

		String source = "Operational Minute";
		String tag1 = "power.grid";
		String tag2 = "power.facility";
		String tag3 = "power.battery";
		String tag4 = "ratio.battery.charge";
		// Step 1: Get Start Time and End Time from UI
		response = givenContentTypeAndHeader()
				.params("startTime", startTime).params("endTime", endTime).params("source", source)
				.params("tag", tag1).params("tag", tag2).params("tag", tag3).params("tag", tag4)
				.get(getBaseURI() + "/serviceAccounts/" + getServiceAccountId() + "/intervals");

		jsonArray = new JSONArray(response.asString());

		Double powerDotGrid = jsonArray.getJSONObject(0).getJSONObject("values").getDouble("power.grid");
		Double powerDotFacility = jsonArray.getJSONObject(0).getJSONObject("values").getDouble("power.facility");
		Double powerDotBattery = jsonArray.getJSONObject(0).getJSONObject("values").getDouble("power.battery");
		Double batteryChangedByPercent = jsonArray.getJSONObject(0).getJSONObject("values")
				.getDouble("ratio.battery.charge") * 100;

		// df = new DecimalFormat("###.#");

		return new BigDecimal(powerDotGrid).setScale(1, BigDecimal.ROUND_HALF_UP) + " kW" + " "
				+ new BigDecimal(powerDotFacility).setScale(1, BigDecimal.ROUND_HALF_UP) + " kW" + " "
				+ new BigDecimal(powerDotBattery).setScale(1, BigDecimal.ROUND_HALF_UP) + " kW" + " "
				+ new BigDecimal(batteryChangedByPercent).setScale(1, BigDecimal.ROUND_HALF_UP) + "%";

	}

	public static String testMarketPriceValues(String startTime, String endTime) {

		getAuthToken();

		String source = "Operational Minute";
		String tag1 = "price.dayahead";
		String tag2 = "price.realtime";

		// Step 1: Get Start Time and End Time from UI
		response = givenContentTypeAndHeader()
				.params("startTime", startTime).params("endTime", endTime).params("source", source)
				.params("tag", tag1).params("tag", tag2).get(getBaseURI() + "/serviceAccounts/" + getServiceAccountId() + "/intervals");

		logger.info(startTime +" "+ endTime);
		
		jsonArray = new JSONArray(response.asString());

		Double dayAheadPrice = jsonArray.getJSONObject(0).getJSONObject("values").getDouble("price.dayahead");
		//Double realTimePrice = jsonArray.getJSONObject(0).getJSONObject("values").getDouble("price.realtime");
		
		//logger.info("realTimePrice   "+ realTimePrice );
		// df = new DecimalFormat("###.#");

		return "$" + new BigDecimal(dayAheadPrice).setScale(3, BigDecimal.ROUND_HALF_UP) + " / kWh" ;

	}

	public static String testCAISOCarbonValue(String startTime, String endTime) {

		getAuthToken();

		String source = "Operational Minute";
		String tag1 = "carbon.raw";

		
	
		// Step 1: Get Start Time and End Time from UI
		response = givenContentTypeAndHeader()
				.params("startTime", startTime).params("endTime", endTime).params("source", source)
				.params("tag", tag1).get(getBaseURI() + "/serviceAccounts/" + getServiceAccountId() + "/intervals");

		jsonArray = new JSONArray(response.asString());

		Double carbonDotRaw = jsonArray.getJSONObject(0).getJSONObject("values").getDouble("carbon.raw");

		// df = new DecimalFormat("###.#");
		
		return new BigDecimal(carbonDotRaw).setScale(1, BigDecimal.ROUND_HALF_UP) + " lbs CO2 / MWh";


	}

	public static String testTotalBuildingMaxAndGridMax(String startTime, String endTime) {

		getAuthToken();

		String tag1 = "power.grid.peak";
		String tag2 = "power.pre_battery_grid.peak";  //TODO: power.facility.peak or pre_battery_grid.peak...ask Shola

		// Step 1: Get Start Time and End Time from UI
		response = givenContentTypeAndHeader()
				.params("startTime", startTime).params("endTime", endTime).params("tag", tag1)
				.params("tag", tag2).get(getBaseURI() + "/serviceAccounts/" + getServiceAccountId() + "/intervals/monthly");

		jsonArray = new JSONArray(response.asString());

		// advanced usage

		Double powerDotFacilityPeak = jsonArray.getJSONObject(0).getJSONObject("values")
				.getDouble("power.pre_battery_grid.peak"); 
		Double powerDotGridPeak = jsonArray.getJSONObject(0).getJSONObject("values").getDouble("power.grid.peak");

		// For some reason UI is showing different values from endpoint (eg:
		// 799.1 kW vs 799.3 kW)
		return new BigDecimal(powerDotFacilityPeak).setScale(0, BigDecimal.ROUND_HALF_UP) + " kW"+ " "
				+ new BigDecimal(powerDotGridPeak).setScale(0, BigDecimal.ROUND_HALF_UP) + " kW";

		// TODO: Peak Shavings already tested. However, the same shows on/off on
		// Trends Page. Do this later

	}

	public String getEnergySupplyValuesFromRestAPI(String startTime, String endTime) {
		
		//Tip: convert PST to UTC... For example on UI if it is 2017-04-07 10 AM then in endpoint it should be 2017-04-07T17:00:00.000Z (Basically add 7 or 8 depending on DST)

		String source = "Operational";
		String tag1 = "power.grid.breakdown";
		String tag2 = "power.grid";
		
		
		
		// Step 1: Get Start Time and End Time from UI
		response = givenContentTypeAndHeader().when()
				.params("startTime", startTime).params("endTime", endTime).params("source", source)
				.params("tag", tag1).params("tag", tag2)
				.get(getBaseURI() + "/serviceAccounts/" + getServiceAccountId() + "/intervals");
		
		jsonArray = new JSONArray(response.asString());
		logger.info("Response: " + response.asString());

		// TODO: Replace getJSONObject(1) to getJSONObject(0). AMS-3460

		Double powerBreakdownGeoThermal = jsonArray.getJSONObject(1).getJSONObject("values")
				.getDouble("power.grid.breakdown.geothermal");		
		Double powerBreakdownSolar = jsonArray.getJSONObject(1).getJSONObject("values")
				.getDouble("power.grid.breakdown.solar");
		Double powerBreakdownWind = jsonArray.getJSONObject(1).getJSONObject("values")
				.getDouble("power.grid.breakdown.wind");
		Double powerBreakdownNuclear = jsonArray.getJSONObject(1).getJSONObject("values")
				.getDouble("power.grid.breakdown.nuclear");
		Double powerBreakdownHydro = jsonArray.getJSONObject(1).getJSONObject("values")
				.getDouble("power.grid.breakdown.hydro");
		Double powerBreakdownThermal = jsonArray.getJSONObject(1).getJSONObject("values")
				.getDouble("power.grid.breakdown.thermal");
		Double powerBreakdownBio = jsonArray.getJSONObject(1).getJSONObject("values")
				.getDouble("power.grid.breakdown.bio");

		Double totalEnergyValues = powerBreakdownGeoThermal + powerBreakdownSolar + powerBreakdownWind
				+ powerBreakdownNuclear + powerBreakdownHydro + powerBreakdownThermal + powerBreakdownBio;

		// Natural gas in UI = Thermal from endpoint

		return    new BigDecimal((powerBreakdownThermal / totalEnergyValues) * 100).setScale(1, BigDecimal.ROUND_HALF_UP)
				+ "%" + " Natural gas"+" "
				+ new BigDecimal((powerBreakdownHydro / totalEnergyValues) * 100).setScale(1, BigDecimal.ROUND_HALF_UP)
				+ "%" + " Hydro"+ " "
				+ new BigDecimal((powerBreakdownGeoThermal / totalEnergyValues) * 100).setScale(1,
						BigDecimal.ROUND_HALF_UP)
				+ "%" +" Geothermal"+ " "
				+ new BigDecimal((powerBreakdownBio / totalEnergyValues) * 100).setScale(1, BigDecimal.ROUND_HALF_UP)
				+ "%" +" Biofuel"+ " "
				+ new BigDecimal((powerBreakdownSolar / totalEnergyValues) * 100).setScale(1, BigDecimal.ROUND_HALF_UP)
				+ "%" +" Solar"+ " "
				+ new BigDecimal((powerBreakdownWind / totalEnergyValues) * 100).setScale(1, BigDecimal.ROUND_HALF_UP)
				+ "%" +" Wind"+ " "
				+ new BigDecimal((powerBreakdownNuclear / totalEnergyValues) * 100).setScale(1,
						BigDecimal.ROUND_HALF_UP)
				+ "%" +" Nuclear"+ " " + new BigDecimal(powerBreakdownThermal).setScale(1, BigDecimal.ROUND_HALF_UP) + " kW" + " "
				+ new BigDecimal(powerBreakdownHydro).setScale(1, BigDecimal.ROUND_HALF_UP) + " kW" + " "
				+ new BigDecimal(powerBreakdownGeoThermal).setScale(1, BigDecimal.ROUND_HALF_UP) + " kW" + " "
				+ new BigDecimal(powerBreakdownBio).setScale(1, BigDecimal.ROUND_HALF_UP) + " kW" + " "
				+ new BigDecimal(powerBreakdownSolar).setScale(1, BigDecimal.ROUND_HALF_UP) + " kW" + " "
				+ new BigDecimal(powerBreakdownWind).setScale(1, BigDecimal.ROUND_HALF_UP) + " kW" + " "
				+ new BigDecimal(powerBreakdownNuclear).setScale(1, BigDecimal.ROUND_HALF_UP) + " kW";

	}

	public static String testUserDetailsOnProfilePage() {

		getAuthToken();

		response = givenContentTypeAndHeader()
				.get(getBaseURI() + "/users/current");

		jsonObject = new JSONObject(response.asString());

		String email = jsonObject.getString("email");
		String title = jsonObject.getString("title");
		String name = jsonObject.getString("name");
		
		response = givenContentTypeAndHeader()
				.get(getBaseURI() + "/serviceAccounts/operational");
		jsonArray = new JSONArray(response.asString());
		int totalOperationalServiceAccounts = jsonArray.length();

		return name + " " + title + " " + email + " " + totalOperationalServiceAccounts;

	}

	public static int getUserCount() {

		getAuthToken();

		response = givenContentTypeAndHeader()
				.get(getBaseURI() + "/users");

		jsonArray = new JSONArray(response.asString());

		return jsonArray.length();

	}

	public static String getUserIDForTestUser() {

		getAuthToken();

		return testUserId;

	}
	
	public static String getUserPermissionsForTestUser() {

		getAuthToken();

		response = givenContentTypeAndHeader()
				.get(getBaseURI() + "/users/"+testUserId);

		jsonObject = new JSONObject(response.asString());
		
		return jsonObject.getJSONObject("permissions").get("canAccessAllHostCustomers").toString() + " " + jsonObject.getJSONObject("permissions").get("canAccessAllServiceAccounts").toString()
				+ " " + jsonObject.getJSONObject("permissions").getJSONArray("hostCustomerIds").length() + " " + jsonObject.getJSONObject("permissions").getJSONArray("serviceAccountIds").length();
		


	}
	
	public static int getOperationalServiceAccountCount() {

		getAuthToken();

		response = givenContentTypeAndHeader()
				.get(getBaseURI() + "/serviceAccounts/operational");

		jsonArray = new JSONArray(response.asString());
		
		return jsonArray.length();
		


	}
	
	public static String getTotalOperationalSites() {

		getAuthToken();

		response = givenContentTypeAndHeader()
				.get(getBaseURI() + "/serviceAccounts/operational");

		jsonArray = new JSONArray(response.asString());
		
		return "Totals ("+jsonArray.length()+" sites): ";
	}
	
	
	public static String getTotalBatteryCapacity() {

		getAuthToken();

		response = givenContentTypeAndHeader()
				.get(getBaseURI() + "/serviceAccounts/operational");

		jsonArray = new JSONArray(response.asString());
		
		int batteryPower = 0;
		int batteryEnergy = 0;
		
		for (int i = 0; i <= jsonArray.length() - 1; i++) {
			// advanced usage


				batteryPower = batteryPower
						+ jsonArray.getJSONObject(i).getJSONArray("constructionProjects").optJSONObject(0).getInt("batteryPower");

				batteryEnergy = batteryEnergy
						+ jsonArray.getJSONObject(i).getJSONArray("constructionProjects").optJSONObject(0).getInt("batteryEnergy");
	

		}

		
		return NumberFormat.getNumberInstance(Locale.US).format(batteryPower) + " kW / " + NumberFormat.getNumberInstance(Locale.US).format(batteryEnergy)+ " kWh";
		


	}
	
	public static String getBillPeriodForAllServiceAccountsOnPortfolioTablePage() {

		List<DateTime> dates =  new ArrayList<DateTime>();
		DateTimeFormatter dtf = null;
		getAuthToken();

		response = givenContentTypeAndHeader()
				.get(getBaseURI() + "/serviceAccounts/operational");
		// advanced usage
		List<Integer> opSAs = response.path("serviceAccountId");

		for (int operational_SA : opSAs) {
		
		// Step 1: Get Start Time and End Time from billPeriods endpoint
		response = givenContentTypeAndHeader()
				.get(getBaseURI() + "/serviceAccounts/" + operational_SA + "/billPeriods/display");

		jsonArray = new JSONArray(response.asString());

		// advanced usage...
		startTime = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months")
				.getJSONObject(jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months").length() - 1)
				.getString("startTime");
		endTime = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months")
				.getJSONObject(jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months").length() - 1)
				.getString("endTime");

		//		1.	Declare desired output datetime format eg: yyyy-mm-dd
			dtf = DateTimeFormat.forPattern("M/d/yyyy");
		
		// 		 2. Convert String date in UTC Format to Joda DateTime 
		
		DateTime parsedIntervalStartDate = DateTime.parse(startTime); 
		DateTime parsedIntervalEndDate = DateTime.parse(endTime);
		// 		3. Use print() method to print datetime in new format
		
		//logger.info("For SA "+operational_SA + " " +dtf.print(parsedIntervalStartDate) + " "+ dtf.print(parsedIntervalEndDate));
		dates.add(parsedIntervalStartDate);
		dates.add(parsedIntervalEndDate);
		  
		}	  
		 // Using java.util.Collections..Another way is sort and get first/last element
		return dtf.print(Collections.min(dates)) +" - " +dtf.print(Collections.max(dates));
	}

	public static String getTotalPeakIncurredForAllServiceAccountsOnPortfolioTablePage() {

		monthlyPeakIncurred = 0.0;
		

		getAuthToken();

		response = givenContentTypeAndHeader()
				.get(getBaseURI() + "/serviceAccounts/operational");
		// advanced usage
		List<Integer> opSAs = response.path("serviceAccountId");

		for (int operational_SA : opSAs) {
		
		// Step 1: Get Start Time and End Time from billPeriods endpoint
		response = givenContentTypeAndHeader()
				.get(getBaseURI() + "/serviceAccounts/" + operational_SA + "/billPeriods/display");

		jsonArray = new JSONArray(response.asString());

		// advanced usage...
		startTime = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months")
				.getJSONObject(jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months").length() - 1)
				.getString("startTime");
		endTime = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months")
				.getJSONObject(jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months").length() - 1)
				.getString("endTime");

		//		1.	Declare desired output datetime format eg: yyyy-mm-dd
		response = givenContentTypeAndHeader()
				.params("startTime", startTime).params("endTime", endTime)
				.get(getBaseURI() + "/serviceAccounts/" + operational_SA + "/intervals/monthly");
		
		jsonArray = new JSONArray(response.asString());

		monthlyPeakIncurred = monthlyPeakIncurred + jsonArray.getJSONObject(jsonArray.length() - 1).getJSONObject("values")
				.getDouble("power.grid.peak");
		df = new DecimalFormat("#,###");
		  
		}	  
		

		 // Using java.util.Collections..Another way is sort and get first/last element
		return df.format(monthlyPeakIncurred)+" kW";
		

	}

	public static String getTotalPeakReductionForAllServiceAccountsOnPortfolioTablePage() {

		Double monthlyPeakreduction = 0.0;
		
		getAuthToken();

		response = givenContentTypeAndHeader()
				.get(getBaseURI() + "/serviceAccounts/operational");
		// advanced usage
		List<Integer> opSAs = response.path("serviceAccountId");

		for (int operational_SA : opSAs) {
		
		// Step 1: Get Start Time and End Time from billPeriods endpoint
		response = givenContentTypeAndHeader()
				.get(getBaseURI() + "/serviceAccounts/" + operational_SA + "/billPeriods/display");

		jsonArray = new JSONArray(response.asString());

		// advanced usage...
		startTime = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months")
				.getJSONObject(jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months").length() - 1)
				.getString("startTime");
		endTime = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months")
				.getJSONObject(jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months").length() - 1)
				.getString("endTime");

		//		1.	Declare desired output datetime format eg: yyyy-mm-dd
		response = givenContentTypeAndHeader()
				.params("startTime", startTime).params("endTime", endTime)
				.get(getBaseURI() + "/serviceAccounts/" + operational_SA + "/intervals/monthly");
		
		jsonArray = new JSONArray(response.asString());

		monthlyPeakreduction = monthlyPeakreduction + jsonArray.getJSONObject(jsonArray.length() - 1).getJSONObject("values")
				.getDouble("power.reduction");
		df = new DecimalFormat("#,###");
		
		
		  
		}	  
		

		 // Using java.util.Collections..Another way is sort and get first/last element
		return df.format(monthlyPeakreduction)+" kW";


	}

	
	
	
	
	public static String getTotalBillForAllServiceAccountsOnPortfolioTablePage() {

		Double monthlyBillSavings = 0.0;
		
		getAuthToken();

		RestAssured.registerParser("text/json", Parser.JSON);
		RestAssured.registerParser("text/plain", Parser.JSON);
		response = givenContentTypeAndHeader().header("Accept", "application/json")
				.get(getBaseURI() + "/serviceAccounts/operational");
		
		
		// advanced usage
		List<Integer> opSAs = response.path("serviceAccountId");

		for (int operational_SA : opSAs) {
		
		// Step 1: Get Start Time and End Time from billPeriods endpoint
		response = givenContentTypeAndHeader().when().header("Accept", "application/json")
				.get(getBaseURI() + "/serviceAccounts/" + operational_SA + "/billPeriods/display");

		jsonArray = new JSONArray(response.asString());

		// advanced usage...
		startTime = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months")
				.getJSONObject(jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months").length() - 1)
				.getString("startTime");
		endTime = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months")
				.getJSONObject(jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months").length() - 1)
				.getString("endTime");

		response = givenContentTypeAndHeader().header("Accept", "application/json")
				.params("startTime", startTime).params("endTime", endTime)
				.get(getBaseURI() + "/serviceAccounts/" + operational_SA + "/intervals/monthly");
		
		jsonArray = new JSONArray(response.asString());

		monthlyPreBatteryBilling = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONObject("values")
				.getDouble("billing.pre_battery");
		monthlyPostBatteryBilling = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONObject("values")
				.getDouble("billing.post_battery");
		monthlyBillSavings = monthlyBillSavings + (monthlyPreBatteryBilling);
		
		df = new DecimalFormat("###.##");
		
		}
		
		return "$"+df.format(monthlyBillSavings);
		  
		}	  
	
	
	
	public static String getTotalBillSavingsForAllServiceAccountsOnPortfolioTablePage() {

		Double monthlyBillSavings = 0.0;
		
		getAuthToken();
		RestAssured.registerParser("text/json", Parser.JSON);
		//RestAssured.registerParser("text/plain", Parser.JSON);
		response = givenContentTypeAndHeader().when().header("Accept", "application/json")
				.get(getBaseURI() + "/serviceAccounts/operational");
		// advanced usage
		List<Integer> opSAs = response.path("serviceAccountId");

		for (int operational_SA : opSAs) {
		
		// Step 1: Get Start Time and End Time from billPeriods endpoint
			RestAssured.registerParser("text/json", Parser.JSON);
			//RestAssured.registerParser("text/plain", Parser.JSON);
		response = givenContentTypeAndHeader().header("Accept", "application/json")
				.get(getBaseURI() + "/serviceAccounts/" + operational_SA + "/billPeriods/display");

		jsonArray = new JSONArray(response.asString());

		// advanced usage...
		startTime = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months")
				.getJSONObject(jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months").length() - 1)
				.getString("startTime");
		endTime = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months")
				.getJSONObject(jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months").length() - 1)
				.getString("endTime");

		//		1.	Declare desired output datetime format eg: yyyy-mm-dd
		RestAssured.registerParser("text/json", Parser.JSON);
		//RestAssured.registerParser("text/plain", Parser.JSON);
		response = givenContentTypeAndHeader().header("Accept", "application/json")
				.params("startTime", startTime).params("endTime", endTime)
				.get(getBaseURI() + "/serviceAccounts/" + operational_SA + "/intervals/monthly");
		
		jsonArray = new JSONArray(response.asString());

		monthlyPreBatteryBilling = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONObject("values")
				.getDouble("billing.pre_battery");
		monthlyPostBatteryBilling = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONObject("values")
				.getDouble("billing.post_battery");
		monthlyBillSavings = monthlyBillSavings + (monthlyPreBatteryBilling - monthlyPostBatteryBilling);
		
		df = new DecimalFormat("###.##");
		
		}
		
		return "$"+df.format(monthlyBillSavings);
		  
		}	  



	public static String getTotalBillSavingsPercentageForAllServiceAccountsOnPortfolioTablePage() {
		
		Double totalBillSavings = Double.parseDouble(getTotalBillSavingsForAllServiceAccountsOnPortfolioTablePage().replace("$", ""));
		Double totalBill = Double.parseDouble(getTotalBillForAllServiceAccountsOnPortfolioTablePage().replace("$", ""));
		Double billPercentage = totalBillSavings/totalBill*100;
		df = new DecimalFormat("###.#");
		return df.format(billPercentage) + "%";
		

	}
	
	public static String getBillPeriodForAllServiceAccountsOnMapsPage() {

		List<DateTime> dates =  new ArrayList<DateTime>();
		DateTimeFormatter dtf = null;
		getAuthToken();

		response = givenContentTypeAndHeader().header("Accept", "application/json")
				.get(getBaseURI() + "/serviceAccounts/operational");
		// advanced usage
		List<Integer> opSAs = response.path("serviceAccountId");

		for (int operational_SA : opSAs) {
		
		// Step 1: Get Start Time and End Time from billPeriods endpoint
		response = givenContentTypeAndHeader().header("Accept", "application/json")
				.get(getBaseURI() + "/serviceAccounts/" + operational_SA + "/billPeriods/display");

		jsonArray = new JSONArray(response.asString());

		// advanced usage...
		startTime = jsonArray.getJSONObject(jsonArray.length() -1).getString("startTime");
		endTime = jsonArray.getJSONObject(jsonArray.length() - 1).getString("endTime");

		//		1.	Declare desired output datetime format eg: yyyy-mm-dd
			dtf = DateTimeFormat.forPattern("M/d/yyyy");
		
		// 		 2. Convert String date in UTC Format to Joda DateTime 
		
		DateTime parsedIntervalStartDate = DateTime.parse(startTime); 
		DateTime parsedIntervalEndDate = DateTime.parse(endTime);
		// 		3. Use print() method to print datetime in new format
		
		//logger.info("For SA "+operational_SA + " " +dtf.print(parsedIntervalStartDate) + " "+ dtf.print(parsedIntervalEndDate));
		dates.add(parsedIntervalStartDate);
		dates.add(parsedIntervalEndDate);
		  
		}	  
		 // Using java.util.Collections..Another way is sort and get first/last element
		return dtf.print(Collections.min(dates)) +" - " +dtf.print(Collections.max(dates));
	}
	
	public static String getTotalAveragePeakIncurredForAllServiceAccountsOnMapsPage() {

		monthlyPeakIncurred = 0.0;
		

		getAuthToken();

		response = givenContentTypeAndHeader().header("Accept", "application/json")
				.get(getBaseURI() + "/serviceAccounts/operational");
		// advanced usage
		List<Integer> opSAs = response.path("serviceAccountId");

		for (int operational_SA : opSAs) {
		
		// Step 1: Get Start Time and End Time from billPeriods endpoint
		response = givenContentTypeAndHeader().header("Accept", "application/json")
				.get(getBaseURI() + "/serviceAccounts/" + operational_SA + "/billPeriods/display");

		jsonArray = new JSONArray(response.asString());

		// advanced usage...
		startTime = jsonArray.getJSONObject(jsonArray.length() - 1).getString("startTime");
		endTime = jsonArray.getJSONObject(jsonArray.length() - 1).getString("endTime");
		
		//		1.	Declare desired output datetime format eg: yyyy-mm-dd
		response = givenContentTypeAndHeader().header("Accept", "application/json")
				.params("startTime", startTime).params("endTime", endTime)
				.get(getBaseURI() + "/serviceAccounts/" + operational_SA + "/intervals/yearly");
		
		jsonArray = new JSONArray(response.asString());

		monthlyPeakIncurred = monthlyPeakIncurred + jsonArray.getJSONObject(jsonArray.length() - 1).getJSONObject("values")
				.getDouble("power.grid.peak.average");
		
		df = new DecimalFormat("#,###");
		
		
		
		}	  
		

		 // Using java.util.Collections..Another way is sort and get first/last element
		return df.format(monthlyPeakIncurred)+" kW";
		//return new BigDecimal(df.format(monthlyPeakIncurred)).setScale(1, BigDecimal.ROUND_HALF_UP)+" kW";

	}

	public static String getTotalPeakReductionForAllServiceAccountsOnMapsPage() {

		Double monthlyPeakreduction = 0.0;
		
		getAuthToken();

		response = givenContentTypeAndHeader().header("Accept", "application/json")
				.get(getBaseURI() + "/serviceAccounts/operational");
		// advanced usage
		List<Integer> opSAs = response.path("serviceAccountId");

		for (int operational_SA : opSAs) {
		
		// Step 1: Get Start Time and End Time from billPeriods endpoint
		response = givenContentTypeAndHeader().header("Accept", "application/json")
				.get(getBaseURI() + "/serviceAccounts/" + operational_SA + "/billPeriods/display");

		jsonArray = new JSONArray(response.asString());

		// advanced usage...
		startTime = jsonArray.getJSONObject(jsonArray.length() - 1).getString("startTime");
		endTime = jsonArray.getJSONObject(jsonArray.length() - 1).getString("endTime");

		//		1.	Declare desired output datetime format eg: yyyy-mm-dd
		response = givenContentTypeAndHeader().header("Accept", "application/json")
				.params("startTime", startTime).params("endTime", endTime)
				.get(getBaseURI() + "/serviceAccounts/" + operational_SA + "/intervals/yearly");
		
		jsonArray = new JSONArray(response.asString());

		monthlyPeakreduction = monthlyPeakreduction + jsonArray.getJSONObject(jsonArray.length() - 1).getJSONObject("values")
				.getDouble("power.reduction");
			df = new DecimalFormat("#,###");		  
		}	  
		

		 // Using java.util.Collections..Another way is sort and get first/last element
		return df.format(monthlyPeakreduction)+" kW";


	}

	public static String getTotalBillForAllServiceAccountsOnMapsPage() {

		Double monthlyBillSavings = 0.0;
		
		getAuthToken();

		response = givenContentTypeAndHeader().header("Accept", "application/json")
				.get(getBaseURI() + "/serviceAccounts/operational");
		// advanced usage
		List<Integer> opSAs = response.path("serviceAccountId");

		for (int operational_SA : opSAs) {
		
		// Step 1: Get Start Time and End Time from billPeriods endpoint
		response = givenContentTypeAndHeader().header("Accept", "application/json")
				.get(getBaseURI() + "/serviceAccounts/" + operational_SA + "/billPeriods/display");

		jsonArray = new JSONArray(response.asString());

		// advanced usage...
		startTime = jsonArray.getJSONObject(jsonArray.length() - 1).getString("startTime");
		endTime = jsonArray.getJSONObject(jsonArray.length() - 1).getString("endTime");

		response = givenContentTypeAndHeader().header("Accept", "application/json")
				.params("startTime", startTime).params("endTime", endTime)
				.get(getBaseURI() + "/serviceAccounts/" + operational_SA + "/intervals/yearly");
		
		jsonArray = new JSONArray(response.asString());

		monthlyPreBatteryBilling = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONObject("values")
				.getDouble("billing.pre_battery");
		monthlyPostBatteryBilling = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONObject("values")
				.getDouble("billing.post_battery");
		monthlyBillSavings = monthlyBillSavings + (monthlyPreBatteryBilling);
		
		df = new DecimalFormat("###");
		
		}
		
		return "$"+df.format(monthlyBillSavings);
		  
		}	  
	
	
	public static String getTotalBillSavingsForAllServiceAccountsOnMapsPage() {

		Double monthlyBillSavings = 0.0;
		
		getAuthToken();

		response = givenContentTypeAndHeader().header("Accept", "application/json")
				.get(getBaseURI() + "/serviceAccounts/operational");
		// advanced usage
		List<Integer> opSAs = response.path("serviceAccountId");

		for (int operational_SA : opSAs) {
		
		// Step 1: Get Start Time and End Time from billPeriods endpoint
		response = givenContentTypeAndHeader().header("Accept", "application/json")
				.get(getBaseURI() + "/serviceAccounts/" + operational_SA + "/billPeriods/display");

		jsonArray = new JSONArray(response.asString());

		// advanced usage...
		startTime = jsonArray.getJSONObject(jsonArray.length() - 1).getString("startTime");
		endTime = jsonArray.getJSONObject(jsonArray.length() - 1).getString("endTime");

		//		1.	Declare desired output datetime format eg: yyyy-mm-dd
		response = givenContentTypeAndHeader().header("Accept", "application/json")
				.params("startTime", startTime).params("endTime", endTime)
				.get(getBaseURI() + "/serviceAccounts/" + operational_SA + "/intervals/yearly");
		
		jsonArray = new JSONArray(response.asString());

		monthlyPreBatteryBilling = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONObject("values")
				.getDouble("billing.pre_battery");
		monthlyPostBatteryBilling = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONObject("values")
				.getDouble("billing.post_battery");
		monthlyBillSavings = monthlyBillSavings + (monthlyPreBatteryBilling - monthlyPostBatteryBilling);
		
		df = new DecimalFormat("###.##");
		
		}
		
		return "$"+df.format(monthlyBillSavings);
		  
		}	  



	public static String getPercentageBillSavingsForAllServiceAccountsOnMapsPage() {

		Double totalBillSavings = Double.parseDouble(getTotalBillSavingsForAllServiceAccountsOnMapsPage().replace("$", ""));
		Double totalBill = Double.parseDouble(getTotalBillForAllServiceAccountsOnMapsPage().replace("$", ""));
		Double billPercentage = totalBillSavings/totalBill*100;
		df = new DecimalFormat("###.#");
		return df.format(billPercentage) + "%";
		

	}

	public String getDataValuesForBatteryChargePage(String startTime, String endTime) {

		getAuthToken();

		String source = "Operational Minute";
		String tag1 = "power.grid";
		String tag2 = "power.facility";
		String tag3 = "power.battery";
		String tag4 = "ratio.battery.charge";
		// Step 1: Get Start Time and End Time from UI
		response = givenContentTypeAndHeader().when()
				.params("startTime", startTime).params("endTime", endTime).params("source", source)
				.params("tag", tag1).params("tag", tag2).params("tag", tag3).params("tag", tag4)
				.get(getBaseURI() + "/serviceAccounts/" + getServiceAccountId() + "/intervals");

		jsonArray = new JSONArray(response.asString());

		Double powerDotGrid = jsonArray.getJSONObject(0).getJSONObject("values").getDouble("power.grid");
		Double powerDotFacility = jsonArray.getJSONObject(0).getJSONObject("values").getDouble("power.facility");
		Double powerDotBattery = jsonArray.getJSONObject(0).getJSONObject("values").getDouble("power.battery");
		Double batteryChangedByPercent = jsonArray.getJSONObject(0).getJSONObject("values")
				.getDouble("ratio.battery.charge") * 100;

		// df = new DecimalFormat("###.#");

		return new BigDecimal(powerDotGrid).setScale(1, BigDecimal.ROUND_HALF_UP) + " kW" + " "
				+ new BigDecimal(powerDotFacility).setScale(1, BigDecimal.ROUND_HALF_UP) + " kW" + " "
				+ new BigDecimal(powerDotBattery).setScale(1, BigDecimal.ROUND_HALF_UP) + " kW" + " "
				+ new BigDecimal(batteryChangedByPercent).setScale(1, BigDecimal.ROUND_HALF_UP) + "%";

	}

	public String getDataValuesForMarketPricePage(String startTime, String endTime) {

		getAuthToken();

		String source = "Operational Minute";
		String tag1 = "price.dayahead";
		String tag2 = "price.realtime";

		// Step 1: Get Start Time and End Time from UI
		response = givenContentTypeAndHeader().when()
				.params("startTime", startTime).params("endTime", endTime).params("source", source)
				.params("tag", tag1).params("tag", tag2).get(getBaseURI() + "/serviceAccounts/" + getServiceAccountId() + "/intervals");
		
		jsonArray = new JSONArray(response.asString());
		
		logger.info(response.asString());
		logger.info(startTime);
		logger.info(endTime);

		Double realTimePrice = jsonArray.getJSONObject(0).getJSONObject("values").getDouble("price.realtime");
		//Double dayAheadPrice = jsonArray.getJSONObject(0).getJSONObject("values").getDouble("price.dayahead");

		//logger.info("realTimePrice   "+ realTimePrice );
		// df = new DecimalFormat("###.#");

		return "$" + new BigDecimal(realTimePrice).setScale(3, BigDecimal.ROUND_HALF_UP) + " / kWh"; // + " "+"$" + new BigDecimal(dayAheadPrice).setScale(3, BigDecimal.ROUND_HALF_UP) + " / kWh";

	}

	public String getDataValuesForCAISOCarbonPage(String startTime, String endTime) {

		getAuthToken();

		String source = "Operational Minute";
		String tag1 = "carbon.raw";

		// Step 1: Get Start Time and End Time from UI
		response = givenContentTypeAndHeader().when()
				.params("startTime", startTime).params("endTime", endTime).params("source", source)
				.params("tag", tag1).get(getBaseURI() + "/serviceAccounts/" + getServiceAccountId() + "/intervals");

		jsonArray = new JSONArray(response.asString());

		Double carbonDotRaw = jsonArray.getJSONObject(0).getJSONObject("values").getDouble("carbon.raw");

		// df = new DecimalFormat("###.#");
		
		return new BigDecimal(carbonDotRaw).setScale(1, BigDecimal.ROUND_HALF_UP) + " lbs CO2 / MWh";


	}

	public String getTotalBuildingMaxAndGridMaxOnTrendsPageFromRestAPI(String startTime, String endTime) {

		getAuthToken();

		String tag1 = "power.grid.peak";
		String tag2 = "power.pre_battery_grid.peak";  //TODO: power.facility.peak or pre_battery_grid.peak...ask Shola

		// Step 1: Get Start Time and End Time from UI
		response = givenContentTypeAndHeader().when()
				.params("startTime", startTime).params("endTime", endTime).params("tag", tag1)
				.params("tag", tag2).get(getBaseURI() + "/serviceAccounts/" + getServiceAccountId() + "/intervals/monthly");

		jsonArray = new JSONArray(response.asString());

		// advanced usage

		Double powerDotFacilityPeak = jsonArray.getJSONObject(0).getJSONObject("values")
				.getDouble("power.pre_battery_grid.peak"); 
		Double powerDotGridPeak = jsonArray.getJSONObject(0).getJSONObject("values").getDouble("power.grid.peak");

		// For some reason UI is showing different values from endpoint (eg:
		// 799.1 kW vs 799.3 kW)
		return new BigDecimal(powerDotFacilityPeak).setScale(0, BigDecimal.ROUND_HALF_UP) + " kW"+ " "
				+ new BigDecimal(powerDotGridPeak).setScale(0, BigDecimal.ROUND_HALF_UP) + " kW";

		// TODO: Peak Shavings already tested. However, the same shows on/off on
		// Trends Page. Do this later

	}
	public String testEnergyBreakdownValuesOnEnergySupplyPageFromEndPoint(String startTime, String endTime) {
		
		//Tip: convert PST to UTC... For example on UI if it is 2017-04-07 10 AM then in endpoint it should be 2017-04-07T17:00:00.000Z (Basically add 7 or 8 depending on DST)

		getAuthToken();

		String source = "Operational";
		String tag1 = "power.grid.breakdown";
		String tag2 = "power.grid";
/*		String tag1 = "power.grid.breakdown";
		String tag2 = "power.grid.breakdown.thermal";
		String tag3 = "power.grid.breakdown.hydro";
		String tag4 = "power.grid.breakdown.geothermal";
		String tag5 = "power.grid.breakdown.bio";
		String tag6 = "power.grid.breakdown.solar";
		String tag7 = "power.grid.breakdown.wind";
		String tag8 = "power.grid.breakdown.nuclear";*/
		
		
		
		// Step 1: Get Start Time and End Time from UI
		response = givenContentTypeAndHeader().when()
				.params("startTime", startTime).params("endTime", endTime).params("source", source)
				.params("tag", tag1)
				.params("tag", tag2)
				.get(getBaseURI()  + "/serviceAccounts/" + getServiceAccountId() + "/intervals");
		
		//logger.info("Energy Supply Chart: Start Time: "+startTime);
		//logger.info("Energy Supply Chart: End Time:"+ endTime);
		
		logger.info(response.asString());

		jsonArray = new JSONArray(response.asString());

		// TODO: Replace getJSONObject(1) to getJSONObject(0). AMS-3460

		Double powerBreakdownGeoThermal = jsonArray.getJSONObject(1).getJSONObject("values")
				.getDouble("power.grid.breakdown.geothermal");		
		Double powerBreakdownSolar = jsonArray.getJSONObject(1).getJSONObject("values")
				.getDouble("power.grid.breakdown.solar");
		Double powerBreakdownWind = jsonArray.getJSONObject(1).getJSONObject("values")
				.getDouble("power.grid.breakdown.wind");
		Double powerBreakdownNuclear = jsonArray.getJSONObject(1).getJSONObject("values")
				.getDouble("power.grid.breakdown.nuclear");
		Double powerBreakdownHydro = jsonArray.getJSONObject(1).getJSONObject("values")
				.getDouble("power.grid.breakdown.hydro");
		Double powerBreakdownThermal = jsonArray.getJSONObject(1).getJSONObject("values")
				.getDouble("power.grid.breakdown.thermal");
		Double powerBreakdownBio = jsonArray.getJSONObject(1).getJSONObject("values")
				.getDouble("power.grid.breakdown.bio");

		Double totalEnergyValues = powerBreakdownGeoThermal + powerBreakdownSolar + powerBreakdownWind
				+ powerBreakdownNuclear + powerBreakdownHydro + powerBreakdownThermal + powerBreakdownBio;

		// Natural gas in UI = Thermal from endpoint

		return    new BigDecimal((powerBreakdownThermal / totalEnergyValues) * 100).setScale(1, BigDecimal.ROUND_HALF_UP)
				+ "%" + " Natural gas"+" "
				+ new BigDecimal((powerBreakdownHydro / totalEnergyValues) * 100).setScale(1, BigDecimal.ROUND_HALF_UP)
				+ "%" + " Hydro"+ " "
				+ new BigDecimal((powerBreakdownGeoThermal / totalEnergyValues) * 100).setScale(1,
						BigDecimal.ROUND_HALF_UP)
				+ "%" +" Geothermal"+ " "
				+ new BigDecimal((powerBreakdownBio / totalEnergyValues) * 100).setScale(1, BigDecimal.ROUND_HALF_UP)
				+ "%" +" Biofuel"+ " "
				+ new BigDecimal((powerBreakdownSolar / totalEnergyValues) * 100).setScale(1, BigDecimal.ROUND_HALF_UP)
				+ "%" +" Solar"+ " "
				+ new BigDecimal((powerBreakdownWind / totalEnergyValues) * 100).setScale(1, BigDecimal.ROUND_HALF_UP)
				+ "%" +" Wind"+ " "
				+ new BigDecimal((powerBreakdownNuclear / totalEnergyValues) * 100).setScale(1,
						BigDecimal.ROUND_HALF_UP)
				+ "%" +" Nuclear"+ " " + new BigDecimal(powerBreakdownThermal).setScale(1, BigDecimal.ROUND_HALF_UP) + " kW" + " "
				+ new BigDecimal(powerBreakdownHydro).setScale(1, BigDecimal.ROUND_HALF_UP) + " kW" + " "
				+ new BigDecimal(powerBreakdownGeoThermal).setScale(1, BigDecimal.ROUND_HALF_UP) + " kW" + " "
				+ new BigDecimal(powerBreakdownBio).setScale(1, BigDecimal.ROUND_HALF_UP) + " kW" + " "
				+ new BigDecimal(powerBreakdownSolar).setScale(1, BigDecimal.ROUND_HALF_UP) + " kW" + " "
				+ new BigDecimal(powerBreakdownWind).setScale(1, BigDecimal.ROUND_HALF_UP) + " kW" + " "
				+ new BigDecimal(powerBreakdownNuclear).setScale(1, BigDecimal.ROUND_HALF_UP) + " kW";

	}

	public static String getTotalOperationalSitesFromRestAPI() {

		response = givenContentTypeAndHeader().when()
				.get(getBaseURI() + "/serviceAccounts/operational");

		jsonArray = new JSONArray(response.asString());
		
		return "Totals ("+jsonArray.length()+" sites):";
	}
	
	public static String getTotalBatteryCapacityFromRestAPI() {

		getAuthToken();

		response = givenContentTypeAndHeader().when()
				.get(getBaseURI() + "/serviceAccounts/operational");

		jsonArray = new JSONArray(response.asString());
		
		int batteryPower = 0;
		int batteryEnergy = 0;
		
		for (int i = 0; i <= jsonArray.length() - 1; i++) {
			// advanced usage


				batteryPower = batteryPower
						+ jsonArray.getJSONObject(i).getJSONArray("constructionProjects").optJSONObject(0).getInt("batteryPower");

				batteryEnergy = batteryEnergy
						+ jsonArray.getJSONObject(i).getJSONArray("constructionProjects").optJSONObject(0).getInt("batteryEnergy");
	

		}

		
		return NumberFormat.getNumberInstance(Locale.US).format(batteryPower) + " kW / " + NumberFormat.getNumberInstance(Locale.US).format(batteryEnergy)+ " kWh";
		


	}
	
	public static String getBillPeriodRangeForAllOperationalServiceAccountsFromRestAPI() {

		List<DateTime> dates =  new ArrayList<DateTime>();
		DateTimeFormatter dtf = null;
		getAuthToken();

		response = givenContentTypeAndHeader().when()
				.get(getBaseURI() + "/serviceAccounts/operational");
		// advanced usage
		List<Integer> opSAs = response.path("serviceAccountId");

		for (int operational_SA : opSAs) {
		
		// Step 1: Get Start Time and End Time from billPeriods endpoint
			response = givenContentTypeAndHeader().when()
				.get(getBaseURI() + "/serviceAccounts/" + operational_SA + "/billPeriods/display");

		jsonArray = new JSONArray(response.asString());

		// advanced usage...
		startTime = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months")
				.getJSONObject(jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months").length() - 1)
				.getString("startTime");
		endTime = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months")
				.getJSONObject(jsonArray.getJSONObject(jsonArray.length() - 1).getJSONArray("months").length() - 1)
				.getString("endTime");

		//		1.	Declare desired output datetime format eg: yyyy-mm-dd
			dtf = DateTimeFormat.forPattern("M/d/yyyy");
		
		// 		 2. Convert String date in UTC Format to Joda DateTime 
		
		DateTime parsedIntervalStartDate = DateTime.parse(startTime); 
		DateTime parsedIntervalEndDate = DateTime.parse(endTime);
		// 		3. Use print() method to print datetime in new format
		
		//logger.info("For SA "+operational_SA + " " +dtf.print(parsedIntervalStartDate) + " "+ dtf.print(parsedIntervalEndDate));
		dates.add(parsedIntervalStartDate);
		dates.add(parsedIntervalEndDate);
		  
		}	  
		 // Using java.util.Collections..Another way is sort and get first/last element
		return dtf.print(Collections.min(dates)) +" - " +dtf.print(Collections.max(dates));
	}

	public static String getTotalAveragePeakIncurredForAllServiceAccountsFromRestAPI() {

		monthlyPeakIncurred = 0.0;
		
		response = givenContentTypeAndHeader().when().header("Accept", "application/json")
				.get(getBaseURI() + "/serviceAccounts/operational");
		// advanced usage
		List<Integer> opSAs = response.path("serviceAccountId");

		for (int operational_SA : opSAs) {
		
		// Step 1: Get Start Time and End Time from billPeriods endpoint
			response = givenContentTypeAndHeader().when().header("Accept", "application/json")
				.get(getBaseURI() + "/serviceAccounts/" + operational_SA + "/billPeriods/display");

		jsonArray = new JSONArray(response.asString());

		// advanced usage...
		startTime = jsonArray.getJSONObject(jsonArray.length() - 1).getString("startTime");
		endTime = jsonArray.getJSONObject(jsonArray.length() - 1).getString("endTime");
		
		//		1.	Declare desired output datetime format eg: yyyy-mm-dd
		response = givenContentTypeAndHeader().when().header("Accept", "application/json")
				.params("startTime", startTime).params("endTime", endTime)
				.get(getBaseURI() + "/serviceAccounts/" + operational_SA + "/intervals/yearly");
		
		jsonArray = new JSONArray(response.asString());

		monthlyPeakIncurred = monthlyPeakIncurred + jsonArray.getJSONObject(jsonArray.length() - 1).getJSONObject("values")
				.getDouble("power.grid.peak.average");
		
		df = new DecimalFormat("#,###");
		
		
		
		}	  
		

		 // Using java.util.Collections..Another way is sort and get first/last element
		return df.format(monthlyPeakIncurred)+" kW";
		//return new BigDecimal(df.format(monthlyPeakIncurred)).setScale(1, BigDecimal.ROUND_HALF_UP)+" kW";

	}
	
	public static String getTotalPeakReductionForAllServiceAccountsFromRestAPI() {

		Double monthlyPeakreduction = 0.0;
		
		getAuthToken();

		response = givenContentTypeAndHeader().when().header("Accept", "application/json")
				.get(getBaseURI() + "/serviceAccounts/operational");
		// advanced usage
		List<Integer> opSAs = response.path("serviceAccountId");

		for (int operational_SA : opSAs) {
		
		// Step 1: Get Start Time and End Time from billPeriods endpoint
			response = givenContentTypeAndHeader().when().header("Accept", "application/json")
				.get(getBaseURI() + "/serviceAccounts/" + operational_SA + "/billPeriods/display");

		jsonArray = new JSONArray(response.asString());

		// advanced usage...
		startTime = jsonArray.getJSONObject(jsonArray.length() - 1).getString("startTime");
		endTime = jsonArray.getJSONObject(jsonArray.length() - 1).getString("endTime");

		//		1.	Declare desired output datetime format eg: yyyy-mm-dd
		response = givenContentTypeAndHeader().when().header("Accept", "application/json")
				.params("startTime", startTime).params("endTime", endTime)
				.get(getBaseURI() + "/serviceAccounts/" + operational_SA + "/intervals/yearly");
		
		jsonArray = new JSONArray(response.asString());

		monthlyPeakreduction = monthlyPeakreduction + jsonArray.getJSONObject(jsonArray.length() - 1).getJSONObject("values")
				.getDouble("power.reduction");
		df = new DecimalFormat("#,###");
		
		
		  
		}	  
		

		 // Using java.util.Collections..Another way is sort and get first/last element
		return df.format(monthlyPeakreduction)+" kW";


	}

	public static String getTotalBillForAllOperationalServiceAccountsFromRestAPI() {

		Double monthlyBillSavings = 0.0;
		
		getAuthToken();

		response = givenContentTypeAndHeader().when().header("Accept", "application/json")
				.get(getBaseURI() + "/serviceAccounts/operational");
		// advanced usage
		List<Integer> opSAs = response.path("serviceAccountId");

		for (int operational_SA : opSAs) {
		
		// Step 1: Get Start Time and End Time from billPeriods endpoint
		response = givenContentTypeAndHeader().when().header("Accept", "application/json")
				.get(getBaseURI() + "/serviceAccounts/" + operational_SA + "/billPeriods/display");

		jsonArray = new JSONArray(response.asString());

		// advanced usage...
		startTime = jsonArray.getJSONObject(jsonArray.length() - 1).getString("startTime");
		endTime = jsonArray.getJSONObject(jsonArray.length() - 1).getString("endTime");

		response = givenContentTypeAndHeader().when().header("Accept", "application/json")
				.params("startTime", startTime).params("endTime", endTime)
				.get(getBaseURI() + "/serviceAccounts/" + operational_SA + "/intervals/yearly");
		
		jsonArray = new JSONArray(response.asString());

		monthlyPreBatteryBilling = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONObject("values")
				.getDouble("billing.pre_battery");
		monthlyPostBatteryBilling = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONObject("values")
				.getDouble("billing.post_battery");
		monthlyBillSavings = monthlyBillSavings + (monthlyPreBatteryBilling);
		
		df = new DecimalFormat("###");
		
		}
		
		return "$"+df.format(monthlyBillSavings);
		  
		}	  
	
	
	public static String getTotalBillSavingsForAllOperationalServiceAccountsFromRestAPI() {

		Double monthlyBillSavings = 0.0;
		
		getAuthToken();

		response = givenContentTypeAndHeader().when().header("Accept", "application/json")
				.get(getBaseURI() + "/serviceAccounts/operational");
		// advanced usage
		List<Integer> opSAs = response.path("serviceAccountId");

		for (int operational_SA : opSAs) {
		
		// Step 1: Get Start Time and End Time from billPeriods endpoint
			response = givenContentTypeAndHeader().when().header("Accept", "application/json")
				.get(getBaseURI() + "/serviceAccounts/" + operational_SA + "/billPeriods/display");

		jsonArray = new JSONArray(response.asString());

		// advanced usage...
		startTime = jsonArray.getJSONObject(jsonArray.length() - 1).getString("startTime");
		endTime = jsonArray.getJSONObject(jsonArray.length() - 1).getString("endTime");

		//		1.	Declare desired output datetime format eg: yyyy-mm-dd
		response = givenContentTypeAndHeader().when().header("Accept", "application/json")
				.params("startTime", startTime).params("endTime", endTime)
				.get(getBaseURI() + "/serviceAccounts/" + operational_SA + "/intervals/yearly");
		
		jsonArray = new JSONArray(response.asString());

		monthlyPreBatteryBilling = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONObject("values")
				.getDouble("billing.pre_battery");
		monthlyPostBatteryBilling = jsonArray.getJSONObject(jsonArray.length() - 1).getJSONObject("values")
				.getDouble("billing.post_battery");
		monthlyBillSavings = monthlyBillSavings + (monthlyPreBatteryBilling - monthlyPostBatteryBilling);
		
		df = new DecimalFormat("###.##");
		
		}
		
		return "$"+df.format(monthlyBillSavings);
		  
		}	  



	public static String getPercentageBillSavingsForAllOperationalServiceAccountsFromRestAPI() {

		Double totalBillSavings = Double.parseDouble(getTotalBillSavingsForAllOperationalServiceAccountsFromRestAPI().replace("$", ""));
		Double totalBill = Double.parseDouble(getTotalBillForAllOperationalServiceAccountsFromRestAPI().replace("$", ""));
		Double billPercentage = totalBillSavings/totalBill*100;
		df = new DecimalFormat("###.#");
		return df.format(billPercentage) + "%";
		

	}
	
	public static String getUserDetailsOnProfilePageFromRestAPI() {

		response = givenContentTypeAndHeader().when()
				.get(getBaseURI() + "/users/"+getHCPLoginUserId());

		jsonObject = new JSONObject(response.asString());

		String email = jsonObject.getString("email");
		String title = jsonObject.getString("title");
		String name = jsonObject.getString("name");
		
		response = givenContentTypeAndHeader().when()
				.get(getBaseURI() + "/serviceAccounts/operational");
		jsonArray = new JSONArray(response.asString());
		int totalOperationalServiceAccounts = jsonArray.length();

		return name + " " + title + " " + email + " " + totalOperationalServiceAccounts;

	}

	public static int getUserCountFromRestAPIForUserManagementPage() {

		response = givenContentTypeAndHeader().when()
				.get(getBaseURI() + "/users");

		jsonArray = new JSONArray(response.asString());

		return jsonArray.length();

	}

	public static String getUserPermissionsForTestUserFromRestAPI() {

		response = givenContentTypeAndHeader().when()
				.get(getBaseURI() + "/users/"+getTestUserIdForEditUserPage());

		jsonObject = new JSONObject(response.asString());
		
		return jsonObject.getJSONObject("permissions").get("canAccessAllHostCustomers").toString() + " " + jsonObject.getJSONObject("permissions").get("canAccessAllServiceAccounts").toString()
				+ " " + jsonObject.getJSONObject("permissions").getJSONArray("hostCustomerIds").length() + " " + jsonObject.getJSONObject("permissions").getJSONArray("serviceAccountIds").length();
		


	}
	
	public static void testDate() {

		String input = "3/8/2017";
		// Format of the date defined in the input String
		DateFormat df = new SimpleDateFormat("MM/dd/yyyy");
		// Desired format: 24 hour format: Change the pattern as per the need

		Date date = null;

		try {
			// Converting the input String to Date
			date = df.parse(input);
			// Convert Java date to Joda DateTime
			DateTime dateTime = new DateTime(date);
			// Convert Joda DateTime to UTC
			DateTime convertedDate = dateTime.toDateTime(DateTimeZone.UTC);

			logger.info("Converted date: " +
			convertedDate.toString());

		} catch (ParseException pe) {
			pe.printStackTrace();
		}
	}

	public static void testTime() throws ParseException {
		/*
		 * String myTime = "5:04 PM"; SimpleDateFormat df = new
		 * SimpleDateFormat("HH:mm aa"); Date d = df.parse(myTime); Calendar cal
		 * = Calendar.getInstance(); cal.setTime(d); cal.add(Calendar.MINUTE,
		 * 1); String newTime = df.format(cal.getTime());
		 * 
		 * logger.info(newTime);
		 */

		DateTimeFormatter formatter = DateTimeFormat.forPattern("h:mm a");
		LocalTime time = formatter.parseLocalTime("5:21 PM");
		time = time.plusMinutes(1);
		// logger.info(formatter.print(time));

	}

	public static void testRounding() throws ParseException {

		BigDecimal bd = new BigDecimal(717.8);
		bd = bd.setScale(0, BigDecimal.ROUND_HALF_UP);

		logger.info(bd);

	}

	public static void testSplitDateRange() throws ParseException {

		String dateRange = "3/8/2017 - 4/6/2017";

		String[] startTime = dateRange.split("-");
		
		logger.info(startTime);

	}

	public static void testRandomNumGenerator() throws ParseException {

		Random rand = new Random();
		logger.info(rand.nextInt());

	}

	@Test(priority = 1, enabled = true)
	public void testData() throws Exception {
		
		//logger.info(getUserDetailsOnProfilePageFromRestAPI());
		//logger.info(getTotalBillForAllOperationalServiceAccountsFromRestAPI());		

	}

}
