package minoppage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.initBase;
import utils.Utils;

public class MinopDeptMsPage {

	WebDriver driver;
	private static String exceptionDesc;
	Utils utils = new Utils(driver);

	public MinopDeptMsPage(WebDriver driver) {
		this.driver = driver;
		utils = new Utils(this.driver);
		PageFactory.initElements(driver, this);
	}

	public String getExceptionDesc() {
		return this.exceptionDesc;
	}

//	-------------------------------------------------------------------------------------

//	Page Factory 
	@FindBy(xpath = "//span[@id='page_title_name']")
	private WebElement PageTitle;

//	Add department button
	@FindBy(xpath = "//a[@id='AddDept']")
	private WebElement AddDeptbtn;

//	 close button
	@FindBy(xpath = "//button[normalize-space()='×']")
	private WebElement closeBtn;

//	save button
	@FindBy(xpath = "//button[@id='btnDeptSubmit']")
	private WebElement Savebtn;

	@FindBy(xpath = "//input[@class='form-control input-sm field_error']")
	private WebElement Validation_msg;

//	save button
	@FindBy(xpath = "//input[@id='DepartmentName']")
	private WebElement addDeptName;

//	--------------------------------------------------------------------------------

	public boolean GotoDepartmentPage() {
		try {

			driver.navigate().to(initBase.URL + "MasterData/DepartmentMaster");
			utils.waitForEle(PageTitle, "visible", null, 5);
			PageTitle.isDisplayed();

			System.out.println("Department page is displaying");

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------------------

	public boolean AddDeptBtn() {
		try {

			utils.waitForEle(AddDeptbtn, "visible", null, 10);
			AddDeptbtn.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------------------
	public boolean DeptBtn() {
		try {

			utils.waitForEle(AddDeptbtn, "visible", null, 10);
			AddDeptbtn.click();

			utils.waitForEle(closeBtn, "visible", null, 10);
			closeBtn.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------------------

	public boolean ValidationMsg() {
		try {

			utils.waitForEle(Savebtn, "visible", null, 5);
			Savebtn.click();
			Validation_msg.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------------------

	public boolean AddDeptDetails(String deptName) {
		try {

			utils.waitForEle(addDeptName, "visible", null, 5);
			addDeptName.sendKeys(deptName);
			;

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------------------

	public boolean SaveBtn() {
		try {

			utils.waitForEle(Savebtn, "visible", null, 5);
			Savebtn.click();

			utils.waitForEle(PageTitle, "visible", null, 10);
			PageTitle.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------------------
//	search
	@FindBy(xpath = "//img[@id='btnsearch1']")
	private WebElement Searchbtn;

//	Searching Department
	@FindBy(xpath = "//input[@data-column='Department Name']")
	private WebElement SearchDept;

	public boolean VerifyingDept(String deptName) {
		try {

			utils.waitForEle(Searchbtn, "visible", null, 5);
			Searchbtn.click();

			utils.waitForEle(SearchDept, "visible", null, 5);
			SearchDept.sendKeys(deptName);

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	--------------------------------------------------------------------------------------

//	Department Edit button
	@FindBy(xpath = "//a[@class='editclass btn btn-xs seagreen_btnnew tooltips']")
	private WebElement EditDeptbtn;

	public boolean EditDept() {
		try {

			utils.waitForEle(EditDeptbtn, "visible", null, 5);
			EditDeptbtn.click();

			Thread.sleep(1200);

			utils.waitForEle(Savebtn, "visible", null, 5);
			Savebtn.click();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	--------------------------------------------------------------------------------

	public boolean DeleteExixstingDAta() {
		try {
			utils = new Utils(driver);

			utils.updateMYSQL(initBase.mySQLString, "USE qam73be;");
			utils.updateMYSQL(initBase.mySQLString, "SET SQL_SAFE_UPDATES=0;");

			// Expense Request
			utils.updateMYSQL(initBase.mySQLString,
					"DELETE FROM qam73be.tbldepartmentmaster " + "WHERE DepartmentName = 'AB Test';");

		} catch (Exception e) {
			exceptionDesc = e.getMessage();
			return false;
		}
		return true;
	}
}
