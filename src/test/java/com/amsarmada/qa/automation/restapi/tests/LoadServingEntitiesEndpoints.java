package com.amsarmada.qa.automation.restapi.tests;

import org.testng.annotations.Test;

import com.amsarmada.qa.automation.util.TestUtil;
import static org.hamcrest.Matchers.*;
import static org.testng.Assert.assertTrue;

import java.util.Map;
/**
 * @author mtulugu
 *
 */
public class LoadServingEntitiesEndpoints extends TestUtil{
	Map<String, String> loadServingEntities = getLoadServingEntityDetails();

		@Test(priority = 1, enabled = true)
		public void testGetAllLoadServingEntitiesEndpoint() {	
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/loadServingEntities")
						.then().assertThat().statusCode(200)
						.and().assertThat().body("code", hasItem(loadServingEntities.get("lseCode")));		
		}
		
		@Test(priority = 2, enabled = true)
		public void testGetAllLoadServingEntitiesEndpointByLSEName() {	
						givenContentTypeAndHeader()
							.when().get(getBaseURI() + "/loadServingEntities/name/"+loadServingEntities.get("lseName"))
							.then().assertThat().statusCode(200)
							.and().assertThat().body("code", equalTo(loadServingEntities.get("lseCode")));
		}
		

		@Test(priority = 3, enabled = true)
		public void testGetAllLoadServingEntitiesEndpointByLSECode() {	
					givenContentTypeAndHeader()
					.when().get(getBaseURI() + "/loadServingEntities/code/"+loadServingEntities.get("lseCode"))
					.then().assertThat().statusCode(200)
					.and().assertThat().body("code", equalTo(loadServingEntities.get("lseCode")));

		}
		
		@Test(priority = 4, enabled = true)
		public void testGetActiveLoadServingEntitiesEndpoint() {	
					assertTrue(givenContentTypeAndHeader()
					.when().get(getBaseURI() + "/loadServingEntities/active")
					.then().assertThat().statusCode(200)
					.and().assertThat().extract().body().asString().length() > 0);
		}
		
		@Test(priority = 5, enabled = true)
		public void testGetActiveLoadServingEntitiesEndpointByLSEId() {	
					givenContentTypeAndHeader()
					.when().get(getBaseURI() + "/loadServingEntities/"+loadServingEntities.get("lseId"))
					.then().assertThat().statusCode(200)
					.and().assertThat().body("code", equalTo(loadServingEntities.get("lseCode")));
		}
	
}
