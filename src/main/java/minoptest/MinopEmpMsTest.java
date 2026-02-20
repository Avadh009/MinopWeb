package minoptest;

import java.util.ArrayList;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import base.LoadDriver;
import base.LogResults;
import base.initBase;
import minoppage.MinopAdminDashPage;
import minoppage.MinopBranchMsPage;
import minoppage.MinopDeptMsPage;
import minoppage.MinopEmpMsPage;
import minoppage.MinopLoginPage;

public class MinopEmpMsTest {

	WebDriver driver ;
	LoadDriver loadDriver = new LoadDriver();
	LogResults logResults = new LogResults();
	
	
	MinopLoginPage minopLoginePage ;
	MinopAdminDashPage minopHomeChromePage ;
	MinopEmpMsPage EmpMsPage ;

	@Parameters({ "device", "hubnodeip" })
	@BeforeClass
	public void launchDriver(int device, @Optional String hubnodeip) { // String param1
	
		initBase.browser = "chrome";
		driver = loadDriver.getDriver(device, hubnodeip);
		
		  // 🔥 FAIL FAST
	    if (driver == null) {
	        throw new RuntimeException("WebDriver initialization failed");
	    }
		
		minopLoginePage = new MinopLoginPage(driver);
		minopHomeChromePage = new MinopAdminDashPage(driver);
		EmpMsPage = new MinopEmpMsPage(driver);

		logResults.setDriver(driver);
		logResults.setScenarioName("");
	}

	@Parameters({ "device", "hubnodeip" })
	@BeforeClass
	void runOnce(int device, @Optional String hubnodeip) {
		logResults.createReport(device);
		logResults.setTestMethodErrorCount(0);
	}

//	-----------------------------------------------------------------------

//	DB Clear 
//	MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

	@Test(enabled = true, priority = 0)
	public void deleteEmployeeDataHardCoded() throws InterruptedException

	{
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();

		logResults.createExtentReport(currTC);
		logResults.setScenarioName(" Scenario: Delete Existing Data [Empcode]");

		if (EmpMsPage.DeleteExixstingDAta()) {
			logResults.createLogs("Y", "PASS", " Delete existing data ");
		} else {
			logResults.createLogs("Y", "FAIL", "Not Delete existing data" + EmpMsPage.getExceptionDesc());
		}
	}

//	-----------------------------------------------------------------------------------------

	@Test(enabled = true, priority = 1)
	public void Login() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Login As a super admin");

		MinopAdminDashPage minopAdminDashPage = new MinopAdminDashPage(driver);

		ArrayList<String> data = initBase.loadExcelData("Employee", currTC, "user,password");

		String user = data.get(0);
		String pass = data.get(1);

		MinopLoginTest minopLoginTest = new MinopLoginTest();
		minopLoginTest.loginAdmin(user, pass, driver, logResults);

	}

//	---------------------------------------------------------------------------------

	@Test(enabled = true, priority = 2)
	public void Emp_01() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Check whether the user will redirect to the Emp master page");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		if (EmpMsPage.GotoEmpPage()) {
			logResults.createLogs("Y", "PASS", "User is redirct to the employee master page");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User is not redirct to the employee master page " + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 3)
	public void Emp_02() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Check whether, verifying the page will display ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		if (EmpMsPage.VerifyPage()) {
			logResults.createLogs("Y", "PASS", "Employee page is displaying propelry");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Employee page is not displaying propelry" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 4)
	public void Emp_03() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether the user will click  on add employee button or not, after clicked add employee details panel will open or not");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		if (EmpMsPage.AddEmpButton()) {
			logResults.createLogs("Y", "PASS", "Add emp btn is clickable and ");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Employee page is not displaying propelry" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 5)
	public void Emp_04() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether without entering click on next button then validation message is displaying or not");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		if (EmpMsPage.Velidationmsg()) {
			logResults.createLogs("Y", "PASS", "Validation message is displaying");
		} else {
			logResults.createLogs("Y", "FAIL", "Validation message is not displaying" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------
	@Test(enabled = true, priority = 6)
	public void Emp_05() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify Employee Code field accepts valid numeric value only");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		ArrayList<String> data = initBase.loadExcelData("Employee", currTC, "empcode");

		String empcode = data.get(0);

		if (EmpMsPage.EmpCode(empcode)) {
			logResults.createLogs("Y", "PASS", "User able to enter EmpCode :- " + empcode);
		} else {
			logResults.createLogs("Y", "FAIL", "User not able to enter EmpCode" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 7)
	public void Emp_06() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify Name field accepts only alphabetic characters ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		ArrayList<String> data = initBase.loadExcelData("Employee", currTC, "empname");

		String empname = data.get(0);

		if (EmpMsPage.EmpName(empname)) {
			logResults.createLogs("Y", "PASS", "User able to enter EmpName :- " + empname);
		} else {
			logResults.createLogs("Y", "FAIL", "User not able to enter EmpName" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 8)
	public void Emp_07() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify Date of Birth field opens date picker ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		if (EmpMsPage.DoBPicker()) {
			logResults.createLogs("Y", "PASS", "Date of Birth field open date picker");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Date of Birth field is not open date picker" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 9)
	public void Emp_08() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify user is allowed select Date of Birth ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		if (EmpMsPage.SelectDoB()) {
			logResults.createLogs("Y", "PASS", "Yes User allowd to select DoB");
		} else {
			logResults.createLogs("Y", "FAIL", "User allowd to not select DoB" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 10)
	public void Emp_09() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify user can select Male or Female gender ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		if (EmpMsPage.SelectGender()) {
			logResults.createLogs("Y", "PASS", "Yes User allowd to select Gender");
		} else {
			logResults.createLogs("Y", "FAIL", "User not allowd to select Gender" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 11)
	public void Emp_10() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify user can change Marital Status option ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		if (EmpMsPage.SelectMarital()) {
			logResults.createLogs("Y", "PASS", "Yes User allowd to Select Marital");
		} else {
			logResults.createLogs("Y", "FAIL", "User not allowd to select Marital" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 12)
	public void Emp_11() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify Email field accepts valid email format ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		ArrayList<String> data = initBase.loadExcelData("Employee", currTC, "email");

		String email = data.get(0);

		if (EmpMsPage.Email(email)) {
			logResults.createLogs("Y", "PASS", "User able to enter email :- " + email);
		} else {
			logResults.createLogs("Y", "FAIL", "User not able to email" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 13)
	public void Emp_12() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify Phone Number accepts only numeric values ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		ArrayList<String> data = initBase.loadExcelData("Employee", currTC, "mobileNo");

		String mobileNo = data.get(0);

		if (EmpMsPage.MobileNo(mobileNo)) {
			logResults.createLogs("Y", "PASS", "User able to enter mobileNo :- " + mobileNo);
		} else {
			logResults.createLogs("Y", "FAIL", "User not able to mobileNo" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 14)
	public void Emp_13() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults
				.setScenarioName("Verify Next button navigates to Rules Details when all required fields are filled ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		if (EmpMsPage.Nextbtn()) {
			logResults.createLogs("Y", "PASS", "User is redirect to the Rules details page");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User is not redirect to the Rules details page" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 15)
	public void Emp_14() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether without entering click on next button then validation message is displaying or not");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		if (EmpMsPage.ValidationRulePage()) {
			logResults.createLogs("Y", "PASS", "Validation message is displaying");
		} else {
			logResults.createLogs("Y", "FAIL", "Validation message is not displaying" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 16)
	public void Emp_15() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify HR Policy drop down opens and lists available policies ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		if (EmpMsPage.HRPolicyDD()) {
			logResults.createLogs("Y", "PASS", "Hr policy drop down is open policy list is displaying");
		} else {
			logResults.createLogs("Y", "FAIL", "Hr policy drop down is not open" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 17)
	public void Emp_16() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify user can select an HR Policy from drop down ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		ArrayList<String> data = initBase.loadExcelData("Employee", currTC, "hrPolicy");

		String hrPolicy = data.get(0);

		if (EmpMsPage.SelectHrPolicy(hrPolicy)) {
			logResults.createLogs("Y", "PASS", "User able to select hr policy :- " + hrPolicy);
		} else {
			logResults.createLogs("Y", "FAIL", "User not able to select hr policy" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 18)
	public void Emp_17() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify + button allows adding new HR Policy ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		if (EmpMsPage.AddnewPolicy()) {
			logResults.createLogs("Y", "PASS", "Add new policy button is working");
		} else {
			logResults.createLogs("Y", "FAIL", "Add new policy button is not working" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 19)
	public void Emp_18() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify Punch ID accepts only numeric values ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		ArrayList<String> data = initBase.loadExcelData("Employee", currTC, "punchID");

		String punchID = data.get(0);

		if (EmpMsPage.PunchID(punchID)) {
			logResults.createLogs("Y", "PASS", "PunchID accept only the number");
		} else {
			logResults.createLogs("Y", "FAIL", "PunchID not accept the number only" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 20)
	public void Emp_19() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify Joining Date field opens date picker ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		if (EmpMsPage.JoindatePik()) {
			logResults.createLogs("Y", "PASS", "Joining date field date picker is dispalying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Joining date field date picker is not dispalying" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 21)
	public void Emp_20() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify user is allowed select Date of Joining ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		if (EmpMsPage.selectDate()) {
			logResults.createLogs("Y", "PASS", "User allow to select the joining date");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User not allow to select the joining date" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 22)
	public void Emp_21() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify Prev button navigates back to Personal Details page ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		if (EmpMsPage.previousbtn()) {
			logResults.createLogs("Y", "PASS", "Previous button is working properly");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Previous button is not working properly" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 23)
	public void Emp_22() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Verify Next button navigates to Allocation Details when all required fields are filled ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		if (EmpMsPage.secnextbtn()) {
			logResults.createLogs("Y", "PASS", "User is redirect to the Allocation details page");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User is not redirect to the Allocation details page" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 24)
	public void Emp_23() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Verify the validation message is displaying or not when click on next button without entering the mandatory ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		if (EmpMsPage.ValidationAllocationPage()) {
			logResults.createLogs("Y", "PASS", "Validation message is displaying");
		} else {
			logResults.createLogs("Y", "FAIL", "Validation message is not displaying" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 25)
	public void Emp_24() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify Company drop down opens and lists available companies ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		if (EmpMsPage.companyField()) {
			logResults.createLogs("Y", "PASS", "Company drop down is clickable and displaying the listed companies");
		} else {
			logResults.createLogs("Y", "FAIL", "Company dropdown is not displaying" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 26)
	public void Emp_25() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify the user allow to select the company");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		ArrayList<String> data = initBase.loadExcelData("Employee", currTC, "companyName");

		String companyName = data.get(0);

		if (EmpMsPage.SelectCompany(companyName)) {
			logResults.createLogs("Y", "PASS", "User able to select the company :- " + companyName);
		} else {
			logResults.createLogs("Y", "FAIL", "User not able to select company" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 27)
	public void Emp_26() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify the user allow to select the company");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		ArrayList<String> data = initBase.loadExcelData("Employee", currTC, "companyNo");

		String companyNo = data.get(0);

		if (EmpMsPage.comMobileNo(companyNo)) {
			logResults.createLogs("Y", "PASS", "User able to enter the phone number :- " + companyNo);
		} else {
			logResults.createLogs("Y", "FAIL", "User not able to enter phone number" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------
	@Test(enabled = true, priority = 28)
	public void Emp_27() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify Branch drop down lists correct branches based on company ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		if (EmpMsPage.BranchField()) {
			logResults.createLogs("Y", "PASS", "Branch field is clickable and displaying the listed Branch");
		} else {
			logResults.createLogs("Y", "FAIL", "Branch field is not displaying" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 29)
	public void Emp_28() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify selected Branch value is retained ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		ArrayList<String> data = initBase.loadExcelData("Employee", currTC, "branchName");

		String branchName = data.get(0);

		if (EmpMsPage.SelectBranch(branchName)) {
			logResults.createLogs("Y", "PASS", "User able to select the branch :- " + branchName);
		} else {
			logResults.createLogs("Y", "FAIL", "User not able to select branch" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 30)
	public void Emp_29() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify Department drop down opens and lists available departments ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		if (EmpMsPage.DepartField()) {
			logResults.createLogs("Y", "PASS", "Department field is clickable and displaying the listed Department");
		} else {
			logResults.createLogs("Y", "FAIL", "Department field is not displaying" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 31)
	public void Emp_30() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify + button allows adding new Department ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		if (EmpMsPage.AddnewDept()) {
			logResults.createLogs("Y", "PASS", "Add new department button is working");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Add new department button is not working" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 32)
	public void Emp_31() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify the user allow to select the department");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		ArrayList<String> data = initBase.loadExcelData("Employee", currTC, "deptName");

		String deptName = data.get(0);

		if (EmpMsPage.SelectDept(deptName)) {
			logResults.createLogs("Y", "PASS", "User able to select the department :- " + deptName);
		} else {
			logResults.createLogs("Y", "FAIL", "User not able to select department" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 33)
	public void Emp_32() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify Designation drop down opens and lists available designations ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		if (EmpMsPage.DesignationField()) {
			logResults.createLogs("Y", "PASS", "Designation field is clickable and displaying the listed Designation");
		} else {
			logResults.createLogs("Y", "FAIL", "Designation field is not displaying" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 34)
	public void Emp_33() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify + button allows adding new Designation ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		if (EmpMsPage.AddnewDesig()) {
			logResults.createLogs("Y", "PASS", "Add new designation button is working");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Add new designation button is not working" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 35)
	public void Emp_34() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify the user allow to select the designation");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		ArrayList<String> data = initBase.loadExcelData("Employee", currTC, "desigName");

		String desigName = data.get(0);

		if (EmpMsPage.SelectDesig(desigName)) {
			logResults.createLogs("Y", "PASS", "User able to select the designation :- " + desigName);
		} else {
			logResults.createLogs("Y", "FAIL", "User not able to select designation" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 36)
	public void Emp_35() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify Role drop down opens and lists available roles ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		if (EmpMsPage.RoleField()) {
			logResults.createLogs("Y", "PASS", "Role field is clickable and displaying the listed Roles");
		} else {
			logResults.createLogs("Y", "FAIL", "Role field is not displaying" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 37)
	public void Emp_36() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify + button allows adding new Role ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		if (EmpMsPage.AddnewRole()) {
			logResults.createLogs("Y", "PASS", "Add new role button is working");
		} else {
			logResults.createLogs("Y", "FAIL", "Add new role button is not working" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 38)
	public void Emp_37() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify the user allow to select the role");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		ArrayList<String> data = initBase.loadExcelData("Employee", currTC, "roleName");

		String roleName = data.get(0);

		if (EmpMsPage.SelectRole(roleName)) {
			logResults.createLogs("Y", "PASS", "User able to select the role :- " + roleName);
		} else {
			logResults.createLogs("Y", "FAIL", "User not able to select role" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 39)
	public void Emp_38() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify Role drop down opens and lists available roles ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		if (EmpMsPage.ReportingField()) {
			logResults.createLogs("Y", "PASS", "Reporting field is clickable and displaying the listed Employees");
		} else {
			logResults.createLogs("Y", "FAIL", "Reporting field is not displaying" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 40)
	public void Emp_39() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify Shift drop down opens and lists available shifts ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		if (EmpMsPage.ShiftField()) {
			logResults.createLogs("Y", "PASS", "Shift field is clickable and shift the listed Employees");
		} else {
			logResults.createLogs("Y", "FAIL", "Shift field is not displaying" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 41)
	public void Emp_40() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify + button allows adding new Shift ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		if (EmpMsPage.AddnewShift()) {
			logResults.createLogs("Y", "PASS", "Add new shift button is working");
		} else {
			logResults.createLogs("Y", "FAIL", "Add new shift button is not wotking" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 42)
	public void Emp_41() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify the user allow to select the shift");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		ArrayList<String> data = initBase.loadExcelData("Employee", currTC, "shiftName");

		String shiftName = data.get(0);

		if (EmpMsPage.SelectRole(shiftName)) {
			logResults.createLogs("Y", "PASS", "User able to select the shift :- " + shiftName);
		} else {
			logResults.createLogs("Y", "FAIL", "User not able to select shift" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 43)
	public void Emp_42() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify Next button enabled only after mandatory fields are filled ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		if (EmpMsPage.nextbtnEnable()) {
			logResults.createLogs("Y", "PASS", "Next button is enable all fields are fill-up");
		} else {
			logResults.createLogs("Y", "FAIL", "Next button is not enable" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 44)
	public void Emp_43() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("After click on next button it will go to the customize field or not");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		if (EmpMsPage.trdnextbtn()) {
			logResults.createLogs("Y", "PASS", "Next button is clickable and it will redirect to customize page");
		} else {
			logResults.createLogs("Y", "FAIL", "Next button is not clickable" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 45)
	public void Emp_44() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults
				.setScenarioName("Verify save button after click on that validation message it will displaying or not");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		if (EmpMsPage.savebtn()) {
			logResults.createLogs("Y", "PASS",
					"Save button is clickable, after clickable validation message is displaying");
		} else {
			logResults.createLogs("Y", "FAIL", "Save button is not working" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 46)
	public void Emp_45() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify newly created employee is displayed in the employee list. ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		ArrayList<String> data = initBase.loadExcelData("Employee", currTC, "empcode");

		String empcode = data.get(0);

		if (EmpMsPage.searchEmp(empcode)) {
			logResults.createLogs("Y", "PASS", "Created employee is displaying");
		} else {
			logResults.createLogs("Y", "FAIL", "Created employee is not displaying" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 47)
	public void Emp_46() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify employee status is shown as Active by default. ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		if (EmpMsPage.statusEmp()) {
			logResults.createLogs("Y", "PASS", "Employee status is displaying Active");
		} else {
			logResults.createLogs("Y", "FAIL", "Employee status is not active" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 48)
	public void Emp_47() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify edit action is enabled for the created employee ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		if (EmpMsPage.editbtnEmp()) {
			logResults.createLogs("Y", "PASS", "Employee edit button is enable");
		} else {
			logResults.createLogs("Y", "FAIL", "Employee edit button is not enable" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 49)
	public void Emp_48() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify edit action is enabled for the created employee ");

		MinopEmpMsPage EmpMsPage = new MinopEmpMsPage(driver);

		if (EmpMsPage.editEmp()) {
			logResults.createLogs("Y", "PASS", "User can able to edit employee");
		} else {
			logResults.createLogs("Y", "FAIL", "Employee edit is not working" + EmpMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@AfterMethod
	void Aftermethod() {
		logResults.onlyLog();
	}

	@AfterTest
	void cleanUp() {
		if (driver != null) {
			driver.quit();
		}
	}

}
