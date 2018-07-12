package com.amsarmada.qa.automation.restapi.tests;

import org.testng.annotations.Test;

import com.amsarmada.qa.automation.util.TestUtil;

import static org.hamcrest.Matchers.*;

import java.util.Map;
/**
 * @author mtulugu
 *
 */
public class HostCustomerContractsEndpoints extends TestUtil{
	Map<String, String> customerContract = getHostCustomerContractDetails();

		@Test(priority = 1, enabled = true)
		public void testGetAllCustomerContractsEndpoint() {			
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/contracts/customer")
						.then().assertThat().statusCode(200)
							.and().assertThat().body("name", hasItem(customerContract.get("customerContractName")));		
		}
		
		@Test(priority = 2, enabled = true)
		public void testGetCustomerContractEndpointByName() {			
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/contracts/customer/name/"+customerContract.get("customerContractName"))
						.then().assertThat().statusCode(200)
							.and().assertThat().body("name", equalTo(customerContract.get("customerContractName")));		
		}
		
		@Test(priority = 3, enabled = true)
		public void testGetCustomerContractEndpointBySalesforceRecordId() {			
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/contracts/customer/salesforce/"+customerContract.get("customerContractSalesforceRecordId"))
						.then().assertThat().statusCode(200)
							.and().assertThat().body("name", equalTo(customerContract.get("customerContractName")));		
		}
		
		@Test(priority = 4, enabled = true)
		public void testGetCustomerContractBillPeriodsEndpointByCustomerContractId() {			
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/contracts/customer/"+customerContract.get("customerContractId")+"/periods")
						.then().assertThat().statusCode(200)
							.and().assertThat().extract().body().asString().contains("start");		
		}
		
		@Test(priority = 5, enabled = true)
		public void testGetCustomerContractBillEndpointByCustomerContractId() {			
						givenContentTypeAndHeader()
							.and().param("start", "2016-09-30") //TODO: custom values 
							.and().param("end", "2017-09-30")
						.when().get(getBaseURI() + "/contracts/customer/"+customerContract.get("customerContractId")+"/bill")
						.then().assertThat().statusCode(200)
						.and().assertThat().extract().body().asString().contains("start");		
		}
		
		@Test(priority = 6, enabled = true)
		public void testGetCustomerContractPerformanceEndpointByYear() {			
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/contracts/customer/"+customerContract.get("customerContractId")+"/performance/year/"+"2017")
						.then().assertThat().statusCode(200)
						.and().assertThat().extract().body().asString().contains("historicalSavings");		
		}
		
		
		@Test(priority = 7, enabled = true)
		public void testGetCustomerContractEndpointByCustomerContractId() {			
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/contracts/customer/"+customerContract.get("customerContractId"))
						.then().assertThat().statusCode(200)
							.and().assertThat().body("name", equalTo(customerContract.get("customerContractName")));		
		}
		
		@Test(priority = 7, enabled = true)
		public void testGetAllUtilityContractsEndpoint() {			
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/contracts/utility")
						.then().assertThat().statusCode(200)
							.and().assertThat().body("name", hasItem(customerContract.get("utilityContractName")));		
		}
		
		@Test(priority = 8, enabled = true)
		public void testGetUtilityContractDetailsEndpointByUtilityContractName() {			
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/contracts/utility/name/"+customerContract.get("utilityContractName"))
						.then().assertThat().statusCode(200)
							.and().assertThat().body("name", equalTo(customerContract.get("utilityContractName")));		
		}
		
		@Test(priority = 9, enabled = true)
		public void testGetUtilityContractDetailsEndpointByUtilityContractSalesforceRecordId() {			
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/contracts/utility/salesforce/"+customerContract.get("utilityContractSalesforceRecordId"))
						.then().assertThat().statusCode(200)
							.and().assertThat().body("name", equalTo(customerContract.get("utilityContractName")));		
		}
		
		
		@Test(priority = 10, enabled = true)
		public void testGetUtilityContractDetailsEndpointByUtilityContractId() {			
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/contracts/utility/"+customerContract.get("utilityContractId"))
						.then().assertThat().statusCode(200)
							.and().assertThat().body("name", equalTo(customerContract.get("utilityContractName")));		
		}
}
