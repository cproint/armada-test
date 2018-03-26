Feature: REST API testing using Java/REST-Assured/Cucumber BDD framework - HCP Endpoints

Background: Test all HCP endpoints as specified in https://advmicrogrid.atlassian.net/browse/AMS-1804 
	Given contentType and authrization params for endpoint
	
Scenario: Test {BASE_URL}/users/current
	When execute endpoint /users/current
	Then verify status code for HCP endpoint is "200"

#Covered in NOC endpoint feature
#Scenario: Test {BASE_URL}/users
#	When execute endpoint /users
#	Then verify status code for HCP endpoint is "200"
      	
Scenario: Test {BASE_URL}/assets/images/3030753494.png
 	When execute endpoint /assets/images/3030753494.png
	Then verify status code for HCP endpoint is "200"

Scenario: Test {BASE_URL}/hostCustomers/hostCustomerId
	When execute endpoint /hostCustomers/hostCustomerId
	Then verify status code for HCP endpoint is "200"
      	
Scenario: Test {BASE_URL}/serviceAccounts/operational
	When execute endpoint /serviceAccounts/operational
	Then verify status code for HCP endpoint is "200"

#Covered in NOC endpoint feature
#Scenario: Test {BASE_URL}/serviceAccounts/serviceAccountId/billPeriods/display
#	When execute endpoint /serviceAccounts/serviceAccountId/billPeriods/display
#	Then verify status code for HCP endpoint is "200"

Scenario: Test {BASE_URL}/serviceAccounts/serviceAccountId/events
	When execute endpoint /serviceAccounts/serviceAccountId/events
	Then verify status code for HCP endpoint is "200"
      	
Scenario: Test {BASE_URL}/serviceAccounts/{serviceAccountId}/intervals/yearly
	And set startTime and endTime queryParms for /serviceAccounts/serviceAccountId/intervals/yearly  
	When execute endpoint /serviceAccounts/serviceAccountId/intervals/yearly
	Then verify status code for HCP endpoint is "200"
      	
Scenario: Test {BASE_URL}/serviceAccounts/{serviceAccountId}/intervals/monthly
	And set startTime and endTime queryParms for /serviceAccounts/serviceAccountId/intervals/monthly  
	When execute endpoint /serviceAccounts/serviceAccountId/intervals/monthly
	Then verify status code for HCP endpoint is "200"

Scenario: Test {BASE_URL}/serviceAccounts/{serviceAccountId}/intervals scenario_1
	And set startTime, endTime, tags as power.grid, power.battery, power.gen.combined, and power.facility , and source as Operational Minute for scenario_1
	When execute endpoint /serviceAccounts/serviceAccountId/intervals
	Then verify status code for HCP endpoint is "200"
	
#TODO: This scenario fails if source is mentioned as Operational Minute as Source. In Swagger it works just fine. Needs to investigate later 
Scenario: Test {BASE_URL}/serviceAccounts/{serviceAccountId}/intervals scenario_2
	And set startTime, endTime, tag as ratio.battery.charge, and source as Operational Minute for scenario_2
	When execute endpoint /serviceAccounts/serviceAccountId/intervals
	Then verify status code for HCP endpoint is "200"
	
Scenario: Test {BASE_URL}/serviceAccounts/{serviceAccountId}/intervals scenario_3
	And set startTime, endTime, tags as price.realtime and price.dayahead, and source as Operational for scenario_3
	When execute endpoint /serviceAccounts/serviceAccountId/intervals
	Then verify status code for HCP endpoint is "200"

Scenario: Test {BASE_URL}/serviceAccounts/{serviceAccountId}/intervals scenario_4
	And set startTime, endTime, tag as carbon.marginal.dahr, and source as Operational for scenario_4
	When execute endpoint /serviceAccounts/serviceAccountId/intervals
	Then verify status code for HCP endpoint is "200"
      	
Scenario: Test {BASE_URL}/serviceAccounts/{serviceAccountId}/intervals scenario_5
	And set startTime, endTime, tags as power.grid and power.pre_battery_grid, and sources as UtilityAPI and Operational for scenario_5
	When execute endpoint /serviceAccounts/serviceAccountId/intervals
	Then verify status code for HCP endpoint is "200"
      	
 Scenario: Test {BASE_URL}/serviceAccounts/{serviceAccountId}/intervals scenario_6
	And set startTime, endTime, tags as power.grid and power.pre_battery_grid, and source as Billing for scenario_6
	When execute endpoint /serviceAccounts/serviceAccountId/intervals
	Then verify status code for HCP endpoint is "200"
      	
Scenario: Test {BASE_URL}/serviceAccounts/{serviceAccountId}/intervals scenario_7
	And set startTime, endTime, tags as power.grid, power.facility, power.battery, power.gen.combined, and carbon.marginal.dahr, and source as Operational for scenario_7
	When execute endpoint /serviceAccounts/serviceAccountId/intervals
	Then verify status code for HCP endpoint is "200"
          	
Scenario: Test {BASE_URL}/serviceAccounts/{serviceAccountId}/intervals scenario_8
	And set startTime, endTime, tags as power.grid.breakdown.bio, power.grid.breakdown.geothermal, power.grid.breakdown.hydro, power.grid.breakdown.nuclear, power.grid.breakdown.solar, power.grid.breakdown.thermal, power.grid.breakdown.wind, power.pre_battery_grid, power.grid.breakdown.other, power.pre_battery_grid, and power.gen.combined, and source as Operational for scenario_8
	When execute endpoint /serviceAccounts/serviceAccountId/intervals
	Then verify status code for HCP endpoint is "200"