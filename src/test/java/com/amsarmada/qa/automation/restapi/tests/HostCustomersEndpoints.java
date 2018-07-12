package com.amsarmada.qa.automation.restapi.tests;

import org.testng.annotations.Test;

import com.amsarmada.qa.automation.util.TestUtil;

import static org.hamcrest.Matchers.*;

import java.util.Map;
/**
 * @author mtulugu
 *
 */
public class HostCustomersEndpoints extends TestUtil{
	Map<String, String> hostCustomer = getHostCustomerDetails();

		@Test(priority = 1, enabled = true)
		public void testGetAllHostCustomersEndpoint() {			
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/hostCustomers")
						.then().assertThat().statusCode(200)
							.and().assertThat().body("name", hasItem(hostCustomer.get("hostCustomerName")));		
		}

		@Test(priority = 2, enabled = true)
		public void testGetHostCustomerDetailsEndpointByName() {			
			givenContentTypeAndHeader()
			.when().get(getBaseURI() + "/hostCustomers/name/"+ hostCustomer.get("hostCustomerName"))
			.then().assertThat().statusCode(200)
			.and().assertThat().body("name", equalTo(hostCustomer.get("hostCustomerName")));						
		}	
		@Test(priority = 3, enabled = true)
		public void testGetHostCustomerDetailsEndpointBySalesforceRecordId() {			
			givenContentTypeAndHeader()
			.when().get(getBaseURI() + "/hostCustomers/salesforce/"+ hostCustomer.get("hostCustomerSalesforceId"))
			.then().assertThat().statusCode(200)
			.and().assertThat().body("name", equalTo(hostCustomer.get("hostCustomerName")));						
		}		
				
		@Test(priority = 4, enabled = true)
		public void testGetHostCustomerDetailsEndpointByQuickbaseRecordId() {			
			givenContentTypeAndHeader()
			.when().get(getBaseURI() + "/hostCustomers/quickbase/"+ hostCustomer.get("hostCustomerQuickbaseId"))
			.then().assertThat().statusCode(200)
			.and().assertThat().body("name", equalTo(hostCustomer.get("hostCustomerName")));						
		}
		
		@Test(priority = 5, enabled = true)
		public void testGetHostCustomerDetailsEndpointByHostCustomerId() {			
			givenContentTypeAndHeader()
			.when().get(getBaseURI() + "/hostCustomers/"+hostCustomer.get("hostCustomerId"))
			.then().assertThat().statusCode(200)
			.and().assertThat().body("name", equalTo(hostCustomer.get("hostCustomerName")));						
		}

}
