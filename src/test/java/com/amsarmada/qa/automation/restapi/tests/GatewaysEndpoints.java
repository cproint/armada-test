package com.amsarmada.qa.automation.restapi.tests;

import org.testng.annotations.Test;

import com.amsarmada.qa.automation.util.TestUtil;
import com.amsarmada.qa.automation.base.TestBase;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
/**
 * @author mtulugu
 *
 */
public class GatewaysEndpoints extends TestUtil{

		@Test(priority = 1, enabled = true)
		public void testGetAllOperationalGatewaysDetailsEndpoint() {	
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/gateways")
						.then().assertThat().statusCode(200)						
						.and().assertThat().body("gatewayId", hasItem(1));		
;		
		}
		
		@Test(priority = 2, enabled = true)
		public void testGetGatewayDetailsEndpointByGatewayName() {	
			givenContentTypeAndHeader()
			.and().param("endTime",getEndDate())
			.when().get(getBaseURI() + "/gateways/name/"+TestBase.serviceAccountName+"Gateway")
			.then().assertThat().statusCode(200)
			.and().assertThat().body("gatewayId", equalTo(1));		

		}

		@Test(priority = 3, enabled = true)
		public void testGetGatewayDetailsEndpointByServiceAccountId() {	
			givenContentTypeAndHeader()
			.and().param("endTime",getEndDate())
			.when().get(getBaseURI() + "/gateways/serviceAccount/"+getServiceAccountId())
			.then().assertThat().statusCode(200)
			.and().assertThat().body("gatewayId", equalTo(1));		

		}
		
		@Test(priority = 4, enabled = true)
		public void testGetGatewayDetailsEndpointByGatewayId() {	
			givenContentTypeAndHeader()
			.and().param("endTime",getEndDate())
			.when().get(getBaseURI() + "/gateways/"+getGatewayIdForServiceAccountId())
			.then().assertThat().statusCode(200)
			.and().assertThat().body("gatewayId", equalTo(1));		

		}
		
		@Test(priority = 5, enabled = true)
		public void testGetGatewayDetailsEndpointByGatewayIdAndGatewayVersion() {	
			givenContentTypeAndHeader()
			.when().get(getBaseURI() + "/gateways/"+getGatewayIdForServiceAccountId()+"/update/intended")
			.then().assertThat().statusCode(200);
			//.and().assertThat().body("gatewayId", equalTo(1));	
			//TODO: This returns large file with garbge chars. No way to validate content.

		}
		
		@Test(priority = 6, enabled = true)
		public void testGetGatewayDetailsEndpointByGatewayAuthToken() {
				
			given().contentType("application/json")
			.and().header("Authorization", getGatewayTokenForGatewayId())
			.when().get(getBaseURI() + "/gateways/token")
			.then().assertThat().statusCode(200)
			.and().assertThat().body("gatewayId", equalTo(1));	
			//TODO: Not sure it says 401. However, works in Swagger
		}
}
