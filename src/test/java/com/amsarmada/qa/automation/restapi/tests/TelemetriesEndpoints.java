package com.amsarmada.qa.automation.restapi.tests;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import com.amsarmada.qa.automation.util.TestUtil;
/**
 * @author mtulugu
 *
 */
public class TelemetriesEndpoints extends TestUtil{

		@Test(priority = 1, enabled = true)
		public void testGetLatestTelemtriesEndpointByGatewayId() {
			
				assertTrue(givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/telemetries/"+getGatewayIdForServiceAccountId()+"/latest")
						.then().assertThat().statusCode(200)
						.and().assertThat().extract().body().asString().contains("STST-SM-0089"));
	
		}
	
		@Test(priority = 2, enabled = true)
		public void testGetUserEndpointByUserId() {			
						givenContentTypeAndHeader()
							.and().param("startTime", getStartDate())
							.and().param("endTime", getEndDate())
							.and().param("isValid", "true")
						.when().get(getBaseURI() + "/telemetries/"+getGatewayIdForServiceAccountId())
						.then().assertThat().statusCode(200)
							.and().assertThat().extract().body().asString().contains("STST-SM-0089");
		}

}
