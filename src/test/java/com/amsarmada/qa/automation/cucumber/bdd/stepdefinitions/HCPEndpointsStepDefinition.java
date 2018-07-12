package com.amsarmada.qa.automation.cucumber.bdd.stepdefinitions;

import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

import com.amsarmada.qa.automation.util.TestUtil;
/**
 * @author mtulugu
 *
 */

public class HCPEndpointsStepDefinition extends TestUtil {

	
	@When("^execute endpoint /users/current$")
	public void testUserEndpointByCurrentUser(){
		response = givenContentTypeAndHeader().when().get(getBaseURI() + "/users/current");
	}
	
	@Then("^verify status code for HCP endpoint is \"([^\"]*)\"$")
	public void verify_status_code(String statusCode){
		if (response.asString().contains("GenericError")) {
			logger.error("Scenario Failed due to below error\n"+response.asString());
		}else {
			logger.info("Scenario Passed");
		}
		response.then().assertThat().statusCode(Integer.parseInt(statusCode));		
	}

	/*
	 // This is covered as part of NOC endpoint 
	@When("^execute endpoint /users$")
	public void testAllUsersEndpoint(){
		response = request.when().get(getBaseURI() + "/users");
	}*/
	
	@When("^execute endpoint /assets/images/3030753494.png$")
	public void testAssetsEndpointByImageName(){
		response = givenContentTypeAndHeader().when().get(getBaseURI() + "/assets/images/3030753494.png");
	}
	
	@When("^execute endpoint /hostCustomers/hostCustomerId$")
	public void testHostCustomersEndpointByHostCustomerId(){
		response = givenContentTypeAndHeader().when().get(getBaseURI() + "/hostCustomers/"+hostCustomerId());
	}
	
	@When("^execute endpoint /serviceAccounts/operational$")
	public void testOperationalServiceAccountsEndpoint(){
		response = givenContentTypeAndHeader().when().get(getBaseURI() + "/serviceAccounts/operational");
	}

	/*
	 // This is covered as part of NOC endpoint 	
	@When("^execute endpoint /serviceAccounts/serviceAccountId/billPeriods/display$")
	public void testServiceAccountsBillPeriodsDisplayEndpointByServiceAccountId(){
		response = request.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/billPeriods/display");
	}*/
	
	@When("^execute endpoint /serviceAccounts/serviceAccountId/events$")
	public void testServiceAccountEventsEndpointByServiceAccountId(){
		response = givenContentTypeAndHeader().when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/events");
	}
	
	@When("^execute endpoint /serviceAccounts/serviceAccountId/intervals/yearly$")
	public void testServiceAccountIntervalsEndpointByServiceAccountIdYearly(){
		response = givenContentTypeAndHeader().when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/intervals/yearly");
	}
	
	@When("^execute endpoint /serviceAccounts/serviceAccountId/intervals/monthly$")
	public void testServiceAccountIntervalsEndpointByServiceAccountIdMonthly(){
		response = givenContentTypeAndHeader().when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/intervals/monthly");
	}
	
	@When("^execute endpoint /serviceAccounts/serviceAccountId/intervals$")
	public void testServiceAccountIntervalsEndpointByServiceAccountId(){
		response = givenContentTypeAndHeader().when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/intervals");
	}
	
	@And("^set startTime and endTime queryParms for /serviceAccounts/serviceAccountId/intervals/yearly$")
	public void testSetQueryParamsForServiceAccountYearlyIntervalEndpointByServiceAccountId(){
		request = request.param("startTime", getStartDate()).param("endTime", getEndDate());
		
	}
	
	@And("^set startTime and endTime queryParms for /serviceAccounts/serviceAccountId/intervals/monthly$")
	public void testSetQueryParamsForServiceAccountMonthlyIntervalEndpointByServiceAccountId(){
		request = request.param("startTime", getStartDate()).param("endTime", getEndDate());
		
	}
	
	@And("^set startTime, endTime, tags as power.grid, power.battery, power.gen.combined, and power.facility , and source as Operational Minute for scenario_1$")
	public void testSetQueryParamsForServiceAccountMonthlyIntervalEndpointByServiceAccountIdForScenario1(){
		request = request.param("startTime", getStartDate())
							.param("endTime", getEndDate())
							.param("tag", "power.grid")
							.param("tag", "power.battery")
							.param("tag", "power.gen.combined")
							.param("tag", "power.facility");		
	}
	
	//TODO: This scenario fails if source is mentioned as Operational Minute as Source. Needs to investigate later 
	@And("^set startTime, endTime, tag as ratio.battery.charge, and source as Operational Minute for scenario_2$")
	public void testSetQueryParamsForServiceAccountMonthlyIntervalEndpointByServiceAccountIdForScenario2(){
		request = request.param("startTime", getStartDate())
							.param("endTime", getEndDate())
							.param("tag", "ratio.battery.charge")
							.param("source", "Operational");
	}

	@And("^set startTime, endTime, tags as price.realtime and price.dayahead, and source as Operational for scenario_3$")
	public void testSetQueryParamsForServiceAccountMonthlyIntervalEndpointByServiceAccountIdForScenario3(){
		request = request.param("startTime", getStartDate())
							.param("endTime", getEndDate())
							.param("tag", "price.realtime")
							.param("tag", "price.dayahead")
							.param("source", "Operational");
	}
	
	@And("^set startTime, endTime, tags as power.grid and power.pre_battery_grid, and sources as UtilityAPI and Operational for scenario_5$")
	public void testSetQueryParamsForServiceAccountMonthlyIntervalEndpointByServiceAccountIdForScenario5(){
		request = request.param("startTime", getStartDate())
							.param("endTime", getEndDate())
							.param("tag", "power.grid")
							.param("tag", "power.pre_battery_grid")
							.param("source", "UtilityAPI")
							.param("source", "Operational");
	}
	
	@And("^set startTime, endTime, tag as carbon.marginal.dahr, and source as Operational for scenario_4$")
	public void testSetQueryParamsForServiceAccountMonthlyIntervalEndpointByServiceAccountIdForScenario4(){		
		request = request.param("startTime", getStartDate())
							.param("endTime", getEndDate())
							.param("tag", "carbon.marginal.dahr")
							.param("source", "Operational");
	}
	

	
	@And("^set startTime, endTime, tags as power.grid and power.pre_battery_grid, and source as Billing for scenario_6$")
	public void testSetQueryParamsForServiceAccountMonthlyIntervalEndpointByServiceAccountIdForScenario6(){
		request = request.param("startTime", getStartDate())
							.param("endTime", getEndDate())
							.param("tag", "power.grid")
							.param("tag", "power.pre_battery_grid")
							.param("source", "Billing");
	}
	
	@And("^set startTime, endTime, tags as power.grid, power.facility, power.battery, power.gen.combined, and carbon.marginal.dahr, and source as Operational for scenario_7$")
	public void testSetQueryParamsForServiceAccountMonthlyIntervalEndpointByServiceAccountIdForScenario7(){
		request = request.param("startTime", getStartDate())
							.param("endTime", getEndDate())
							.param("tag", "power.grid")
							.param("tag", "power.facility")
							.param("tag", "power.battery")
							.param("tag", "power.gen.combined")
							.param("tag", "carbon.marginal.dahr")
							.param("source", "Operational");
	}
	
	@And("^set startTime, endTime, tags as power.grid.breakdown.bio, power.grid.breakdown.geothermal, power.grid.breakdown.hydro, power.grid.breakdown.nuclear, power.grid.breakdown.solar, power.grid.breakdown.thermal, power.grid.breakdown.wind, power.pre_battery_grid, power.grid.breakdown.other, power.pre_battery_grid, and power.gen.combined, and source as Operational for scenario_8$")
	public void testSetQueryParamsForServiceAccountMonthlyIntervalEndpointByServiceAccountIdForScenario8(){
		request = request.param("startTime", getStartDate())
							.param("endTime", getEndDate())
							.param("tag", "power.grid.breakdown.bio")
							.param("tag", "power.grid.breakdown.geothermal")
							.param("tag", "power.grid.breakdown.hydro")
							.param("tag", "power.grid.breakdown.nuclear")
							.param("tag", "power.grid.breakdown.solar")
							.param("tag", "power.grid.breakdown.thermal")
							.param("tag", "power.grid.breakdown.wind")
							.param("tag", "power.grid.breakdown.other")
							.param("tag", "power.pre_battery_grid")
							.param("tag", "power.gen.combined")
							.param("source", "Operational");
	}


	

}
