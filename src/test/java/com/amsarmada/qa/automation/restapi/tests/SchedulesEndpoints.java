package com.amsarmada.qa.automation.restapi.tests;

import org.testng.annotations.Test;

import com.amsarmada.qa.automation.util.TestUtil;
import static org.hamcrest.Matchers.*;
/**
 * @author mtulugu
 *
 */
public class SchedulesEndpoints extends TestUtil{

		@Test(priority = 1, enabled = true)
		public void testGetIntendedScheduleEndpointByServiveAccountId() {			
								givenContentTypeAndHeader()
								.when().get(getBaseURI() + "/schedules/gateway/"+getGatewayIdForServiceAccountId()+"/intended")
								.then().assertThat().statusCode(200)
									.and().assertThat().body("schedule.gatewayId", equalTo(1));		

		}
		
		@Test(priority = 2, enabled = false)
		public void testGetAnimatedScheduleEndpointByServiveAccountId() {	
			//TODO: This is a Bug
					givenContentTypeAndHeader()
						.and().param("startTime", getStartDate())
						.and().param("endTime", getEndDate())
					.when().get(getBaseURI() + "/schedules/gateway/"+getServiceAccountId())
					.then().assertThat().statusCode(200);

		}
				
		@Test(priority = 3, enabled = true)
		public void testGetActiveScheduleEndpointByGatewayId() {			
								givenContentTypeAndHeader()
								.when().get(getBaseURI() + "/schedules/gateway/"+getGatewayIdForServiceAccountId()+"/active")
								.then().assertThat().statusCode(200)
									.and().assertThat().content("schedule.gatewayId", equalTo(1));		

		}
		
		@Test(priority = 4, enabled = true)
		public void testGetlastCreatedScheduleEndpointByGatewayId() {			
								givenContentTypeAndHeader()
								.when().get(getBaseURI() + "/schedules/gateway/"+getGatewayIdForServiceAccountId()+"/created")
								.then().assertThat().statusCode(200)
								.and().assertThat().content("gatewayId", equalTo(1));		
		}
		
		@Test(priority = 5, enabled = true)
		public void testGetScheduleEndpointByScheduleId() {	
			
								givenContentTypeAndHeader()
								.when().get(getBaseURI() + "/schedules/"+getScheduleId())
								.then().assertThat().statusCode(200)
								.and().assertThat().content("gatewayId", equalTo(1));		
		}
		
		@Test(priority = 6, enabled = true)
		public void testGetScheduleEndpointByEventId() {	
								givenContentTypeAndHeader()
								.when().get(getBaseURI() + "/schedules/gateway/"+getGatewayIdForServiceAccountId() +"/dispatch/"+getDispatchEventId())
								.then().assertThat().statusCode(200)
									.and().assertThat().content("gatewayId", equalTo(1));		
		}
}
