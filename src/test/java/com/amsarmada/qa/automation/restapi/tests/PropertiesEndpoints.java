package com.amsarmada.qa.automation.restapi.tests;

import org.testng.annotations.Test;

import com.amsarmada.qa.automation.util.TestUtil;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
/**
 * @author mtulugu
 *
 */
public class PropertiesEndpoints extends TestUtil{

		@Test(priority = 1, enabled = true)
		public void testGetIntendedScheduleEndpointByServiveAccountId() {	
								//TODO: AMS-4456
			//givenContentTypeAndHeader()
			given().contentType("application/json")
				.and().header("Authorization", getAuthToken())

								.when().get(getBaseURI() + "/properties/range")
								.then().assertThat().statusCode(200)
									.and().assertThat().content("entityType", hasItem("LSE"));		
		}
		
		@Test(priority = 2, enabled = true)
		public void testGetAnimatedScheduleEndpointByServiveAccountId() {	
					givenContentTypeAndHeader()
						.and().param("startTime", getStartDate())
						.and().param("endTime", getEndDate())
					.when().get(getBaseURI() + "/properties/"+getGenabilityKeyName())
					.then().assertThat().statusCode(200)
					.and().assertThat().content("entityType", equalTo("LSE"));		
		}
				

		

}
