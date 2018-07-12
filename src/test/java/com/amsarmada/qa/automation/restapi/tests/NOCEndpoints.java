package com.amsarmada.qa.automation.restapi.tests;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import com.amsarmada.qa.automation.util.TestUtil;
import com.amsarmada.qa.automation.base.TestBase;
/**
 * @author mtulugu
 *
 */

public class NOCEndpoints extends TestUtil{

		@Test(priority = 1, enabled = true)
		public void testGetSingleYearMonthBillForNOCEndpointByServiceAccountId() {	
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/serviceAccounts/noc/"+getServiceAccountId()+"/bills/month/"+"2017-08")
						.then().assertThat().statusCode(200)
						.and().assertThat().body("yearMonth", equalTo("2017-08"));		
		}
		
		@Test(priority = 2, enabled = true)
		public void testGetCurrentBillForNOCEndpointByServiceAccountId() {	
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/serviceAccounts/noc/"+getServiceAccountId()+"/bills/current")
						.then().assertThat().statusCode(200)
						.and().assertThat().body("yearMonth",startsWith("201"));
						//TODO: verify for CurrentYear-CurrentMonth
		}
		

		@Test(priority = 3, enabled = true)
		public void testGetAggregationBillForNOCEndpointByServiceAccountId() {	
						givenContentTypeAndHeader()
						.and().param("startTime", getStartDate())
						.and().param("endTime", getEndDate())
						.and().param("duration", "900")
						.and().param("source", "Operational")
						.when().get(getBaseURI() + "/serviceAccounts/noc/"+getServiceAccountId()+"/bills/aggregation")
						.then().assertThat().statusCode(200)
						.and().assertThat().body("battery.totalDischarged", greaterThan(1.0f));		
		}
		
		@Test(priority = 4, enabled = true)
		public void testGetCSVBillForNOCEndpointByServiceAccountId() {	
			givenContentTypeAndHeader()
			.and().param("yearMonth", "2017-08")
			.when().get(getBaseURI() + "/serviceAccounts/noc/"+getServiceAccountId()+"/bills/csv")
			.then().assertThat().statusCode(200)
			.and().assertThat().extract().body().asString().contentEquals("2017-08");
		}
		
		@Test(priority = 5, enabled = true)
		public void testGetCustomerContractsNOCEndpoint() {	
			//givenContentTypeAndHeader()
			given().contentType("application/json")
				.and().header("Authorization", getAuthToken())
			.and().param("yearMonth", "2017-08")
			.when().get(getBaseURI() + "/contracts/customer/noc")
			.then().assertThat().statusCode(200)
			.and().assertThat().body("customerName", hasItem("Inland Empire Utilities Agency"));		
		}
		
		@Test(priority = 5, enabled = true)
		public void testGetCustomerContractsNOCEndpointByContractId() {	
			givenContentTypeAndHeader()
			.and().param("yearMonth", "2017-08")
			.when().get(getBaseURI() + "/contracts/customer/noc/"+getCustomerContractId())
			.then().assertThat().statusCode(200)
			.and().assertThat().body("customerName", equalTo("Irvine Company"));		
		}
			
		@Test(priority = 6, enabled = true)
		public void testGetCustomerNOCReportEndpointByContractIdAndYearNumber() {	
			givenContentTypeAndHeader()
			.and().param("contractId", getCustomerContractId())
			.and().param("yearNumber", "1")
			.when().get(getBaseURI() + "/contracts/customer/noc/report")
			.then().assertThat().statusCode(200);		
		}
		
		@Test(priority = 7, enabled = true)
		public void testGetEventDispatchNOCReportEndpointByContractId() {	
			//givenContentTypeAndHeader()
			given().contentType("application/json")
				.and().header("Authorization", getAuthToken())
			.and().param("contractId", getCustomerContractId())
			.and().param("yearMonth", "2016-08")
			.and().param("calculationMethod", "SCETenInTen")
			.and().param("source", "Billing")
			.when().get(getBaseURI() + "/events/dispatch/noc/report")
			.then().assertThat().statusCode(200);
			//.and().assertThat().body("customerName", equalTo("Irvine Company"));		
			//TODO: Failing verify later
		}
		
		@Test(priority = 8, enabled = true)
		public void testGetNOCDispatchEventsEndpointByContractId() {	
			givenContentTypeAndHeader()
			.and().param("contract", getCustomerContractId())
			.and().param("month", "01")
			.and().param("startTime", getStartDate())
			.and().param("endTime", getEndDate())
			.when().get(getBaseURI() + "/events/dispatch/noc")
			.then().assertThat().statusCode(200);
			//.and().assertThat().body("customerName", equalTo("Irvine Company"));		
			//TODO: Currently getting empty response. Should validate response
		}
		
		@Test(priority = 9, enabled = true)
		public void testGetNOCDispatchEventsEndpointByDispatchEventId() {	
			//givenContentTypeAndHeader()
			given().contentType("application/json")
				.and().header("Authorization", getAuthToken())
			.when().get(getBaseURI() + "/events/dispatch/noc/"+getDispatchEventId())
			.then().assertThat().statusCode(200);
			//.and().assertThat().body("customerName", equalTo("Irvine Company"));		
			//TODO: Currently getting 500 response. Should validate response
		}
		
		@Test(priority = 10, enabled = true)
		public void testGetNOCSeveritiesEndpoint() {	
			givenContentTypeAndHeader()
			.when().get(getBaseURI() + "/noc/severities")
			.then().assertThat().statusCode(200)
			.and().assertThat().extract().body().asString().contains("High");		
		}
		
		@Test(priority = 11, enabled = true)
		public void testGetNOCIssuesEndpoint() {	
			givenContentTypeAndHeader()
			.when().get(getBaseURI() + "/noc/issues")
			.then().assertThat().statusCode(200)
			.and().assertThat().extract().body().asString().contains("Connectivity");		
		}
		
		@Test(priority = 12, enabled = true)
		public void testGetOutstandingNOCIssuesEndpoint() {	
			givenContentTypeAndHeader()
			.when().get(getBaseURI() + "/noc/issues/outstanding")
			.then().assertThat().statusCode(200)
			.and().assertThat().body("serviceAccountName",hasItem("40Pacifica"));		
		}
		
		@Test(priority = 12, enabled = true)
		public void testGetNOCIssuesEndpointByServiceAccountId() {	
			givenContentTypeAndHeader()
			.when().get(getBaseURI() + "/noc/issues/"+getServiceAccountId())
			.then().assertThat().statusCode(200)
			.and().assertThat().body("serviceAccountName",hasItem("20Pacifica"));		
		}
		
		@Test(priority = 13, enabled = true)
		public void testGetPerformanceSummaryEndpointByAlignedMonth() {	
			givenContentTypeAndHeader()
			.when().get(getBaseURI() + "/noc/performanceSummaries/month/"+"2017-08")
			.then().assertThat().statusCode(200);
			//TODO: Think about how to validate response		
		}
		
		@Test(priority = 14, enabled = true)
		public void testGetAllNOCContractsEndpoint() {	
			givenContentTypeAndHeader()
			.when().get(getBaseURI() + "/noc/contracts")
			.then().assertThat().statusCode(200)
			.and().assertThat().body("name",hasItem("DRAM PDRP 04"));		
		}
		
		@Test(priority = 15, enabled = true)
		public void testGetServiceAccountsThatHavePPAAndSubLapEndpoint() {	
			givenContentTypeAndHeader()
			.when().get(getBaseURI() + "/serviceAccounts/noc")
			.then().assertThat().statusCode(200)
			.and().assertThat().body("name",hasItem("20Pacifica"));		
	
		}
		
		@Test(priority = 16, enabled = true)
		public void testGetNOCSiteEndpointByServiceAccountId() {	
			givenContentTypeAndHeader()
			.when().get(getBaseURI() + "/serviceAccounts/noc/"+getServiceAccountId())
			.then().assertThat().statusCode(200)
			.and().assertThat().body("name",equalTo("20Pacifica"));		
		}
		
		@Test(priority = 17, enabled = true)
		public void testGetCurrentHealthConfigurationByServiceAccountId() {	
			givenContentTypeAndHeader()
			.when().get(getBaseURI() + "/serviceAccounts/noc/"+getServiceAccountId()+"/health/configurations")
			.then().assertThat().statusCode(200)
			.and().assertThat().body("type",hasItem("acceptable_discharge_percent"));		
	
		}
		
		@Test(priority = 18, enabled = true)
		public void testGetCurrentHealthServicesByServiceAccountIds() {	
			givenContentTypeAndHeader()
			.when().get(getBaseURI() + "/serviceAccounts/noc/"+getServiceAccountId()+"/health/services")
			.then().assertThat().statusCode(200)
			.and().assertThat().body("type",hasItem("dequeue_intervals"));			
		}
		
		@Test(priority = 19, enabled = true)
		public void testGetScheduleHistoryByServiceAccountId() {	
			assertTrue(givenContentTypeAndHeader()
			.when().get(getBaseURI() + "/serviceAccounts/noc/"+getServiceAccountId()+"/schedule/history")
			.then().assertThat().statusCode(200)
			.and().assertThat().extract().body().asString().length() > 0);			
	
		}
		
		@Test(priority = 20, enabled = true)
		public void testGetForcedDispatchEventsHistoryByServiceAccountId() {	
			givenContentTypeAndHeader()
			.when().get(getBaseURI() + "/serviceAccounts/noc/"+getServiceAccountId()+"/forcedDispatch/history")
			.then().assertThat().statusCode(200)
			.and().assertThat().body("type",hasItem("Forced"));			
		}
		
		@Test(priority = 21, enabled = true)
		public void testGetCurrentHealthOfServiceAccountByServiceAccountId() {	
			givenContentTypeAndHeader()
			.when().get(getBaseURI() + "/serviceAccounts/noc/"+getServiceAccountId()+"/health/current")
			.then().assertThat().statusCode(200)
			.and().assertThat().extract().body().asString().contains("lifetimeUptime");			
	
		}
		
		@Test(priority = 22, enabled = true)
		public void testGetDispatchEventsByDispatchEventId() {	
			givenContentTypeAndHeader()
			.when().get(getBaseURI() + "/serviceAccounts/noc/dispatchEvent/"+getDispatchEventId())
			.then().assertThat().statusCode(200)
			.and().assertThat().body("address",hasItem("20 Pacifica, Irvine, CA"));			
		}
		
		@Test(priority = 23, enabled = true)
		public void testGetCurrentHealthConditionsByServiceAccountId() {	
			givenContentTypeAndHeader()
			.when().get(getBaseURI() + "/serviceAccounts/noc/"+getServiceAccountId()+"/health/conditions")
			.then().assertThat().statusCode(200)
			.and().assertThat().body("type",hasItem("gridlink_comm"));			
	
		}
		
		@Test(priority = 24, enabled = true)
		public void testSearchForServiceAccounts() {	
			givenContentTypeAndHeader()
			.when().get(getBaseURI() + "/serviceAccounts/noc/search/"+TestBase.serviceAccountName)
			.then().assertThat().statusCode(200)
			.and().assertThat().body("serviceAccountId",hasItem(Integer.parseInt(getServiceAccountId())));			
		}
		
		@Test(priority = 25, enabled = true)
		public void testgetStatusForSingleServiceAccountId() {	
			givenContentTypeAndHeader()
			.when().get(getBaseURI() + "/serviceAccounts/noc/dispatchEvent/"+getDispatchEventId())
			.then().assertThat().statusCode(200)
			.and().assertThat().body("serviceAccountId",contains(Integer.parseInt(getServiceAccountId())));			
		}
		
}
