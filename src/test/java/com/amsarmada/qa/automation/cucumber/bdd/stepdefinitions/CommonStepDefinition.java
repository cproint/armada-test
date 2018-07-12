package com.amsarmada.qa.automation.cucumber.bdd.stepdefinitions;

import cucumber.api.Scenario;
import cucumber.api.java.After;
import cucumber.api.java.Before;
import cucumber.api.java.en.Given;

import com.amsarmada.qa.automation.util.TestUtil;
/**
 * @author mtulugu
 *
 */
public class CommonStepDefinition extends TestUtil {
	
	@Before
	public void setUp(Scenario scenario) {
	    logger.info("\nStarting scenario - " + scenario.getName());
	}
	
	@Given("^contentType and authrization params for endpoint$")
	public void contenttype_and_authrization_params_for_endpoint() {
		givenContentTypeAndHeader();
	}
		
	@After
	public void tearDown(Scenario scenario) {
		logger.info("Completed scenario - " + scenario.getName());
	}
}
