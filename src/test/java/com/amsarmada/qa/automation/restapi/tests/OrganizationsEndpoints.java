package com.amsarmada.qa.automation.restapi.tests;

import org.testng.annotations.Test;

import com.amsarmada.qa.automation.util.TestUtil;
import static org.hamcrest.Matchers.*;

import java.util.Map;
/**
 * @author mtulugu
 *
 */
public class OrganizationsEndpoints extends TestUtil{
	Map<String, String> organizationDetails = getOrganizationDetails();

		@Test(priority = 1, enabled = true)
		public void testGetAllOrganizationsEndpoint() {	
					givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/organizations")
						.then().assertThat().statusCode(200)
							.and().assertThat().body("name", hasItem("SCE"));		
		}
	
		@Test(priority = 2, enabled = true)
		public void testGetOrganizationByOrganizationName() {	
					givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/organizations/name/"+organizationDetails.get("organizationName"))
						.then().assertThat().statusCode(200)
						.and().assertThat().content("name", equalTo("Southern California Edison Co"));
		}
				
		@Test(priority = 3, enabled = true)
		public void testGetOrganizationByOrganizationId() {	
					givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/organizations/"+organizationDetails.get("organizationId"))
						.then().assertThat().statusCode(200)
						.and().assertThat().content("name", equalTo("Southern California Edison Co"));
		}
		
		
		@Test(priority = 4, enabled = true)
		public void testGetOrganizationByOrganizationSalesforceId() {	
					givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/organizations/salesforce/"+organizationDetails.get("oSalesforceRecordId"))
						.then().assertThat().statusCode(200)
						.and().assertThat().content("name", equalTo("Southern California Edison Co"));
		}
		
		@Test(priority = 5, enabled = true)
		public void testGetOrganizationByOrganizationQuickbaseId() {	
					givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/organizations/quickbase/"+organizationDetails.get("oQuickbaseRecordId"))
						.then().assertThat().statusCode(200)
						.and().assertThat().content("name", equalTo("Southern California Edison Co"));
		}

}
