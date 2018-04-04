package com.amsarmada.qa.automation.cucumber.bdd.testrunners;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.cucumber.listener.Reporter;

import cucumber.api.CucumberOptions;
import cucumber.api.testng.AbstractTestNGCucumberTests;

import com.amsarmada.qa.automation.base.TestBase;
import com.amsarmada.qa.automation.util.TestUtil;


@CucumberOptions(features = {"src/test/java/com/amsarmada/qa/automation/cucumber/bdd/features/"},		//specify Features folder where all feature files exist
				glue={"com.amsarmada.qa.automation.cucumber.bdd.stepdefinitions"},	//specify package name where where all StepDefinition files exist
				// plugin = {"pretty:STDOUT","html:test-output", "json:json_output/cucumber.json", "junit:junit_xml/cucumber.xml",
				plugin = {"com.cucumber.listener.ExtentCucumberFormatter:extent-report/cucumber-extent_report.html"},
				 monochrome = true, //display the console output in a proper readable format
				 strict = true, //it will check if any step is not defined in step definition file
				 dryRun = false //to check the mapping is proper between feature file and step def file
				 //tags = {"~@SmokeTest" , "~@RegressionTest", "~@End2End"}	
				)
public class TestNGRunner extends AbstractTestNGCucumberTests {
	protected static final Logger logger = Logger.getLogger(TestNGRunner.class.getName());
	
	public TestNGRunner() throws FileNotFoundException, IOException {
		String log4jConfPath = System.getProperty("user.dir")+"/src/main/resources/log4j.properties";
		PropertyConfigurator.configure(log4jConfPath);
	}
	
	@BeforeClass
    public static void setup() 
 	{
		new TestUtil();
		logger.info(TestUtil.getEnvironment());
 	}
	
	
	@AfterClass
	    public static void reportSetup() 
	 	{
	        Reporter.loadXMLConfig(new File("src/main/resources/extent-config.xml"));
	        /*Properties p = System.getProperties();
	        p.list(System.out);*/	        
	        Reporter.setSystemInfo("User Name",System.getProperty("user.name"));
	        Reporter.setSystemInfo("Time Zone", System.getProperty("user.timezone"));
	        Reporter.setSystemInfo("OS", 	"Mac");
	        Reporter.setSystemInfo("3.0.6", "Restassured");
	        Reporter.setTestRunnerOutput("Cucumber TestNG Test Runner");
	 	}
}