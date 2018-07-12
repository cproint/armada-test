package com.amsarmada.qa.automation.restapi.tests;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import com.amsarmada.qa.automation.util.TestUtil;
/**
 * @author mtulugu
 *
 */
public class GatewayStatisticsEndpoints extends TestUtil{

		@Test(priority = 1, enabled = true)
		public void testGetAuxiliaryNOCEndpointByServiceAccountId() {	
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/auxiliary/noc")
						.then().assertThat().statusCode(200)						
						.and().assertThat().extract().body().asString().contains("interval");		
		}
		
		@Test(priority = 2, enabled = true)
		public void testGetEfficienyBinEndpointByServiceAccountId() {	
			givenContentTypeAndHeader()
			.and().param("minPower","1")
			.and().param("maxPower","100")
			.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/efficiency/bin")
			.then().assertThat().statusCode(200)
			.and().assertThat().extract().body().asString().contains("powerBucket");		

		}
		
		@Test(priority = 3, enabled = true)
		public void testGetGatewayFirmwareEndpointByServiceAccountId() {	
			givenContentTypeAndHeader()
			.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/firmware")
			.then().assertThat().statusCode(200)
			.and().assertThat().extract().body().asString().contains("internalVersion");		

		}
		
		@Test(priority = 4, enabled = true)
		public void testGetCumulativePowerLevelsEndpointByServiceAccountId() {	
			givenContentTypeAndHeader()
			.and().param("minPower","1")
			.and().param("maxPower","100")
			.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/powerLevel/cumulative")
			.then().assertThat().statusCode(200)
			.and().assertThat().extract().body().asString().contains("power");		

		}
		
		
		@Test(priority = 5, enabled = true)
		public void testGetPowerLevelsRangeEndpointByServiceAccountId() {	
			givenContentTypeAndHeader()
			.and().param("startTime",getStartDate())
			.and().param("endTime",getEndDate())
			.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/powerLevel/range")
			.then().assertThat().statusCode(200);
			//No meaning of validating output
		}
				
		@Test(priority = 6, enabled = true)
		public void testGetNominalPowerLevelsEndpointByServiceAccountId() {	
			givenContentTypeAndHeader()
			.and().param("minPower","1")
			.and().param("maxPower","100")
			.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/powerLevel/nominal")
			.then().assertThat().statusCode(200)
			.and().assertThat().extract().body().asString().contains("power");		

		}
		
		@Test(priority = 7, enabled = true)
		public void testGetGatewayUptimeChangesEndpointByServiceAccountId() {	
			givenContentTypeAndHeader()
			.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/uptime/changes")
			.then().assertThat().statusCode(200)
			.and().assertThat().extract().body().asString().contains("power");		

		}
		
		@Test(priority = 8, enabled = true)
		public void testGetGatewayUptimeMonthlyEndpointByServiceAccountId() {	
			givenContentTypeAndHeader()
			.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/uptime/monthly")
			.then().assertThat().statusCode(200)
			.and().assertThat().extract().body().asString().contains("uptime");		

		}
		@Test(priority = 9, enabled = true)
		public void testGetPerformanceBasedIncentiveEndpointByServiceAccountId() {	
			//givenContentTypeAndHeader()
given().contentType("application/json")
.and().header("Authorization", getAuthToken())
			.and().param("startTime","2018-01")
			.and().param("endTime","2018-02")
			.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/pbi")
			.then().assertThat().statusCode(200)
			.and().assertThat().extract().body().asString().contains("totalEnergyDischarged");		
			//TODO: get YYYY-MM	
		}
		@Test(priority = 10, enabled = true)
		public void testGetPerformanceBasedIncentiveEndpointForNOCByServiceAccountId() {	
			givenContentTypeAndHeader()
			.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/pbi/noc")
			.then().assertThat().statusCode(200)
			.and().assertThat().extract().body().asString().contains("totalEnergyDischarged");		
		}

		@Test(priority = 11, enabled = true)
		public void testGetPerformanceBasedIncentiveEndpointForNOCByServiceAccountIdAndNumOfyears() {	
			givenContentTypeAndHeader()
			.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/pbi/noc/yearNumber/"+2)
			.then().assertThat().statusCode(200)
			.and().assertThat().extract().body().asString().contains("totalEnergyDischarged");		
		}

		@Test(priority = 11, enabled = true)
		public void testGetCurrentPerformanceBasedIncentiveEndpointForNOCByServiceAccountId() {	
			givenContentTypeAndHeader()
			.when().get(getBaseURI() + "/serviceAccounts/"+getServiceAccountId()+"/pbi/current")
			.then().assertThat().statusCode(200)
			.and().assertThat().extract().body().asString().contains("totalEnergyDischarged");		
		}
}
