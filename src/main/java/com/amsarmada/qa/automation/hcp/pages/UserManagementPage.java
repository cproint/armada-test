package com.amsarmada.qa.automation.hcp.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.amsarmada.qa.automation.base.TestBase;
import com.amsarmada.qa.automation.util.TestUtil;
/**
 * @author mtulugu
 *
 */
public class UserManagementPage extends TestBase {
	
	@FindBy(css = "h3.mb0")
	private WebElement userManagementTitle;

	@FindBy(css = "thead>tr>td:nth-of-type(1)")
	private WebElement nameHeading;

	@FindBy(css = "thead>tr>td:nth-of-type(2)")
	private WebElement titleHeading;

	@FindBy(css = "thead>tr>td:nth-of-type(3)")
	private WebElement emailHeading;

	@FindBy(css = "thead>tr>td:nth-of-type(4)")
	private WebElement permissionsHeading;

	@FindBy(css = "thead>tr>td:nth-of-type(5)")
	private WebElement statusHeading;

	@FindBy(css = "input.mr1")
	private WebElement activeUsersCheckbox;
	
	@FindBy(css = "span.ml2 > span > input.mr1")
	private WebElement inActiveUsersCheckbox;
	
	@FindBy(css = "a[href*='/users/edit/64']")
	private WebElement editLink;

	@FindBy(css = "a[href$='create']")
	private WebElement addUserLink;

	@FindBy(css = "a[href*='edit']")
	private WebElement totalUserCount;

	@FindBy(css = ".icon2-close-24")
	private WebElement closeUserManagementWindowIcon;
	
	@FindBy(css = ".save-user")
	private WebElement saveUserButton;
	
	@FindBy(css = "button.btn")
	private WebElement createUserButton;
	
	public UserManagementPage(){
		PageFactory.initElements(driver, this);
	}

	public boolean isUserManagementTitleDisplayed() {

		if (TestUtil.isElementPresent(driver, userManagementTitle)) {
			return true;
		}
		return false;
	}

	public boolean isNameHeadingDisplayed() {

		if (TestUtil.isElementPresent(driver, nameHeading)) {
			return true;
		}
		return false;
	}

	public boolean isEmailHeadingDisplayed() {

		if (TestUtil.isElementPresent(driver, emailHeading)) {
			return true;
		}
		return false;
	}

	public boolean isPermssionsHeadingDisplayed() {

		if (TestUtil.isElementPresent(driver, permissionsHeading)) {
			return true;
		}
		return false;
	}

	public boolean isStatusHeadingDisplayed() {

		if (TestUtil.isElementPresent(driver, statusHeading)) {

			return true;
		}
		return false;
	}

	public boolean isEditLinkDisplayed() {

		if (TestUtil.isElementPresent(driver, editLink)) {

			return true;
		}
		return false;
	}

	public boolean isAddUserLinkDisplayed() {

		if (TestUtil.isElementPresent(driver, addUserLink)) {

			return true;
		}
		return false;
	}

	public boolean isCloseUserManagementWindowIconDisplayed() {

		if (TestUtil.isElementPresent(driver, closeUserManagementWindowIcon)) {

			return true;
		}
		return false;
	}
	
	public boolean isActiveUsersCheckboxSelectedAndDisplayed() {

		if (TestUtil.isElementPresent(driver, activeUsersCheckbox) && activeUsersCheckbox.isSelected()) {

			return true;
		}
		return false;
	}
	
	public boolean isInactiveUsersCheckboxDisplayed() {

		if (TestUtil.isElementPresent(driver, inActiveUsersCheckbox)) {

			return true;
		}
		return false;
	}
	
	public boolean isActiveUsersCheckboxCanbeSelected() {

		if (activeUsersCheckbox.isSelected()) {
			activeUsersCheckbox.click(); //Uncheck
			activeUsersCheckbox.click(); //recheck
			return true;
		} else if (!activeUsersCheckbox.isSelected()) {
			activeUsersCheckbox.click(); //check
			return true;
		}
		return false;
	}
	
	public boolean isInActiveUsersCheckboxCanbeSelected() {

		if (inActiveUsersCheckbox.isSelected()) {
			inActiveUsersCheckbox.click(); //Uncheck
			inActiveUsersCheckbox.click(); //recheck
			return true;
		} else if (!inActiveUsersCheckbox.isSelected()) {
			inActiveUsersCheckbox.click(); //check
			return true;
		}
		return false;
	}
	
	public int getUserCountFromUIOnUserManagementPage() {

		List<WebElement> totalUserCount = driver.findElements(By.cssSelector("a[href*='edit']"));

		int totalUsersOnUI = totalUserCount.size();

		return totalUsersOnUI;

	}

/*	public EditUserPageTest clickEditUserLink() {

		driver.findElement(
				By.cssSelector("a[href*='" + DataFromRestAPI.getTestUserIdForEditUserPage() + "']"))
				.click();
		TestUtil.waitForElement(saveUserButton);
		return new EditUserPageTest();

	}*/

	public EditUserPage clickEditUserLink() {

		editLink.click();
		TestUtil.explicitWaitForElement(saveUserButton);
		return new EditUserPage();

	}
	
	
	public AddUserPage clickAddUserLink() {

		addUserLink.click();
		TestUtil.explicitWaitForElement(createUserButton);
		return new AddUserPage();

	}
	

	
}
