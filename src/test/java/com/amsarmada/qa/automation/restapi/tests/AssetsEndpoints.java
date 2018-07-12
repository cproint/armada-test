package com.amsarmada.qa.automation.restapi.tests;

import org.testng.annotations.Test;

import com.amsarmada.qa.automation.util.TestUtil;
/**
 * @author mtulugu
 *
 */
public class AssetsEndpoints extends TestUtil{

		@Test(priority = 1, enabled = true)
		public void testGetSingleAssetEndpointByImageName() {						
					givenContentTypeAndHeader()
					.when().get(baseURI + "/assets/images/" + getAssetName())
					.then().assertThat().statusCode(200);			
		}
}
