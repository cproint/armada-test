package com.amsarmada.qa.automation.restapi.tests;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import com.amsarmada.qa.automation.util.TestUtil;
/**
 * @author mtulugu
 *
 */
public class BalancingAuthoritiesEndpoints extends TestUtil{

		@Test(priority = 1, enabled = true)
		public void testGetAllBalancingAuthoritiesEndpoint() {			
			assertTrue(givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/balancingAuthorities")
						.then().assertThat().statusCode(200)
						.and().assertThat().extract().body().jsonPath().getString("balancingAuthorityId").length() > 0);		
		}
	
		@Test(priority = 2, enabled = true)
		public void testBalancingAuthorityEndpointByBalancingAuthorityId() {			
			assertTrue(givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/balancingAuthorities/" + getBalancingAuthorityId())
						.then().assertThat().statusCode(200)
						.and().assertThat().extract().body().jsonPath().getString("name").length() > 0);
		}
		
		@Test(priority = 3, enabled = true)
		public void testBalancingAuthorityEndpointByBalancingAuthorityAbbreviation() {			
			assertTrue(givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/balancingAuthorities/abbreviation/" + getBalancingAuthorityAbbreviation())
						.then().assertThat().statusCode(200)
						.and().assertThat().extract().body().jsonPath().getString("name").length() > 0);
		}
		//TODO: Cover other market Types / Nodes
}
