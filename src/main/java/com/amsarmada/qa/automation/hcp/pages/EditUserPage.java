package com.amsarmada.qa.automation.hcp.pages;

import static org.testng.Assert.assertTrue;

//selenium.By shows error with Selenium 3.10.0 and above
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.amsarmada.qa.automation.base.TestBase;
import com.amsarmada.qa.automation.hcp.pages.LogoutPage;
import com.amsarmada.qa.automation.util.DataFromRestAPI;
import com.amsarmada.qa.automation.util.TestUtil;
/**
 * @author mtulugu
 *
 */
public class EditUserPage extends TestBase{
	
	String randomString;
	String originalUserName = "Test User";
	String originalUserTitle = "Test";
	int custCounter;
	int siteCounter;

	@FindBy(css = ".mb3")
	private WebElement userName;

	@FindBy(css = "div:nth-of-type(1) > .user-input")
	private WebElement userNameTextBox;

	@FindBy(css = "div:nth-of-type(2) > .user-input")
	private WebElement userTitleTextBox;

	@FindBy(css = "div[class='user-edit-row']:nth-of-type(1)> .typ--dark")
	private WebElement userNameText;

	@FindBy(css = "div[class='user-edit-row']:nth-of-type(2)> .typ--dark")
	private WebElement userTitleText;

	@FindBy(css = "div[class='user-edit-row']:nth-of-type(3)> .typ--dark")
	private WebElement adminText;

	@FindBy(css = "div[class='user-edit-row']:nth-of-type(4)> .typ--dark")
	private WebElement customersText;

	@FindBy(css = "div[class='user-edit-row']:nth-of-type(6)> .typ--dark")
	private WebElement sitesText;

	@FindBy(css = "div:nth-of-type(3)>span:nth-of-type(2) > input")
	private WebElement canAdministerUserCheckbox;

	@FindBy(css = "div:nth-of-type(6) > span:nth-of-type(2) >input")
	private WebElement canAccessAllServiceAccountsCheckbox;
	
	@FindBy(css = "div:nth-of-type(5) > span > div:nth-of-type(1) >input")
	private WebElement ieuaCheckBox;
	
	@FindBy(css = "div:nth-of-type(5) > span > div:nth-of-type(2) >input")
	private WebElement irvineCompanyCheckBox;
	
	@FindBy(css = "div:nth-of-type(7) > span > div:nth-of-type(1) >input")
	private WebElement checkBoxForFirstSite; // RP5
	
	@FindBy(css = "div:nth-of-type(7) > span > div:nth-of-type(2) >input")
	private WebElement checkBoxForSecondSite; // PP1	

	@FindBy(css = ".save-user")
	private WebElement saveUserButton;

	@FindBy(css = ".disappearing-text.text-green")
	private WebElement successMessageSaveUserButton;

	@FindBy(css = ".mt1.typ--error")
	private WebElement failureMessageSaveUserButton;

	@FindBy(css = ".btn.float-left")
	private WebElement passwordResetButton;	
	
	@FindBy(css = ".password-reset-modal > .typ--actionable-color")
	private WebElement passwordResetConfirmationMessage;
	
	@FindBy(css = ".user-deactivate-modal > .typ--actionable-color")
	private WebElement userActivateOrDeactivateConfirmationMessage;
	
	@FindBy(css = ".submit-row > .btn:nth-of-type(1)")
	private WebElement passwordResetOrActivateOrDeactivateButtonOnModalWindow;
	
	@FindBy(css = ".submit-row > .btn:nth-of-type(2)")
	private WebElement cancelButtonForPasswordResetOrActivateOrDeactivateButtons;

	@FindBy(css = ".btn.float-right")
	private WebElement activateOrDeactivateButton;

	@FindBy(css = "a:nth-of-type(1) > .typ--dark")
	private WebElement closeEditUserWindowIcon;

	@FindBy(css = ".typ--bold")
	private WebElement logoutLink;
	
	@FindBy(css = ".preferences__form>div>div>a")
	private WebElement addUserLink;
	
	@FindBy(css = "button[type='submit']")
	private WebElement loginButton;

	public EditUserPage(){
		PageFactory.initElements(driver, this);
	}
	
	//Actions
	
	public boolean isUserNameDisplayed() {

		if (TestUtil.isElementPresent(driver, userName)) {
			return true;
		}
		return false;
	}

	public boolean isUserNameTextBoxDisplayed() {

		if (TestUtil.isElementPresent(driver, userNameTextBox)) {
			return true;
		}
		return false;
	}

	public boolean isUserTitleTextBoxDisplayed() {

		if (TestUtil.isElementPresent(driver, userTitleTextBox)) {
			return true;
		}
		return false;
	}

	public boolean isUserNameTextDisplayed() {

		if (TestUtil.isElementPresent(driver, userNameText)) {
			return true;
		}
		return false;
	}

	public boolean isUserTitleTextDisplayed() {

		if (TestUtil.isElementPresent(driver, userTitleText)) {

			return true;
		}
		return false;
	}

	public boolean isAdminTextDisplayed() {

		if (TestUtil.isElementPresent(driver, adminText)) {

			return true;
		}
		return false;
	}

	public boolean isCustomersTextDisplayed() {

		if (TestUtil.isElementPresent(driver, customersText)) {

			return true;
		}
		return false;
	}

	public boolean isSitesTextDisplayed() {

		if (TestUtil.isElementPresent(driver, sitesText)) {

			return true;
		}
		return false;
	}

	public boolean isCanAdministerUserCheckboxDisplayed() {

		if (TestUtil.isElementPresent(driver, canAdministerUserCheckbox)) {

			return true;
		}
		return false;
	}

	public boolean isCanAccessAllServiceAccountsCheckboxDisplayed() {

		if (TestUtil.isElementPresent(driver, canAccessAllServiceAccountsCheckbox)) {

			return true;
		}
		return false;
	}

	public boolean isSaveUserButtonDisplayed() {

		if (TestUtil.isElementPresent(driver, saveUserButton)) {

			return true;
		}
		return false;
	}

	public boolean isPasswordResetButtonDisplayed() {

		if (TestUtil.isElementPresent(driver, passwordResetButton)) {

			return true;
		}
		return false;
	}

	public boolean isActivateOrDeactivateButtonDisplayed() {

		if (TestUtil.isElementPresent(driver, activateOrDeactivateButton)) {

			return true;
		}
		return false;
	}

	public boolean isCloseEditUserWindowIconDisplayed() {

		if (TestUtil.isElementPresent(driver, closeEditUserWindowIcon)) {

			return true;
		}
		return false;
	}

	public void clickSaveUserButtonWithValidUserNameAndUserTitle() {

		//randomString = new Random().nextInt() + "";
		userNameTextBox.clear();
		userNameTextBox.sendKeys(originalUserName);
		userTitleTextBox.clear();
		userTitleTextBox.sendKeys(originalUserTitle);
		saveUserButton.click();
		TestUtil.explicitWaitForElement(successMessageSaveUserButton);

		// return successMessageSaveUserButton.getText();
	}

	public void clickSaveUserButtonWithBlankUserName() {

		userNameTextBox.clear();
		userNameTextBox.sendKeys(""); // TODO: Not working. It is  typing what is already there
		saveUserButton.click();
		TestUtil.explicitWaitForElement(failureMessageSaveUserButton);

	}

	public String clickSaveUserButtonWithInValidUserTitle() {

		userTitleTextBox.clear();
		userTitleTextBox.sendKeys("");
		saveUserButton.click();
		TestUtil.explicitWaitForElement(failureMessageSaveUserButton);

		return failureMessageSaveUserButton.getText();
	}

	public void resetUserNameAndUserTitle(){
		userNameTextBox.clear();
		userNameTextBox.sendKeys(originalUserName);
		userTitleTextBox.clear();
		userTitleTextBox.sendKeys(originalUserTitle);
		saveUserButton.click();
		TestUtil.explicitWaitForElement(successMessageSaveUserButton);
	}
	
	public void clickPasswordResetButton() {
		passwordResetButton.click();
		TestUtil.explicitWaitForElement(cancelButtonForPasswordResetOrActivateOrDeactivateButtons);
		assertTrue(passwordResetConfirmationMessage.getText().equalsIgnoreCase("Are you sure you wish to reset Test User's password?"));
		cancelButtonForPasswordResetOrActivateOrDeactivateButtons.click();
		passwordResetButton.click();
		//TODO: userNameTextBoxIsDisplayed.getText() not working
		assertTrue(passwordResetConfirmationMessage.getText().equalsIgnoreCase("Are you sure you wish to reset Test User's password?"));
		passwordResetOrActivateOrDeactivateButtonOnModalWindow.click();
		TestUtil.explicitWaitForElement(cancelButtonForPasswordResetOrActivateOrDeactivateButtons);
	}

	public void userActivattionAndDeactivation() {
		activateOrDeactivateButton.click();
		TestUtil.explicitWaitForElement(cancelButtonForPasswordResetOrActivateOrDeactivateButtons);
		assertTrue(userActivateOrDeactivateConfirmationMessage.getText().equalsIgnoreCase("Are you sure you wish to deactivate this user?") || userActivateOrDeactivateConfirmationMessage.getText().equalsIgnoreCase("Are you sure you wish to activate this user?"));
		cancelButtonForPasswordResetOrActivateOrDeactivateButtons.click();
		TestUtil.explicitWaitForElement(cancelButtonForPasswordResetOrActivateOrDeactivateButtons);

	}

	public String validateUserPermissionsOnEditUserPage() {
		
		if (!driver.findElement(By.cssSelector("div:nth-of-type(5) > span > div:nth-of-type(1) >input")).isSelected()){
			ieuaCheckBox.click();
		}
		
		if (!driver.findElement(By.cssSelector("div:nth-of-type(5) > span > div:nth-of-type(2) >input")).isSelected()){
			irvineCompanyCheckBox.click();
		}
		
		custCounter = 0;
		for (int i=1; i <=2;i++){
			
			if (driver.findElement(By.cssSelector("div:nth-of-type(5) > span > div:nth-of-type("+i+""+") >input")).isSelected()) {
				
				custCounter++;
			}
		
		
		}
		
		
		if (checkBoxForFirstSite.isSelected()){
			checkBoxForFirstSite.click();
		}
		
		if (checkBoxForSecondSite.isSelected()){
			checkBoxForSecondSite.click();
		}
		
		siteCounter = 0;
		
		int operationalServiceCount = DataFromRestAPI.getOperationalServiceAccountCount();
		
		for (int i=1; i <=operationalServiceCount;i++){
		
			if (driver.findElement(By.cssSelector("div:nth-of-type(7) > span > div:nth-of-type("+i+""+") >input")).isSelected()){		
				siteCounter++;
			}
		
		
		}

		saveUserButton.click();

		return canAdministerUserCheckbox.isSelected()+"" + " " + canAccessAllServiceAccountsCheckbox.isSelected()+"" + " "+ custCounter + " " + siteCounter;

	}
	

	public void clickBrowserBackButtonOEditUserPage() {

		driver.navigate().back();
		TestUtil.explicitWaitForElement(addUserLink);

		}
	
	public LogoutPage EditUser() {

		logoutLink.click();
		TestUtil.explicitWaitForElement(loginButton);
		return new LogoutPage();

	}

}
