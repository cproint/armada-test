package com.amsarmada.qa.automation.restapi.tests;

import org.testng.annotations.Test;

import com.amsarmada.qa.automation.util.TestUtil;

import static org.hamcrest.Matchers.*;

import java.util.Map;
/**
 * @author mtulugu
 *
 */
public class CalendarsEndpoints extends TestUtil{
	Map<String, String> calendarDetails = getLoadServingEntityDetails();

		@Test(priority = 1, enabled = true)
		public void testGetAllCalendarsEndpoint() {			
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/calendars")
						.then().assertThat().statusCode(200)
							.and().assertThat().body("type", hasItem("HOLIDAY"));		
		}
		
		@Test(priority = 2, enabled = true)
		public void testGetCalendarsTimeRangeEndpointByCalendarId() {	
						givenContentTypeAndHeader()
							.and().param("lseId", calendarDetails.get("lseId"))
							.and().param("startTime", getStartDate())
							.and().param("endTime", getEndDate())
						.when().get(getBaseURI() + "/calendars/"+calendarDetails.get("genabilityCalendarId")+"/dates")
						.then().assertThat().statusCode(200)
							.and().assertThat().extract().body().asString().contains("startTime");		
						//TODO: Not returning any useful info?
		}

		
		@Test(priority = 3, enabled = true)
		public void testGetAllCalendarsTimeRangeEndpoint() {	
						givenContentTypeAndHeader()
							.and().param("lseId", calendarDetails.get("lseId"))
							.and().param("date", "2016-10-25")
							.and().param("type", calendarDetails.get("genabilityCalendarType"))
						.when().get(getBaseURI() + "/calendars/range")
						.then().assertThat().statusCode(200)
							.and().assertThat().extract().body().asString().contains(calendarDetails.get("genabilityCalendarId"));		
		}
		
		@Test(priority = 4, enabled = true)
		public void testGetCalendarEndpointByCalendarId() {	
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/calendars/"+calendarDetails.get("genabilityCalendarId"))
						.then().assertThat().statusCode(200)
							.and().assertThat().body("calendarId",equalTo(Integer.parseInt(calendarDetails.get("genabilityCalendarId"))));		
		}
		
}
