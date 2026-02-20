package minoppage;

import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.initBase;
import utils.Utils;

public class MinopEmpMsPage {

	WebDriver driver;
	private static String exceptionDesc;
//	Utils utils = new Utils(driver);
	Utils utils ;

	public MinopEmpMsPage(WebDriver driver) {
		this.driver = driver;
		utils = new Utils(this.driver);
		PageFactory.initElements(this.driver, this);
	}

	public String getExceptionDesc() {
		return this.exceptionDesc;
	}

//	-------------------------------------------------------------------------------------

//	Page Factory

	@FindBy(xpath = "//span[@id='page_title_name']")
	private WebElement PageTitle;

//	Add emp button
	@FindBy(xpath = "//a[@id='AddEmployee']")
	private WebElement AddEmpbtn;
//	Employee panel heading
	@FindBy(xpath = "//h4[normalize-space()='Employee']")
	private WebElement AddEmpheading;

//	validation message
	@FindBy(xpath = "//input[@class='form-control input-sm field_error']")
	private WebElement validationMsg;

//	Next button
	@FindBy(xpath = "//button[@id='frstNext']")
	private WebElement Nextbtn;

//	Employee code
	@FindBy(xpath = "//input[@id='Empcode']")
	private WebElement empCode;

//	Employee Name
	@FindBy(xpath = "//input[@id='EmpName']")
	private WebElement empName;

//	Calendar Icon
	@FindBy(xpath = "//input[@id='EmpDOB']")
	private WebElement Dobpicker;
//	DatePicker box
	@FindBy(xpath = "//div[contains(@class,'datepicker')]//table")
	private WebElement DatepickerBox;

//	Select DoB
	@FindBy(xpath = "//td[@class='day'][normalize-space()='1']")
	private WebElement SelectDoB;

//	Gender
	@FindBy(xpath = "//label[normalize-space()='Female']")
	private WebElement female;

//	Marital Status
	@FindBy(xpath = "//label[normalize-space()='Married']")
	private WebElement Married;
//	Single
	@FindBy(xpath = "//label[normalize-space()='Single']")
	private WebElement Single;

//	Email
	@FindBy(xpath = "//input[@id='Email']")
	private WebElement Email;

//	Mobile number
	@FindBy(xpath = "//input[@id='EmpPhNo']")
	private WebElement MobileNo;

//	Mobile number
	@FindBy(xpath = "//button[@id='SecondNext']")
	private WebElement secNdNextbtn;

//	Hr Policy 
	@FindBy(xpath = "//span[@id='select2-PolicyId-container']")
	private WebElement HRpolicy;

	@FindBy(xpath = "//input[@role='textbox']")
	private WebElement Searchtxt;

//	Add Policy btn
	@FindBy(xpath = "//a[@id='HrPolicyAdd']")
	private WebElement Addpolicybtn;

//	Punch ID
	@FindBy(xpath = "//input[@id='EmpPunchID']")
	private WebElement PunchID;

	@FindBy(xpath = "//input[@id='EmpJoinDate']")
	private WebElement JDatepicker;

	@FindBy(xpath = "//div[@class='datepicker datepicker-dropdown dropdown-menu datepicker-orient-left datepicker-orient-bottom']")
	private WebElement JCalendar;

	@FindBy(xpath = "//td[@class='day'][normalize-space()='5']")
	private WebElement selectjoindate;

//	pre button
	@FindBy(xpath = "//button[@id='Secondprev']")
	private WebElement secndprebtn;

//2nd next button
	@FindBy(xpath = "//button[@id='SecondNext']")
	private WebElement secnextbtn;

	@FindBy(xpath = "//button[@id='ThirdNext']")
	private WebElement thrirdnextbtn;

	@FindBy(xpath = "//input[@id='EmpMNo']")
	private WebElement CompanyNo;

	@FindBy(xpath = "//span[@id='select2-CompanyID-container']")
	private WebElement companyName;

	@FindBy(xpath = "//span[@id='select2-BranchId-container']")
	private WebElement branchfield;

	@FindBy(xpath = "//span[@id='select2-DepartmentId-container']")
	private WebElement deptfield;

	@FindBy(xpath = "//a[@id='DepartmentAdd']")
	private WebElement NewDept;

	@FindBy(xpath = "//span[@id='select2-DesignationId-container']")
	private WebElement designation;

	@FindBy(xpath = "//a[@id='DesignationAdd']")
	private WebElement addnewDesig;

	@FindBy(xpath = "//span[@id='select2-RoleId-container']")
	private WebElement roleField;

	@FindBy(xpath = "//a[@id='RoleAdd']")
	private WebElement addnewrole;

	@FindBy(xpath = "//span[@id='select2-ReportingTo-container']")
	private WebElement reportingField;

	@FindBy(xpath = "//span[@id='select2-ShiftId-container']")
	private WebElement shift;

	@FindBy(xpath = "//a[@id='ShiftAdd']")
	private WebElement addShiftbtn;

	@FindBy(xpath = "//button[@id='ThirdNext']")
	private WebElement trdNextbtn;

	@FindBy(xpath = "//button[@id='btnsubmit1']")
	private WebElement saveBtn;

//	Employee Edit
	@FindBy(xpath = "//a[@class='editclass btn btn-xs seagreen_btnnew tooltips editbtn']")
	private WebElement Editempbtn;

//	Search btn
	@FindBy(xpath = "//img[@id='btnsearch1']")
	private WebElement Searchicon;

//	Search EmpCode
	@FindBy(xpath = "//input[@data-column='Empcode']")
	private WebElement SearchEmpCode;

//	Searched Employee
	@FindBy(xpath = "//tr[@class='odd']//td[2]")
	private WebElement SearchedEmp;

	@FindBy(xpath = "//td[@class='green_font fixed-column-1']")
	private WebElement status;

	@FindBy(xpath = "//tr[@class='odd']")
	private WebElement row;
//	-------------------------------------------------------------------------------------

	public boolean GotoEmpPage() {
		try {

			driver.navigate().to(initBase.URL + "MasterData/EmployeeMaster");

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------------------

	public boolean VerifyPage() {
		try {

			utils.waitForEle(PageTitle, "visible", null, 5);
			PageTitle.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------------------

	public boolean AddEmpButton() {
		try {

			utils.waitForEle(AddEmpbtn, "visible", null, 5);
			AddEmpbtn.click();

			utils.waitForEle(AddEmpheading, "visible", null, 5);
			AddEmpheading.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------------------

	public boolean Velidationmsg() {
		try {

			utils.waitForEle(Nextbtn, "visible", null, 5);
			Nextbtn.click();

			utils.waitForEle(validationMsg, "visible", null, 5);
			validationMsg.isDisplayed();
			Thread.sleep(1200);

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------------------

	public boolean EmpCode(String empcode) {
		try {

			utils.waitForEle(empCode, "visible", null, 5);
			empCode.sendKeys(empcode);

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------------------

	public boolean EmpName(String empname) {
		try {

			utils.waitForEle(empName, "visible", null, 5);
			empName.sendKeys(empname);

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------------------

	public boolean DoBPicker() {
		try {

			utils.waitForEle(Dobpicker, "visible", null, 5);
			Dobpicker.click();

			utils.waitForEle(DatepickerBox, "visible", null, 5);
			DatepickerBox.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------------------

	public boolean SelectDoB() {
		try {

			utils.waitForEle(SelectDoB, "visible", null, 5);
			SelectDoB.click();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------------

	public boolean SelectGender() {
		try {

			utils.waitForEle(female, "visible", null, 5);
			female.click();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	---------------------------------------------------------------------------------

	public boolean SelectMarital() {
		try {

			utils.waitForEle(Married, "visible", null, 5);
			Married.click();

			utils.waitForEle(Single, "visible", null, 5);
			Single.click();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	---------------------------------------------------------------------------------

	public boolean Email(String email) {
		try {

			utils.waitForEle(Email, "visible", null, 5);
			int random = new Random().nextInt(9000) + 1000;
			String randomEmail = email + random + "@yopmail.com";
			Email.sendKeys(randomEmail);

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	---------------------------------------------------------------------------------

	public boolean MobileNo(String mobileNo) {
		try {

			utils.waitForEle(MobileNo, "visible", null, 5);
			MobileNo.sendKeys(mobileNo);

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	---------------------------------------------------------------------------------

	public boolean Nextbtn() {
		try {

			utils.waitForEle(Nextbtn, "visible", null, 5);
			Nextbtn.click();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	---------------------------------------------------------------------------------

	public boolean ValidationRulePage() {
		try {

			utils.waitForEle(secNdNextbtn, "visible", null, 5);
			secNdNextbtn.click();

			WebElement vmsg = driver.findElement(By.xpath("//input[@class='form-control field_error']"));

			utils.waitForEle(vmsg, "visible", null, 5);
			vmsg.isDisplayed();
			Thread.sleep(1200);

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	---------------------------------------------------------------------------------

	public boolean HRPolicyDD() {
		try {

			utils.waitForEle(HRpolicy, "visible", null, 5);
			HRpolicy.click();

			utils.waitForEle(Searchtxt, "visible", null, 5);
			Searchtxt.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	---------------------------------------------------------------------------------

	public boolean SelectHrPolicy(String hrPolicy) {
		try {

			utils.waitForEle(Searchtxt, "visible", null, 5);
			Searchtxt.sendKeys(hrPolicy, Keys.ENTER);

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	---------------------------------------------------------------------------------

	public boolean AddnewPolicy() {
		try {

			utils.waitForEle(Addpolicybtn, "visible", null, 5);
			Addpolicybtn.isEnabled();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	---------------------------------------------------------------------------------

	public boolean PunchID(String punchID) {
		try {

			utils.waitForEle(PunchID, "visible", null, 5);
			PunchID.sendKeys(punchID);

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	---------------------------------------------------------------------------------

	public boolean JoindatePik() {
		try {

			utils.waitForEle(JDatepicker, "visible", null, 5);
			JDatepicker.click();

			utils.waitForEle(JCalendar, "visible", null, 5);
			JCalendar.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	---------------------------------------------------------------------------------

	public boolean selectDate() {
		try {

			utils.waitForEle(selectjoindate, "visible", null, 5);
			selectjoindate.click();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	---------------------------------------------------------------------------------

	public boolean previousbtn() {
		try {

			utils.waitForEle(secndprebtn, "visible", null, 5);
			secndprebtn.isEnabled();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	---------------------------------------------------------------------------------

	public boolean secnextbtn() {
		try {

			utils.waitForEle(secnextbtn, "visible", null, 5);
			secnextbtn.click();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	--------------------------------------------------------------------------------------

	public boolean ValidationAllocationPage() {
		try {

			utils.waitForEle(thrirdnextbtn, "visible", null, 5);
			thrirdnextbtn.click();

			WebElement vmsg = driver
					.findElement(By.xpath("//span[@class='select2-selection select2-selection--single field_error']"));

			utils.waitForEle(vmsg, "visible", null, 5);
			vmsg.isDisplayed();
			Thread.sleep(1200);

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	---------------------------------------------------------------------------------

	public boolean companyField() {
		try {

			utils.waitForEle(companyName, "visible", null, 5);
			companyName.click();

			utils.waitForEle(Searchtxt, "visible", null, 5);
			Searchtxt.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	---------------------------------------------------------------------------------

	public boolean SelectCompany(String companyName) {
		try {

			utils.waitForEle(Searchtxt, "visible", null, 5);
			Searchtxt.sendKeys(companyName);
			Thread.sleep(1200);
			Searchtxt.sendKeys(Keys.ENTER);

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	---------------------------------------------------------------------------------

	public boolean comMobileNo(String companyNo) {
		try {

			utils.waitForEle(CompanyNo, "visible", null, 5);
			CompanyNo.sendKeys(companyNo);

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	---------------------------------------------------------------------------------

	public boolean BranchField() {
		try {

			utils.waitForEle(branchfield, "visible", null, 5);
			branchfield.click();

			utils.waitForEle(Searchtxt, "visible", null, 5);
			Searchtxt.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	---------------------------------------------------------------------------------

	public boolean SelectBranch(String branchName) {
		try {

			utils.waitForEle(Searchtxt, "visible", null, 5);
			Searchtxt.sendKeys(branchName);
			Thread.sleep(1200);
			Searchtxt.sendKeys(Keys.ENTER);

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	-----------------------------------------------------------------------------

	public boolean DepartField() {
		try {

			utils.waitForEle(deptfield, "visible", null, 5);
			deptfield.click();

			utils.waitForEle(Searchtxt, "visible", null, 5);
			Searchtxt.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	-----------------------------------------------------------------------------

	public boolean AddnewDept() {
		try {

			utils.waitForEle(NewDept, "visible", null, 5);
			NewDept.isEnabled();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	---------------------------------------------------------------------------------

	public boolean SelectDept(String deptName) {
		try {

			utils.waitForEle(Searchtxt, "visible", null, 5);
			Searchtxt.sendKeys(deptName, Keys.ENTER);

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	-----------------------------------------------------------------------

	public boolean DesignationField() {
		try {

			utils.waitForEle(designation, "visible", null, 5);
			designation.click();

			utils.waitForEle(Searchtxt, "visible", null, 5);
			Searchtxt.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	-----------------------------------------------------------------------------

	public boolean AddnewDesig() {
		try {

			utils.waitForEle(addnewDesig, "visible", null, 5);
			addnewDesig.isEnabled();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	---------------------------------------------------------------------------------

	public boolean SelectDesig(String desigName) {
		try {

			utils.waitForEle(Searchtxt, "visible", null, 5);
			Searchtxt.sendKeys(desigName, Keys.ENTER);

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	-----------------------------------------------------------------------

	public boolean RoleField() {
		try {

			utils.waitForEle(roleField, "visible", null, 5);
			roleField.click();

			utils.waitForEle(Searchtxt, "visible", null, 5);
			Searchtxt.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	-----------------------------------------------------------------------------

	public boolean AddnewRole() {
		try {

			utils.waitForEle(addnewDesig, "visible", null, 5);
			addnewDesig.isEnabled();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	---------------------------------------------------------------------------------

	public boolean SelectRole(String roleName) {
		try {

			utils.waitForEle(Searchtxt, "visible", null, 5);
			Searchtxt.sendKeys(roleName, Keys.ENTER);

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	-----------------------------------------------------------------------

	public boolean ReportingField() {
		try {

			utils.waitForEle(roleField, "visible", null, 5);
			roleField.click();

			utils.waitForEle(Searchtxt, "visible", null, 5);
			Searchtxt.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	-----------------------------------------------------------------------------

	public boolean ShiftField() {
		try {

			utils.waitForEle(shift, "visible", null, 5);
			shift.click();

			utils.waitForEle(Searchtxt, "visible", null, 5);
			Searchtxt.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	-----------------------------------------------------------------------------

	public boolean AddnewShift() {
		try {

			utils.waitForEle(addShiftbtn, "visible", null, 5);
			addShiftbtn.isEnabled();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	---------------------------------------------------------------------------------

	public boolean SelectShift(String shiftName) {
		try {

			utils.waitForEle(Searchtxt, "visible", null, 5);
			Searchtxt.sendKeys(shiftName, Keys.ENTER);

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	-----------------------------------------------------------------------

	public boolean nextbtnEnable() {
		try {

			utils.waitForEle(trdNextbtn, "visible", null, 5);
			trdNextbtn.isEnabled();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	---------------------------------------------------------------------------------

	public boolean trdnextbtn() {
		try {

			utils.waitForEle(trdNextbtn, "visible", null, 5);
			trdNextbtn.click();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	---------------------------------------------------------------------------------

	public boolean savebtn() {
		try {

			utils.waitForEle(saveBtn, "visible", null, 5);
			saveBtn.click();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	---------------------------------------------------------------------------------

	public boolean searchEmp(String empcode) {
		try {

			utils.waitForEle(Searchicon, "visible", null, 10);
			Searchicon.click();

			utils.waitForEle(SearchEmpCode, "visible", null, 10);
			SearchEmpCode.click();
			SearchEmpCode.sendKeys(empcode);

			utils.waitForEle(row, "visible", null, 10);
			row.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	---------------------------------------------------------------------------------

	public boolean statusEmp() {
		try {

			utils.waitForEle(status, "visible", null, 5);
			String Actualstatus = status.getText();
			String Expectedstatus = "Active";

			if (Actualstatus.equalsIgnoreCase(Expectedstatus)) {
				System.out.println("Status is Active");
			}

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	---------------------------------------------------------------------------------

	@FindBy(xpath = "//a[@class='editclass btn btn-xs seagreen_btnnew tooltips editbtn']")
	private WebElement Editbtn;

	public boolean editbtnEmp() {
		try {

			utils.waitForEle(Editbtn, "visible", null, 5);
			Editbtn.isEnabled();
			Editbtn.click();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	---------------------------------------------------------------------------------

	public boolean editEmp() {
		try {

			utils.waitForEle(Nextbtn, "visible", null, 5);
			Nextbtn.click();

			utils.waitForEle(secnextbtn, "visible", null, 5);
			secnextbtn.click();

			utils.waitForEle(thrirdnextbtn, "visible", null, 5);
			thrirdnextbtn.click();

			utils.waitForEle(saveBtn, "visible", null, 5);
			saveBtn.click();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	---------------------------------------------------------------------------------

	public boolean DeleteExixstingDAta() {
		try {
			utils = new Utils(driver);

			utils.updateMYSQL(initBase.mySQLString, "USE qam73be;");
			utils.updateMYSQL(initBase.mySQLString, "SET SQL_SAFE_UPDATES=0;");

			// Expense Request
			utils.updateMYSQL(initBase.mySQLString,
					"DELETE FROM qam73be.tblemployeemaster " + "WHERE Empcode = '161616';");

		} catch (Exception e) {
			exceptionDesc = e.getMessage();
			return false;
		}
		return true;
	}

}
