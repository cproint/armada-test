package com.amsarmada.qa.automation.util;

import static io.restassured.RestAssured.given;

import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.io.FileUtils;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;
import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.amsarmada.qa.automation.base.TestBase;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
/**
 * @author mtulugu
 *
 */
public class TestUtil extends TestBase {
	
    public static String endDate;
    public static String startDate;
    public static SimpleDateFormat simpleDateFormat;
    public static DateTimeFormatter formatter;
    public static Calendar calendar;
    private static String serviceAccountId;
    private static String hostCustomerId;
    private static String headerValue;
    private static String requestBody;
    protected static RequestSpecification request;
    protected static JSONObject jsonObject;
    protected static JSONArray jsonArray;
    protected static Response response;
    private static String utilityServiceAccountNumber;
	private static String balancingAuthorityId;

    public static String sqlResult;
    public static Connection dbConnection;
    public static String sqlQuery;
    public static ResultSet rs;
    public static PreparedStatement pstmt;
    public static Statement stmt;
	private static String balancingAuthorityAbbreviation;
	private static String salesforceRecordIdForServiceAccountId;
	private static String quickbaseRecordIdForServiceAccountId;
	private static String gatewayId;
	private static String organizationId;
	private static String dispatchEventId;
	private static String userId;
	private static String lseId;
	private static String tariffId;
	private static String masterTariffId;
	private static String substationId;
	private static String sublapId;
	private static String sublapName;
	private static String substationName;
	private static String substationBlock;
	private static String solarIntervalLocationId;
	private static String latitude;
	private static String longitude;
	private static String scheduleId;
	private static String genabilityKeyName;
	private static String portfolioId;
	private static String powerPurchaseAgreementId;
	private static String organizationName;
	private static String oSalesforceRecordId;
	private static String oQuickbaseRecordId;
	private static String optimizationId;
	private static String customerContractId;
	private static String utilityBillId;
	private static String genabilityLookupId;
	private static String genabilityLookupKeyName;
	private static String marketType;
	private static String nodeType;
	private static String lseName;
	private static String lseCode;
	private static String gatewayToken;
	private static String hostCustomerName;
	private static String hostCustomerSalesforceId;
	private static String hostCustomerQuickbaseId;
	private static String customerContractName;
	private static String customerContractSalesforceRecordId;
	private static String utilityContractName;
	private static String utilityContractSalesforceRecordId;
	private static String utilityContractId;
	private static String genabilityCalendarId;
	private static String genabilityCalendarName;
	private static String genabilityCalendarType;  
	private static String assetName;
	private static String aggregationResourceId;
	
	protected static ArrayList<String> listOfServiceAccountsFromUtilityAPI;
	protected static ArrayList<String> listOfServiceAccountIdsThatExistBothInUtilityAPIAndDB;
	protected static ArrayList<String> listOfUtilityServiceAccountNumbersThatExistBothInUtilityAPIAndDB;
	protected static ArrayList<String> listOfServiceAccountsThatExistBothInUtilityAPIAndDBWithCityInChinoORIrvine;
	protected static ArrayList<String> listOfOperationalServiceAccountIDsFromDB;
	protected static ArrayList<String> listOfBalancingAuthorityIDsFromDB;
	protected static ArrayList<String> listOfServiceAccountIDsForServiceAccountNumbersFromCSVFileToGetIntervalData;
	protected static ArrayList<String> listOfServiceAccountIDsForServiceAccountNumbersFromCSVFileToGetBillingData;
	protected static Date latestGenabilityCalendarEventStartDate;
	protected static String operationalServiceAccountId;

	WebElement element;

	// Start - These are Selenium UI based utility methods
	public void switchToFrame(String frameName){
		driver.switchTo().frame(frameName);
	}

	public static void takeScreenshotAtEndOfTest() throws IOException {
		File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		String currentDir = System.getProperty("user.dir");
		
		FileUtils.copyFile(scrFile, new File(currentDir + "/screenshots/" + System.currentTimeMillis() + ".png"));
		
		}
	
	public static String getScreenshot(WebDriver driver, String screenshotName) throws IOException {
		String dateName = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		// after execution, you could see a folder "FailedTestsScreenshots"
		// under src folder
		String destination = System.getProperty("user.dir") + "/FailedTestsScreenshots/" + screenshotName + dateName
				+ ".png";
		File finalDestination = new File(destination);
		FileUtils.copyFile(source, finalDestination);
		return destination;

	}
	
	public static boolean isElementPresent(WebDriver webdriver, WebElement webelement) {
		boolean exists = false;

		webdriver.manage().timeouts().implicitlyWait(0, TimeUnit.MILLISECONDS);

		try {
			webelement.getTagName();
			exists = true;
		} catch (NoSuchElementException e) {
			logger.info(e.getMessage());
		}

		webdriver.manage().timeouts().implicitlyWait(1000, TimeUnit.MILLISECONDS);

		return exists;
	}
	
	public static boolean isElementPresentByLocator(String locator){
		
		if(driver.findElements(By.cssSelector(locator)).size() > 0){
				return true;
			}else{
				return false;
		}
	}
	
	//This is Explicit wait using locator (Used by non-Page Object Model)
	public void waitForElement(String locator) {
		element = (new WebDriverWait(driver, 10)).until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(locator)));

	}
		// This utility method should be used for Energy Supply Page 
		public boolean isDaylightSavingsTime(String startDate) throws Exception{
 
				Date date = new SimpleDateFormat("MM/dd/yy").parse(startDate);
				boolean isDST = TimeZone.getTimeZone("US/Pacific").inDaylightTime(date);
				return isDST;
		}
		
	    
		public void clickBrowserBackButton() {

			driver.navigate().back();

		}
		
		

		public void implicitWaitForElement() {
			try {

				driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			} catch (Exception e) {

			}

		}

		public static void fluentWaitForElement(WebElement element) {
			
			try {

				Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
						   .withTimeout(10, TimeUnit.SECONDS)
						   .pollingEvery(10, TimeUnit.MILLISECONDS)
							.ignoring(NoSuchElementException.class);
				
						wait.until(ExpectedConditions.visibilityOf(element));
						logger.info("Element found: " + element);
						
						} catch (Exception e) {
							logger.info("Element not found: " + element);
			}

		}

		//This is Explicit wait using WebElement (Used in Page Object Model)
		public static void explicitWaitForElement(WebElement element) {
			element = (new WebDriverWait(driver, 10)).until(ExpectedConditions.visibilityOf(element));

		}
		
		public void moveMouse() {

			Actions builder = new Actions(driver);
			Action moveMouseOver = builder.moveByOffset(50, 50).build();
			moveMouseOver.perform();
		}
		

		
	// End - These are Selenium UI based utility methods
	
	   public static String getServiceAccountNumber() {
	        return utilityServiceAccountNumber;
	    }
	   
	    public static RequestSpecification givenContentTypeAndHeader(){

	        if (request == null) {
	            request = given().contentType("application/json")
	            				.and().header("Authorization", getAuthToken());
	        }
	        return request;
	    }
	  
	    public static String getBaseURI() {
	        return baseURI;
	    }
	    
	    public static String getServiceAccountName() {
	        return serviceAccountName;
	    }
	    
		public ResponseSpecification checkAPIStatusCodeAndContentType() {
		ResponseSpecification checkStatusCodeAndContentType = 
			    new ResponseSpecBuilder().
			        expectStatusCode(200).
			        expectContentType(ContentType.JSON).
			        build();
		return checkStatusCodeAndContentType;
		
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

	            response = given().contentType("application/json").body(requestBody).when()
	                    .post("https://amsarmada.auth0.com/oauth/ro");

	            jsonObject = new JSONObject(response.asString());

	            headerValue = jsonObject.getString("token_type") + " " + jsonObject.getString("access_token");
	            logger.info(headerValue);
	        }
	        return headerValue;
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

	    public static String getStartDate() {
	        // Get Start_Date = Current_date - 15 days as an example
	        calendar = new GregorianCalendar();
	        calendar.add(Calendar.DATE, -60);
	        simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
	        
	        //formatter = DateTimeFormat.forPattern("yyyy-MM-dd HH:mm:ss+00").withLocale(Locale.ROOT).withChronology(ISOChronology.getInstanceUTC());
	        formatter = DateTimeFormat.forPattern("yyyy-MM-dd").withLocale(Locale.ROOT).withChronology(ISOChronology.getInstanceUTC());

	        startDate = simpleDateFormat.format(calendar.getTime());

	        startDate = formatter.parseDateTime(startDate).toString();
	        //logger.info(startDate);
	        return startDate;

	    }
	    
	    public static String getEndDate() {
	    	
/*	        // Get End_Date = 1 day ahead of start date
	        calendar.add(Calendar.DATE, 1);
	        endDate = simpleDateFormat.format(calendar.getTime());
	        endDate = formatter.parseDateTime(endDate).toString();
	        //logger.info(endDate);
	        return endDate;*/
	    	
	        // Get Start_Date = Current_date - 15 days as an example
	        calendar = new GregorianCalendar();
	        calendar.add(Calendar.DATE, -59);
	        simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
	        
	        //formatter = DateTimeFormat.forPattern("yyyy-MM-dd HH:mm:ss+00").withLocale(Locale.ROOT).withChronology(ISOChronology.getInstanceUTC());
	        formatter = DateTimeFormat.forPattern("yyyy-MM-dd").withLocale(Locale.ROOT).withChronology(ISOChronology.getInstanceUTC());

	        endDate = simpleDateFormat.format(calendar.getTime());

	        endDate = formatter.parseDateTime(endDate).toString();
	        //logger.info(endDate);
	        return endDate;
	    }
	    
	    public static void getDBConnection() {
	        dbConnection = null;
            try {
            	logger.info("Trying to connect to "+ environment+" database...");
				dbConnection = DriverManager.getConnection(dbURL, dbUserName, dbPassword);
				System.out.println("Connected to " + TestBase.environment + " database");
			} catch (SQLException e) {
				e.printStackTrace();
			}    	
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

	    public static String utilityServiceAccountNumber() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

	                sqlQuery = "select utility_service_account_number as utility_service_account_number FROM service_account where service_account_name = ?";

	                pstmt = dbConnection.prepareStatement(sqlQuery);
	                pstmt.setString(1, prop.getProperty("ServiceAccountName"));

	                rs = pstmt.executeQuery();

	                while (rs.next()) {
	                    utilityServiceAccountNumber = rs.getString("utility_service_account_number");
	                }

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
	        return utilityServiceAccountNumber;
	    }

	    public static String hostCustomerId() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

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
	        return hostCustomerId;
	    }
	    
	    public static String getBalancingAuthorityId() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					// Get balancing_Authority_id from service_account table
					sqlQuery = "select distinct(ce.balancing_authority_id) as balancing_authority_id from carbon_emission ce join balancing_authority ba on ba.balancing_authority_id = ce.balancing_authority_id join service_account sa on sa.balancing_authority_id = ba.balancing_authority_id where sa.service_account_name = ?";
		
					pstmt = dbConnection.prepareStatement(sqlQuery);
					pstmt.setString(1, prop.getProperty("ServiceAccountName"));

					rs = pstmt.executeQuery();

					while (rs.next()) {

						balancingAuthorityId = rs.getString("balancing_authority_id");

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
	        return balancingAuthorityId;
	    }
	    
	    public static String getBalancingAuthorityAbbreviation() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					sqlQuery = "select ba.abbreviation as ba_abbreviation from balancing_authority ba join service_account sa on sa.balancing_authority_id = ba.balancing_authority_id where sa.service_account_name = ?";
					pstmt = dbConnection.prepareStatement(sqlQuery);
					pstmt.setString(1, prop.getProperty("ServiceAccountName"));
					
					rs = pstmt.executeQuery();

					while (rs.next()) {

						balancingAuthorityAbbreviation = rs.getString("ba_abbreviation");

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
	        return balancingAuthorityAbbreviation;
	    }
	    
	    public static String getMarketType() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					sqlQuery = "select distinct lmp.market as market_Type from balancing_authority ba join locational_marginal_price lmp on ba.balancing_authority_id = lmp.balancing_authority_id join service_account sa on sa.balancing_authority_id = ba.balancing_authority_id where sa.service_account_name = ? limit 1";

					pstmt = dbConnection.prepareStatement(sqlQuery);
					pstmt.setString(1, prop.getProperty("ServiceAccountName"));
					
					rs = pstmt.executeQuery();

					while (rs.next()) {

						marketType = rs.getString("market_Type");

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
	        return marketType;
	    }
	    
	    public static String getLMPNode() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					sqlQuery = "select distinct lmp.node as node_Type from balancing_authority ba join locational_marginal_price lmp on ba.balancing_authority_id = lmp.balancing_authority_id join service_account sa on sa.balancing_authority_id = ba.balancing_authority_id where sa.service_account_name = ? limit 1";

					pstmt = dbConnection.prepareStatement(sqlQuery);
					pstmt.setString(1, prop.getProperty("ServiceAccountName"));
					
					rs = pstmt.executeQuery();

					while (rs.next()) {

						nodeType = rs.getString("node_Type");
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
	        return nodeType;
	    }
	    
	    public static String getSalesforceRecordIdForServiceAccountId() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					sqlQuery = "select sa.salesforce_record_id as salesforce_record_id_for_service_account from host_customer hc join service_account sa on sa.host_customer_id = hc.host_customer_id where sa.service_account_name  = ?";
					
					pstmt = dbConnection.prepareStatement(sqlQuery);
					pstmt.setString(1, prop.getProperty("ServiceAccountName"));
					
					rs = pstmt.executeQuery();

					while (rs.next()) {

						salesforceRecordIdForServiceAccountId = rs.getString("salesforce_record_id_for_service_account");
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
	        return salesforceRecordIdForServiceAccountId;
	    }
	    
	    public static String getQuickbaseRecordIdForServiceAccountId() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					sqlQuery = "select sa.quickbase_record_id as quickbase_record_id_for_service_account from host_customer hc join service_account sa on sa.host_customer_id = hc.host_customer_id where sa.service_account_name  = ?";
					
					pstmt = dbConnection.prepareStatement(sqlQuery);
					pstmt.setString(1, prop.getProperty("ServiceAccountName"));
					
					rs = pstmt.executeQuery();

					while (rs.next()) {

						quickbaseRecordIdForServiceAccountId = rs.getString("quickbase_record_id_for_service_account");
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
	        return quickbaseRecordIdForServiceAccountId;
	    }
	    
	    public static String getGatewayIdForServiceAccountId() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					sqlQuery = "select g.gateway_id as gateway_id from gateway g join service_account sa on g.service_account_id = sa.service_account_id where sa.service_account_name = ?";
					
					pstmt = dbConnection.prepareStatement(sqlQuery);
					pstmt.setString(1, prop.getProperty("ServiceAccountName"));
							
					rs = pstmt.executeQuery();
					
					while (rs.next()) {

						gatewayId = rs.getString("gateway_id");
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
	        return gatewayId;
	    }
	    
	    public static String getGatewayTokenForGatewayId() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					sqlQuery = "select g.auth_token as gateway_token from gateway g join service_account sa on g.service_account_id = sa.service_account_id where sa.service_account_name = ?";
					
					pstmt = dbConnection.prepareStatement(sqlQuery);
					pstmt.setString(1, prop.getProperty("ServiceAccountName"));
							
					rs = pstmt.executeQuery();
					
					while (rs.next()) {

						gatewayToken = rs.getString("gateway_token");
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
	        return gatewayToken;
	    }
	    
	    public static String getUtilityServiceAccountNumber() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					sqlQuery = "select utility_service_account_number as utility_service_account_number FROM service_account where service_account_name = ?";
					
					pstmt = dbConnection.prepareStatement(sqlQuery);
					pstmt.setString(1, prop.getProperty("ServiceAccountName"));
					
					rs = pstmt.executeQuery();
					
					while (rs.next()) {					
						utilityServiceAccountNumber = rs.getString("utility_service_account_number");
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
	        return utilityServiceAccountNumber;
	    }
	    
	    public static String getOrganizationId() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					sqlQuery = "select o.organization_id as organization_id from organization o join service_account_organization sao on sao.organization_id = o.organization_id join service_account sa on sa.service_account_id = sao.service_account_id where sa.service_account_name = ?";

					pstmt = dbConnection.prepareStatement(sqlQuery);
					pstmt.setString(1, prop.getProperty("ServiceAccountName"));
					
					rs = pstmt.executeQuery();

					while (rs.next()) {

						organizationId = rs.getString("organization_id");

						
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
	        return organizationId;
	    }
	    
	    public static String getDispatchEventId() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					sqlQuery = "select de.dispatch_event_id as dispatch_event_id from dispatch_event de join service_account sa on de.service_account_id = sa.service_account_id where sa.service_account_name = ? limit 1";
					
					
					pstmt = dbConnection.prepareStatement(sqlQuery);
					pstmt.setString(1, prop.getProperty("ServiceAccountName"));

					rs = pstmt.executeQuery();

					while (rs.next()) {

						dispatchEventId = rs.getString("dispatch_Event_id");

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
	        return dispatchEventId;
	    }

	    public static String getUserId() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					sqlQuery = "select user_id as user_id from users where email = 'optimization@advmicrogrid.com'";

					
					pstmt = dbConnection.prepareStatement(sqlQuery);


					rs = pstmt.executeQuery();

					while (rs.next()) {

						userId = rs.getString("user_Id");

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
	        return userId;
	    }

	    public static String getLSEId() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					sqlQuery = "select gc.lse_id as lse_id from genability_lse glse join genability_calendar gc on glse.lse_id = gc.lse_id join genability_calendar_date gcd on gc.calendar_id = gcd.calendar_id  join service_account sa on sa.genability_calendar_id = gcd.calendar_id where gc.calendar_type = 'BILLING' and  sa.service_account_name = ? order by gc.calendar_id desc limit 1";

					pstmt = dbConnection.prepareStatement(sqlQuery);
					pstmt.setString(1, prop.getProperty("ServiceAccountName"));

					rs = pstmt.executeQuery();

					while (rs.next()) {

						lseId = rs.getString("lse_id");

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
	        return lseId;
	    }
	    	    
	    public static String getTariffId() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					sqlQuery = "select gt.tariff_id as tariff_id from genability_tariff gt join service_account sa on sa.master_tariff_id = gt.master_tariff_id where sa.service_account_name = ?";
					
					pstmt = dbConnection.prepareStatement(sqlQuery);
					pstmt.setString(1, prop.getProperty("ServiceAccountName"));

					rs = pstmt.executeQuery();

					while (rs.next()) {

						tariffId = rs.getString("tariff_id");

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
	        return tariffId;
	    }
	    public static String getMasterTariffId() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					sqlQuery = "select sa.master_tariff_id as master_tariff_id from service_account sa where sa.service_account_name = ?";

					pstmt = dbConnection.prepareStatement(sqlQuery);
					pstmt.setString(1, prop.getProperty("ServiceAccountName"));

					rs = pstmt.executeQuery();

					while (rs.next()) {

						masterTariffId = rs.getString("master_tariff_id");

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
	        return masterTariffId;
	    }
	    
	    /**
	     * This is the POJO way of returning more than one value
	     */
	    public static SubstationDetails getSubstationDetailsFromDB() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					// Get sublapId, name sublap tables
					sqlQuery = "select sublap.sublap_id as sublap_id, sublap.sublap_name as sublap_name, substationA.name as substation_name, substationA.block as substation_block, substationA.substation_a_id as substation_id from sublap sublap join substation_a substationA on sublap.sublap_id = substationA.sublap_id where substationA.block is NOT NULL and sublap.sublap_name = 'SCEW' limit 1";

					
					pstmt = dbConnection.prepareStatement(sqlQuery);

					rs = pstmt.executeQuery();

					while (rs.next()) {

						substationId = rs.getString("substation_id");
						sublapId = rs.getString("sublap_id");
						sublapName = rs.getString("sublap_name");
						substationName = rs.getString("substation_name");
						substationBlock = rs.getString("substation_block");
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
	    	return new SubstationDetails (substationId, sublapId, sublapName, substationName, substationBlock);
	    }
	    
	    public static String getSolarIntervalLocationId() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					sqlQuery = "select solar_interval_location_id as solar_interval_location_id from solar_interval order by solar_interval_location_id desc limit 1";
					
					pstmt = dbConnection.prepareStatement(sqlQuery);
					rs = pstmt.executeQuery();

					while (rs.next()) {
						
						solarIntervalLocationId = rs.getString("solar_interval_location_id");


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
	        return solarIntervalLocationId;
	    }
	   
	    /**
	     * This is another way of returning more than one value using java8 streams
	     */
	    public static Map<String, String> getLatitudeAndLongitudeForServiceAccount() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					sqlQuery = "select utility_customer_latitude as latitude, utility_customer_longitude as longitude from service_account where service_account_name = ?";
					
					pstmt = dbConnection.prepareStatement(sqlQuery);
					pstmt.setString(1, prop.getProperty("ServiceAccountName"));
							
					rs = pstmt.executeQuery();

					while (rs.next()) {

						latitude = rs.getString("latitude");
						longitude = rs.getString("longitude");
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
	        return Stream.of(
	        		new AbstractMap.SimpleEntry<>("latitude",latitude),
	        		new AbstractMap.SimpleEntry<>("longitude",longitude)
	        		)
    				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

	    }
	    
	    public static String getScheduleId() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					sqlQuery = "select s.schedule_id as schedule_Id from schedule s join gateway g on g.gateway_id = s.gateway_id join service_account sa on sa.service_account_id = g.service_account_id where sa.service_account_name = ?";
					
					pstmt = dbConnection.prepareStatement(sqlQuery);
					pstmt.setString(1, prop.getProperty("ServiceAccountName"));


					rs = pstmt.executeQuery();

					while (rs.next()) {

						scheduleId = rs.getString("schedule_Id");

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
	        return scheduleId;
	    }
	    
	    public static String getGenabilityKeyName() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					sqlQuery = "select key_name as keyName from genability_property limit 1";
					
					pstmt = dbConnection.prepareStatement(sqlQuery);
					
					rs = pstmt.executeQuery();

					while (rs.next()) {
						
						genabilityKeyName = rs.getString("keyName");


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
	        return genabilityKeyName;
	    }
	    
	    public static String getPortfolioId() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					sqlQuery = "select p.portfolio_id as portfolio_id from service_account sa join optimization_result optr on sa.service_account_id = optr.service_account_id join optimization o on o.optimization_id = optr.optimization_id join portfolio p on p.portfolio_id = o.portfolio_id where sa.service_account_name = ? order by optr.optimization_id desc limit 1";

					
					pstmt = dbConnection.prepareStatement(sqlQuery);
					pstmt.setString(1, prop.getProperty("ServiceAccountName"));
					
					rs = pstmt.executeQuery();

					while (rs.next()) {

						portfolioId = rs.getString("portfolio_id");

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
	        return portfolioId;
	    }
	    
	    public static String getPowerPurchaseAgreementId() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					sqlQuery = "select sappa.power_purchase_agreement_id as ppa_id from service_account_ppa sappa join service_account sa on sa.service_account_id = sappa.service_account_id where sa.service_account_name = ?";
					
					pstmt = dbConnection.prepareStatement(sqlQuery);
					pstmt.setString(1, prop.getProperty("ServiceAccountName"));

					rs = pstmt.executeQuery();

					while (rs.next()) {

						powerPurchaseAgreementId = rs.getString("ppa_id");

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
	        return powerPurchaseAgreementId;
	    }
	    
	    public static String getAggregationResourceId() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					sqlQuery = "select aggResource.aggregation_resource_id as aggregation_resource_id from aggregation_resource aggResource join service_account_ppa sappa on sappa.power_purchase_agreement_id = aggResource.power_purchase_agreement_id join service_account sa on sa.service_account_id = sappa.service_account_id where sa.service_account_name = ?";
					
					pstmt = dbConnection.prepareStatement(sqlQuery);
					pstmt.setString(1, prop.getProperty("ServiceAccountName"));

					rs = pstmt.executeQuery();

					while (rs.next()) {

						aggregationResourceId = rs.getString("aggregation_resource_id");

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
	        return aggregationResourceId;
	    }
	    
	    
	    public static Map<String, String> getOrganizationDetails() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					sqlQuery = "select o.quickbase_record_id quickbaseRecordId, o.salesforce_record_id salesforcerecordId, o.organization_id as organization_id, o.name as organization_name from organization o join service_account_organization sao on sao.organization_id = o.organization_id join service_account sa on sa.service_account_id = sao.service_account_id where sa.service_account_name = ?";
					
					pstmt = dbConnection.prepareStatement(sqlQuery);
					pstmt.setString(1, prop.getProperty("ServiceAccountName"));
							
					rs = pstmt.executeQuery();

					while (rs.next()) {

						organizationId = rs.getString("organization_id");
						organizationName = rs.getString("organization_name");
						oSalesforceRecordId = rs.getString("salesforcerecordId");
						oQuickbaseRecordId = rs.getString("quickbaseRecordId");						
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
	        return Stream.of(
	        		new AbstractMap.SimpleEntry<>("organizationId",organizationId),
	        		new AbstractMap.SimpleEntry<>("organizationName",organizationName),
	        		new AbstractMap.SimpleEntry<>("oSalesforceRecordId",oSalesforceRecordId),
	        		new AbstractMap.SimpleEntry<>("oQuickbaseRecordId",oQuickbaseRecordId)
	        		)
    				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

	    }
	    
	    public static String getOptimizaionId() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					sqlQuery = "select o.optimization_id as optimization_id from portfolio p join optimization o on o.portfolio_id = p.portfolio_id join optimization_result optr on optr.optimization_id = o.optimization_id join service_account sa on sa.service_account_id = optr.service_account_id where sa.service_account_name = ? order by p.portfolio_id desc limit 1";

					pstmt = dbConnection.prepareStatement(sqlQuery);
					pstmt.setString(1, prop.getProperty("ServiceAccountName"));
					
					rs = pstmt.executeQuery();

					while (rs.next()) {

						optimizationId = rs.getString("optimization_id");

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
	        return optimizationId;
	    }
	    
	    public static String getCustomerContractId() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					sqlQuery = "select cc.customer_contract_id as customer_Contract_id from customer_contract cc join service_account sa on sa.host_contract_id = cc.customer_contract_id where sa.service_account_name  = ?";
					
					pstmt = dbConnection.prepareStatement(sqlQuery);
					pstmt.setString(1, prop.getProperty("ServiceAccountName"));


					rs = pstmt.executeQuery();

					while (rs.next()) {

						customerContractId = rs.getString("customer_Contract_id");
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
	        return customerContractId;
	    }
	    public static String getUtilityBillId() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					sqlQuery = "select b.bill_id as bill_Id from bill b join service_account sa on b.service_account_id = sa.service_account_id where b.\"source\" = 'UtilityAPI' and sa.service_account_name = ? order by bill_Id desc limit 1";

					pstmt = dbConnection.prepareStatement(sqlQuery);
					pstmt.setString(1, prop.getProperty("ServiceAccountName"));
					
					rs = pstmt.executeQuery();

					while (rs.next()) {

						utilityBillId = rs.getString("bill_Id");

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
	        return utilityBillId;
	    }
	    
	    
	    public static Map<String, String> getLookupIdAndLookupName() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					sqlQuery = "select lookup_id as lookup_id, property_key as property_key from genability_lookup limit 1";
					
					pstmt = dbConnection.prepareStatement(sqlQuery);
							
					rs = pstmt.executeQuery();

					while (rs.next()) {

						genabilityLookupId = rs.getInt("lookup_id")+"";
						genabilityLookupKeyName = rs.getString("property_key");					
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
	        return Stream.of(
	        		new AbstractMap.SimpleEntry<>("genabilityLookupId",genabilityLookupId),
	        		new AbstractMap.SimpleEntry<>("genabilityLookupKeyName",genabilityLookupKeyName)
	        		)
    				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

	    }
	    
	    public static Map<String, String> getLoadServingEntityDetails() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					sqlQuery = "select gc.calendar_type as calendarType, gc.calendar_name as calendarName, gc.calendar_id as calendar_id, gc.lse_id as lse_id, glse.name as lse_name, glse.lse_code as lse_code, gcd.start_time as calendar_Start_Date, gc.calendar_type as calendar_Billing_Type  from genability_lse glse join genability_calendar gc on glse.lse_id = gc.lse_id join genability_calendar_date gcd on gc.calendar_id = gcd.calendar_id  join service_account sa on sa.genability_calendar_id = gcd.calendar_id where gc.calendar_type = 'BILLING' and  sa.service_account_name = ? order by gc.calendar_id desc limit 1";
					
					pstmt = dbConnection.prepareStatement(sqlQuery);
					pstmt.setString(1, prop.getProperty("ServiceAccountName"));
							
					rs = pstmt.executeQuery();

					while (rs.next()) {

						genabilityCalendarType = rs.getString("calendarType");
						genabilityCalendarName = rs.getString("calendarName");
						genabilityCalendarId = rs.getInt("calendar_id")+"";
						lseId = rs.getString("lse_id");
						lseName = rs.getString("lse_name");
						lseCode = rs.getString("lse_code");						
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
	        return Stream.of(
	        		new AbstractMap.SimpleEntry<>("genabilityCalendarType",genabilityCalendarType),
	        		new AbstractMap.SimpleEntry<>("genabilityCalendarName",genabilityCalendarName),
	        		new AbstractMap.SimpleEntry<>("genabilityCalendarId",genabilityCalendarId),
	        		new AbstractMap.SimpleEntry<>("lseId",lseId),
	        		new AbstractMap.SimpleEntry<>("lseName",lseName),
	        		new AbstractMap.SimpleEntry<>("lseCode",lseCode)
	        		)
    				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

	    }
	    
	    public static Map<String, String> getHostCustomerDetails() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					sqlQuery = "select hc.host_customer_id as host_Customer_Id, hc.host_customer_name as host_Customer_Name, hc.salesforce_record_id as salesforce_record_id_for_host_customer, hc.quickbase_record_id as quickbase_record_id_for_host_customer from host_customer hc join service_account sa on sa.host_customer_id = hc.host_customer_id where sa.service_account_name = ?";
					
					pstmt = dbConnection.prepareStatement(sqlQuery);
					pstmt.setString(1, prop.getProperty("ServiceAccountName"));
							
					rs = pstmt.executeQuery();

					while (rs.next()) {

						hostCustomerId = rs.getString("host_Customer_Id");
						hostCustomerName = rs.getString("host_Customer_Name");
						hostCustomerSalesforceId = rs.getString("salesforce_record_id_for_host_customer");
						hostCustomerQuickbaseId = rs.getString("quickbase_record_id_for_host_customer");							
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
	        return Stream.of(
	        		new AbstractMap.SimpleEntry<>("hostCustomerId",hostCustomerId),
	        		new AbstractMap.SimpleEntry<>("hostCustomerName",hostCustomerName),
	        		new AbstractMap.SimpleEntry<>("hostCustomerSalesforceId",hostCustomerSalesforceId),
	        		new AbstractMap.SimpleEntry<>("hostCustomerQuickbaseId",hostCustomerQuickbaseId)
	        		)
    				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

	    }
	    public static Map<String, String> getHostCustomerContractDetails() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					sqlQuery = "select cc.salesforce_record_id as salesforce_record_id, cc.customer_contract_id as customer_Contract_id, name as contract_name from customer_contract cc join service_account sa on sa.host_contract_id = cc.customer_contract_id where sa.service_account_name  = ?";
					
					pstmt = dbConnection.prepareStatement(sqlQuery);
					pstmt.setString(1, prop.getProperty("ServiceAccountName"));
							
					rs = pstmt.executeQuery();

					while (rs.next()) {

						customerContractId = rs.getString("customer_Contract_id");
						customerContractName = rs.getString("contract_Name");
						customerContractSalesforceRecordId = rs.getString("salesforce_record_id");
					}
					
					sqlQuery = "select ppa.power_purchase_agreement_id as utilityContractId, ppa.name as utilityContractName, ppa.salesforce_record_id as utilityContractSalesforceRecordId from power_purchase_agreement ppa join service_account_ppa sappa on sappa.power_purchase_agreement_id = ppa.power_purchase_agreement_id join service_account sa on sa.service_account_id = sappa.service_account_id where sa.service_account_name = ? limit 1";
					
					pstmt = dbConnection.prepareStatement(sqlQuery);
					pstmt.setString(1, prop.getProperty("ServiceAccountName"));
							
					rs = pstmt.executeQuery();

					while (rs.next()) {
						
						utilityContractId = rs.getString("utilityContractId");
						utilityContractName = rs.getString("utilityContractName");
						utilityContractSalesforceRecordId = rs.getString("utilityContractSalesforceRecordId");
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
	        return Stream.of(
	        		new AbstractMap.SimpleEntry<>("customerContractId",customerContractId),
	        		new AbstractMap.SimpleEntry<>("customerContractName",customerContractName),
	        		new AbstractMap.SimpleEntry<>("customerContractSalesforceRecordId",customerContractSalesforceRecordId),
	        		new AbstractMap.SimpleEntry<>("utilityContractId",utilityContractId),
	        		new AbstractMap.SimpleEntry<>("utilityContractName",utilityContractName),
	        		new AbstractMap.SimpleEntry<>("utilityContractSalesforceRecordId",utilityContractSalesforceRecordId)
	        		)
    				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

	    }
	    
		public static String getAssetName() {	
			
			// Step1: Get assetName via ServiceAccount endpoint.
			response = givenContentTypeAndHeader()
					.get(baseURI + "/serviceAccounts/" + getServiceAccountId());
			jsonObject = new JSONObject(response.asString());
			// get asset name from response object
			assetName = jsonObject.getJSONObject("geoInformation").getJSONObject("properties").getString("imgSrc");
				
			return assetName;
			
		}
		
		//Used in DataValidation Tester
		public static ArrayList<String> getListOfServiceAccountsFromUtilityAPI() {
			
			// Get service Account Numbers from Utility API
			listOfServiceAccountsFromUtilityAPI = new ArrayList<String>();
			response = given().contentType("application/json").param("access_token", "b58b9cc8822043478dd37fe46c94e321")
					.when().get("https://utilityapi.com/api/services");
			jsonArray = new JSONArray(response.asString());

			for (int i = 0; i < jsonArray.length(); i++) {
				// Replace non-digit like dash, spaces etc with nothing
				listOfServiceAccountsFromUtilityAPI
						.add(jsonArray.getJSONObject(i).getString("utility_service_id").replaceAll("\\D+", ""));
			}
			return listOfServiceAccountsFromUtilityAPI;
			
		}
		
		// Used in DataValidation Tester
	    public static Date getLatestGenabilityCalendarEventStartDate() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

	    			// Get Start_Date = Current_date
	    			calendar = new GregorianCalendar();
	    			simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
	    			
	    			// Get latest event start date from Genability_Calendar table
					calendar.add(Calendar.DATE, -50);
					endDate = simpleDateFormat.format(calendar.getTime());

					sqlQuery = "select start_time as latest_Genability_Calendar_Event_Start_Date from genability_calendar_date order by start_time desc limit 1";
					
					pstmt = dbConnection.prepareStatement(sqlQuery);
					rs = pstmt.executeQuery();
					
					while (rs.next()) {

						latestGenabilityCalendarEventStartDate = rs.getDate("latest_Genability_Calendar_Event_Start_Date");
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
	        return latestGenabilityCalendarEventStartDate;
	    }
	    
		// Used in DataValidation Tester
	    public static ArrayList<String> getListOfServiceAccountIdsThatExistBothInUtilityAPIAndDB() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					// Get all Service Account Ids that are common between
					// UtilityAPI and DB
					// 1) Get all service accounts from service account table in
					// Database 2) Verify if Service Account Id (from DB) also exist
					// in Utility API 3) Create new list of Service Accounts that
					// exists both in DB and UtilityAPI

					listOfServiceAccountIdsThatExistBothInUtilityAPIAndDB = new ArrayList<String>();
					sqlQuery = "select utility_service_account_number as utility_Service_Account_Number,service_account_id as service_Account_Id from service_account where permit_to_operate is NOT NULL and service_account_id::text not like '9%' order by service_account_id asc";

					pstmt = dbConnection.prepareStatement(sqlQuery);
					rs = pstmt.executeQuery();
					
					while (rs.next()) {

						utilityServiceAccountNumber = rs.getString("utility_Service_Account_Number");
						serviceAccountId = rs.getString("service_Account_Id");

						if (getListOfServiceAccountsFromUtilityAPI().contains(utilityServiceAccountNumber)) {

							listOfServiceAccountIdsThatExistBothInUtilityAPIAndDB.add(serviceAccountId);

						}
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
	        return listOfServiceAccountIdsThatExistBothInUtilityAPIAndDB;
	    }
	    
		// Used in DataValidation Tester
	    public static ArrayList<String> getListOfServiceAccountsThatExistBothInUtilityAPIAndDBWithCityInChinoORIrvine() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					// Get all Service Account Ids that are common between
					// UtilityAPI and DB and utility_customer_city in
					// ('Chino','Irvine') to test weather endpoint AMS-1932

					// 1) Get all service accounts from service account table in
					// Database 2) Verify if Service Account Id (from DB) also exist
					// in Utility API 3) Create new list of Service Accounts that
					// exists both in DB and UtilityAPI

					listOfServiceAccountsThatExistBothInUtilityAPIAndDBWithCityInChinoORIrvine = new ArrayList<String>();
					sqlQuery = "select utility_service_account_number as utility_Service_Account_Number,service_account_id as service_Account_Id from service_account where utility_customer_city in ('Chino','Irvine') order by service_account_id asc";

					pstmt = dbConnection.prepareStatement(sqlQuery);
					rs = pstmt.executeQuery();
					
					while (rs.next()) {

						utilityServiceAccountNumber = rs.getString("utility_Service_Account_Number");
						serviceAccountId = rs.getString("service_Account_Id");

						if (getListOfServiceAccountsFromUtilityAPI().contains(utilityServiceAccountNumber)) {

							listOfServiceAccountsThatExistBothInUtilityAPIAndDBWithCityInChinoORIrvine
									.add(serviceAccountId);

						}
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
	        return listOfServiceAccountsThatExistBothInUtilityAPIAndDBWithCityInChinoORIrvine;
	    }
	    
		// Used in DataValidation Tester
	    public static ArrayList<String> getListOfBalancingAuthorityIDsFromDB() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					// Get all Balancing Authority Ids from Database

					listOfBalancingAuthorityIDsFromDB = new ArrayList<String>();
					sqlQuery = "select distinct b.balancing_authority_id as balancing_authority_id from balancing_authority b order by b.balancing_authority_id asc";

					pstmt = dbConnection.prepareStatement(sqlQuery);
					rs = pstmt.executeQuery();
					
					while (rs.next()) {
						balancingAuthorityId = rs.getString("balancing_authority_id");
						listOfBalancingAuthorityIDsFromDB.add(balancingAuthorityId);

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
	        return listOfBalancingAuthorityIDsFromDB;
	    }

		// Used in DataValidation Tester
	    public static ArrayList<String> getListOfOperationalServiceAccountIDsFromDB() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					// Get Operational Service Account IDs from Database

					listOfOperationalServiceAccountIDsFromDB = new ArrayList<String>();
					sqlQuery = "select service_account_id as operational_Service_Account_Id from service_account where permit_to_operate is not NULL order by service_account_id asc";

					pstmt = dbConnection.prepareStatement(sqlQuery);
					rs = pstmt.executeQuery();
					
					while (rs.next()) {
						operationalServiceAccountId = rs.getString("operational_Service_Account_Id");
						listOfOperationalServiceAccountIDsFromDB.add(operationalServiceAccountId);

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
	        return listOfOperationalServiceAccountIDsFromDB;
	    }
	    
		// Used in DataValidation Tester
	    public static ArrayList<String> getListOfServiceAccountIDsForServiceAccountNumbersFromCSVFileToGetIntervalData() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					// Get Service Account IDs for Service Account Numbers from CSV
					// Files to get interval data

					String service_Account_Numbers_From_CSV_Files_To_Get_Interval_Data = "'3000630822','3001377745','3001378033','3021417324','3029046122'";

					listOfServiceAccountIDsForServiceAccountNumbersFromCSVFileToGetIntervalData = new ArrayList<String>();
					sqlQuery = "select service_account_id as serviceAccountId from service_account where utility_service_account_number in ("
							+ service_Account_Numbers_From_CSV_Files_To_Get_Interval_Data + ")";

					pstmt = dbConnection.prepareStatement(sqlQuery);
					rs = pstmt.executeQuery();
					
					while (rs.next()) {
						serviceAccountId = rs.getString("serviceAccountId");
						listOfServiceAccountIDsForServiceAccountNumbersFromCSVFileToGetIntervalData.add(serviceAccountId);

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
	        return listOfServiceAccountIDsForServiceAccountNumbersFromCSVFileToGetIntervalData;
	    }
	    
		// Used in DataValidation Tester
	    public static ArrayList<String> getListOfServiceAccountIDsForServiceAccountNumbersFromCSVFileToGetBillingData() {

	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					// Get Service Account IDs for Service Account Numbers from CSV
					// Files to get Billing Data

					String service_Account_Numbers_From_CSV_Files_To_Get_Billing_Data = "'3001323341','3013233596','3023582932','3010610784'";

					listOfServiceAccountIDsForServiceAccountNumbersFromCSVFileToGetBillingData = new ArrayList<String>();
					sqlQuery = "select service_account_id as serviceAccountId from service_account where utility_service_account_number in ("
							+ service_Account_Numbers_From_CSV_Files_To_Get_Billing_Data + ")";

					pstmt = dbConnection.prepareStatement(sqlQuery);
					rs = pstmt.executeQuery();
					
					while (rs.next()) {
						serviceAccountId = rs.getString("serviceAccountId");
						listOfServiceAccountIDsForServiceAccountNumbersFromCSVFileToGetBillingData.add(serviceAccountId);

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
	        return listOfServiceAccountIDsForServiceAccountNumbersFromCSVFileToGetBillingData;
	    }
	    
	    
		// Used in DataValidationTester
	    public static String getEndDateForDataValidationTester() {

	    	
			// Get Start_Date = Current_date
			calendar = new GregorianCalendar();
			simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");

	    		// Get latest event start date from Genability_Calendar table
			calendar.add(Calendar.DATE, -50);
			endDate = simpleDateFormat.format(calendar.getTime());

			return endDate;
	    }

	    
		// Used in DataValidation Tester
	    public static void getDataPointsForDataValidationTester() {

			// Get Start_Date = Current_date
			calendar = new GregorianCalendar();
			calendar.add(Calendar.DATE, -1);
			simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
			startDate = simpleDateFormat.format(calendar.getTime());
			// logger.info(startDate);

			// Get End_Date = 1 day ahead of start date
			calendar.add(Calendar.DATE, 1);
			endDate = simpleDateFormat.format(calendar.getTime());
			// logger.info(endDate);

			// Get service Account Numbers from Utility API
			listOfServiceAccountsFromUtilityAPI = new ArrayList<String>();
			response = given().contentType("application/json").param("access_token", "b58b9cc8822043478dd37fe46c94e321")
					.when().get("https://utilityapi.com/api/services");
			jsonArray = new JSONArray(response.asString());

			for (int i = 0; i < jsonArray.length(); i++) {
				// Replace non-digit like dash, spaces etc with nothing
				listOfServiceAccountsFromUtilityAPI
						.add(jsonArray.getJSONObject(i).getString("utility_service_id").replaceAll("\\D+", ""));
			}
			
	        try {
	        		getDBConnection();
	            if (dbConnection == null) {

	                logger.info("Unable to connect to Database");

	            } else {

					// Get latest event start date from Genability_Calendar table
					calendar.add(Calendar.DATE, -50);
					endDate = simpleDateFormat.format(calendar.getTime());

					sqlQuery = "select start_time as latest_Genability_Calendar_Event_Start_Date from genability_calendar_date order by start_time desc limit 1";

					pstmt = dbConnection.prepareStatement(sqlQuery);
					rs = pstmt.executeQuery();
					
					while (rs.next()) {

						latestGenabilityCalendarEventStartDate = rs.getDate("latest_Genability_Calendar_Event_Start_Date");
					}
					
					// Get all Service Account Ids that are common between
					// UtilityAPI and DB
					// 1) Get all service accounts from service account table in
					// Database 2) Verify if Service Account Id (from DB) also exist
					// in Utility API 3) Create new list of Service Accounts that
					// exists both in DB and UtilityAPI

					listOfServiceAccountIdsThatExistBothInUtilityAPIAndDB = new ArrayList<String>();
					sqlQuery = "select utility_service_account_number as utility_Service_Account_Number,service_account_id as service_Account_Id from service_account where permit_to_operate is NOT NULL and service_account_id::text not like '9%' order by service_account_id asc";

					pstmt = dbConnection.prepareStatement(sqlQuery);
					rs = pstmt.executeQuery();
					
					while (rs.next()) {

						utilityServiceAccountNumber = rs.getString("utility_Service_Account_Number");
						serviceAccountId = rs.getString("service_Account_Id");

						if (listOfServiceAccountsFromUtilityAPI.contains(utilityServiceAccountNumber)) {

							listOfServiceAccountIdsThatExistBothInUtilityAPIAndDB.add(serviceAccountId);

						}
					}

					// Get all Service Account Ids that are common between
					// UtilityAPI and DB and utility_customer_city in
					// ('Chino','Irvine') to test weather endpoint AMS-1932

					// 1) Get all service accounts from service account table in
					// Database 2) Verify if Service Account Id (from DB) also exist
					// in Utility API 3) Create new list of Service Accounts that
					// exists both in DB and UtilityAPI

					listOfServiceAccountsThatExistBothInUtilityAPIAndDBWithCityInChinoORIrvine = new ArrayList<String>();
					sqlQuery = "select utility_service_account_number as utility_Service_Account_Number,service_account_id as service_Account_Id from service_account where utility_customer_city in ('Chino','Irvine') order by service_account_id asc";

					pstmt = dbConnection.prepareStatement(sqlQuery);
					rs = pstmt.executeQuery();
					
					while (rs.next()) {

						utilityServiceAccountNumber = rs.getString("utility_Service_Account_Number");
						serviceAccountId = rs.getString("service_Account_Id");

						if (listOfServiceAccountsFromUtilityAPI.contains(utilityServiceAccountNumber)) {

							listOfServiceAccountsThatExistBothInUtilityAPIAndDBWithCityInChinoORIrvine
									.add(serviceAccountId);

						}
					}

					// Get all Balancing AUthority Ids from Database

					listOfBalancingAuthorityIDsFromDB = new ArrayList<String>();
					sqlQuery = "select distinct b.balancing_authority_id as balancing_authority_id from balancing_authority b order by b.balancing_authority_id asc";

					pstmt = dbConnection.prepareStatement(sqlQuery);
					rs = pstmt.executeQuery();
					
					while (rs.next()) {
						balancingAuthorityId = rs.getString("balancing_authority_id");
						listOfBalancingAuthorityIDsFromDB.add(balancingAuthorityId);

					}

					// Get Operational Service Account IDs from Database

					listOfOperationalServiceAccountIDsFromDB = new ArrayList<String>();
					sqlQuery = "select service_account_id as operational_Service_Account_Id from service_account where permit_to_operate is not NULL order by service_account_id asc";

					pstmt = dbConnection.prepareStatement(sqlQuery);
					rs = pstmt.executeQuery();
					
					while (rs.next()) {
						operationalServiceAccountId = rs.getString("operational_Service_Account_Id");
						listOfOperationalServiceAccountIDsFromDB.add(operationalServiceAccountId);

					}

					// Get Service Account IDs for Service Account Numbers from CSV
					// Files to get interval data

					String service_Account_Numbers_From_CSV_Files_To_Get_Interval_Data = "'3000630822','3001377745','3001378033','3021417324','3029046122'";

					listOfServiceAccountIDsForServiceAccountNumbersFromCSVFileToGetIntervalData = new ArrayList<String>();
					sqlQuery = "select service_account_id as serviceAccountId from service_account where utility_service_account_number in ("
							+ service_Account_Numbers_From_CSV_Files_To_Get_Interval_Data + ")";

					pstmt = dbConnection.prepareStatement(sqlQuery);
					rs = pstmt.executeQuery();
					
					while (rs.next()) {
						serviceAccountId = rs.getString("serviceAccountId");
						listOfServiceAccountIDsForServiceAccountNumbersFromCSVFileToGetIntervalData.add(serviceAccountId);

					}

					// Get Service Account IDs for Service Account Numbers from CSV
					// Files to get Billing Data

					String service_Account_Numbers_From_CSV_Files_To_Get_Billing_Data = "'3001323341','3013233596','3023582932','3010610784'";

					listOfServiceAccountIDsForServiceAccountNumbersFromCSVFileToGetBillingData = new ArrayList<String>();
					sqlQuery = "select service_account_id as serviceAccountId from service_account where utility_service_account_number in ("
							+ service_Account_Numbers_From_CSV_Files_To_Get_Billing_Data + ")";

					pstmt = dbConnection.prepareStatement(sqlQuery);
					rs = pstmt.executeQuery();
					
					while (rs.next()) {
						serviceAccountId = rs.getString("serviceAccountId");
						listOfServiceAccountIDsForServiceAccountNumbersFromCSVFileToGetBillingData.add(serviceAccountId);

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
	    
	    @Test(priority = 1, enabled = false, groups = { "datavalidation" })
		public void test()  {
	    	
			//TestUtil.getDataPointsForDataValidationTester();
	    	//logger.info(TestUtil.listOfServiceAccountsFromUtilityAPI);
	    	
	    }
	    
	    
	    
}

