package com.amsarmada.qa.automation.restapi.tests;

import static org.testng.Assert.assertTrue;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

import com.amsarmada.qa.automation.util.TestUtil;

import io.restassured.response.Response;
/**
 * @author mtulugu
 *
 */
public class ServiceAccountEndpoints extends TestUtil{
		
	Response response;
	
		@Test(priority = 1, enabled = true)
		public void testGetAllServiceAccountsEndpoint() {			
			assertTrue(givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/serviceAccounts")
						.then().assertThat().statusCode(200)
						.and().assertThat().extract().body().jsonPath().getString("name").length() > 0);
		}
	
		@Test(priority = 2, enabled = true)
		public void testServiceAccountEndpointByServiceAccountId() {			
			assertTrue(givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/serviceAccounts/" + getServiceAccountId())
						.then().assertThat().statusCode(200)
						.and().assertThat().extract().body().jsonPath().getString("name").equalsIgnoreCase("20Pacifica"));
		}
		
		@Test(priority = 3, enabled = true)
		public void testServiceAccountEndpointBySalesforceRecordIdForServiceAccountId() {					
			assertTrue(givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/serviceAccounts/salesforce/" + getSalesforceRecordIdForServiceAccountId())
						.then().assertThat().statusCode(200)
						.and().assertThat().extract().body().jsonPath().getString("name").equalsIgnoreCase("20Pacifica"));
		}
		
		@Test(priority = 4, enabled = true)
		public void testServiceAccountEndpointByQuickbaseRecordIdForServiceAccountId() {					
			assertTrue(givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/serviceAccounts/quickbase/" + getQuickbaseRecordIdForServiceAccountId())
						.then().assertThat().statusCode(200)
						.and().assertThat().extract().body().jsonPath().getString("name").equalsIgnoreCase("20Pacifica"));
		}
		
		@Test(priority = 5, enabled = true)
		public void testServiceAccountEndpointByGatewayId() {					
			assertTrue(givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/serviceAccounts/gateway/" + getGatewayIdForServiceAccountId())
						.then().assertThat().statusCode(200)
						.and().assertThat().extract().body().jsonPath().getString("name").equalsIgnoreCase("20Pacifica"));
		}
		
		@Test(priority = 6, enabled = true)
		public void testServiceAccountEndpointByUtilityServiceAccountNumber() {					
			assertTrue(givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/serviceAccounts/accountNumber/" + getUtilityServiceAccountNumber())
						.then().assertThat().statusCode(200)
						.and().assertThat().extract().body().jsonPath().getString("name").equalsIgnoreCase("20Pacifica"));
		}
		
		@Test(priority = 7, enabled = true)
		public void testGetAllOperationalServiceAccountsEndpoint() {		
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/serviceAccounts/operational")
						.then().assertThat().statusCode(200)
						.and().assertThat().body("name", hasItems("20Pacifica", "RP5", "40Pacifica"));
		}
		
		@Test(priority = 8, enabled = true)
		public void testGetAssociatedGatewaysForAllOpsServiceAccountsEndpoint() {		
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/serviceAccounts/gateways")
						.then().assertThat().statusCode(200)
						.and().assertThat().body("name", hasItems("20Pacifica", "RP5", "40Pacifica"));
		}
		
		@Test(priority = 9, enabled = true)
		public void testGetPowerPurchaseAgreementForAllOpsServiceAccountsEndpoint() {		
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/serviceAccounts/ppa")
						.then().assertThat().statusCode(200)
						.and().assertThat().body("address.address", hasItems("20 Pacifica","18300 Von Karman Ave"));
		}	
		
		@Test(priority = 10, enabled = true)
		public void testGetOrganizationsForAllOpsServiceAccountsEndpoint() {		
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/serviceAccounts/organization/"+getOrganizationId())
						.then().assertThat().statusCode(200)
						.and().assertThat().body("organizations.name", anything("Southern California Edison Co"));

		}
		
		@Test(priority = 12, enabled = true)
		public void qtestGetOrganizationsForAllOpsServiceAccountsEndpoint() {		
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/serviceAccounts/event/"+getDispatchEventId())
						.then().assertThat().statusCode(200)
						.and().assertThat().body("name", hasItem("20Pacifica"));
		}
		
}
