package com.amsarmada.qa.automation.restapi.tests;

import org.testng.annotations.Test;

import com.amsarmada.qa.automation.util.TestUtil;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.ResponseSpecification;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
/**
 * @author mtulugu
 *
 */
public class BillsEndpoints extends TestUtil{

		@Test(priority = 1, enabled = true)
		public void testGetAllBillsEndpointByServiceAccountId() {
							//givenContentTypeAndHeader()
			given().contentType("application/json")
			.and().header("Authorization", getAuthToken())
							.and().param("isActual", true)
							.and().param("tag", "power.grid")
							.and().param("source", "UtilityAPI")
						.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/bills")
						.then().assertThat().spec(checkAPIStatusCodeAndContentType())
						.and().body("serviceAccountId", hasItem(Integer.parseInt(getServiceAccountId())))
						.and().body("tag", hasItem("power.grid"))
						.and().body("source", hasItem("UtilityAPI"));
			
		}
		
		@Test(priority = 2, enabled = true)
		public void testGetBillsEndpointByServiceAccountIdAndBillid() {
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/bills/"+getUtilityBillId())
						.then().assertThat().statusCode(200)
							.and().assertThat().body("serviceAccountId", equalTo(Integer.parseInt(getServiceAccountId())));		
		}

		
		@Test(priority = 3, enabled = true)
		public void testGetLatestActualBillEndpointByServiceAccountId() {	
						givenContentTypeAndHeader()
							.and().param("asOfTime", getStartDate())
							.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/bills/latest")
						.then().assertThat().statusCode(200)
						.and().assertThat().body("serviceAccountId", equalTo(Integer.parseInt(getServiceAccountId())));			
		}
		
}
