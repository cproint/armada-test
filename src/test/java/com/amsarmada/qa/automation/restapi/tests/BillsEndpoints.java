package com.amsarmada.qa.automation.restapi.tests;

import org.testng.annotations.Test;

import com.amsarmada.qa.automation.util.TestUtil;

import static org.hamcrest.Matchers.*;

public class BillsEndpoints extends TestUtil{

		@Test(priority = 1, enabled = true)
		public void testGetAllBillsEndpointByServiceAccountId() {
						givenContentTypeAndHeader()
							.and().param("isActual", true)
							.and().param("tag", "power.grid")
							.and().param("source", "UtilityAPI")
						.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/bills")
						.then().assertThat().statusCode(200)
							.and().assertThat().body("serviceAccountId", hasItem(Integer.parseInt(getServiceAccountId())))
							.and().assertThat().body("tag", hasItem("power.grid"))
							.and().assertThat().body("source", hasItem("UtilityAPI"));		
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
