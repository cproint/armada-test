package com.amsarmada.qa.automation.restapi.tests;


import org.testng.annotations.Test;

import com.amsarmada.qa.automation.util.TestUtil;
import static org.hamcrest.Matchers.*;
/**
 * @author mtulugu
 *
 */
public class LocationalMarginalPricesEndpoints extends TestUtil{

		@Test(priority = 1, enabled = true)
		public void testGetAllLocationalMarginalPricesEndpoint() {	
						givenContentTypeAndHeader()
						.when().get(getBaseURI() + "/locationalMarginalPrices/configurations")
						.then().assertThat().statusCode(200)
						.and().assertThat().body("abbreviation", hasItem("CAISO"));		
		}
		
		@Test(priority = 2, enabled = true)
		public void testGetMostExpensiveDaysEndpointByBalancingAuthorityIdAndMarketAndNode() {	
						givenContentTypeAndHeader()
							.and().param("balancingAuthorityId", getBalancingAuthorityId())
							.and().param("market", getMarketType())
							.and().param("node", getLMPNode())
							.and().param("count", "1")
							.and().param("startTime", getStartDate())
							.and().param("endTime", getEndDate())
						.when().get(getBaseURI() + "/locationalMarginalPrices/highestDays")
						.then().assertThat().statusCode(200);
						//.and().assertThat().body("balancingAuthorityId",hasItem(1));
						//TODO
		}
		

		@Test(priority = 3, enabled = true)
		public void testGetLocationalMarginalPricesEndpointByOneOrMoreMarkets() {	
						givenContentTypeAndHeader()
						.and().param("balancingAuthorityId", getBalancingAuthorityId())
						.and().param("market", getMarketType())
						.and().param("node", getLMPNode())
						.and().param("type", "WattTime")
						.and().param("startTime", getStartDate())
						.and().param("endTime", getEndDate())
					.when().get(getBaseURI() + "/locationalMarginalPrices/highestDays")
					.then().assertThat().statusCode(200);
					//.and().assertThat().body("balancingAuthorityId",hasItem(1));
					//TODO
		}
		
		@Test(priority = 4, enabled = true)
		public void testGetLatestLocationalMarginalPricesEndpoint() {	
					givenContentTypeAndHeader()
						.and().param("balancingAuthorityId", getBalancingAuthorityId())
						.and().param("market", getMarketType())
						.and().param("node", getLMPNode())
						.and().param("type", "WattTime")
					.when().get(getBaseURI() + "/locationalMarginalPrices/highestDays")
					.then().assertThat().statusCode(200);
					//.and().assertThat().body("balancingAuthorityId",hasItem(1));
					//TODO
		}
		
	
}
