package com.amsarmada.qa.automation.restapi.tests;


import org.testng.annotations.Test;

import com.amsarmada.qa.automation.util.TestUtil;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
/**
 * @author mtulugu
 *
 */
public class PortifoliosEndpoints extends TestUtil{

		@Test(priority = 1, enabled = true)
		public void testGetOptimalPortfolioEndpointByServiveAccountId() {	
			//givenContentTypeAndHeader()
			given().contentType("application/json")
				.and().header("Authorization", getAuthToken())
									.and(). param("serviceAccountId",getServiceAccountId())
									.and(). param("type", "PerfectForesight")
									.and(). param("startTime",getStartDate())
									.and(). param("endTime",getEndDate())
								.when().get(getBaseURI() + "/optimalPortfolios")
								.then().assertThat().statusCode(204);
								//	.and().assertThat().content("entityType", hasItem("LSE"));
								//TODO: Validate response
		}
		
		@Test(priority = 2, enabled = true)
		public void testGetAllBillsEndpointByServiveAccountIdAndPortfolioId() {	
			
			//givenContentTypeAndHeader()
			given().contentType("application/json")
				.and().header("Authorization", getAuthToken())

					.when().get(getBaseURI() + "/portfolios/"+getPortfolioId()+"/serviceAccounts/"+getServiceAccountId()+"/bills")
					.then().assertThat().statusCode(200)
					.and().assertThat().body("source", hasItem("Optimization"));		
		}
				
		@Test(priority = 3, enabled = true)
		public void testGetBillPeriodsEndpointByServiveAccountIdAndPortfolioId() {				
					givenContentTypeAndHeader()
					.when().get(getBaseURI() + "/portfolios/"+getPortfolioId()+"/serviceAccounts/"+getServiceAccountId()+"/billPeriods")
					.then().assertThat().statusCode(200)
					.and().assertThat().body("actual", hasItem(true));		
		}
		
		@Test(priority = 4, enabled = true)
		public void testGetIntervalsEndpointByServiveAccountIdAndPortfolioId() {				
					givenContentTypeAndHeader()
						.and().param("startTime",getStartDate())
						.and().param("endTime",getEndDate())
						.and().param("tag","power.grid")
					.when().get(getBaseURI() + "/portfolios/"+getPortfolioId()+"/serviceAccounts/"+getServiceAccountId()+"/intervals")
					.then().assertThat().statusCode(200);
					//.and().assertThat().content("actual", hasItem(true));
					//TODO: Validate response. Currently shows NaN
		}
		
		@Test(priority = 4, enabled = true)
		public void testGetIntervalsArrayEndpointByServiveAccountIdAndPortfolioId() {				
					givenContentTypeAndHeader()
						.and().param("startTime",getStartDate())
						.and().param("endTime",getEndDate())
						.and().param("tag","power.grid")
					.when().get(getBaseURI() + "/portfolios/"+getPortfolioId()+"/serviceAccounts/"+getServiceAccountId()+"/intervals/array")
					.then().assertThat().statusCode(200);
					//.and().assertThat().content("actual", hasItem(true));
					//TODO: Validate response. Currently shows null values as an array
		}
		
		@Test(priority = 5, enabled = true)
		public void testGetIntervalsStatsEndpointByServiveAccountIdAndPortfolioId() {				
					givenContentTypeAndHeader()
						.and().param("startTime",getStartDate())
						.and().param("endTime",getEndDate())
						.and().param("tag","power.grid")
					.when().get(getBaseURI() + "/portfolios/"+getPortfolioId()+"/serviceAccounts/"+getServiceAccountId()+"/intervals/stats")
					.then().assertThat().statusCode(200);
					//.and().assertThat().content("actual", hasItem(true));
					//TODO: Validate response. Currently shows null value
		}
		
		@Test(priority = 6, enabled = true)
		public void testGetIntervalsEndpointByPowerPurchaseAgreementId() {				
					givenContentTypeAndHeader()
						.and().param("startTime",getStartDate())
						.and().param("endTime",getEndDate())
						.and().param("tag","power.grid")
					.when().get(getBaseURI() + "/portfolios/"+getPortfolioId()+"/ppas/"+getPowerPurchaseAgreementId()+"/intervals")
					.then().assertThat().statusCode(200);
					//.and().assertThat().content("actual", hasItem(true));
					//TODO: Validate response. Currently empty array
		}
		
		//TODO: get /portfolios/scenario/{analysisId} 
		
		@Test(priority = 8, enabled = true)
		public void testGetPortfoliosEndpointByDateRange() {						
			givenContentTypeAndHeader()
						.and().param("startTime","2016-01-30T00:00:00.000Z")
						.and().param("endTime", getEndDate())
					.when().get(getBaseURI() + "/portfolios/range")
					.then().assertThat().statusCode(200)
						.and().assertThat().content("email", hasItem("test"));
					//TODO: Validate response using custom values 
		}
		
		@Test(priority = 9, enabled = true)
		public void testGetPortfolioEndpointByPortfolioId() {						
			givenContentTypeAndHeader()
					.when().get(getBaseURI() + "/portfolios/"+getPortfolioId())
					.then().assertThat().statusCode(200)
						.and().assertThat().content("portfolioId", equalTo(Integer.parseInt(getPortfolioId())));
		}
		
		@Test(priority = 9, enabled = false)
		public void testGetPortfolioPlotImageEndpointByServiveAccountIdAndPortfolioId() {									
			
			logger.info(getBaseURI() + "/portfolioSitePlot/"+getPortfolioId()+"/"+getServiceAccountId());
			givenContentTypeAndHeader()
			.when().get(getBaseURI() + "/portfolioSitePlot/"+Long.parseLong(getPortfolioId())+"/"+Long.parseLong(getServiceAccountId()))
			.then().assertThat().statusCode(204);
			//TODO: Validate response using custom values . Also, validate responseCode swagger shows 204. But here it shows 500?
		}
		

}
