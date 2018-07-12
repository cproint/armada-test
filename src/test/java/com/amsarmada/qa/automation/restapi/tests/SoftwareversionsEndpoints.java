package com.amsarmada.qa.automation.restapi.tests;

import org.testng.annotations.Test;
import static org.testng.Assert.assertTrue;

import com.amsarmada.qa.automation.util.TestUtil;

/**
 * @author mtulugu
 *
 */
public class SoftwareversionsEndpoints extends TestUtil{

		@Test(priority = 1, enabled = true)
		public void testWhetherSolarIntervalsExistForServiceAccountEndpoint() {						
					assertTrue(givenContentTypeAndHeader()
					.when().get(getBaseURI() + "/softwareVersions/current")
					.then().assertThat().statusCode(200)
						.and().extract().body().asString().contains("softwareVersionId"));
		}
}
