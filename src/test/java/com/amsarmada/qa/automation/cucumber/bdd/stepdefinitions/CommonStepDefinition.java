package com.amsarmada.qa.automation.cucumber.bdd.stepdefinitions;

import com.amsarmada.qa.automation.base.TestBaseCucumberBDD;

import cucumber.api.Scenario;
import cucumber.api.java.After;
import cucumber.api.java.Before;
import cucumber.api.java.en.Given;

public class CommonStepDefinition extends TestBaseCucumberBDD {
	
	@Before
	public void setUp(Scenario scenario) {
	    logger.info("\nStarting scenario - " + scenario.getName());
	}
	
	@Given("^contentType and authrization params for endpoint$")
	public void contenttype_and_authrization_params_for_endpoint() {
		getRequest();
	}
		
	@After
	public void tearDownUp(Scenario scenario) {
		logger.info("Completed scenario - " + scenario.getName());
	}
}
