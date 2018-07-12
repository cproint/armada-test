package com.amsarmada.qa.automation.restapi.tests;

import org.testng.annotations.Test;

import com.amsarmada.qa.automation.util.TestUtil;
import static org.hamcrest.Matchers.*;

import java.util.Map;
/**
 * @author mtulugu
 *
 */
public class DNP3OutstationEndpoints extends TestUtil{
	Map<String, String> organizationDetails = getOrganizationDetails();
	
		@Test(priority = 1, enabled = true)
		public void testGetDNP3OutstationHeartbeatByOrganizationId() {	
			givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/dnp3Outstation/heartbeat/"+1)
						.then().assertThat().statusCode(200)
						.and().assertThat().content("organizationId", equalTo(1));
			//TODO: orgId = 294 not returning anoything?
		}
		
	
}
