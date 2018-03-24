package com.amsarmada.qa.automation.restapi.tests;

import org.testng.annotations.Test;

import com.amsarmada.qa.automation.util.TestUtil;

import static org.hamcrest.Matchers.*;

public class CarbonEmissionsEndpoints extends TestUtil{

		@Test(priority = 1, enabled = true)
		public void testGetCarbonEmissionEndpointByBalancingAuthorityIdAndMarketType() {			
						givenContentTypeAndHeader()
							.and().param("balancingAuthorityId", getBalancingAuthorityId())
							.and().param("market", getMarketType())
							.and().param("type", "Marginal")
						.when().get(getBaseURI() + "/carbonEmissions/latest")
						.then().assertThat().statusCode(200)
							.and().assertThat().body("balancingAuthorityId", equalTo(Integer.parseInt(getBalancingAuthorityId())));		
		}
		
		@Test(priority = 2, enabled = true)
		public void testGetCarbonEmissionEndpointByDateRange() {			
						givenContentTypeAndHeader()
							.and().param("balancingAuthorityId", getBalancingAuthorityId())
							.and().param("startTime", getStartDate())
							.and().param("endTime", getEndDate())
							.and().param("market", getMarketType())
							.and().param("type", "Marginal")
						.when().get(getBaseURI() + "/carbonEmissions")
						.then().assertThat().statusCode(200)
							.and().assertThat().body("balancingAuthorityId", hasItem(Integer.parseInt(getBalancingAuthorityId())));		
		}
		//TODO: Cover other market Types / Nodes


}
