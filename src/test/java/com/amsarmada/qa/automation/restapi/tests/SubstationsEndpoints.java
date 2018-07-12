package com.amsarmada.qa.automation.restapi.tests;

import org.testng.annotations.Test;
import static org.hamcrest.Matchers.*;

import com.amsarmada.qa.automation.util.SubstationDetails;
import com.amsarmada.qa.automation.util.TestUtil;
/**
 * @author mtulugu
 *
 */

public class SubstationsEndpoints extends TestUtil{
	
    SubstationDetails substationDetails = getSubstationDetailsFromDB();

		@Test(priority = 1, enabled = true)
		public void testGetSubstationEndpointBySubstationId() {			
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/substations/"+substationDetails.substationId)
						.then().assertThat().statusCode(200)
							.and().assertThat().body("name", containsString("Villa Park"));		
		}
	
		@Test(priority = 2, enabled = true)
		public void testGetSubstationEndpointBySubstationName() {			
				givenContentTypeAndHeader()
							.and().param("name", substationDetails.substationName)
							.and().param("block", substationDetails.substationBlock)
							.and().param("sublapId", substationDetails.sublapId)
						.when().get(getBaseURI() + "/substations/nameBlockSublap")
						.then().assertThat().statusCode(200)
						.and().assertThat().body("name", containsString("Villa Park"));		
		}

}
