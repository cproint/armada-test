package com.amsarmada.qa.automation.base;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.events.EventFiringWebDriver;
import org.testng.ITestResult;

import com.amsarmada.qa.automation.util.TestUtil;
import com.amsarmada.qa.automation.util.WebEventListner;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

public class TestBase extends DriverInit {
	
	protected static final Logger logger = Logger.getLogger(TestBase.class.getName());
	
	public static WebDriver driver;
	public static Properties prop;
	public static EventFiringWebDriver e_driver;
	public static WebEventListner eventListner;
	static String browser;
	
	protected static String clientId;
	protected static String userName;
	protected static String password;
	protected static String adminUserName;
	protected static String adminPassword;
	protected static String connection;
	protected static String grantType;
	protected static String scope;

	protected static String environment;

	protected static String baseURI;
	public static String dbURL;
	public static String dbUserName;
	public static String dbPassword;

	public static String hostCustomerURL;
	protected static String serviceAccountName;

	
	static FirefoxOptions options = new FirefoxOptions();
	
	public static ExtentReports extent;
	public static ExtentTest extentTest;
	
	public TestBase() {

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
            
            hostCustomerURL = prop.getProperty("prod_hcpURL");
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
            
            hostCustomerURL = prop.getProperty("qa_hcpURL");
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
            
            hostCustomerURL = prop.getProperty("stage_hcpURL");

        }

        else if (environment.equalsIgnoreCase("develop")){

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
            
            hostCustomerURL = prop.getProperty("dev_hcpURL");

        } 
        
        else {
        		logger.info("*******Unsupported Test Environment*******");
        }
	}
	
	public  void launchBrowser(){
		
		browser = prop.getProperty("browser");
				
		DriverInit instanceDriver = DriverInit.getInstance();
		driver = instanceDriver.openBrowser(browser);
		e_driver = new EventFiringWebDriver(driver);
		//Now create object of EventListnerHandler to register with EventFiringWebDriver
		eventListner = new WebEventListner();
		e_driver.register(eventListner);
		driver = e_driver;
		
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().pageLoadTimeout(Long.parseLong(prop.getProperty("PAGE_LOAD_TIMEOUT")), TimeUnit.SECONDS);
		driver.manage().timeouts().implicitlyWait(Long.parseLong(prop.getProperty("IMPLICIT_WAIT_TIMEOUT")), TimeUnit.SECONDS);
		driver.manage().timeouts().pageLoadTimeout(30, TimeUnit.SECONDS);
		
		driver.get(hostCustomerURL);
		logger.info("Host Customer Portal on " + environment +" environment is launched");
	}
	
	public static void setupExtentReport(){
		
		String hostname = "Unknown";

		try
		{
		    InetAddress addr;
		    addr = InetAddress.getLocalHost();
		    hostname = addr.getHostName();
		}
		catch (UnknownHostException ex)
		{
			logger.info("Hostname can not be resolved");
		}
		
		extent = new ExtentReports(System.getProperty("user.dir")+"/test-output/ExtentReport.html", true);
		extent.addSystemInfo("Host Name", hostname);
		extent.addSystemInfo("User Name", userName);
		extent.addSystemInfo("Environment", environment);		
	}
	
	public static void teardownExtentReport(){
		extent.flush();
		extent.close();		
	}
	

	public static void takeScreenshotOnTestFailure(ITestResult result) throws IOException{
		if(result.getStatus()==ITestResult.FAILURE){
			extentTest.log(LogStatus.FAIL, "TEST CASE FAILED IS "+result.getName()); //to add name in extent report
			extentTest.log(LogStatus.FAIL, "TEST CASE FAILED IS "+result.getThrowable()); //to add error/exception in extent report
			
			String screenshotPath = TestUtil.getScreenshot(driver, result.getName());
			extentTest.log(LogStatus.FAIL, extentTest.addScreenCapture(screenshotPath)); //to add screenshot in extent report
			//extentTest.log(LogStatus.FAIL, extentTest.addScreencast(screenshotPath)); //to add screencast/video in extent report
			//TODO: https://stackoverflow.com/questions/48546783/how-to-record-a-video-in-selenium-webdriver-and-java-api
		}
		else if(result.getStatus()==ITestResult.SKIP){
			extentTest.log(LogStatus.SKIP, "Test Case SKIPPED IS " + result.getName());
		}
		else if(result.getStatus()==ITestResult.SUCCESS){
			extentTest.log(LogStatus.PASS, "Test Case PASSED IS " + result.getName());

		}
				
		extent.endTest(extentTest); //ending test and ends the current test and prepare to create html report

	}
}
