package com.amsarmada.qa.automation.security.tests;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertTrue;


import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import java.util.Calendar;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.json.JSONArray;
import org.json.JSONObject;

import org.testng.annotations.AfterClass;

import org.testng.annotations.Test;

import com.amsarmada.qa.automation.util.TestUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import io.restassured.response.Response;

public class DataSecurityTester extends TestUtil {


		Statement stmt;
		String serviceAccountId;
		String utilityServiceAccountNumber;
		String totalRowsInServiceAccount;
		String endDate;
		String startDate;
		String cityName;
		String stateName;
		String gatewayId;
		String totalgatewayIds;
		String hostCustomerId;
		String organizationId;
		String organizationName;
		String balancingAuthorityId;
		String analysisId;
		String balancingAuthorityAbbreviation;
		String hostCustomerRunId;
		String portfolioId;
		String lseId;
		String lseCode;
		String lseName;
		String calendarId;
		String masterTariffId;
		String tariffId;
		String ppaId;
		String userId;

		SimpleDateFormat simpleDateFormat;
		Calendar calendar;
		Connection dbConnection;
		Properties prop;
		ResultSet rs;

		String sqlQuery;
		String sqlResult;
		Logger logger;
		String headerValue;
		String headerValueAdmin;
		String clientId;
		String userName;
		String password;
		String adminUserName;
		String adminPassword;
		String connection;
		String grantType;
		String scope;
		String marketType;
		String nodeType;
		String scheduleId;
		String dispatchEventId;
		String assetName;
		String intervalFileUploadId;
		String csvFileName;
		String expiredToken;

		String original_user_role_permission = "update user_role set permissions = '{\"canDispatch\": true, \"hostCustomerIds\": [], \"serviceAccountIds\": [], \"canAdministerUsers\": true, \"canUpdateTelemetry\": true, \"canAccessPresalesData\": true, \"canAccessAllHostCustomers\": true, \"canAccessAllServiceAccounts\": true}' where user_role_id in (select user_role_id from user_role_role where user_id in (select user_id from users where email = 'muralit@advmicrogrid.com'))";
		String user_role_permission;
		String request_body;

		String environment;
		

		private void clearCache() {

			givenContentTypeAndHeader().when()
					.post(baseURI + "/cache/clear").then().assertThat().statusCode(204);
			try {
				//Wait for cache to be removed
				Thread.sleep(5000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		}
		
		private void setOriginalPermission() {

			
			String request_body =  "{\n" +
					  
		  "\"name\":"+ "\"Murali Tulugu\""+"," +
		  "\"userId\":"+ "25"+"," +

			"\"email\":"+ "\"muralit@advmicrogrid.com\""+"," +
			"\"title\":"+ "\"Software Developer\""+"," +
			"\"permissions\":"+ "{" +
				"\"canAccessAllHostCustomers\":"+ "false"+"," +
				"\"hostCustomerIds\":"+ "[24,9,11,12]"+"," +
				"\"canAccessAllServiceAccounts\":"+ "true"+"," +
				"\"serviceAccountIds\":"+ "[144,130,149,135,139,44,142,143]"+"," +
				"\"canAdministerUsers\":"+ "true"+"," +			
				"\"canAccessPresalesData\":"+ "false"+"," +
				"\"canUpdateTelemetry\":"+ "false"+"," +
				"\"canDispatch\":"+ "false"+"," +
				"\"anonymized\":"+ "false"+
				 "\n}"+"," +
				"\"preferences\":"+ "{\n"+
				"\"defaultView\":"+ "\"/hostcustomer/144/overview\""+"," +

				
			"\"sendLoginAlerts\":"+ "true"+"," +
			"\"alterEmails\":"+ "[]"+"," +
			"\"notifications\":"+ "{\n"+
			
				"\"Utility\":"+ "true"+"," +
				"\"PeakDemand\":"+ "true"+"," +
				"\"RateChange\":"+ "true"+"," +
				"\"Maintenance\":"+ "true"+"," +
				"\"StatusChange\":"+ "true"+"," +
				"\"SystemOffline\":"+ "true"+"," +
				"\"WeeklySummary\":"+ "true"+"," +
				"\"AnySystemOffline\":"+ "true" +		
				"\n}"+
			"\n}"+"," +
			"\"groupName\":"+ "\"Irvine Company\""+"," +
			"\"hasRegistered\":"+ "true"+"," +
			"\"createdOn\":"+ "\"2017-02-28T17:54:05.619Z\""+"," +
			"\"active\":"+ "true"+
			"\n}";
			
			
			given().contentType("application/json").body(request_body).when().header("Authorization", headerValueAdmin)
					.put(baseURI + "users").then().assertThat().statusCode(204);


		}
		
		private void setNewPermission(String request_body) {
			
			givenContentTypeAndHeader().body(request_body).when()
					.put(baseURI + "/users").then().assertThat().statusCode(204);


		}

		private void executeSQLUpdate(String sqlQuery) {

			try {
				// Connect to Postgress DB
	 
				dbConnection = DriverManager.getConnection(dbURL, dbUserName, dbPassword);
				if (dbConnection != null) {

					stmt = dbConnection.createStatement();

					stmt.executeUpdate(sqlQuery);

					clearCache();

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

		public String executeSQLRead(String sqlQuery) {

			try {
				// Connect to Postgress DB

				dbConnection = DriverManager.getConnection(dbURL, dbUserName, dbPassword);
				if (dbConnection != null) {

					stmt = dbConnection.createStatement();

					rs = stmt.executeQuery(sqlQuery);

					while (rs.next()) {

						sqlResult = rs.getString(1);

					}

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

			return sqlResult;
		}

		@Test(priority = 1, enabled = false, groups = { "security" })
		public void testAuthenticationWithInvalidToken() {

			response = given().contentType("application/json").param("onlyOperational", "true").when()
					.header("Authorization", "invalidToken").get(baseURI + "serviceAccounts");

			assertTrue(response.asString().contains("Credentials are required to access this resource."));

		}

		/*
		 * @Test(priority = 2, enabled = false, groups = { "security" }) public void
		 * testAuthenticationWithExpiredToken() {
		 * 
		 * expiredToken = executeSQLRead(
		 * "select token from user_auth_token order by created_on asc limit 1");
		 * 
		 * response =
		 * given().contentType("application/json").param("onlyOperational",
		 * "true").when() .header("Authorization", expiredToken).get(baseURI +
		 * "serviceAccounts");
		 * 
		 * assertTrue(response.asString().contains(
		 * "Credentials are required to access this resource."));
		 * 
		 * }
		 */
		@Test(priority = 3, enabled = false, groups = { "security" })
		public void testAuthenticationWithValidToken() {

			// Update permissions to reset to original settings
			executeSQLUpdate(original_user_role_permission);
			response = given().contentType("application/json").param("onlyOperational", "true").when()
					.header("Authorization", headerValue).get(baseURI + "serviceAccounts");

			jsonArray = new JSONArray(response.asString());
			assertTrue(jsonArray.length() >= 3);
			assertTrue(response.asString().contains("20Pacifica"));
		}

		@Test(priority = 4, enabled = false, groups = { "security" })
		public void testAuthorizationbyDenyingAccessToAllServiceAccounts() throws ParseException, InterruptedException {

			
			request_body =  "{\n" +
					  
		  "\"name\":"+ "\"Murali Tulugu\""+"," +
		  "\"userId\":"+ "25"+"," +

			"\"email\":"+ "\"muralit@advmicrogrid.com\""+"," +
			"\"title\":"+ "\"Software Developer\""+"," +
			"\"permissions\":"+ "{" +
				"\"canAccessAllHostCustomers\":"+ "false"+"," +
				"\"hostCustomerIds\":"+ "[24,9,11,12]"+"," +
				"\"canAccessAllServiceAccounts\":"+ "false"+"," +
				"\"serviceAccountIds\":"+ "[]"+"," +
				"\"canAdministerUsers\":"+ "true"+"," +			
				"\"canAccessPresalesData\":"+ "false"+"," +
				"\"canUpdateTelemetry\":"+ "false"+"," +
				"\"canDispatch\":"+ "false"+"," +
				"\"anonymized\":"+ "false"+
				 "\n}"+"," +
				"\"preferences\":"+ "{\n"+
				"\"defaultView\":"+ "\"/hostcustomer/144/overview\""+"," +

				
			"\"sendLoginAlerts\":"+ "true"+"," +
			"\"alterEmails\":"+ "[]"+"," +
			"\"notifications\":"+ "{\n"+
			
				"\"Utility\":"+ "true"+"," +
				"\"PeakDemand\":"+ "true"+"," +
				"\"RateChange\":"+ "true"+"," +
				"\"Maintenance\":"+ "true"+"," +
				"\"StatusChange\":"+ "true"+"," +
				"\"SystemOffline\":"+ "true"+"," +
				"\"WeeklySummary\":"+ "true"+"," +
				"\"AnySystemOffline\":"+ "true" +		
				"\n}"+
			"\n}"+"," +
			"\"groupName\":"+ "\"Irvine Company\""+"," +
			"\"hasRegistered\":"+ "true"+"," +
			"\"createdOn\":"+ "\"2017-02-28T17:54:05.619Z\""+"," +
			"\"active\":"+ "true"+
			"\n}";
			
			setNewPermission(request_body);
			
			
			try{
				response = given().contentType("application/json").when().header("Authorization", headerValue)
						.get(baseURI + "serviceAccounts");
		
				jsonArray = new JSONArray(response.asString());
				
				System.out.println(response.asString());
				
				assertTrue(jsonArray.length() == 0);
			}catch(Exception e){
				e.printStackTrace();
			}finally{
				setOriginalPermission();
			}

		}

		@Test(priority = 5, enabled = false, groups = { "security" })
		public void testAuthorizationbyGrantingAccessToOneServiceAccount() throws ParseException {


			request_body =  "{\n" +
					  
		  "\"name\":"+ "\"Murali Tulugu\""+"," +
		  "\"userId\":"+ "25"+"," +

			"\"email\":"+ "\"muralit@advmicrogrid.com\""+"," +
			"\"title\":"+ "\"Software Developer\""+"," +
			"\"permissions\":"+ "{" +
				"\"canAccessAllHostCustomers\":"+ "false"+"," +
				"\"hostCustomerIds\":"+ "[24,9,11,12]"+"," +
				"\"canAccessAllServiceAccounts\":"+ "false"+"," +
				"\"serviceAccountIds\":"+ "[144]"+"," +
				"\"canAdministerUsers\":"+ "true"+"," +			
				"\"canAccessPresalesData\":"+ "false"+"," +
				"\"canUpdateTelemetry\":"+ "false"+"," +
				"\"canDispatch\":"+ "false"+"," +
				"\"anonymized\":"+ "false"+
				 "\n}"+"," +
				"\"preferences\":"+ "{\n"+
				"\"defaultView\":"+ "\"/hostcustomer/144/overview\""+"," +

				
			"\"sendLoginAlerts\":"+ "true"+"," +
			"\"alterEmails\":"+ "[]"+"," +
			"\"notifications\":"+ "{\n"+
			
				"\"Utility\":"+ "true"+"," +
				"\"PeakDemand\":"+ "true"+"," +
				"\"RateChange\":"+ "true"+"," +
				"\"Maintenance\":"+ "true"+"," +
				"\"StatusChange\":"+ "true"+"," +
				"\"SystemOffline\":"+ "true"+"," +
				"\"WeeklySummary\":"+ "true"+"," +
				"\"AnySystemOffline\":"+ "true" +		
				"\n}"+
			"\n}"+"," +
			"\"groupName\":"+ "\"Irvine Company\""+"," +
			"\"hasRegistered\":"+ "true"+"," +
			"\"createdOn\":"+ "\"2017-02-28T17:54:05.619Z\""+"," +
			"\"active\":"+ "true"+
			"\n}";
			
			setNewPermission(request_body);
			
			try{
			
				response = given().contentType("application/json").when().header("Authorization", headerValue)
						.get(baseURI + "serviceAccounts");
		
				jsonArray = new JSONArray(response.asString());
				assertTrue(jsonArray.length() == 1);

			}catch(Exception e){
				
				e.printStackTrace();
				
			}finally{
				setOriginalPermission();
			}
			
			
		}

		@Test(priority = 6, enabled = false, groups = { "security" })
		public void testAuthorizationbyGrantingAccessToTwoServiceAccounts() throws ParseException {


			request_body =  "{\n" +
					  
		  "\"name\":"+ "\"Murali Tulugu\""+"," +
		  "\"userId\":"+ "25"+"," +

			"\"email\":"+ "\"muralit@advmicrogrid.com\""+"," +
			"\"title\":"+ "\"Software Developer\""+"," +
			"\"permissions\":"+ "{" +
				"\"canAccessAllHostCustomers\":"+ "false"+"," +
				"\"hostCustomerIds\":"+ "[24,9,11,12]"+"," +
				"\"canAccessAllServiceAccounts\":"+ "false"+"," +
				"\"serviceAccountIds\":"+ "[144,44]"+"," +
				"\"canAdministerUsers\":"+ "true"+"," +			
				"\"canAccessPresalesData\":"+ "false"+"," +
				"\"canUpdateTelemetry\":"+ "false"+"," +
				"\"canDispatch\":"+ "false"+"," +
				"\"anonymized\":"+ "false"+
				 "\n}"+"," +
				"\"preferences\":"+ "{\n"+
				"\"defaultView\":"+ "\"/hostcustomer/144/overview\""+"," +

				
			"\"sendLoginAlerts\":"+ "true"+"," +
			"\"alterEmails\":"+ "[]"+"," +
			"\"notifications\":"+ "{\n"+
			
				"\"Utility\":"+ "true"+"," +
				"\"PeakDemand\":"+ "true"+"," +
				"\"RateChange\":"+ "true"+"," +
				"\"Maintenance\":"+ "true"+"," +
				"\"StatusChange\":"+ "true"+"," +
				"\"SystemOffline\":"+ "true"+"," +
				"\"WeeklySummary\":"+ "true"+"," +
				"\"AnySystemOffline\":"+ "true" +		
				"\n}"+
			"\n}"+"," +
			"\"groupName\":"+ "\"Irvine Company\""+"," +
			"\"hasRegistered\":"+ "true"+"," +
			"\"createdOn\":"+ "\"2017-02-28T17:54:05.619Z\""+"," +
			"\"active\":"+ "true"+
			"\n}";
			
			setNewPermission(request_body);
			
			try{
				response = given().contentType("application/json").when().header("Authorization", headerValue)
						.get(baseURI + "serviceAccounts");
		
				jsonArray = new JSONArray(response.asString());
				assertTrue(jsonArray.length() == 2);
			}catch(Exception e){
				e.printStackTrace();
			}finally{
				setOriginalPermission();
			}	

			
		}

		@Test(priority = 7, enabled = false, groups = { "security" })
		public void testAuthenticationByGrantingAccessToAllServiceAccounts() throws ParseException {



			request_body =  "{\n" +
					  
		  "\"name\":"+ "\"Murali Tulugu\""+"," +
		  "\"userId\":"+ "25"+"," +

			"\"email\":"+ "\"muralit@advmicrogrid.com\""+"," +
			"\"title\":"+ "\"Software Developer\""+"," +
			"\"permissions\":"+ "{" +
				"\"canAccessAllHostCustomers\":"+ "false"+"," +
				"\"hostCustomerIds\":"+ "[24,9,11,12]"+"," +
				"\"canAccessAllServiceAccounts\":"+ "true"+"," +
				"\"serviceAccountIds\":"+ "[]"+"," +
				"\"canAdministerUsers\":"+ "true"+"," +			
				"\"canAccessPresalesData\":"+ "false"+"," +
				"\"canUpdateTelemetry\":"+ "false"+"," +
				"\"canDispatch\":"+ "false"+"," +
				"\"anonymized\":"+ "false"+
				 "\n}"+"," +
				"\"preferences\":"+ "{\n"+
				"\"defaultView\":"+ "\"/hostcustomer/144/overview\""+"," +

				
			"\"sendLoginAlerts\":"+ "true"+"," +
			"\"alterEmails\":"+ "[]"+"," +
			"\"notifications\":"+ "{\n"+
			
				"\"Utility\":"+ "true"+"," +
				"\"PeakDemand\":"+ "true"+"," +
				"\"RateChange\":"+ "true"+"," +
				"\"Maintenance\":"+ "true"+"," +
				"\"StatusChange\":"+ "true"+"," +
				"\"SystemOffline\":"+ "true"+"," +
				"\"WeeklySummary\":"+ "true"+"," +
				"\"AnySystemOffline\":"+ "true" +		
				"\n}"+
			"\n}"+"," +
			"\"groupName\":"+ "\"Irvine Company\""+"," +
			"\"hasRegistered\":"+ "true"+"," +
			"\"createdOn\":"+ "\"2017-02-28T17:54:05.619Z\""+"," +
			"\"active\":"+ "true"+
			"\n}";
			
			setNewPermission(request_body);
			
			try{
				response = given().contentType("application/json").when().header("Authorization", headerValue)
						.get(baseURI + "serviceAccounts");
		
				jsonArray = new JSONArray(response.asString());
				assertTrue(jsonArray.length() >= 200);
			}catch(Exception e){
				e.printStackTrace();
			}finally{
				setOriginalPermission();
			}
			
		}

		@Test(priority = 8, enabled = false, groups = { "security" })
		public void testAuthorizationbyDenyingAccessToAllHostCustomers() throws ParseException {

			String request_body =  "{\n" +
					  
		  "\"name\":"+ "\"Murali Tulugu\""+"," +
		  "\"userId\":"+ "25"+"," +

			"\"email\":"+ "\"muralit@advmicrogrid.com\""+"," +
			"\"title\":"+ "\"Software Developer\""+"," +
			"\"permissions\":"+ "{" +
				"\"canAccessAllHostCustomers\":"+ "false"+"," +
				"\"hostCustomerIds\":"+ "[]"+"," +
				"\"canAccessAllServiceAccounts\":"+ "false"+"," +
				"\"serviceAccountIds\":"+ "[144,130,149,135,139,44,142,143]"+"," +
				"\"canAdministerUsers\":"+ "true"+"," +			
				"\"canAccessPresalesData\":"+ "false"+"," +
				"\"canUpdateTelemetry\":"+ "false"+"," +
				"\"canDispatch\":"+ "false"+"," +
				"\"anonymized\":"+ "false"+
				 "\n}"+"," +
				"\"preferences\":"+ "{\n"+
				"\"defaultView\":"+ "\"/hostcustomer/144/overview\""+"," +

				
			"\"sendLoginAlerts\":"+ "true"+"," +
			"\"alterEmails\":"+ "[]"+"," +
			"\"notifications\":"+ "{\n"+
			
				"\"Utility\":"+ "true"+"," +
				"\"PeakDemand\":"+ "true"+"," +
				"\"RateChange\":"+ "true"+"," +
				"\"Maintenance\":"+ "true"+"," +
				"\"StatusChange\":"+ "true"+"," +
				"\"SystemOffline\":"+ "true"+"," +
				"\"WeeklySummary\":"+ "true"+"," +
				"\"AnySystemOffline\":"+ "true" +		
				"\n}"+
			"\n}"+"," +
			"\"groupName\":"+ "\"Irvine Company\""+"," +
			"\"hasRegistered\":"+ "true"+"," +
			"\"createdOn\":"+ "\"2017-02-28T17:54:05.619Z\""+"," +
			"\"active\":"+ "true"+
			"\n}";
			
			setNewPermission(request_body);

			try{
				response = given().contentType("application/json").when().header("Authorization", headerValue)
						.get(baseURI + "hostCustomers");
		
				jsonArray = new JSONArray(response.asString());
				
				System.out.println(response.asString());
				
		
				assertTrue(jsonArray.length() == 0);
			}catch(Exception e){
				e.printStackTrace();
			}finally{
				setOriginalPermission();

			}
		}

		@Test(priority = 9, enabled = false, groups = { "security" })
		public void testAuthorizationbyGrantingAccessToOneHostCustomer() throws ParseException {

			String request_body =  "{\n" +
					  
		  "\"name\":"+ "\"Murali Tulugu\""+"," +
		  "\"userId\":"+ "25"+"," +

			"\"email\":"+ "\"muralit@advmicrogrid.com\""+"," +
			"\"title\":"+ "\"Software Developer\""+"," +
			"\"permissions\":"+ "{" +
				"\"canAccessAllHostCustomers\":"+ "false"+"," +
				"\"hostCustomerIds\":"+ "[24]"+"," +
				"\"canAccessAllServiceAccounts\":"+ "true"+"," +
				"\"serviceAccountIds\":"+ "[144,130,149,135,139,44,142,143]"+"," +
				"\"canAdministerUsers\":"+ "true"+"," +			
				"\"canAccessPresalesData\":"+ "false"+"," +
				"\"canUpdateTelemetry\":"+ "false"+"," +
				"\"canDispatch\":"+ "false"+"," +
				"\"anonymized\":"+ "false"+
				 "\n}"+"," +
				"\"preferences\":"+ "{\n"+
				"\"defaultView\":"+ "\"/hostcustomer/144/overview\""+"," +

				
			"\"sendLoginAlerts\":"+ "true"+"," +
			"\"alterEmails\":"+ "[]"+"," +
			"\"notifications\":"+ "{\n"+
			
				"\"Utility\":"+ "true"+"," +
				"\"PeakDemand\":"+ "true"+"," +
				"\"RateChange\":"+ "true"+"," +
				"\"Maintenance\":"+ "true"+"," +
				"\"StatusChange\":"+ "true"+"," +
				"\"SystemOffline\":"+ "true"+"," +
				"\"WeeklySummary\":"+ "true"+"," +
				"\"AnySystemOffline\":"+ "true" +		
				"\n}"+
			"\n}"+"," +
			"\"groupName\":"+ "\"Irvine Company\""+"," +
			"\"hasRegistered\":"+ "true"+"," +
			"\"createdOn\":"+ "\"2017-02-28T17:54:05.619Z\""+"," +
			"\"active\":"+ "true"+
			"\n}";
			
			setNewPermission(request_body);

			try{
				response = given().contentType("application/json").when().header("Authorization", headerValue)
						.get(baseURI + "hostCustomers");
		
				jsonArray = new JSONArray(response.asString());
							
		
				assertTrue(jsonArray.length() == 1);
			}catch(Exception e){
				e.printStackTrace();
			}finally{
				setOriginalPermission();

			}
			

		}

		@Test(priority = 10, enabled = false, groups = { "security" })
		public void testAuthorizationbyGrantingAccessToTwoHostCustomers() throws ParseException {

			String request_body =  "{\n" +
					  
		  "\"name\":"+ "\"Murali Tulugu\""+"," +
		  "\"userId\":"+ "25"+"," +

			"\"email\":"+ "\"muralit@advmicrogrid.com\""+"," +
			"\"title\":"+ "\"Software Developer\""+"," +
			"\"permissions\":"+ "{" +
				"\"canAccessAllHostCustomers\":"+ "false"+"," +
				"\"hostCustomerIds\":"+ "[24,11]"+"," +
				"\"canAccessAllServiceAccounts\":"+ "true"+"," +
				"\"serviceAccountIds\":"+ "[144,130,149,135,139,44,142,143]"+"," +
				"\"canAdministerUsers\":"+ "true"+"," +			
				"\"canAccessPresalesData\":"+ "false"+"," +
				"\"canUpdateTelemetry\":"+ "false"+"," +
				"\"canDispatch\":"+ "false"+"," +
				"\"anonymized\":"+ "false"+
				 "\n}"+"," +
				"\"preferences\":"+ "{\n"+
				"\"defaultView\":"+ "\"/hostcustomer/144/overview\""+"," +

				
			"\"sendLoginAlerts\":"+ "true"+"," +
			"\"alterEmails\":"+ "[]"+"," +
			"\"notifications\":"+ "{\n"+
			
				"\"Utility\":"+ "true"+"," +
				"\"PeakDemand\":"+ "true"+"," +
				"\"RateChange\":"+ "true"+"," +
				"\"Maintenance\":"+ "true"+"," +
				"\"StatusChange\":"+ "true"+"," +
				"\"SystemOffline\":"+ "true"+"," +
				"\"WeeklySummary\":"+ "true"+"," +
				"\"AnySystemOffline\":"+ "true" +		
				"\n}"+
			"\n}"+"," +
			"\"groupName\":"+ "\"Irvine Company\""+"," +
			"\"hasRegistered\":"+ "true"+"," +
			"\"createdOn\":"+ "\"2017-02-28T17:54:05.619Z\""+"," +
			"\"active\":"+ "true"+
			"\n}";
			
			setNewPermission(request_body);

			try{
				response = given().contentType("application/json").when().header("Authorization", headerValue)
						.get(baseURI + "hostCustomers");
		
				jsonArray = new JSONArray(response.asString());
				
				
		
				assertTrue(jsonArray.length() == 2);
			}catch(Exception e){
				e.printStackTrace();
			}finally{
				setOriginalPermission();

			}
			

			

		}

		@Test(priority = 11, enabled = false, groups = { "security" })
		public void testAuthenticationByGrantingAccessToAllHostCustomers() throws ParseException {

			String request_body =  "{\n" +
					  
		  "\"name\":"+ "\"Murali Tulugu\""+"," +
		  "\"userId\":"+ "25"+"," +

			"\"email\":"+ "\"muralit@advmicrogrid.com\""+"," +
			"\"title\":"+ "\"Software Developer\""+"," +
			"\"permissions\":"+ "{" +
				"\"canAccessAllHostCustomers\":"+ "true"+"," +
				"\"hostCustomerIds\":"+ "[]"+"," +
				"\"canAccessAllServiceAccounts\":"+ "true"+"," +
				"\"serviceAccountIds\":"+ "[144,130,149,135,139,44,142,143]"+"," +
				"\"canAdministerUsers\":"+ "true"+"," +			
				"\"canAccessPresalesData\":"+ "false"+"," +
				"\"canUpdateTelemetry\":"+ "false"+"," +
				"\"canDispatch\":"+ "false"+"," +
				"\"anonymized\":"+ "false"+
				 "\n}"+"," +
				"\"preferences\":"+ "{\n"+
				"\"defaultView\":"+ "\"/hostcustomer/144/overview\""+"," +

				
			"\"sendLoginAlerts\":"+ "true"+"," +
			"\"alterEmails\":"+ "[]"+"," +
			"\"notifications\":"+ "{\n"+
			
				"\"Utility\":"+ "true"+"," +
				"\"PeakDemand\":"+ "true"+"," +
				"\"RateChange\":"+ "true"+"," +
				"\"Maintenance\":"+ "true"+"," +
				"\"StatusChange\":"+ "true"+"," +
				"\"SystemOffline\":"+ "true"+"," +
				"\"WeeklySummary\":"+ "true"+"," +
				"\"AnySystemOffline\":"+ "true" +		
				"\n}"+
			"\n}"+"," +
			"\"groupName\":"+ "\"Irvine Company\""+"," +
			"\"hasRegistered\":"+ "true"+"," +
			"\"createdOn\":"+ "\"2017-02-28T17:54:05.619Z\""+"," +
			"\"active\":"+ "true"+
			"\n}";
			
			setNewPermission(request_body);

			try{
				response = given().contentType("application/json").when().header("Authorization", headerValue)
						.get(baseURI + "hostCustomers");
		
				jsonArray = new JSONArray(response.asString());
				
				System.out.println(response.asString());
				
		
				assertTrue(jsonArray.length() > 100);
			}catch(Exception e){
				e.printStackTrace();
			}finally{
				setOriginalPermission();

			}

		}

		@Test(priority = 12, enabled = true, groups = { "security" })
		public void testAuthorizationbyDenyingAccessToUpdatingTelemetry() throws ParseException {

			// Get serviceAccountId from service_account_name
			sqlQuery = "select service_account_id FROM service_account where service_account_name = '"
					+ prop.getProperty("ServiceAccountName") + "'";
			serviceAccountId = executeSQLRead(sqlQuery);

			// Get gatewayId from service_account_name
			sqlQuery = "select gateway_id FROM gateway where service_account_id = " + serviceAccountId;
			gatewayId = executeSQLRead(sqlQuery);



			String request_body =  "{\n" +
					  
		  "\"name\":"+ "\"Murali-yAp\""+"," +
		  "\"userId\":"+ "3"+"," +

			"\"email\":"+ "\"muralit@advmicrogrid.com\""+"," +
			"\"title\":"+ "\"SD\""+"," +
			"\"permissions\":"+ "{" +
				"\"canAccessAllHostCustomers\":"+ "true"+"," +
				"\"hostCustomerIds\":"+ "[]"+"," +
				"\"canAccessAllServiceAccounts\":"+ "true"+"," +
				"\"serviceAccountIds\":"+ "[]"+"," +
				"\"canAdministerUsers\":"+ "true"+"," +			
				"\"canAccessPresalesData\":"+ "true"+"," +
				"\"canUpdateTelemetry\":"+ "true"+"," +
				"\"canDispatch\":"+ "true"+"," +
				"\"anonymized\":"+ "false"+
				 "\n}"+"," +
				"\"preferences\":"+ "{\n"+
				"\"defaultView\":"+ "\"/hostcustomer/250/overview\""+"," +

				
			"\"sendLoginAlerts\":"+ "true"+"," +
			"\"alterEmails\":"+ "[]"+"," +
			"\"notifications\":"+ "{\n"+
			
				"\"Utility\":"+ "true"+"," +
				"\"PeakDemand\":"+ "true"+"," +
				"\"RateChange\":"+ "true"+"," +
				"\"Maintenance\":"+ "true"+"," +
				"\"StatusChange\":"+ "true"+"," +
				"\"SystemOffline\":"+ "true"+"," +
				"\"WeeklySummary\":"+ "true"+"," +
				"\"AnySystemOffline\":"+ "true" +		
				"\n}"+
			"\n}"+"," +
			"\"groupName\":"+ "\"AMS\""+"," +
			"\"hasRegistered\":"+ "false"+"," +
			"\"createdOn\":"+ "\"2016-06-07T22:31:05.571Z\""+"," +
			"\"active\":"+ "true"+
			"\n}";
			setNewPermission(request_body);
			
			
			
			// Get Latest Telemetry
			response = given().contentType("application/json").param("startTime", startDate).when()
					.header("Authorization", headerValue).get(baseURI + "telemetries/" + gatewayId + "/latest");

			// Pass the output from above as input to below endpoint
			request_body = response.asString();
			
			try{

				response = given().contentType("application/json").body(request_body).when().header("Authorization", headerValue)
						.post(baseURI + "telemetries/" + gatewayId);
		
				System.out.println(response.asString());
				
				assertTrue(response.asString().contains("Unauthorized"));
			}catch (Exception e){
				e.printStackTrace();
			}finally{
				//setOriginalPermission();
			}
		}

		@Test(priority = 13, enabled = false, groups = { "security" })
		public void testAuthorizationbyGrantingAccessToUpdatingTelemetry() throws JsonProcessingException, IOException {

			// Get hostCustomer_id from service_account_name
			sqlQuery = "select service_account_id FROM service_account where service_account_name = '"
					+ prop.getProperty("ServiceAccountName") + "'";
			serviceAccountId = executeSQLRead(sqlQuery);

			// Get gatewayId from service_account_name
			sqlQuery = "select gateway_id FROM gateway where service_account_id = " + serviceAccountId;
			gatewayId = executeSQLRead(sqlQuery);

			// Get Latest Telemetry
			response = given().contentType("application/json").param("startTime", startDate).when()
					.header("Authorization", headerValue).get(baseURI + "telemetries/" + serviceAccountId + "/latest");

			// Pass the output from above as input to below endpoint by slightly
			// changing the measurement time
			String request_body = response.asString();
			String newMeasurementTime = new DateTime(DateTimeZone.UTC).toString();

			ObjectMapper objectMapper = new ObjectMapper();
			JsonNode node = objectMapper.readTree(request_body);
			ObjectNode objectNode = (ObjectNode) node;
			objectNode.put("measurementTime", newMeasurementTime);
			request_body = objectMapper.writeValueAsString(objectNode);

			given().contentType("application/json").body(request_body).when().header("Authorization", headerValue)
					.post(baseURI + "telemetries/" + gatewayId).then().assertThat().statusCode(201);

			// Update permissions to reset to original settings
			executeSQLUpdate(original_user_role_permission);
		}

		@Test(priority = 14, enabled = false, groups = { "security" })
		public void testAuthorizationbyGrantingAccessToPreSalesRunData() throws ParseException {
			// canAccessPresalesData is applicable to both Analysis and Portfolio
			// endpoints

			// Update permissions set canAccessAllServiceAccounts = false
			sqlQuery = "update user_role set permissions = '{\"canDispatch\": true, \"hostCustomerIds\": [], \"serviceAccountIds\": [], \"canAdministerUsers\": true, \"canUpdateTelemetry\": true, \"canAccessPresalesData\": true, \"canAccessAllHostCustomers\": true, \"canAccessAllServiceAccounts\": true}' where user_role_id in (select user_role_id from user_role_role where user_id in (select user_id from users where email = 'muralit@advmicrogrid.com'))";
			executeSQLUpdate(sqlQuery);
			response = given().contentType("application/json").when().header("Authorization", headerValue)
					.get(baseURI + "analyses");

			jsonArray = new JSONArray(response.asString());

			// Update permissions to reset to original settings
			executeSQLUpdate(original_user_role_permission);
			assertTrue(jsonArray.length() > 1);

		}

		@Test(priority = 15, enabled = false, groups = { "security" })
		public void testAuthorizationbyGrantingAccessToPreSalesRunDataUsingPortfolioAPI() throws ParseException {
			// canAccessPresalesData is applicable to both Analysis and Portfolio
			// endpoints

			// Get service_account_id from service_account_name
			sqlQuery = "select distinct p.portfolio_id from analysis a join portfolio p on p.analysis_id = a.analysis_id join optimization o on o.portfolio_id = p.portfolio_id join bill b on  b.optimization_id = o.optimization_id join service_account sa on sa.service_account_id = b.service_account_id where service_account_name = '"
					+ prop.getProperty("ServiceAccountName") + "' order by p.portfolio_id desc limit 1";
			portfolioId = executeSQLRead(sqlQuery);

			// Update permissions set canAccessAllServiceAccounts = false
			executeSQLUpdate(original_user_role_permission);
			response = given().contentType("application/json").when().header("Authorization", headerValue)
					.get(baseURI + "portfolios/" + portfolioId);

			jsonObject = new JSONObject(response.asString());
			assertTrue(jsonObject.length() > 0);
		}

		@Test(priority = 16, enabled = false, groups = { "security" })
		public void testAuthorizationbyDenyingAccessToPreSalesRunDataUsingAnalysesAPI() throws ParseException {
			// canAccessPresalesData is applicable to both Analysis and Portfolio
			// endpoints

			// Update permissions set canAccessPresalesData = false
			sqlQuery = "update user_role set permissions = '{\"canDispatch\": true, \"hostCustomerIds\": [], \"serviceAccountIds\": [], \"canAdministerUsers\": true, \"canUpdateTelemetry\": true, \"canAccessPresalesData\": false, \"canAccessAllHostCustomers\": true, \"canAccessAllServiceAccounts\": true}' where user_role_id in (select user_role_id from user_role_role where user_id in (select user_id from users where email = 'muralit@advmicrogrid.com'))";
			executeSQLUpdate(sqlQuery);
			response = given().contentType("application/json").when().header("Authorization", headerValue)
					.get(baseURI + "analyses");

			// Update permissions to reset to original settings
			executeSQLUpdate(original_user_role_permission);
			assertTrue(response.asString().contains("Unauthorized"));

		}

		@Test(priority = 17, enabled = false, groups = { "security" })
		public void testAuthorizationbyDenyingAccessToPreSalesRunDataUsingPortfolioAPI() throws ParseException {
			// canAccessPresalesData is applicable to both Analysis and Portfolio
			// endpoints

			// Get service_account_id from service_account_name
			sqlQuery = "select distinct p.portfolio_id from analysis a join portfolio p on p.analysis_id = a.analysis_id join optimization o on o.portfolio_id = p.portfolio_id join bill b on  b.optimization_id = o.optimization_id join service_account sa on sa.service_account_id = b.service_account_id where service_account_name = '"
					+ prop.getProperty("ServiceAccountName") + "' order by p.portfolio_id desc limit 1";
			portfolioId = executeSQLRead(sqlQuery);

			// Update permissions set canAccessAllServiceAccounts = false
			sqlQuery = "update user_role set permissions = '{\"canDispatch\": true, \"hostCustomerIds\": [], \"serviceAccountIds\": [], \"canAdministerUsers\": true, \"canUpdateTelemetry\": true, \"canAccessPresalesData\": false, \"canAccessAllHostCustomers\": true, \"canAccessAllServiceAccounts\": true}' where user_role_id in (select user_role_id from user_role_role where user_id in (select user_id from users where email = 'muralit@advmicrogrid.com'))";
			executeSQLUpdate(sqlQuery);
			response = given().contentType("application/json").when().header("Authorization", headerValue)
					.get(baseURI + "portfolios/" + portfolioId);

			// Update permissions to reset to original settings
			executeSQLUpdate(original_user_role_permission);
			assertTrue(response.asString().contains("Unauthorized"));

		}

		@Test(priority = 18, enabled = false, groups = { "security" })
		public void testAuthorizationbyDenyingAccessToUserAdministration() throws ParseException {
			// This TestCase is applicable to both Analysis and Portfolio endpoints

			// Update permissions set canAccessAllServiceAccounts = false
			sqlQuery = "update user_role set permissions = '{\"canDispatch\": true, \"hostCustomerIds\": [], \"serviceAccountIds\": [], \"canAdministerUsers\": false, \"canUpdateTelemetry\": true, \"canAccessPresalesData\": true, \"canAccessAllHostCustomers\": true, \"canAccessAllServiceAccounts\": true}' where user_role_id in (select user_role_id from user_role_role where user_id in (select user_id from users where email = 'muralit@advmicrogrid.com'))";
			executeSQLUpdate(sqlQuery);

			given().contentType("application/json").when().header("Authorization", headerValue).get(baseURI + "users")
					.then().assertThat().statusCode(401);

			// Update permissions to reset to original settings
			executeSQLUpdate(original_user_role_permission);

		}

		@Test(priority = 19, enabled = false, groups = { "security" })
		public void testAuthorizationbyGrantingAccessToToForcedDispatchEvent() throws ParseException {
			// This TestCase is applicable to both Analysis and Portfolio endpoints

			// Update permissions set canAccessAllServiceAccounts = true
			sqlQuery = "update user_role set permissions = '{\"canDispatch\": true, \"hostCustomerIds\": [], \"serviceAccountIds\": [], \"canAdministerUsers\": true, \"canUpdateTelemetry\": true, \"canAccessPresalesData\": true, \"canAccessAllHostCustomers\": true, \"canAccessAllServiceAccounts\": true}' where user_role_id in (select user_role_id from user_role_role where user_id in (select user_id from users where email = 'muralit@advmicrogrid.com'))";
			executeSQLUpdate(sqlQuery);
			given().contentType("application/json").param("power", "500").when().header("Authorization", headerValue)
					.post(baseURI + "forceddispatch/" + serviceAccountId + "/start").then().assertThat().statusCode(204);

			// Update permissions to reset to original settings
			executeSQLUpdate(original_user_role_permission);

		}

		@Test(priority = 20, enabled = false, groups = { "security" })
		public void testAuthorizationbyDenyingAccessToForcedDispatchEvent() throws ParseException {

			// Get service_account_id for 20Pacifica
			sqlQuery = "select service_account_id FROM service_account where service_account_name = '"
					+ prop.getProperty("ServiceAccountName") + "'";
			serviceAccountId = executeSQLRead(sqlQuery);

			// Update permissions set canAccessAllServiceAccounts = false
			sqlQuery = "update user_role set permissions = '{\"canDispatch\": false, \"hostCustomerIds\": [], \"serviceAccountIds\": [], \"canAdministerUsers\": true, \"canUpdateTelemetry\": true, \"canAccessPresalesData\": true, \"canAccessAllHostCustomers\": true, \"canAccessAllServiceAccounts\": true}' where user_role_id in (select user_role_id from user_role_role where user_id in (select user_id from users where email = 'muralit@advmicrogrid.com'))";
			executeSQLUpdate(sqlQuery);
			given().contentType("application/json").param("power", "500").when().header("Authorization", headerValue)
					.post(baseURI + "forceddispatch/" + serviceAccountId + "/start").then().assertThat().statusCode(401);

			// Update permissions to reset to original settings
			executeSQLUpdate(original_user_role_permission);

		}

		@AfterClass(alwaysRun = true)
		public void tearDown() throws IOException {
			// write clean up code
			// Update permissions to reset to original settings
			//setOriginalPermission();
		}

	}
