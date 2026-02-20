package minoppage;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.openqa.selenium.By;

import base.initBase;
import utils.Utils;

public class MinopFTpolicyAllocationPage {

	WebDriver driver;
	public static String exceptionDesc;
	Utils utils = new Utils(driver);

	public MinopFTpolicyAllocationPage(WebDriver driver) {
		this.driver = driver;
		utils = new Utils(this.driver);
		PageFactory.initElements(driver, this);
	}

	public String getExceptionDesc() {
		return this.exceptionDesc;
	}

// --------------------------------------------------------------------------------------
//	Page Factory
	@FindBy(xpath = "//span[@id='page_title_name']")
	private WebElement PageTitle;

	@FindBy(id = "Filter_search")
	private WebElement allocationBtn;

	@FindBy(xpath = "//h4[normalize-space()='Work Policy Assignment']")
	private WebElement headingModel;

	@FindBy(xpath = "//button[@type='button']//i[@class='fa-light fa-xmark']")
	private WebElement closebtn;
//
	@FindBy(xpath = "//button[@id='BtnApply']")
	private WebElement applybtn;

	@FindBy(xpath = "//div[@class='toast-message']")
	private WebElement v_msg;

	@FindBy(xpath = "//span[@id='select2-WorkPolicyId-container']")
	private WebElement workPolicy;

	@FindBy(xpath = "//input[@role='textbox']")
	private WebElement Textfield;

	@FindBy(xpath = "//span[@id='select2-companyID-container']")
	private WebElement company;

	@FindBy(xpath = "//button[@title='Select Branch']")
	private WebElement branchfield;

	@FindBy(xpath = "//div[@class='btn-group open']//input[@value='multiselect-all']")
	private WebElement selectallbtn;

	@FindBy(xpath = "//button[@title='Select Field Employees']")
	private WebElement Empfield;
//	-------------------------------------------------------------------------------------

	public boolean gotoAllocationpage() {
		try {

			driver.navigate().to(initBase.URL + "FieldTracking/WorkPolicyAllocation");

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	-------------------------------------------------------------------------------------

	public boolean allocationBtn() {
		try {

			utils.waitForEle(PageTitle, "visible", null, 5);
			PageTitle.isDisplayed();

			utils.waitForEle(allocationBtn, "visible", null, 5);
			allocationBtn.click();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	-------------------------------------------------------------------------------------

	public boolean modelTitle() {
		try {

			utils.waitForEle(headingModel, "visible", null, 5);
			headingModel.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	-------------------------------------------------------------------------------------

	public boolean closeModel() {
		try {

			utils.waitForEle(closebtn, "visible", null, 10);
			headingModel.click();
			closebtn.click();

			utils.waitForEle(headingModel, "visible", null, 5);
			Assert.assertFalse(headingModel.isDisplayed());

			utils.waitForEle(allocationBtn, "visible", null, 5);
			allocationBtn.click();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	------------------------------------------------------------------------------------

	public boolean Validationmsg() {
		try {

			utils.waitForEle(applybtn, "visible", null, 5);
			applybtn.click();

			utils.waitForEle(v_msg, "visible", null, 5);
			v_msg.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	  -----------------------------------------------------------------------------

	public boolean WorkPolicyfield() {
		try {

			utils.waitForEle(workPolicy, "visible", null, 5);
			workPolicy.click();

			utils.waitForEle(Textfield, "visible", null, 5);
			Textfield.sendKeys("Auto", Keys.ENTER);

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	// -----------------------------------------------------------------------------
	// -------

	public boolean companyfield() {
		try {

			utils.waitForEle(company, "visible", null, 5);
			company.click();

			utils.waitForEle(Textfield, "visible", null, 5);
			Textfield.sendKeys("grid pay", Keys.ENTER);

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------- -------

	public boolean branchfield() {
		try {

			utils.waitForEle(branchfield, "visible", null, 5);
			branchfield.click();

			utils.waitForEle(selectallbtn, "visible", null, 5);
			selectallbtn.click();
			;

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------- -------

	public boolean Empfield() {
		try {

			utils.waitForEle(Empfield, "visible", null, 5);
			Empfield.click();

			utils.waitForEle(selectallbtn, "visible", null, 5);
			selectallbtn.click();
			;

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------- -------

	public boolean applybtn() {
		try {

			utils.waitForEle(applybtn, "visible", null, 5);
			applybtn.click();

			utils.waitForEle(v_msg, "visible", null, 5);
			v_msg.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	------------------------------------------------------------------------------------

}
