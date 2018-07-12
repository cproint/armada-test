package com.amsarmada.qa.automation.hcp.pages;

import java.util.List;

import org.openqa.selenium.By;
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
public class ProfilePage extends TestBase {
	
	@FindBy(css = ".mb3")
	private WebElement profileTitle;

	@FindBy(css = "li:nth-of-type(1) > .col-2 > .typ--dark")
	private WebElement name;

	@FindBy(css = "li:nth-of-type(2) > .col-2 > .typ--dark")
	private WebElement jobTitle;

	@FindBy(css = "li:nth-of-type(3) > .col-2 > .typ--dark")
	private WebElement email;

	@FindBy(css = "li:nth-of-type(4) > .col-2 > .typ--dark")
	private WebElement siteList;

	@FindBy(css = "li:nth-of-type(1) > .col-10>span")
	private WebElement userName;

	@FindBy(css = "li:nth-of-type(2) > .col-10>span")
	private WebElement userJobTitle;

	@FindBy(css = "li:nth-of-type(3) > .col-10>span")
	private WebElement userEmail;

	@FindBy(css = "span > .list--hash>li>a")
	private WebElement totalSitesCount;

	@FindBy(css = ".icon2-close-24.typ--dark")
	private WebElement closePopUpWindow;

	@FindBy(css = ".list--block>li:nth-of-type(1)>a")
	private WebElement profileTab;

	@FindBy(css = ".list--block>li:nth-of-type(3)>a")
	private WebElement logoutTab;

	@FindBy(css = ".list--block>li:nth-of-type(2)>a")
	private WebElement userManagementTab;
	
	@FindBy(css = ".preferences__form>div>div>a")
	private WebElement addUserLink;
	
	@FindBy(css = ".login.p4.theme--light>form")
	@CacheLookup
	private WebElement loginForm;
	
	public ProfilePage(){
		PageFactory.initElements(driver, this);
	}
	
	//Actions
	public boolean isProfileTitleDisplayed() {

		if (TestUtil.isElementPresent(driver, profileTitle)) {
			return true;
		}
		return false;
	}

	public boolean isUserNameDisplayed() {

		if (TestUtil.isElementPresent(driver, name)) {
			return true;
		}
		return false;
	}

	public boolean isJobTitleDisplayed() {

		if (TestUtil.isElementPresent(driver, jobTitle)) {
			return true;
		}
		return false;
	}

	public boolean isEmailAddressDisplayed() {

		if (TestUtil.isElementPresent(driver, email)) {
			return true;
		}
		return false;
	}

	public boolean isSiteListDisplayed() {

		if (TestUtil.isElementPresent(driver, siteList)) {

			return true;
		}
		return false;
	}

	public String getDataPointsOnProfilePage() {

		List<WebElement> totalSites = driver.findElements(By.cssSelector("span >.list--hash>li>a"));

		int totalCountOfSites = totalSites.size();

		return userName.getText() + " " + userJobTitle.getText() + " " + userEmail.getText() + " " + totalCountOfSites;

	}

	public boolean closePopUpWindowIsDisplayed() {

		if (TestUtil.isElementPresent(driver, closePopUpWindow)) {

			return true;
		}
		return false;
	}

	public boolean profileTabIsDisplayed() {

		if (TestUtil.isElementPresent(driver, profileTab)) {

			return true;
		}
		return false;
	}

	public boolean userManagementTabIsDisplayed() {

		if (TestUtil.isElementPresent(driver, userManagementTab)) {

			return true;
		}
		return false;
	}

	public boolean logoutTabIsDisplayed() {

		if (TestUtil.isElementPresent(driver, logoutTab)) {

			return true;
		}
		return false;
	}
	
	public UserManagementPage clickUserManagementLink() {
		
		userManagementTab.click();
		
		return new UserManagementPage();
	}
	
	public LogoutPage clickLogoutLink(){
		
		logoutTab.click();
		TestUtil.explicitWaitForElement(loginForm);
		return new LogoutPage();
	}

}
