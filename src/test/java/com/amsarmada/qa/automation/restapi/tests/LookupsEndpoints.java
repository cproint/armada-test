package com.amsarmada.qa.automation.restapi.tests;


import java.util.Map;

import org.testng.annotations.Test;

import com.amsarmada.qa.automation.util.TestUtil;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
/**
 * @author mtulugu
 *
 */
public class LookupsEndpoints extends TestUtil{
	Map<String, String> genabilityLookupIdAndName = getLookupIdAndLookupName();

		@Test(priority = 1, enabled = true)
		public void testGetGenabilityLookupEndpointByLookupId() {	
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/lookups/"+genabilityLookupIdAndName.get("genabilityLookupId"))
						.then().assertThat().statusCode(200)
						.and().assertThat().body("lookupId", equalTo(genabilityLookupIdAndName.get("genabilityLookupId")));		
		}
		
		@Test(priority = 2, enabled = true)
		public void testGetGenabilityLookupEndpointByLookupName() {
						//TODO: AMS-3638
			//givenContentTypeAndHeader()
			given().contentType("application/json")
				.and().header("Authorization", getAuthToken())

						.when().get(getBaseURI() + "/lookups/property/"+genabilityLookupIdAndName.get("genabilityLookupName"))
						.then().assertThat().statusCode(200).log().all()
						.and().assertThat().body("propertyKey", equalTo(genabilityLookupIdAndName.get("genabilityLookupName")));		
		}
}
