package com.amsarmada.qa.automation.restapi.tests;

import org.testng.annotations.Test;

import com.amsarmada.qa.automation.util.TestUtil;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static org.testng.Assert.assertTrue;
/**
 * @author mtulugu
 *
 */
public class IntervalEndpoints extends TestUtil{

		@Test(priority = 1, enabled = true)
		public void testGetAdoptiveIntervalsAPIByType() {	
							//givenContentTypeAndHeader()
							given().contentType("application/json")
							.and().header("Authorization", getAuthToken())
							.and().param("startTime", getStartDate())
							.and().param("endTime", getEndDate())
							.and().param("type", "TOUPeriod")
						.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/intervals/adaptive")
						.then().assertThat().statusCode(200)
						.and().assertThat().extract().body().asString().contains("OffPeak");		
		}
		
		@Test(priority = 2, enabled = true)
		public void testGetAllIntervalTagsAPI() {	
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/intervals/tags")
						.then().assertThat().statusCode(200)
						.and().assertThat().extract().body().asString().contains("\"power.grid\": 1");		
		}
		
		@Test(priority = 3, enabled = true)
		public void testGetAllIntervalSourcesAPI() {	
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/intervals/sources")
						.then().assertThat().statusCode(200)
						.and().assertThat().extract().body().asString().contains("\"UtilityAPI\": 1");		
		}
		
		
		@Test(priority = 4, enabled = true)
		public void testGetIntervalSourceIdEndpointBySourceName() {	
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/intervals/sources/"+"Historical")
						.then().assertThat().statusCode(200)
						.and().assertThat().extract().body().asString().contains("3");		
		}
		
		
		@Test(priority = 5, enabled = true)
		public void testGetIntervalSourcesEndpointForFrontEnd() {	
						assertTrue(givenContentTypeAndHeader()
							.and().param("startTime", getStartDate())
							.and().param("endTime", getEndDate())
							.and().param("duration", "900")
							.and().param("source", "Operational")
							.and().param("tag", "power.grid")
						.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/intervals/frontend")
						.then().assertThat().statusCode(200)
						.and().assertThat().extract().body().asString().length() > 0);		
		}
		
		@Test(priority = 6, enabled = true)
		public void testGetIntervalsInCSVFormatEndpoint() {	
						assertTrue(givenContentTypeAndHeader()
							.and().param("startTime", getStartDate())
							.and().param("endTime", getEndDate())
							.and().param("duration", "900")
							.and().param("source", "Operational")
							.and().param("tag", "power.grid")
						.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/intervals/frontend/csv")
						.then().assertThat().statusCode(200)
						.and().assertThat().extract().body().asString().length() > 0);		
		}
		
		
		@Test(priority = 7, enabled = true)
		public void testGetLastIntervalEndpointByServiceAccountIdAndSource() {	
						givenContentTypeAndHeader()
							.and().param("source", "Operational")
							.and().param("tag", "power.grid")
						.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/intervals/last")
						.then().assertThat().statusCode(200)
						.and().assertThat().body("serviceAccountId", equalTo(Integer.parseInt(getServiceAccountId())));		
		}
		
		@Test(priority = 7, enabled = true)
		public void testGetFirstIntervalEndpointByServiceAccountIdAndSource() {	
				givenContentTypeAndHeader()
					.and().param("source", "Operational")
					.and().param("tag", "power.grid")
				.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/intervals/first")
				.then().assertThat().statusCode(200)
					.and().assertThat().body("serviceAccountId", equalTo(Integer.parseInt(getServiceAccountId())));
		}
		
		@Test(priority = 8, enabled = true)
		public void testGetMonthlyIntervalEndpointByServiceAccountId() {	
				assertTrue(givenContentTypeAndHeader()
					.and().param("startTime", getStartDate())
					.and().param("endTime", getEndDate())
				.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/intervals/monthly")
				.then().assertThat().statusCode(200)
				.and().assertThat().extract().body().asString().contains("billing.post_battery"));	
		}
		
		
		@Test(priority = 9, enabled = true)
		public void testGetMonthlyAlignedIntervalEndpointByServiceAccountId() {	
				assertTrue(givenContentTypeAndHeader()
					.and().param("yearMonth", "2017-08")
				.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/intervals/monthly/aligned")
				.then().assertThat().statusCode(200)
				.and().assertThat().extract().body().asString().contains("billing.post_battery"));	
		}
		
		@Test(priority = 10, enabled = true)
		public void testGetYearlyIntervalEndpointByServiceAccountId() {	
				assertTrue(givenContentTypeAndHeader()
					.and().param("startTime", getStartDate())
					.and().param("endTime", getEndDate())
				.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/intervals/yearly")
				.then().assertThat().statusCode(200)
				.and().assertThat().extract().body().asString().contains("billing.post_battery"));	
		}
		
		@Test(priority = 11, enabled = true)
		public void testGetYearlyAlignedIntervalEndpointByServiceAccountId() {	
				assertTrue(givenContentTypeAndHeader()
					.and().param("year", "2017")
				.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/intervals/yearly/aligned")
				.then().assertThat().statusCode(200)
				.and().assertThat().extract().body().asString().contains("billing.post_battery"));	
		}
		
		@Test(priority = 12, enabled = true)
		public void testGet15MinutesIntervalEndpointByServiceAccountId() {	
				assertTrue(givenContentTypeAndHeader()
						.and().param("startTime", getStartDate())
						.and().param("endTime", getEndDate())
						.and().param("source", "Operational")
						.and().param("tag", "power.grid")
				.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/intervals")
				.then().assertThat().statusCode(200)
				.and().assertThat().extract().body().asString().contains("power.grid"));	
		}
		
		
		@Test(priority = 13, enabled = true)
		public void testGetIntervalsFromDateRangeEndpointByServiceAccountId() {	
				assertTrue(givenContentTypeAndHeader()
						.and().param("startTime", getStartDate())
						.and().param("endTime", getEndDate())
						.and().param("source", "Operational")
						.and().param("tag", "power.grid")
				.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/intervals/dates")
				.then().assertThat().statusCode(200)
				.and().assertThat().extract().body().asString().contains("on_peak_p95"));	
		}
		
		@Test(priority = 14, enabled = true)
		public void testGetIntervalsStatsFromDateRangeEndpointByServiceAccountId() {	
				givenContentTypeAndHeader()
						.and().param("startTime", getStartDate())
						.and().param("endTime", getEndDate())
						.and().param("source", "Operational")
						.and().param("tag", "power.grid")
				.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/intervals/stats")
				.then().assertThat().statusCode(200)
				.and().assertThat().body("serviceAccountId", hasItem(Integer.parseInt(getServiceAccountId())));		
		}
		
		@Test(priority = 15, enabled = true)
		public void testGetUpToDateIntervalsFromDateRangeEndpointByServiceAccountId() {	
				assertTrue(givenContentTypeAndHeader()
				.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/intervals/todate")
				.then().assertThat().statusCode(200)
				.and().assertThat().extract().body().asString().contains("billing.post_battery"));	
		}
}
