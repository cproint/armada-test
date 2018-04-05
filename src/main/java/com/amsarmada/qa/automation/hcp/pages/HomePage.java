package com.amsarmada.qa.automation.hcp.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.amsarmada.qa.automation.base.TestBase;
import com.amsarmada.qa.automation.util.TestUtil;

/**
 * @author mtulugu
 *
 */
public class HomePage extends TestBase{
		
	@FindBy(css = "span[class*='ams-logo']")
	@CacheLookup		//homePageImage will be stored in cache memory for the subsequent calls rather than using Browser/DOM/css etc. More useful when we use xpath etc. Note that if the element is changed dynamically then it gices StaleElementException
	private WebElement homePageImage;

	@FindBy(css = ".typ--caps>a[href*='overview']")
	@CacheLookup
	private WebElement overviewPageLink;

	@FindBy(css = ".typ--caps>a[href*='battery']")
	@CacheLookup
	private WebElement realTimeDataPageLink;

	@FindBy(css = ".typ--caps>a[href*='trends']")
	@CacheLookup
	private WebElement trendsPageLink;

	@FindBy(css = ".typ--caps>a[href*='energy']")
	@CacheLookup
	private WebElement energySupplyPageLink;
	
	@FindBy(css = ".chart__stacked--top > .chart")
	@CacheLookup
	private WebElement energyUsageChart;

	@FindBy(css = "div.header__nav > div > .dropdown--header")
	@CacheLookup
	private WebElement dropDownArrowForAllSites;

	@FindBy(css = "div.header__right > div > .dropdown--header--right")
	@CacheLookup
	private WebElement dropDownArrowForLogout;
	
	@FindBy(css = "div.header__right > div > .dropdown--header--right")
	@CacheLookup
	private WebElement dropDownArrowForProfilePage;
	
	@FindBy(css = "li.dropdown__item:nth-child(1)")
	@CacheLookup
	private WebElement allSitesDropdownListItem;
	
	@FindBy(css = "li.dropdown__item:nth-of-type(1)")
	@CacheLookup
	private WebElement settingsMenuItem;
	
	@FindBy(css = "li.dropdown__item:nth-of-type(2)")
	@CacheLookup
	private WebElement logoutMenuItem;
	
	public HomePage(){
		PageFactory.initElements(driver, this);
	}
	
	//Actions
	
	public boolean isHomePageImageDisplayed(){
		return homePageImage.isDisplayed();
	}
	
	public boolean isOverviewPageLinkdispayed(){
		return overviewPageLink.isDisplayed();
	}
	
	public boolean isRealTimeDataPageLinkDisplayed(){
		return realTimeDataPageLink.isDisplayed();
	}
	
	public boolean isTrendsPageLinkDisplayed(){
		return trendsPageLink.isDisplayed();
	}

	public boolean isEnergySupplyPageLinkDisplayed(){
		return energySupplyPageLink.isDisplayed();
	}
		
	public OverviewPage clickOverviewPageLink(){
	
		overviewPageLink.click();
		return new OverviewPage();
	}
	
	public RealTimeBatteryChargePage clickRealTimeDataPageLink(){
		
		realTimeDataPageLink.click();
		TestUtil.explicitWaitForElement(energyUsageChart);
		return new RealTimeBatteryChargePage();
	}
	
	public TrendsPage clickTrendsPageLink(){
		
		trendsPageLink.click();
		return new TrendsPage();
	}
	
	public EnergySupplyPage clickEnergySupplyPageLink(){
		
		energySupplyPageLink.click();
		return new EnergySupplyPage();
	}
	
	public AllSitesPage clickDropDownArrowForAllSites(){
		
		dropDownArrowForAllSites.click();
		allSitesDropdownListItem.click();
		return new AllSitesPage();
	}
	
	public LogoutPage clickLogoutLink(){
		
		dropDownArrowForLogout.click();
		return new LogoutPage();
	}
	
	public ProfilePage clickSettingsMenuItem(){
		
		dropDownArrowForProfilePage.click();
		settingsMenuItem.click();
		return new ProfilePage();
	}
	
	public LogoutPage clickLogoutMenuItem(){
		
		dropDownArrowForProfilePage.click();
		logoutMenuItem.click();
		return new LogoutPage();
	}
	
}