package com.amsarmada.qa.automation.restapi.tests;

import org.testng.annotations.Test;

import com.amsarmada.qa.automation.util.TestUtil;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
/**
 * @author mtulugu
 *
 */
public class ConditionMonitorEndpoints extends TestUtil{

		@Test(priority = 1, enabled = true)
		public void testGetConditionMonitorEndpointForAllGateways() {			
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/conditionMonitor")
						.then().assertThat().statusCode(200)
							.and().assertThat().body("gateways.gatewayId", hasItem(Integer.parseInt(getGatewayIdForServiceAccountId())));		
		}
		
		@Test(priority = 2, enabled = true)
		public void testGetAllConditionMonitorConfigurationsEndpoint() {			
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/configurations")
						.then().assertThat().statusCode(200)
							.and().assertThat().body("type", hasItem("event_schedule_creation_threshold_sec"));		
		}
		
		@Test(priority = 3, enabled = true)
		public void testGetAllConditionMonitorConfigurationsEndpointByGatewayId() {			
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/configurations/"+getGatewayIdForServiceAccountId())
						.then().assertThat().statusCode(200)
							.and().assertThat().extract().body().asString().contains("event_schedule_creation_threshold_sec");		
		}
		
		@Test(priority = 4, enabled = true)
		public void testGetConditionMonitorHistoryEndpointByGatewayIdAndTypeGatewayNotConnected() {			
						//givenContentTypeAndHeader()
			given().contentType("application/json")
			.and().header("Authorization", getAuthToken())
							.and().param("type", "gateway_not_connected")
						.when().get(getBaseURI() + "/gateways/"+getGatewayIdForServiceAccountId()+"/conditions")
						.then().assertThat().statusCode(200)
						.and().assertThat().body("gatewayId", hasItem(Integer.parseInt(getGatewayIdForServiceAccountId())));		
						//TODO: Cover all other conditions
		}
		@Test(priority = 5, enabled = true)
		public void testGetLatestConditionEndpointByGatewayIdAndTypeGatewayNotConnected() {			
						//givenContentTypeAndHeader()
			given().contentType("application/json")
			.and().header("Authorization", getAuthToken())
							.and().param("type", "gateway_not_connected")
						.when().get(getBaseURI() + "/gateways/"+getGatewayIdForServiceAccountId()+"/conditions")
						.then().assertThat().statusCode(200)
						.and().assertThat().body("gatewayId", hasItem(Integer.parseInt(getGatewayIdForServiceAccountId())));		
						//TODO: Cover all other conditions
		}

		@Test(priority = 6, enabled = true)
		public void testGetCurrentConditionEndpointByGatewayId() {			
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/gateways/"+getGatewayIdForServiceAccountId()+"/conditions/current")
						.then().assertThat().statusCode(200)
						.and().assertThat().body("gatewayId", hasItem(Integer.parseInt(getGatewayIdForServiceAccountId())));		
		}

		@Test(priority = 7, enabled = true)
		public void testGetGlobalLatestConditionEndpointByConditionType() {			
						//givenContentTypeAndHeader()
			given().contentType("application/json")
			.and().header("Authorization", getAuthToken())
							.and().param("type", "gateway_not_connected")
						.when().get(getBaseURI() + "/conditions/global/latest")
						.then().assertThat().statusCode(isOneOf(200,204));
						//TODO: WHy 204 and how to validate response
						//.and().assertThat().body("gatewayId", hasItem(Integer.parseInt(getGatewayIdForServiceAccountId())));		
		}
		@Test(priority = 8, enabled = true)
		public void testGetCurrentIssuesEndpointByGatewayId() {			
						givenContentTypeAndHeader()
							.and().param("gatewayId", getGatewayIdForServiceAccountId())
							.and().param("startTime", getStartDate())
							.and().param("endTime", getEndDate())
						.when().get(getBaseURI() + "/issues")
						.then().assertThat().statusCode(200)
						.and().assertThat().body("gatewayId", hasItem(Integer.parseInt(getGatewayIdForServiceAccountId())));		
		}

}
