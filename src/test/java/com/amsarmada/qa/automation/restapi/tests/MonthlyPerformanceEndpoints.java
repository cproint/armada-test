package com.amsarmada.qa.automation.restapi.tests;


import org.testng.annotations.Test;

import com.amsarmada.qa.automation.util.TestUtil;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
/**
 * @author mtulugu
 *
 */
public class MonthlyPerformanceEndpoints extends TestUtil{

		@Test(priority = 1, enabled = true)
		public void testGetMonthlyPerformanceSummaryEndpointByServiceAccountId() {	
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/monthlyPerformance/serviceAccounts/"+getServiceAccountId())
						.then().assertThat().statusCode(200)
						.and().assertThat().body("serviceAccountId",hasItem(Integer.parseInt(getServiceAccountId())));			
		}
		
		@Test(priority = 2, enabled = true)
		public void testGetCurrentMonthlyPerformanceEndpointByServiceAccountId() {	
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/monthlyPerformance/serviceAccounts/"+getServiceAccountId()+"/latest")
						.then().assertThat().statusCode(200)
						.and().assertThat().body("serviceAccountId",equalTo(Integer.parseInt(getServiceAccountId())));			
		}
		
		@Test(priority = 3, enabled = true)
		public void testGetMonthlyPerformanceEndpointByServiceAccountIdAndUtilityId() {
			
			//givenContentTypeAndHeader()
			given().contentType("application/json")
				.and().header("Authorization", getAuthToken())

						.when().get(getBaseURI() + "/monthlyPerformance/serviceAccounts/"+getServiceAccountId()+"/utilityBillId/"+getUtilityBillId())
						.then().assertThat().statusCode(200).log().all();
						//.and().assertThat().body("serviceAccountId",hasItem(Integer.parseInt(getServiceAccountId())));			
						//TODO: shwoing 204
		}
}
