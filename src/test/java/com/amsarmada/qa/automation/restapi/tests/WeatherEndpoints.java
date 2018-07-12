package com.amsarmada.qa.automation.restapi.tests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

import com.amsarmada.qa.automation.util.TestUtil;
/**
 * @author mtulugu
 *
 */
public class WeatherEndpoints extends TestUtil{
		@Test(priority = 1, enabled = true) // groups = { "sanity", "regression" }
		public void testDailyWeatherEndpointByServiceAccountId() {			
			//givenContentTypeAndHeader()
			given().contentType("application/json")
				.and().header("Authorization", getAuthToken())
						.when().get(getBaseURI() + "/weather/daily/"+getServiceAccountId())
						.then().assertThat().statusCode(200)
							.and().assertThat().body("source", hasItems("Historical","Forecast"));
		}
	
		@Test(priority = 2, enabled = true) //, groups = { "sanity" }
		public void testHourlyWeatherEndpointByServiceAccountId() {			
			//givenContentTypeAndHeader()
			given().contentType("application/json")
				.and().header("Authorization", getAuthToken())
							.and().param("startTime", getStartDate())
							.and().param("endTime", getEndDate())
						.when().get(getBaseURI() +  "/weather/hourly/"+getServiceAccountId())
						.then().assertThat().statusCode(200)
							.and().assertThat().body("source", hasItem("Historical"));
		}
		

}
