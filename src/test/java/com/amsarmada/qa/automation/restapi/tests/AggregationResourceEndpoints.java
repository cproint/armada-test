package com.amsarmada.qa.automation.restapi.tests;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItem;

import org.testng.annotations.Test;

import com.amsarmada.qa.automation.util.TestUtil;
/**
 * @author mtulugu
 *
 */
public class AggregationResourceEndpoints extends TestUtil{

		@Test(priority = 1, enabled = true)
		public void testGetCombinedBatteryPowerOutputEndpointByAggregationResourceId() {						
					givenContentTypeAndHeader()
					.when().get(baseURI + "/aggregationResources/" + getAggregationResourceId())
					.then().assertThat().statusCode(200)
						.and().extract().body().asString().contains("batteryKW");			
		}

		@Test(priority = 2, enabled = true)
		public void testGetAllAggregationResourcesEndpointd() {						
					givenContentTypeAndHeader()
					.when().get(baseURI + "/aggregationResources")
					.then().assertThat().statusCode(200)
					.and().assertThat().body("aggregationResourceId", hasItem(Integer.parseInt(getAggregationResourceId())));		
		}
		
		@Test(priority = 3, enabled = true)
		public void testGetAllAggregationResourcesEndpointdByAggregationResourceId() {						
					givenContentTypeAndHeader()
					.when().get(baseURI + "/aggregationResources/"+getAggregationResourceId())
					.then().assertThat().statusCode(200)
					.and().assertThat().content("aggregationResourceId", equalTo(1));		
		}
}
