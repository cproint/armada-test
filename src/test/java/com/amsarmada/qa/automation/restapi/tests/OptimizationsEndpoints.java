package com.amsarmada.qa.automation.restapi.tests;

import org.testng.annotations.Test;

import com.amsarmada.qa.automation.util.TestUtil;
import static org.hamcrest.Matchers.*;
/**
 * @author mtulugu
 *
 */
public class OptimizationsEndpoints extends TestUtil{

		@Test(priority = 1, enabled = true)
		public void testOptimizationEndpointByOptimizationId() {	
					givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/optimizations/"+getOptimizaionId())
						.then().assertThat().statusCode(200)
						.and().assertThat().body("optimizationId", greaterThan(1000));		
		}
}
