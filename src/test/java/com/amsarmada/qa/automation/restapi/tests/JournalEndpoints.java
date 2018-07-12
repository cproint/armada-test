package com.amsarmada.qa.automation.restapi.tests;

import org.testng.annotations.Test;

import com.amsarmada.qa.automation.util.TestUtil;
import static org.hamcrest.Matchers.*;
/**
 * @author mtulugu
 *
 */
public class JournalEndpoints extends TestUtil{

		@Test(priority = 1, enabled = true)
		public void testGetGridBreakdownEndpointByBalancingAuthorityId() {	
						givenContentTypeAndHeader()
						.and().param("balancingAuthorityId",getBalancingAuthorityId())
						.and().param("startTime",getStartDate())
						.and().param("endTime",getEndDate())
						.when().get(getBaseURI() + "/gridBreakdowns")
						.then().assertThat().statusCode(200)
						.and().assertThat().body("balancingAuthorityId", hasItem(1));		
		}
		
		@Test(priority = 2, enabled = true)
		public void testGetLatestGridBreakdownEndpointByBalancingAuthorityId() {	
						givenContentTypeAndHeader()
						.and().param("balancingAuthorityId",getBalancingAuthorityId())
							.when().get(getBaseURI() + "/gridBreakdowns/latest")
							.then().assertThat().statusCode(200)
							.and().assertThat().body("balancingAuthorityId", equalTo(1));
		}
}
