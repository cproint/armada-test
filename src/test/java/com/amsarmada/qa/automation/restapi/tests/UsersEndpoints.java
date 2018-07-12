package com.amsarmada.qa.automation.restapi.tests;

import org.testng.annotations.Test;

import com.amsarmada.qa.automation.util.TestUtil;
import static org.hamcrest.Matchers.*;
/**
 * @author mtulugu
 *
 */
public class UsersEndpoints extends TestUtil{

		@Test(priority = 1, enabled = true)
		public void GetAllUsersEndpoint() {			
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/users")
						.then().assertThat().statusCode(200)
							.and().assertThat().body("email", hasItem("asd@asd.com"));		
		}
	
		@Test(priority = 2, enabled = true)
		public void testGetUserEndpointByUserId() {			
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/users/" + getUserId())
						.then().assertThat().statusCode(200)
							.and().assertThat().body("email", containsString("optimization@advmicrogrid.com"));		
		}
		
		@Test(priority = 3, enabled = true)
		public void testGetCurrentUserEndpoint() {			
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/users/current")
						.then().assertThat().statusCode(200)
							.and().assertThat().body("email", containsString("optimization@advmicrogrid.com"));		
		}

}
