package com.amsarmada.qa.automation.restapi.tests;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import com.amsarmada.qa.automation.util.TestUtil;
/**
 * @author mtulugu
 *
 */
public class TariffsEndpoints extends TestUtil{

		@Test(priority = 1, enabled = true)
		public void testGetAllTariffsEndpointByLSEId() {			
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/tariffs/lse/"+getLSEId())
						.then().assertThat().statusCode(200)
							.and().assertThat().body("lseName", anything("Southern California Edison Co"));		
		}
	
		@Test(priority = 2, enabled = true)
		public void testGetLSETimeZoneEndpointByLSEId() {			
				assertTrue(givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/tariffs/lse/"+getLSEId()+"/timezone")
						.then().assertThat().statusCode(200)
						.and().assertThat().extract().body().asString().contains("America/Los_Angeles"));
		}
		
		@Test(priority = 3, enabled = true)
		public void testGetTariffsEndpointByTariffId() {			
			//givenContentTypeAndHeader()
			given().contentType("application/json")
				.and().header("Authorization", getAuthToken())
						.when().get(getBaseURI() + "/tariffs/"+getTariffId())
						.then().assertThat().statusCode(200)
						.and().assertThat().body("json.lseName", containsInAnyOrder("Southern California Edison Co"));		
		}
		
		@Test(priority = 4, enabled = true)
		public void testGetTariffsEndpointByMasterTariffId() {				
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/tariffs/masterTariff/"+getMasterTariffId())
						.then().assertThat().statusCode(200)
						.and().assertThat().body("code", hasItem("TOU-8-B-Below 2kV-DA"));		
		}
		
		@Test(priority = 5, enabled = true)
		public void testGetEffectiveTariffsEndpointByMasterTariffId() {				
						givenContentTypeAndHeader()
							.and().param("startTime", getStartDate())
							.and().param("endTime", getEndDate())
						.when().get(getBaseURI() + "/tariffs/masterTariff/"+getMasterTariffId()+"/effective")
						.then().assertThat().statusCode(200)
						.and().assertThat().body("code", hasItem("TOU-8-B-Below 2kV-DA"));		
		}
		
		@Test(priority = 6, enabled = true)
		public void testGetActiveTariffsEndpointByMasterTariffId() {				
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/tariffs/masterTariff/"+getMasterTariffId()+"/active")
						.then().assertThat().statusCode(200)
						.and().assertThat().body("code", containsString("TOU-8-B-Below 2kV-DA"));		
		}
		
		@Test(priority = 7, enabled = true)
		public void testGetTariffRateChangesEndpointByMasterTariffId() {				
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/tariffs/rateChanges/"+getMasterTariffId())
						.then().assertThat().statusCode(200)
						.and().assertThat().body("type", hasItems("OffPeak","MidPeak"));		
		}
		
		@Test(priority = 8, enabled = true)
		public void testGetSeasonTariffRateChangesEndpointByMasterTariffId() {

			//givenContentTypeAndHeader()
			given().contentType("application/json")
				.and().header("Authorization", getAuthToken())
						.and().param("startTime", getStartDate())
						.and().param("endTime", getEndDate())
						.and().param("timezone", "America/Los_Angeles")
						.when().get(getBaseURI() + "/tariffs/rateChanges/"+getMasterTariffId()+"/season")
						.then().assertThat().statusCode(200)
						.and().assertThat().body("type", hasItem("OFF_PEAK"));		
		}
}
