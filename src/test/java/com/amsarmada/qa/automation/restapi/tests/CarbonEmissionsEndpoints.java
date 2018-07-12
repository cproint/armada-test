package com.amsarmada.qa.automation.restapi.tests;

import org.testng.annotations.Test;

import com.amsarmada.qa.automation.util.TestUtil;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
/**
 * @author mtulugu
 *
 */
public class CarbonEmissionsEndpoints extends TestUtil{

		@Test(priority = 1, enabled = true)
		public void testGetCarbonEmissionEndpointByBalancingAuthorityIdAndMarketType() {			
						//givenContentTypeAndHeader()
			given().contentType("application/json")
			.and().header("Authorization", getAuthToken())
							.and().param("balancingAuthorityId", getBalancingAuthorityId())
							.and().param("market", getMarketType())
							.and().param("type", "Marginal")
						.when().get(getBaseURI() + "/carbonEmissions/latest")
						.then().assertThat().statusCode(200).log().ifValidationFails()
							.and().assertThat().body("balancingAuthorityId", equalTo(Integer.parseInt(getBalancingAuthorityId())));		
		}
		
		@Test(priority = 2, enabled = true)
		public void testGetCarbonEmissionEndpointByDateRange() {			
						//givenContentTypeAndHeader()
			given().contentType("application/json")
			.and().header("Authorization", getAuthToken())
							.and().param("balancingAuthorityId", getBalancingAuthorityId())
							.and().param("startTime", getStartDate())
							.and().param("endTime", getEndDate())
							.and().param("market", getMarketType())
							.and().param("type", "Marginal")
						.when().get(getBaseURI() + "/carbonEmissions")
						.then().assertThat().statusCode(200).log().ifValidationFails()
							.and().assertThat().body("balancingAuthorityId", hasItem(Integer.parseInt(getBalancingAuthorityId())));		
		}
		//TODO: Cover other market Types / Nodes


}
