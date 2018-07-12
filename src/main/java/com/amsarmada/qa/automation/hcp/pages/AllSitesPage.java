package com.amsarmada.qa.automation.hcp.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.amsarmada.qa.automation.base.TestBase;
/**
 * @author mtulugu
 *
 */
public class AllSitesPage extends TestBase {
	
	@FindBy(css = "a[href$='map']")
	private WebElement mapLink;

	@FindBy(css = "a[href$='table']")
	private WebElement tableLink;
	

	public AllSitesPage(){
		PageFactory.initElements(driver, this);
	}
	
	//Actions
	
	public boolean isMapLinkDisplayed(){
		return mapLink.isDisplayed();
	}
	
	public boolean isTableLinkDisplayed(){
		return tableLink.isDisplayed();
	}
	
	public MapPage clickMapLink() {
		mapLink.click();		
		return new MapPage();
	}
	
	public PortfolioTablePage clickTableLink() {
		tableLink.click();		
		return new PortfolioTablePage();
	}

}
