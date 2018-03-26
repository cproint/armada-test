package com.amsarmada.qa.automation.cucumber.bdd.stepdefinitions;

import com.amsarmada.qa.automation.base.TestBaseCucumberBDD;

import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class NOCEndpointsStepDefinition extends TestBaseCucumberBDD {
	
	private Response response;
	RequestSpecification request = getRequest();

	private TestBaseCucumberBDD base;
	
	public NOCEndpointsStepDefinition() {
		//super();
		base = new TestBaseCucumberBDD();
	}
	
	@When("^execute endpoint /users$")
	public void testUserEndpointByCurrentUser(){
		response = request.when().get(base.getBaseURI() + "/users");
	}
	 
	@Then("^verify status code for NOC endpoint is \"([^\"]*)\"$")
	public void verify_status_code(String statusCode){
		
		if (response.asString().contains("GenericError")) {
			logger.error("Scenario Failed due to below error\n"+response.asString());
		}else {
			logger.info("Scenario Passed");
		}
		response.then().assertThat().statusCode(Integer.parseInt(statusCode));
	}
	
	@When("^execute endpoint /events/dispatch$")
	public void testEventsDispatchEndpoint(){
		response = request.when().get(base.getBaseURI() + "/events/dispatch");
	}
	
	@When("^execute endpoint /noc/contracts$")
	public void testNOCContractsEndpoint(){
		response = request.when().get(base.getBaseURI() + "/noc/contracts");
	}
	
	@When("^execute endpoint /hostCustomers/noc$")
	public void testHostCustomersNOCEndpoint(){
		response = request.when().get(base.getBaseURI() + "/hostCustomers/noc");
	}
	
	@When("^execute endpoint /noc/severities$")
	public void testNOCSeveritiesEndpoint(){
		response = request.when().get(base.getBaseURI() + "/noc/severities");
	}
	
	@When("^execute endpoint /noc/issues$")
	public void testNOCIssuesEndpoint(){
		response = request.when().get(base.getBaseURI() + "/noc/issues");
	}
	
	@When("^execute endpoint /serviceAccounts/noc$")
	public void testServiceAccountsNOCEndpoint(){
		response = request.when().get(base.getBaseURI() + "/serviceAccounts/noc");
	}
	
	@When("^execute endpoint /contracts/customer/name/customerName$")
	public void testCustomerContractsEndpointByCustomerName(){
		response = request.when().get(base.getBaseURI() + "/contracts/customer/name/IEUA");
	}
	
	@When("^execute endpoint /serviceAccounts/serviceAccountId/intervals/frontend$")
	public void testServiceAccountIntervalsEndpointByServiceAccountIdFrontEnd(){
		response = request.when().get(base.getBaseURI() + "/serviceAccounts/"+base.getServiceAccountId()+"/intervals/frontend");
	}
	
	@When("^execute endpoint /serviceAccounts/serviceAccountId/intervals/adaptive$")
	public void testServiceAccountIntervalsEndpointByServiceAccountIdAdaptive(){
		response = request.when().get(base.getBaseURI() + "/serviceAccounts/"+base.getServiceAccountId()+"/intervals/adaptive");
	}
	
	@When("^execute endpoint /serviceAccounts/noc/serviceAccountId$")
	public void testServiceAccountsNOCEndpointByServiceAccountId(){
		response = request.when().get(base.getBaseURI() + "/serviceAccounts/noc/"+base.getServiceAccountId());
	}
	
	@When("^execute endpoint /forceddispatch/serviceAccountId/current$")
	public void testCurrentForcedDispatchEndpointByServiceAccountId(){
		response = request.when().get(base.getBaseURI() + "/forceddispatch/"+base.getServiceAccountId()+"/current");
	}
	
	@When("^execute endpoint /serviceAccounts/noc/serviceAccountId/health/conditions$")
	public void testNOCHealthConditionEndpointByServiceAccountId(){
		response = request.when().get(base.getBaseURI() + "/serviceAccounts/noc/"+base.getServiceAccountId()+"/health/conditions");
	}
	
	@When("^execute endpoint /serviceAccounts/noc/serviceAccountId/bills/current$")
	public void testNOCServiceAccountsCurrentBillsEndpointByServiceAccountId(){
		response = request.when().get(base.getBaseURI() + "/serviceAccounts/noc/"+base.getServiceAccountId()+"/bills/current");
	}
	
	@When("^execute endpoint /serviceAccounts/noc/serviceAccountId/bills/month/2017-08$")
	public void testNOCServiceAccountsCurrentMonthsBillEndpointByServiceAccountId(){
		response = request.when().get(base.getBaseURI() + "/serviceAccounts/noc/"+base.getServiceAccountId()+"/bills/month/2017-08");
	}
	
	@When("^execute endpoint /serviceAccounts/serviceAccountId/billPeriods/display$")
	public void testServiceAccountsBillPeriodsDisplayEndpointByServiceAccountId(){
		response = request.when().get(base.getBaseURI() + "/serviceAccounts/"+base.getServiceAccountId()+"/billPeriods/display");
	}
	
	@When("^execute endpoint /serviceAccounts/serviceAccountId/uptime/monthly$")
	public void testServiceAccountsUptimeMonthlyEndpointByServiceAccountId(){
		response = request.when().get(base.getBaseURI() + "/serviceAccounts/"+base.getServiceAccountId()+"/uptime/monthly");
	}
	
	@When("^execute endpoint /serviceAccounts/serviceAccountId/auxiliary/noc$")
	public void testServiceAccountsAuxiliaryNOCEndpointByServiceAccountId(){
		response = request.when().get(base.getBaseURI() + "/serviceAccounts/"+base.getServiceAccountId()+"/auxiliary/noc");
	}
	
	@When("^execute endpoint /serviceAccounts/serviceAccountId/firmware$")
	public void testServiceAccountsFirmwareEndpointByServiceAccountId(){
		response = request.when().get(base.getBaseURI() + "/serviceAccounts/"+base.getServiceAccountId()+"/firmware");
	}
	
	@When("^execute endpoint /serviceAccounts/serviceAccountId/pbi/noc$")
	public void testServiceAccountsPBINOCEndpointByServiceAccountId(){
		response = request.when().get(base.getBaseURI() + "/serviceAccounts/"+base.getServiceAccountId()+"/pbi/noc");
	}
	
	@When("^execute endpoint /serviceAccounts/noc/serviceAccountId/schedule/history$")
	public void testServiceAccountsNOCScheduleHistoryEndpointByServiceAccountId(){
		response = request.when().get(base.getBaseURI() + "/serviceAccounts/noc/"+base.getServiceAccountId()+"/schedule/history");
	}
	
	@When("^execute endpoint /serviceAccounts/noc/serviceAccountId/forcedDispatch/history$")
	public void testServiceAccountsNOCForcedDispatchHistoryEndpointByServiceAccountId(){
		response = request.when().get(base.getBaseURI() + "/serviceAccounts/noc/"+base.getServiceAccountId()+"/forcedDispatch/history");
	}
	
	@When("^execute endpoint /serviceAccounts/noc/serviceAccountId/health/configurations$")
	public void testServiceAccountsHealthConfigurationsEndpointByServiceAccountId(){
		response = request.when().get(base.getBaseURI() + "/serviceAccounts/noc/"+base.getServiceAccountId()+"/health/configurations");
	}
	
	@When("^execute endpoint /serviceAccounts/serviceAccountId/efficiency/bin$")
	public void testServiceAccountsEfficiencyBinByServiceAccountId(){
		response = request.when().get(base.getBaseURI() + "/serviceAccounts/"+base.getServiceAccountId()+"/efficiency/bin");
	}
	
	@And("^set minPower, maxPower queryParms for /serviceAccounts/serviceAccountId/powerLevel/cumulative$")
	public void testSetQueryParamsForServiceAccountsCumulativePowerLevelByServiceAccountId(){
		request = request.param("minPower", "1").param("maxPower", "99999");
		
	}
	
	@When("^execute endpoint /serviceAccounts/serviceAccountId/powerLevel/cumulative$")
	public void testServiceAccountsCumulativePowerLevelByServiceAccount(){
		response = request.when().get(base.getBaseURI() + "/serviceAccounts/"+base.getServiceAccountId()+"/powerLevel/cumulative");
	}
	
	@And("^set minPower, maxPower queryParms for /serviceAccounts/serviceAccountId/powerLevel/nominal$")
	public void testSetQueryParamsForServiceAccountsNominalPowerLevelByServiceAccountId(){
		request = request.param("minPower", "1").param("maxPower", "99999");		
	}
	
	@When("^execute endpoint /serviceAccounts/serviceAccountId/powerLevel/nominal$")
	public void testServiceAccountsNominalPowerLevelByServiceAccount(){
		response = request.when().get(base.getBaseURI() + "/serviceAccounts/"+base.getServiceAccountId()+"/powerLevel/nominal");
	}
		
	@And("^set minPower, maxPower queryParms for serviceAccounts/serviceAccountId/efficiency/bin scenario2$")
	public void testSetQueryParamsForServiceAccountsEfficiencyBinByServiceAccountIdScenario2(){
		request = request.param("minPower", "-99999").param("maxPower", "-1");		
	}	
	
	@And("^set minPower, maxPower queryParms for serviceAccounts/serviceAccountId/efficiency/bin scenario1$")
	public void testSetQueryParamsForServiceAccountsEfficiencyBinByServiceAccountIdScenario1(){
		request = request.param("minPower", "1").param("maxPower", "99999");		
	}
	
	@And("^set startTime, endTime, duration, source as Operational, Forecast and UtilityAPI, tags as power.grid, power.facility, power.battery, power.pre_battery_grid, power.control.maximum, and power.control.target queryParms for /serviceAccounts/serviceAccountId/intervals/frontend scenario1$")
	public void testSetQueryParamsForServiceAccountYearlyIntervalEndpointByServiceAccountIdScenario1(){
		request = request.param("startTime", base.getStartDate()).param("endTime", base.getEndDate()).param("duration", "900").param("source", "Operational").param("source", "Forecast").param("source", "UtilityAPI").param("tag","power.grid").param("tag","power.facility").param("tag","power.battery").param("tag","power.pre_battery_grid").param("tag","power.control.maximum").param("tag","power.control.target");
	}
	
	@And("^set startTime, endTime, type queryParms for /serviceAccounts/serviceAccountId/intervals/adaptive$")
	public void testSetQueryParamsForServiceAccountIntervalEndpointByServiceAccountIdAdaptive(){
		request = request.param("startTime", base.getStartDate()).param("endTime", base.getEndDate()).param("type", "TOUPeriod");		
	}	
	
	@And("^set startTime, endTime, duration, source as Operational, tags as energy.battery.current, energy.battery.maximum, and energy.battery.target queryParms for /serviceAccounts/serviceAccountId/intervals/frontend scenario2$")
	public void testSetQueryParamsForServiceAccountYearlyIntervalEndpointByServiceAccountIdScenario2(){
		request = request.param("startTime", base.getStartDate()).param("endTime", base.getEndDate()).param("duration", "900").param("source", "Operational").param("tag","energy.battery.current").param("tag","energy.battery.maximum").param("tag","energy.battery.target");		
	}
}