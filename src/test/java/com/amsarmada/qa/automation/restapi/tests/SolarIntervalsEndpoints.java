package com.amsarmada.qa.automation.restapi.tests;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static org.testng.Assert.assertTrue;

import com.amsarmada.qa.automation.util.TestUtil;


import java.util.Map;

/**
 * @author mtulugu
 *
 */
public class SolarIntervalsEndpoints extends TestUtil{
	Map<String, String> latitudeAndLongitude = getLatitudeAndLongitudeForServiceAccount();

		@Test(priority = 1, enabled = true)
		public void testGetSolarIntervalEndpointByServiveAccountId() {			
						assertTrue(givenContentTypeAndHeader()
								.when().get(getBaseURI() + "/solarIntervals/"+getServiceAccountId())
								.then().assertThat().statusCode(200)
								.and().assertThat().extract().body().jsonPath().getString("hourFromStartOfModelYear").length() > 0);
		//TODO the above validation

		}
		
		@Test(priority = 2, enabled = true)
		public void testGetSolarIntervalEndpointBySolarIntervalLocationId() {			

			
			assertTrue(givenContentTypeAndHeader()
					.and().param("startTime", getStartDate())
					.and().param("endTime", getEndDate())
					.and().param("timezone", "America/Los_Angeles")
					.when().get(getBaseURI() + "/solarIntervals/solarIntervalLocation/"+getSolarIntervalLocationId())
			.then().assertThat().statusCode(200)
			.and().assertThat().extract().body().jsonPath().getString("hourFromStartOfModelYear").length() > 0);

		}
				
		@Test(priority = 3, enabled = true)
		public void testGetSolarIntervalEndpointByClosestSource() {			
			
			//givenContentTypeAndHeader()
			given().contentType("application/json")
				.and().header("Authorization", getAuthToken())
						.and().param("latitude", latitudeAndLongitude.get("latitude"))
						.and().param("longitude", latitudeAndLongitude.get("longitude"))
						.and().param("source", "pvwatts")
						.and().param("pvType", "fixed_axis")
						.and().param("numLocations", "1")
					.when().get(getBaseURI() + "/solarIntervals/solarIntervalLocation/closest")
					.then().assertThat().statusCode(200)
						.and().assertThat().body("source", hasItem("pvwatts"));
		}
		
		@Test(priority = 4, enabled = true)
		public void testWhetherSolarIntervalsExistForServiceAccountEndpoint() {						
					assertTrue(givenContentTypeAndHeader()
						.and().param("source", "pvwatts")
						.and().param("pvType", "fixed_axis")
						.and().param("latitude", latitudeAndLongitude.get("latitude"))
						.and().param("longitude", latitudeAndLongitude.get("longitude"))
						.and().param("distance", "1000")
					.when().get(getBaseURI() + "/solarIntervals/any")
					.then().assertThat().statusCode(200)
						.and().extract().body().asString().contains("false"));
		}
}
