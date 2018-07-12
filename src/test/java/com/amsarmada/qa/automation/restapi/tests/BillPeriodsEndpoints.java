package com.amsarmada.qa.automation.restapi.tests;

import org.testng.annotations.Test;

import com.amsarmada.qa.automation.util.TestUtil;

import static org.hamcrest.Matchers.*;
/**
 * @author mtulugu
 *
 */
public class BillPeriodsEndpoints extends TestUtil{

		@Test(priority = 1, enabled = true)
		public void testGetCurrentBillPeriodEndpointByServiceAccountId() {
						givenContentTypeAndHeader()
							.and().param("isActual", true)
							.and().param("tag", "power.grid")
							.and().param("source", "UtilityAPI")
						.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/billPeriods/current")
						.then().assertThat().statusCode(200)
							.and().assertThat().body("actual", equalTo(true));		
		}
		
		@Test(priority = 2, enabled = true)
		public void testGetBillPeriodEndpointByServiceAccountIdAndYearMonth() {
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/billPeriods/aligned/"+"2017-08")
						.then().assertThat().statusCode(200)
							.and().assertThat().body("actual", equalTo(true));		
		}

		
		@Test(priority = 3, enabled = true)
		public void testGetBillPeriodRangeEndpointByServiceAccountId() {
						givenContentTypeAndHeader()
							.and().param("startTime", getStartDate())
							.and().param("endTime", getEndDate())
						.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/billPeriods")
						.then().assertThat().statusCode(200)
							.and().assertThat().body("actual", hasItem(true));		
		}
		
		@Test(priority = 4, enabled = true)
		public void testGetBillPeriodForForntEndEndpointByServiceAccountId() {
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/billPeriods/display")
						.then().assertThat().statusCode(200)
							.and().assertThat().body("year", hasItem("2018"));		
		}
		
}
