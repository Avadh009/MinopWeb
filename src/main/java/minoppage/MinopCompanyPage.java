package minoppage;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.initBase;
import utils.Utils;

/*
 * Nitesh Singh
 * 
 * */

public class MinopCompanyPage extends initBase {

	WebDriver driver;
	private static String exceptionDesc;
	Utils utils = new Utils(driver);

	public MinopCompanyPage(WebDriver driver) {
		this.driver = driver;
		utils = new Utils(this.driver);
		PageFactory.initElements(driver, this);
	}

//	----------------------------------------------------------------

	// Add Company Section

	@FindBy(xpath = "(//span[text()='Company'])[2]")
	private WebElement verifyCompanyPageName;

	@FindBy(id = "Add")
	private WebElement addCompanyBtn;

	@FindBy(xpath = "//h4[text()='Company']")
	private WebElement verifyAddCompanyPageName;

	@FindBy(xpath = "//input[@id = \"CompanyName\"]")
	private WebElement CmpName;

	@FindBy(id = "CompanyEmail")
	private WebElement cmpEmail;

	@FindBy(id = "CompanyUrl")
	private WebElement cmpWebsite;

	@FindBy(id = "CompanyContact")
	private WebElement cmpContact;

	@FindBy(id = "CompanyAddress")
	private WebElement cmpAddress;

	@FindBy(id = "btncompany")
	private WebElement cmpSaveBtn;

	@FindBy(id = "btnsearch1")
	private WebElement cmpSearchBtn;

	@FindBy(xpath = "(//input[@class=\"search_input\"])[1]")
	private WebElement cmpSearchField;

	@FindBy(xpath = "//div[text()='Showing ']")
	private WebElement cmpShowing;

	@FindBy(xpath = "//h4[text()='Company']")
	private WebElement verifyAddCompanywindow;

	@FindBy(xpath = "//button[@class=\"close\"]")
	private WebElement closeAddCompanyWindow;

	@FindBy(xpath = "//table[@id='tblCompanyDetails']/tbody/tr[1]/td[5]/a")
	private WebElement editCmpDetails;

	@FindBy(xpath = "//input[@class='form-control input-sm text-box single-line field_error']")
	private WebElement keepBlankMandatoryField;

	@FindBy(id = "CompanyEmail")
	private WebElement idcompanyemail;

	@FindBy(id = "toast-container")
	private WebElement idtoastcontainer;

	@FindBy(id = "CompanyUrl")
	private WebElement idCompanyUrl;

	@FindBy(id = "CompanyContact")
	private WebElement idCompanyContact;

//	---------------------------------------------------------------------------------------

	public boolean navigateOnCompany() {
		try {
			// Navigate to the company page URL
			driver.get(initBase.URL + "MasterData/CompanyMaster");
			return true;
		} catch (Exception e) {
			exceptionDesc = "Error navigating to Leave Sanction page: " + e.getMessage();
			return false;
		}
	}

	public boolean verifyCompanyPageTitle() {

		try {

			utils.waitForEle(verifyCompanyPageName, "visible", null, 15);
			verifyCompanyPageName.isDisplayed();

		} catch (Exception e) {

			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public String getExceptionDesc() {
		return exceptionDesc;
	}

	public boolean clickOnAddCmp() {
		try {
			utils.waitForEle(addCompanyBtn, "visible", null, 5);
			addCompanyBtn.isDisplayed();
			addCompanyBtn.click();
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean verifyAddCmpPage() {
		try {
			utils.waitForEle(verifyAddCompanywindow, "visible", null, 2);
			verifyAddCompanywindow.isDisplayed();
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean addCmpDetails(String cmpName, String email, String website, String mobno, String address) {
		try {
			utils.waitForEle(CmpName, "visible", "null", 5);
			CmpName.isDisplayed();
//			cmpName = cmpName + initBase.executionRunTime;
			CmpName.sendKeys(cmpName);

			utils.waitForEle(cmpEmail, "visible", "null", 5);
			cmpEmail.sendKeys(email);

			utils.waitForEle(cmpWebsite, "visible", "null", 5);
			cmpWebsite.sendKeys(website);

			utils.waitForEle(cmpContact, "visible", "null", 5);
			cmpContact.sendKeys(mobno);

			cmpAddress.sendKeys(address);
			
			utils.waitForEle(cmpSaveBtn, "visible", "", 4);
			cmpSaveBtn.click();
			
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean verifyAddCmp(String cmpName) {
		try {
			Thread.sleep(1000);
			utils.waitForEle(cmpSearchBtn, "visible", "", 2);
			cmpSearchBtn.click();
//			cmpName = cmpName + executionRunTime;
//			String SearchText = cmpName + initBase.executionRunTime;
			cmpSearchField.sendKeys(cmpName);
			utils.waitForEle(cmpShowing, "visible", "", 5);
			if (!cmpShowing.isDisplayed()) {
				System.out.println("Fail: Result text not displayed.");
				return false;
			}
			utils.waitForEle(cmpShowing, "Showing 1 to 1 of 1", "", 5);
			String ActualText = cmpShowing.getText();
			String expectedText = "Showing 1 to 1 of 1";
			if (ActualText.equals(expectedText)) {
				return true;
			} else {
				return false;
			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
	}

	public boolean keepMandatoryFieldBlankInAddCompany(String website, String mobno, String address) {
		try {
			utils.waitForEle(CmpName, "visible", "null", 4);
			cmpWebsite.sendKeys(website);
			cmpContact.sendKeys(mobno);
			cmpAddress.sendKeys(address);
			cmpSaveBtn.click();
			utils.waitForEle(CmpName, "visible", "", 2);
			String innerValue = CmpName.getAttribute("class");
			if (innerValue.contains("field_error")) {
			} else {
				System.out.println("Fail");
				return false;
			}
			closeAddCompanyWindow.click();
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean editCompanyDetail(String cmpName) {
		try {
			editCmpDetails.click();
			utils.waitForEle(CmpName, "visible", "", 4);
			CmpName.clear();
			utils.waitForEle(CmpName, "visible", "", 4);
//			cmpName = cmpName + executionRunTime;
			CmpName.sendKeys(cmpName);
			utils.waitForEle(cmpSaveBtn, "visible", "", 5);
			cmpSaveBtn.click();
		} catch (Exception e) {
			exceptionDesc = e.getMessage();
			return false;
		}
		return true;
	}

	public boolean verifyEditCmpDetails(String cmpName) {
		try {
			Thread.sleep(2000);
			utils.waitForEle(cmpSearchBtn, "visible", "", 4);
			cmpSearchBtn.click();
//			cmpName = cmpName + executionRunTime;
//			String SearchText = cmpName + initBase.executionRunTime;
			cmpSearchField.sendKeys(cmpName);

			utils.waitForEle(cmpShowing, "visible", "", 5);
			if (!cmpShowing.isDisplayed()) {
				System.out.println("Fail: Result text not displayed.");
				return false;
			}
			utils.waitForEle(cmpShowing, "Showing 1 to 1 of 1", "", 5);
			String ActualText = cmpShowing.getText().trim();
			String expectedText = "Showing 1 to 1 of 1";
			if (ActualText.equals(expectedText)) {
				System.out.println("Pass: Showing 1 to 1 of 1");
				return true;
			} else {
				System.out.println("Fail");
				return false;
			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
	}

	public boolean enterInvalidEmail(String cmpName, String email) {
		try {
			utils.waitForEle(CmpName, "visible", "", 4);
//			cmpName = cmpName + initBase.executionRunTime;
			CmpName.sendKeys(cmpName);
			cmpEmail.sendKeys(email);
			utils.waitForEle(cmpSaveBtn, "visible", "", 5);
			cmpSaveBtn.click();
		} catch (Exception e) {
			exceptionDesc = e.getMessage();
			return false;
		}
		return true;
	}

	public boolean verifyInvalidEmail(String errMessage, String classError) {
		try {

			if (utils.waitForEle(idtoastcontainer, "innerHTML", errMessage, 5) != true) {
				System.out.println("Verify::Unable to find the toast message, even after waiting or 5 seconds....");
			}
			String cmpText = idcompanyemail.getAttribute("class").toString();
			if (cmpText.contains(classError)) {
				return true;

			} else {
				exceptionDesc = "The Company attribute class : " + cmpText + ", does not contain : " + classError;
				System.out.println(exceptionDesc);
				return false;
			}

		} catch (Exception e) {
			exceptionDesc = e.getMessage();
			return false;

		}
	}

	public boolean enterInvalidWebsite(String cmpName, String email, String website) {
		try {
			utils.waitForEle(CmpName, "visible", "", 4);
			CmpName.clear();
//			cmpName = cmpName + initBase.executionRunTime;
			CmpName.sendKeys(cmpName);
			utils.waitForEle(cmpEmail, "visible", "", 2);
			cmpEmail.clear();
//			email = email + executionRunTime + "@yopmail.com";
			cmpEmail.sendKeys(email);
			cmpWebsite.sendKeys(website);
			utils.waitForEle(cmpSaveBtn, "clickable", "", 5);
			cmpSaveBtn.click();
		} catch (Exception e) {
			exceptionDesc = e.getMessage();
			return false;
		}
		return true;
	}

	public boolean verifyInvalidwebsite(String errMessage, String classError) {
		try {
			if (utils.waitForEle(idtoastcontainer, "innerHTML", errMessage, 5) != true) {
				System.out.println("Verify::Unable to find the toast message, even after waiting or 5 seconds....");
			}
			String cmpUrl = idCompanyUrl.getAttribute("class").toString();
			if (cmpUrl.contains(classError)) {
				return true;
			} else {
				exceptionDesc = "The Company attribute class : " + cmpUrl + ", does not contain : " + classError;
				System.out.println(exceptionDesc);
				return false;
			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage();
			return false;

		}
	}

	public boolean enterInvalidContactNo(String cmpName, String email, String website, String mobno) {
		try {
			utils.waitForEle(CmpName, "visible", "", 4);
			CmpName.clear();
//			cmpName = cmpName + initBase.executionRunTime;
			CmpName.sendKeys(cmpName);
			utils.waitForEle(cmpEmail, "visible", "", 4);
//			email = email + executionRunTime + "@yopmail.com";
			cmpEmail.sendKeys(email);
			utils.waitForEle(cmpWebsite, "visible", "", 4);
			cmpWebsite.sendKeys(website);
			utils.waitForEle(cmpContact, "visible", "", 4);
			cmpContact.sendKeys(mobno);
			utils.waitForEle(cmpAddress, "visible", "", 4);
			cmpAddress.click();
		} catch (Exception e) {
			exceptionDesc = e.getMessage();
			return false;
		}
		return true;
	}

	public boolean verifyInvalidContactNo(String errMessage) {
		try {
			if (utils.waitForEle(idtoastcontainer, "innerHTML", errMessage, 5) != true) {
				System.out.println("Verify::Unable to find the toast message, even after waiting or 5 seconds....");
			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage();
			return false;
		}
		return true;
	}

	public boolean DeleteExixstingDAta() {
		try {
			utils = new Utils(driver);

			utils.updateMYSQL(initBase.mySQLString, "USE qam73be;");
			utils.updateMYSQL(initBase.mySQLString, "SET SQL_SAFE_UPDATES=0;");

			// Expense Request
			utils.updateMYSQL(initBase.mySQLString,
					"DELETE FROM qam73be.tblcompanymaster " + "WHERE CompanyName = 'AimVision';");

		} catch (Exception e) {
			exceptionDesc = e.getMessage();
			return false;
		}
		return true;
	}

}
