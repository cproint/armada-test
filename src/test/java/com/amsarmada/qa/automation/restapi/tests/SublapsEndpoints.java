package com.amsarmada.qa.automation.restapi.tests;

import org.testng.annotations.Test;
import static org.hamcrest.Matchers.*;

import com.amsarmada.qa.automation.util.SubstationDetails;
import com.amsarmada.qa.automation.util.TestUtil;
/**
 * @author mtulugu
 *
 */
public class SublapsEndpoints extends TestUtil{
	
    SubstationDetails substationDetails = getSubstationDetailsFromDB();

		@Test(priority = 1, enabled = true)
		public void testGetSublapEndpointBySublapName() {			
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/sublaps/name/"+substationDetails.sublapName)
						.then().assertThat().statusCode(200)
							.and().assertThat().body("name", containsString("SCEW"));		
		}
	
		@Test(priority = 2, enabled = true)
		public void testGetSublapEndpointBySublapId() {			
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/sublaps/"+substationDetails.sublapId)
						.then().assertThat().statusCode(200)
						.and().assertThat().body("name", containsString("SCEW"));		
		}
}
