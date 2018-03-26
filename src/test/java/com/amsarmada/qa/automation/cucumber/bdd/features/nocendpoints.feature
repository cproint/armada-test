Feature: REST API testing using Java/REST-Assured/Cucumber BDD framework - NOC Endpoints

Background: Test all NOC endpoints as specified in https://advmicrogrid.atlassian.net/browse/AMS-1804 
	Given contentType and authrization params for endpoint
	
Scenario: Test {BASE_URL}/users
	When execute endpoint /users
	Then verify status code for NOC endpoint is "200"

Scenario: Test {BASE_URL}/events/dispatch
	When execute endpoint /events/dispatch
	Then verify status code for NOC endpoint is "200"
      	
Scenario: Test {BASE_URL}/noc/contracts
 	When execute endpoint /noc/contracts
	Then verify status code for NOC endpoint is "200"

Scenario: Test {BASE_URL}/hostCustomers/noc
	When execute endpoint /hostCustomers/noc
	Then verify status code for NOC endpoint is "200"
      	
Scenario: Test {BASE_URL}/noc/severities
	When execute endpoint /noc/severities
	Then verify status code for NOC endpoint is "200"

Scenario: Test {BASE_URL}/noc/issues
	When execute endpoint /noc/issues
	Then verify status code for NOC endpoint is "200"

Scenario: Test {BASE_URL}/serviceAccounts/noc
	When execute endpoint /serviceAccounts/noc
	Then verify status code for NOC endpoint is "200"
	
Scenario: Test {BASE_URL}/contracts/customer/name/customerName
	When execute endpoint /contracts/customer/name/customerName
	Then verify status code for NOC endpoint is "200"
	
Scenario: Test {BASE_URL}/serviceAccounts/serviceAccountId/intervals/frontend scenario1
	And set startTime, endTime, duration, source as Operational, Forecast and UtilityAPI, tags as power.grid, power.facility, power.battery, power.pre_battery_grid, power.control.maximum, and power.control.target queryParms for /serviceAccounts/serviceAccountId/intervals/frontend scenario1	
	When execute endpoint /serviceAccounts/serviceAccountId/intervals/frontend 
	Then verify status code for NOC endpoint is "200"
     	
Scenario: Test {BASE_URL}/serviceAccounts/serviceAccountId/intervals/frontend scenario2
 	And set startTime, endTime, duration, source as Operational, tags as energy.battery.current, energy.battery.maximum, and energy.battery.target queryParms for /serviceAccounts/serviceAccountId/intervals/frontend scenario2	
 	When execute endpoint /serviceAccounts/serviceAccountId/intervals/frontend
	Then verify status code for NOC endpoint is "200"

Scenario: Test {BASE_URL}/serviceAccounts/serviceAccountId/intervals/adaptive
	And set startTime, endTime, type queryParms for /serviceAccounts/serviceAccountId/intervals/adaptive
	When execute endpoint /serviceAccounts/serviceAccountId/intervals/adaptive
	Then verify status code for NOC endpoint is "200"
      	
Scenario: Test {BASE_URL}/serviceAccounts/noc/serviceAccountId
	When execute endpoint /serviceAccounts/noc/serviceAccountId
	Then verify status code for NOC endpoint is "200"

Scenario: Test {BASE_URL}/forceddispatch/serviceAccountId/current
	When execute endpoint /forceddispatch/serviceAccountId/current
	Then verify status code for NOC endpoint is "204"

Scenario: Test {BASE_URL}/serviceAccounts/noc/serviceAccountId/health/conditions
	When execute endpoint /serviceAccounts/noc/serviceAccountId/health/conditions
	Then verify status code for NOC endpoint is "200"
      	
 Scenario: Test {BASE_URL}/serviceAccounts/noc/serviceAccountId/bills/current
	When execute endpoint /serviceAccounts/noc/serviceAccountId/bills/current
	Then verify status code for NOC endpoint is "200"

Scenario: Test {BASE_URL}/serviceAccounts/noc/serviceAccountId/bills/month/2017-08
	When execute endpoint /serviceAccounts/noc/serviceAccountId/bills/month/2017-08
	Then verify status code for NOC endpoint is "200"
		
Scenario: Test {BASE_URL}/serviceAccounts/serviceAccountId/billPeriods/display
	When execute endpoint /serviceAccounts/serviceAccountId/billPeriods/display
	Then verify status code for NOC endpoint is "200"

Scenario: Test {BASE_URL}/serviceAccounts/serviceAccountId/efficiency/bin scenario1
	And set minPower, maxPower queryParms for serviceAccounts/serviceAccountId/efficiency/bin scenario1
	When execute endpoint /serviceAccounts/serviceAccountId/efficiency/bin
	Then verify status code for NOC endpoint is "200"
	     	
Scenario: Test {BASE_URL}/serviceAccounts/serviceAccountId/efficiency/bin scenario2
	And set minPower, maxPower queryParms for serviceAccounts/serviceAccountId/efficiency/bin scenario2
	When execute endpoint /serviceAccounts/serviceAccountId/efficiency/bin
	Then verify status code for NOC endpoint is "200"

Scenario: Test {BASE_URL}/serviceAccounts/serviceAccountId/powerLevel/cumulative
	And set minPower, maxPower queryParms for /serviceAccounts/serviceAccountId/powerLevel/cumulative
	When execute endpoint /serviceAccounts/serviceAccountId/powerLevel/cumulative
	Then verify status code for NOC endpoint is "200"

Scenario: Test {BASE_URL}/serviceAccounts/serviceAccountId/powerLevel/nominal
	And set minPower, maxPower queryParms for /serviceAccounts/serviceAccountId/powerLevel/nominal
	When execute endpoint /serviceAccounts/serviceAccountId/powerLevel/nominal
	Then verify status code for NOC endpoint is "200"

Scenario: Test {BASE_URL}/serviceAccounts/serviceAccountId/uptime/monthly
	When execute endpoint /serviceAccounts/serviceAccountId/uptime/monthly
	Then verify status code for NOC endpoint is "200"
      	
Scenario: Test {BASE_URL}/serviceAccounts/serviceAccountId/auxiliary/noc
	When execute endpoint /serviceAccounts/serviceAccountId/auxiliary/noc
	Then verify status code for NOC endpoint is "200"

Scenario: Test {BASE_URL}/serviceAccounts/serviceAccountId/firmware
	When execute endpoint /serviceAccounts/serviceAccountId/firmware
	Then verify status code for NOC endpoint is "200"
	
Scenario: Test {BASE_URL}/serviceAccounts/serviceAccountId/pbi/noc
	When execute endpoint /serviceAccounts/serviceAccountId/pbi/noc
	Then verify status code for NOC endpoint is "200"
      	 
Scenario: Test {BASE_URL}/serviceAccounts/noc/serviceAccountId/schedule/history
	When execute endpoint /serviceAccounts/noc/serviceAccountId/schedule/history
	Then verify status code for NOC endpoint is "200"
	
Scenario: Test {BASE_URL}/serviceAccounts/noc/serviceAccountId/forcedDispatch/history
	When execute endpoint /serviceAccounts/noc/serviceAccountId/forcedDispatch/history
	Then verify status code for NOC endpoint is "200"
	
Scenario: Test {BASE_URL}/serviceAccounts/noc/serviceAccountId/health/configurations
	When execute endpoint /serviceAccounts/noc/serviceAccountId/health/configurations
	Then verify status code for NOC endpoint is "200"