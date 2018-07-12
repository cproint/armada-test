package com.amsarmada.qa.automation.restapi.tests;

import org.testng.annotations.Test;

import com.amsarmada.qa.automation.util.TestUtil;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
/**
 * @author mtulugu
 *
 */
public class DispatchEventsEndpoints extends TestUtil{

		@Test(priority = 1, enabled = true)
		public void testGetDispatchEventEndpointByDispatchEventId() {			
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/events/dispatch/"+getDispatchEventId())
						.then().assertThat().statusCode(200)
							.and().assertThat().body("dispatchEventId", equalTo(Integer.parseInt(getDispatchEventId())));		
		}

		@Test(priority = 2, enabled = true)
		public void testGetLatestDispatchEventEndpointByServiceAccountId() {			
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/events/dispatch/latest/"+getServiceAccountId())
						.then().assertThat().statusCode(isOneOf(200,204));
						//TODO: Should show 200?
		}

		@Test(priority = 3, enabled = true)
		public void testGetRADispatchEventsEndpointByDateRange() {			
			//givenContentTypeAndHeader()
given().contentType("application/json")
.and().header("Authorization", getAuthToken())
							.and().param("startTime", "2016-12-13T20:00:00.000Z")
							.and().param("endTime", getEndDate())
						.when().get(getBaseURI() + "/events/dispatch/ra")
						.then().assertThat().statusCode(200)
						.and().assertThat().content("fullDispatch", hasItem(false));		
		}
		
		@Test(priority = 4, enabled = true)
		public void testGetCurrentlyActivesipatchEventsEndpoint() {			
					//givenContentTypeAndHeader()
						given().contentType("application/json")
							.and().header("Authorization", getAuthToken())
						.when().get(getBaseURI() + "/events/dispatch/current")
						.then().assertThat().statusCode(200);		
		}
		

		@Test(priority = 5, enabled = true)
		public void testGetAllDispatchEventsEndpointByDateRange() {			
						//givenContentTypeAndHeader()
			given().contentType("application/json")
			.and().header("Authorization", getAuthToken())
						.and().param("startTime", "2016-12-13T20:00:00.000Z")
							.and().param("endTime", getEndDate())
						.when().get(getBaseURI() + "/events/dispatch")
						.then().assertThat().statusCode(200)
						.and().assertThat().content("fullDispatch", hasItem(false));		
		}
		
		@Test(priority = 6, enabled = true)
		public void testGetCurrentForcedDispatchEventsEndpointByServiceAccountId() {			
						givenContentTypeAndHeader()
							.and().param("startTime", "2016-12-13T20:00:00.000Z")
							.and().param("endTime", getEndDate())
						.when().get(getBaseURI() + "/forceddispatch/"+getServiceAccountId()+"/current")
						.then().assertThat().statusCode(isOneOf(200,204));
						
		}
		
		@Test(priority = 6, enabled = true)
		public void testGetCurrentEventsEndpointByServiceAccountIdAndDateRange() {			
			//givenContentTypeAndHeader()
given().contentType("application/json")
.and().header("Authorization", getAuthToken())
							.and().param("startTime", "2016-12-13T20:00:00.000Z")
							.and().param("endTime", getEndDate())
						.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/events")
						.then().assertThat().statusCode(200)
							.and().assertThat().content("fullDispatch", hasItem(false));	
		 				
		}
}
