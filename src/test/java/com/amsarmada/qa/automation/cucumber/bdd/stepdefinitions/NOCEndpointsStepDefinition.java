package com.amsarmada.qa.automation.cucumber.bdd.stepdefinitions;

import com.amsarmada.qa.automation.util.TestUtil;

import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
/**
 * @author mtulugu
 *
 */
public class NOCEndpointsStepDefinition extends TestUtil {
	
	@When("^execute endpoint /users$")
	public void testUserEndpointByCurrentUser(){
		response = givenContentTypeAndHeader().when().get(getBaseURI() + "/users");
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
		response = givenContentTypeAndHeader().when().get(getBaseURI() + "/events/dispatch");
	}
	
	@When("^execute endpoint /noc/contracts$")
	public void testNOCContractsEndpoint(){
		response = givenContentTypeAndHeader().when().get(getBaseURI() + "/noc/contracts");
	}
	
	@When("^execute endpoint /hostCustomers/noc$")
	public void testHostCustomersNOCEndpoint(){
		response = givenContentTypeAndHeader().when().get(getBaseURI() + "/hostCustomers/noc");
	}
	
	@When("^execute endpoint /noc/severities$")
	public void testNOCSeveritiesEndpoint(){
		response = givenContentTypeAndHeader().when().get(getBaseURI() + "/noc/severities");
	}
	
	@When("^execute endpoint /noc/issues$")
	public void testNOCIssuesEndpoint(){
		response = givenContentTypeAndHeader().when().get(getBaseURI() + "/noc/issues");
	}
	
	@When("^execute endpoint /serviceAccounts/noc$")
	public void testServiceAccountsNOCEndpoint(){
		response = givenContentTypeAndHeader().when().get(getBaseURI() + "/serviceAccounts/noc");
	}
	
	@When("^execute endpoint /contracts/customer/name/customerName$")
	public void testCustomerContractsEndpointByCustomerName(){
		response = givenContentTypeAndHeader().when().get(getBaseURI() + "/contracts/customer/name/IEUA");
	}
	
	@When("^execute endpoint /serviceAccounts/serviceAccountId/intervals/frontend$")
	public void testServiceAccountIntervalsEndpointByServiceAccountIdFrontEnd(){
		response = givenContentTypeAndHeader().when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/intervals/frontend");
	}
	
	@When("^execute endpoint /serviceAccounts/serviceAccountId/intervals/adaptive$")
	public void testServiceAccountIntervalsEndpointByServiceAccountIdAdaptive(){
		response = givenContentTypeAndHeader().when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/intervals/adaptive");
	}
	
	@When("^execute endpoint /serviceAccounts/noc/serviceAccountId$")
	public void testServiceAccountsNOCEndpointByServiceAccountId(){
		response = givenContentTypeAndHeader().when().get(getBaseURI() + "/serviceAccounts/noc/"+getServiceAccountId());
	}
	
	@When("^execute endpoint /forceddispatch/serviceAccountId/current$")
	public void testCurrentForcedDispatchEndpointByServiceAccountId(){
		response = givenContentTypeAndHeader().when().get(getBaseURI() + "/forceddispatch/"+getServiceAccountId()+"/current");
	}
	
	@When("^execute endpoint /serviceAccounts/noc/serviceAccountId/health/conditions$")
	public void testNOCHealthConditionEndpointByServiceAccountId(){
		response = givenContentTypeAndHeader().when().get(getBaseURI() + "/serviceAccounts/noc/"+getServiceAccountId()+"/health/conditions");
	}
	
	@When("^execute endpoint /serviceAccounts/noc/serviceAccountId/bills/current$")
	public void testNOCServiceAccountsCurrentBillsEndpointByServiceAccountId(){
		response = givenContentTypeAndHeader().when().get(getBaseURI() + "/serviceAccounts/noc/"+getServiceAccountId()+"/bills/current");
	}
	
	@When("^execute endpoint /serviceAccounts/noc/serviceAccountId/bills/month/2017-08$")
	public void testNOCServiceAccountsCurrentMonthsBillEndpointByServiceAccountId(){
		response = givenContentTypeAndHeader().when().get(getBaseURI() + "/serviceAccounts/noc/"+getServiceAccountId()+"/bills/month/2017-08");
	}
	
	@When("^execute endpoint /serviceAccounts/serviceAccountId/billPeriods/display$")
	public void testServiceAccountsBillPeriodsDisplayEndpointByServiceAccountId(){
		response = givenContentTypeAndHeader().when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/billPeriods/display");
	}
	
	@When("^execute endpoint /serviceAccounts/serviceAccountId/uptime/monthly$")
	public void testServiceAccountsUptimeMonthlyEndpointByServiceAccountId(){
		response = givenContentTypeAndHeader().when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/uptime/monthly");
	}
	
	@When("^execute endpoint /serviceAccounts/serviceAccountId/auxiliary/noc$")
	public void testServiceAccountsAuxiliaryNOCEndpointByServiceAccountId(){
		response = givenContentTypeAndHeader().when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/auxiliary/noc");
	}
	
	@When("^execute endpoint /serviceAccounts/serviceAccountId/firmware$")
	public void testServiceAccountsFirmwareEndpointByServiceAccountId(){
		response = givenContentTypeAndHeader().when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/firmware");
	}
	
	@When("^execute endpoint /serviceAccounts/serviceAccountId/pbi/noc$")
	public void testServiceAccountsPBINOCEndpointByServiceAccountId(){
		response = givenContentTypeAndHeader().when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/pbi/noc");
	}
	
	@When("^execute endpoint /serviceAccounts/noc/serviceAccountId/schedule/history$")
	public void testServiceAccountsNOCScheduleHistoryEndpointByServiceAccountId(){
		response = givenContentTypeAndHeader().when().get(getBaseURI() + "/serviceAccounts/noc/"+getServiceAccountId()+"/schedule/history");
	}
	
	@When("^execute endpoint /serviceAccounts/noc/serviceAccountId/forcedDispatch/history$")
	public void testServiceAccountsNOCForcedDispatchHistoryEndpointByServiceAccountId(){
		response = givenContentTypeAndHeader().when().get(getBaseURI() + "/serviceAccounts/noc/"+getServiceAccountId()+"/forcedDispatch/history");
	}
	
	@When("^execute endpoint /serviceAccounts/noc/serviceAccountId/health/configurations$")
	public void testServiceAccountsHealthConfigurationsEndpointByServiceAccountId(){
		response = givenContentTypeAndHeader().when().get(getBaseURI() + "/serviceAccounts/noc/"+getServiceAccountId()+"/health/configurations");
	}
	
	@When("^execute endpoint /serviceAccounts/serviceAccountId/efficiency/bin$")
	public void testServiceAccountsEfficiencyBinByServiceAccountId(){
		response = givenContentTypeAndHeader().when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/efficiency/bin");
	}
	
	@And("^set minPower, maxPower queryParms for /serviceAccounts/serviceAccountId/powerLevel/cumulative$")
	public void testSetQueryParamsForServiceAccountsCumulativePowerLevelByServiceAccountId(){
		request = request.param("minPower", "1").param("maxPower", "99999");
		
	}
	
	@When("^execute endpoint /serviceAccounts/serviceAccountId/powerLevel/cumulative$")
	public void testServiceAccountsCumulativePowerLevelByServiceAccount(){
		response = givenContentTypeAndHeader().when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/powerLevel/cumulative");
	}
	
	@And("^set minPower, maxPower queryParms for /serviceAccounts/serviceAccountId/powerLevel/nominal$")
	public void testSetQueryParamsForServiceAccountsNominalPowerLevelByServiceAccountId(){
		request = request.param("minPower", "1").param("maxPower", "99999");		
	}
	
	@When("^execute endpoint /serviceAccounts/serviceAccountId/powerLevel/nominal$")
	public void testServiceAccountsNominalPowerLevelByServiceAccount(){
		response = givenContentTypeAndHeader().when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/powerLevel/nominal");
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
		request = request.param("startTime", getStartDate()).param("endTime", getEndDate()).param("duration", "900").param("source", "Operational").param("source", "Forecast").param("source", "UtilityAPI").param("tag","power.grid").param("tag","power.facility").param("tag","power.battery").param("tag","power.pre_battery_grid").param("tag","power.control.maximum").param("tag","power.control.target");
	}
	
	@And("^set startTime, endTime, type queryParms for /serviceAccounts/serviceAccountId/intervals/adaptive$")
	public void testSetQueryParamsForServiceAccountIntervalEndpointByServiceAccountIdAdaptive(){
		request = request.param("startTime", getStartDate()).param("endTime", getEndDate()).param("type", "TOUPeriod");		
	}	
	
	@And("^set startTime, endTime, duration, source as Operational, tags as energy.battery.current, energy.battery.maximum, and energy.battery.target queryParms for /serviceAccounts/serviceAccountId/intervals/frontend scenario2$")
	public void testSetQueryParamsForServiceAccountYearlyIntervalEndpointByServiceAccountIdScenario2(){
		request = request.param("startTime", getStartDate()).param("endTime", getEndDate()).param("duration", "900").param("source", "Operational").param("tag","energy.battery.current").param("tag","energy.battery.maximum").param("tag","energy.battery.target");		
	}
}