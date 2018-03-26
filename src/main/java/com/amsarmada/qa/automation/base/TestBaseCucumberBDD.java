package com.amsarmada.qa.automation.base;

import static io.restassured.RestAssured.given;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;
import org.json.JSONObject;

import cucumber.api.testng.AbstractTestNGCucumberTests;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;


public class TestBaseCucumberBDD extends AbstractTestNGCucumberTests {

    protected static String headerValue;
    static String clientId;
    static String hostCustomerId;
    static String userName;
    static String password;
    static String adminUserName;
    static String adminPassword;
    static String connection;
    static String grantType;
    static String scope;
    static String requestBody;

    static String environment;

	private static RequestSpecification request;
	
	static JSONObject jsonObj;
    static Response resp;

    static String baseURI;
    static String dbURL;
    static String dbUserName;
    static String dbPassword;
    static  String serviceAccountId;
	
	String utilityServiceAccountNumber;
	String serviceAccountName;
    
	String endDate;
    String startDate;
    SimpleDateFormat simpleDateFormat;
    DateTimeFormatter formatter;
    Calendar calendar;
 
    private static FileInputStream configFile;
	protected static final Logger logger = Logger.getLogger(TestBase.class.getName());
  
    String sqlResult;
    Connection dbConnection;
    Properties prop;
    String sqlQuery;
    ResultSet rs;
    PreparedStatement pstmt;
    Statement stmt;

    public TestBaseCucumberBDD() {
		prop = new Properties();
		try {
			FileInputStream configFile = new FileInputStream (System.getProperty("user.dir") + "/src/main/java/com/amsarmada/qa/automation/config/config.properties");
			prop.load(configFile);
			String log4jConfPath = System.getProperty("user.dir")+"/src/main/resources/log4j.properties";
			PropertyConfigurator.configure(log4jConfPath);
	
		} catch (FileNotFoundException e) {
	
			e.printStackTrace();
		}catch (IOException e) {
			e.printStackTrace();
		}
		
		// Read environment from property file
		environment = prop.getProperty("environment");		
		serviceAccountName = prop.getProperty("ServiceAccountName");

		// Read Authentication/Authorization setup details from property file
		if (environment.equalsIgnoreCase("Production")){
				clientId = prop.getProperty("prod_client_id");
				adminUserName = prop.getProperty("prod_admin_username");
				adminPassword = prop.getProperty("prod_admin_password");
				userName = prop.getProperty("prod_username");
				password = prop.getProperty("prod_password");
				connection = prop.getProperty("prod_connection");
				grantType = prop.getProperty("prod_grant_type");
				scope = prop.getProperty("prod_scope");
				baseURI = prop.getProperty("prod_baseURI");
				
				dbURL = prop.getProperty("prod_databaseURL");
				dbUserName = prop.getProperty("prod_DBUserName");
				dbPassword = prop.getProperty("prod_DBPassword");
		}	
		
		else if (environment.equalsIgnoreCase("QA")){
			
			clientId = prop.getProperty("qa_client_id");
			adminUserName = prop.getProperty("qa_admin_username");
			adminPassword = prop.getProperty("qa_admin_password");
			userName = prop.getProperty("qa_username");
			password = prop.getProperty("qa_password");
			connection = prop.getProperty("qa_connection");
			grantType = prop.getProperty("qa_grant_type");
			scope = prop.getProperty("qa_scope");
			baseURI = prop.getProperty("qa_baseURI");
			
			dbURL = prop.getProperty("qa_databaseURL");
			dbUserName = prop.getProperty("qa_DBUserName");
			dbPassword = prop.getProperty("qa_DBPassword");
	}
		
		else if (environment.equalsIgnoreCase("Staging")){
			clientId = prop.getProperty("stage_client_id");
			adminUserName = prop.getProperty("stage_admin_username");
			adminPassword = prop.getProperty("stage_admin_password");
			userName = prop.getProperty("stage_username");
			password = prop.getProperty("stage_password");
			connection = prop.getProperty("stage_connection");
			grantType = prop.getProperty("stage_grant_type");
			scope = prop.getProperty("stage_scope");
			baseURI = prop.getProperty("stage_baseURI");
			
			dbURL = prop.getProperty("stage_databaseURL");
			dbUserName = prop.getProperty("stage_DBUserName");
			dbPassword = prop.getProperty("stage_DBPassword");
	}
		
		else if (environment.equalsIgnoreCase("Dev")){
			clientId = prop.getProperty("dev_client_id");
			adminUserName = prop.getProperty("dev_username");
			adminPassword = prop.getProperty("dev_password");
			connection = prop.getProperty("dev_connection");
			grantType = prop.getProperty("dev_grant_type");
			scope = prop.getProperty("dev_scope");
			baseURI = prop.getProperty("dev_baseURI");
			
			dbURL = prop.getProperty("dev_databaseURL");
			dbUserName = prop.getProperty("dev_DBUserName");
			dbPassword = prop.getProperty("dev_DBPassword");
	}
		else if (environment.equalsIgnoreCase("Salesforce")){
			
			clientId = prop.getProperty("sf_client_id");
			adminUserName = prop.getProperty("sf_username");
			adminPassword = prop.getProperty("sf_password");
			connection = prop.getProperty("sf_connection");
			grantType = prop.getProperty("sf_grant_type");
			scope = prop.getProperty("sf_scope");
			baseURI = prop.getProperty("sf_baseURI");
			
			dbURL = prop.getProperty("sf_databaseURL");
			dbUserName = prop.getProperty("sf_DBUserName");
			dbPassword = prop.getProperty("sf_DBPassword");
	}
		else {
			
			System.out.println("*******Unknown Test Environment********"); 
		}

		// Get Start_Date = Current_date - 15 days as an example
		calendar = new GregorianCalendar();
		calendar.add(Calendar.DATE, -15);
		simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");	
		
		formatter = DateTimeFormat.forPattern("yyyy-MM-dd").withLocale(Locale.ROOT).withChronology(ISOChronology.getInstanceUTC());

		startDate = simpleDateFormat.format(calendar.getTime());
		
		startDate = formatter.parseDateTime(startDate).toString();		
		//System.out.println(startDate);

		// Get End_Date = 1 day ahead of start date
		calendar.add(Calendar.DATE, 1);
		endDate = simpleDateFormat.format(calendar.getTime());
		endDate = formatter.parseDateTime(endDate).toString();
		//System.out.println(endDate);
		
		
		formatter = DateTimeFormat.forPattern("yyyy-MM-dd HH:mm:ss+00").withLocale(Locale.ROOT).withChronology(ISOChronology.getInstanceUTC());

		
		dbConnection = null;

		try {
			// Connect to Postgress DB

			dbConnection = DriverManager.getConnection(dbURL, dbUserName, dbPassword);
			if (dbConnection == null) {
				
				System.out.println("Unable to connect to Database");
				
			} else {

				// Get service_account_id from service_account_name
				sqlQuery = "select service_account_id as service_account_id FROM service_account where service_account_name = ?";
				pstmt = dbConnection.prepareStatement(sqlQuery);
				
				pstmt.setString(1, prop.getProperty("ServiceAccountName"));
				rs = pstmt.executeQuery();
				
				while (rs.next()) {					
					serviceAccountId = rs.getString("service_account_id");
				}
							
				// Get utility_service_account_number from service_account_name
				sqlQuery = "select utility_service_account_number as utility_service_account_number FROM service_account where service_account_name = ?";
				
				pstmt = dbConnection.prepareStatement(sqlQuery);
				pstmt.setString(1, prop.getProperty("ServiceAccountName"));
				
				rs = pstmt.executeQuery();
				
				while (rs.next()) {					
					utilityServiceAccountNumber = rs.getString("utility_service_account_number");
				}

				// Get hostcustomerName, hostcustomerId, salesforcerecordId from service_account table
				sqlQuery = "select hc.host_customer_id as host_Customer_Id from host_customer hc join service_account sa on sa.host_customer_id = hc.host_customer_id where sa.service_account_name = ?";
				
				pstmt = dbConnection.prepareStatement(sqlQuery);
				pstmt.setString(1, prop.getProperty("ServiceAccountName"));
				
				rs = pstmt.executeQuery();

				while (rs.next()) {
					hostCustomerId = rs.getString("host_Customer_Id");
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

	}
	
	public String getBaseURI() {
		return baseURI;
	}
	
	public String getServiceAccountId() {
		return serviceAccountId;
	}
	
	public String getServiceAccountNumber() {
		return utilityServiceAccountNumber;
	}
	
	public String getHostCustomerId() {
		return hostCustomerId;
	}
	
	public String getStartDate() {
		return startDate;
	}
	
	public String getEndDate() {
		return endDate;
	}
	
	public static String getEnvironment() {
		
		return "Connected to "+connection.substring(4, connection.length())+" environment";
	}
	
	protected static String getAuthToken() {
		//logger.info("Connected to "+connection.substring(4, connection.length())+" environment");
		
		if (headerValue == null) {
					
			requestBody = "{\n" + "  \"client_id\":      \"" + clientId + "\",\n" + "  \"username\":      \""
					+ adminUserName + "\",\n" + "  \"password\":      \"" + adminPassword + "\",\n" + "  \"connection\":      \""
					+ connection + "\",\n" + "  \"grant_type\":      \"" + grantType + "\",\n" + "  \"scope\":     \""
					+ scope + "\"\n" + "}";
	
			resp = given().contentType("application/json").body(requestBody).when()
					.post("https://amsarmada.auth0.com/oauth/ro");
	
			jsonObj = new JSONObject(resp.asString());
	
			headerValue = jsonObj.getString("token_type") + " " + jsonObj.getString("access_token");
			//System.out.println(headerValue);
		}
		return headerValue;
	}

	protected static RequestSpecification getRequest(){
		
		if (request == null) {		
			request = given();
			request = request.contentType("application/json");
			//request = request.header("Authorization", authToken);
			request = request.header("Authorization", getAuthToken());
		}
		return request;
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
}
