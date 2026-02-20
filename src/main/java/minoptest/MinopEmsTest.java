package minoptest;

import java.util.ArrayList;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import base.LoadDriver;
import base.LogResults;
import base.initBase;
import minoppage.MinopEMS_ReviewExpPage;
import minoppage.MinopAdminDashPage;
import minoppage.MinopEMS_Approvalpage;
import minoppage.MinopEMS_ExpenseCategoryPage;
import minoppage.MinopEMS_ExpensePaymentPage;
import minoppage.MinopEMS_ExpenseReqPage;
import minoppage.MinopEMS_PoliciesPage;
import minoppage.MinopEmpDashboardPage;
import minoppage.MinopLoginPage;
//import minoppage.YopmailPage;
import utils.Avadh;

// Avadh 

public class MinopEmsTest {

	WebDriver driver;
	LoadDriver loadDriver = new LoadDriver();
	LogResults logResults = new LogResults();

	Avadh mail = new Avadh(driver);
	MinopLoginPage minopLoginPage = new MinopLoginPage(driver);
	MinopLoginTest minopLoginTest = new MinopLoginTest();
	MinopEmpDashboardPage minopEmpDash = new MinopEmpDashboardPage(driver);
	MinopEMS_Approvalpage EmsPlanningPage = new MinopEMS_Approvalpage(driver);
	MinopEMS_PoliciesPage EmsPolicyPage = new MinopEMS_PoliciesPage(driver);
	MinopEMS_ExpenseCategoryPage CategoryPage = new MinopEMS_ExpenseCategoryPage(driver);
	MinopEMS_ExpenseReqPage ExpenseReq = new MinopEMS_ExpenseReqPage(driver);
	MinopEMS_ReviewExpPage ReviewExp = new MinopEMS_ReviewExpPage(driver);
	MinopEMS_ExpensePaymentPage ExpPaymentPage = new MinopEMS_ExpensePaymentPage(driver);
//	YopmailPage yopMailPage = new YopmailPage(driver);

	@Parameters({ "device", "hubnodeip" })
	@BeforeMethod
	public void launchDriver(int device, @Optional String hubnodeip) {

		if (driver == null) { // Initialize only once

			initBase.browser = "chrome";
			driver = loadDriver.getDriver(device, hubnodeip);

			minopLoginPage = new MinopLoginPage(driver);
			minopLoginTest = new MinopLoginTest();
			mail = new Avadh(driver);

			logResults.setDriver(driver);
			logResults.setScenarioName("");
		}
	}

	@Parameters({ "device", "hubnodeip" })
	@BeforeClass
	void runOnce(int device, @Optional String hubnodeip) throws InterruptedException {

		logResults.createReport(device);
		logResults.setTestMethodErrorCount(0);

	}

//	-----------------------------------------------------------------------------------------------------------
//	MinopEMS_ReviewExpPage 
//	DB Clear 

	@Test(enabled = true, priority = 0)
	public void deleteEmployeeDataHardCoded() throws InterruptedException

	{
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();

		logResults.createExtentReport(currTC);
		logResults.setScenarioName(" Scenario: Delete Existing Data [Policy, Workflow. Assined Employee]");

		if (ReviewExp.DeleteExixstingDAta()) {
			logResults.createLogs("Y", "PASS", " Delete existing data ");
		} else {
			logResults.createLogs("Y", "FAIL", "Not Delete existing data" + ReviewExp.getExceptionDesc());
		}
	}

//	-----------------------------------------------------------------------------------------------------------

	@Test(enabled = true, priority = 1)
	public void Login() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Login As a super admin ");

		MinopAdminDashPage minopAdminDashPage = new MinopAdminDashPage(driver);

		ArrayList<String> data = initBase.loadExcelData("EMS", currTC, "user,password");

		String user = data.get(0);
		String pass = data.get(1);

		MinopLoginTest minopLoginTest = new MinopLoginTest();
		minopLoginTest.loginAdmin(user, pass, driver, logResults);

	}

	//

	@Test(enabled = true, priority = 2)
	public void EMS_001() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether, After Super Admin or Employee Login Expense Preparation module is displaying or not.");

		MinopEMS_Approvalpage EmsPlanningPage = new MinopEMS_Approvalpage(driver);

		if (EmsPlanningPage.VerifyMenu()) {
			logResults.createLogs("Y", "PASS", "EMS menu is displaying");
		} else {
			logResults.createLogs("Y", "FAIL", "EMS menu is not displaying " + EmsPlanningPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 3)
	public void EMS_002() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether the user able to click on the approval flow button or not if yes then it will redirect to "
						+ "the approval page or not ");

		MinopEMS_Approvalpage EmsPlanningPage = new MinopEMS_Approvalpage(driver);

		if (EmsPlanningPage.ApprovalFlowBtn()) {
			logResults.createLogs("Y", "PASS", "User able to redirect Approval flow page");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User not able to redirect Approval flow page" + EmsPlanningPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 4)
	public void EMS_004() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether the user able to click on add approval workflow button or not, if clicked then side panel will open or not.");

		MinopEMS_Approvalpage EmsPlanningPage = new MinopEMS_Approvalpage(driver);

		if (EmsPlanningPage.AddAppFlowBtn()) {
			logResults.createLogs("Y", "PASS", "User able to click on add flow button");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User not able to click on add flow button" + EmsPlanningPage.getExceptionDesc());
		}
	}

//	---------------------------------------------------------------------------

	@Test(enabled = true, priority = 5)
	public void EMS_005() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Check whether, without entering the mandatory filed then click on save save button "
				+ "then validation message it will coming or not ");

		MinopEMS_Approvalpage EmsPlanningPage = new MinopEMS_Approvalpage(driver);

		if (EmsPlanningPage.ValidationMsg()) {
			logResults.createLogs("Y", "PASS", "Validation message is displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Validation message is not displaying" + EmsPlanningPage.getExceptionDesc());
		}
	}

//	 ---------------------------------------------------------------------------
	@Test(enabled = true, priority = 6)
	public void EMS_006() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("check whether the user able to fill up those filed or not and after entered "
				+ "user able to create the flow successfully or not. ");

		MinopEMS_Approvalpage EmsPlanningPage = new MinopEMS_Approvalpage(driver);
		ArrayList<String> data = initBase.loadExcelData("EMS", currTC, "flowName,empName");

		String flowName = data.get(0);
		String empName = data.get(1);

		if (EmsPlanningPage.AddDetails(flowName, empName)) {
			logResults.createLogs("Y", "PASS", "User Entered all the details ");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User not able to entering all the details" + EmsPlanningPage.getExceptionDesc());
		}
	}

	// ---------------------------------------------------------------------------------------

	@Test(enabled = true, priority = 7)
	public void EMS_007() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether, user able to edit the approval workflow or not after update successfully message is displaying or not ");

		MinopEMS_Approvalpage EmsPlanningPage = new MinopEMS_Approvalpage(driver);
		ArrayList<String> data = initBase.loadExcelData("EMS", currTC, "flowName");

		String flowName = data.get(0);

		if (EmsPlanningPage.EditAppFlow(flowName)) {
			logResults.createLogs("Y", "PASS", "User able to clcick on edit button");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User not able to clcick on edit button" + EmsPlanningPage.getExceptionDesc());
		}
	}

	// ----------------------------------------------------------------------------------

	@Test(enabled = false, priority = 8)
	public void EMS_008() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether, user able to inactive approval workflow or not after that success message is displaying or not. ");

		MinopEMS_Approvalpage EmsPlanningPage = new MinopEMS_Approvalpage(driver);
		ArrayList<String> data = initBase.loadExcelData("EMS", currTC, "flowName");

		String flowName = data.get(0);

		if (EmsPlanningPage.InActiveflow(flowName)) {
			logResults.createLogs("Y", "PASS", "User able to inactive Approval flow");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User not able to do inactive Approval flow" + EmsPlanningPage.getExceptionDesc());
		}
	}

	// ----------------------------------------------------------------------------------

	@Test(enabled = false, priority = 9)
	public void EMS_009() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults
				.setScenarioName("Check whether, inactivated workflow user able to again active the workflow or not ");

		MinopEMS_Approvalpage EmsPlanningPage = new MinopEMS_Approvalpage(driver);
		ArrayList<String> data = initBase.loadExcelData("EMS", currTC, "flowName");

		String flowName = data.get(0);

		if (EmsPlanningPage.InToActiveflow(flowName)) {
			logResults.createLogs("Y", "PASS", "User able to active Approval flow");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User not able to do active Approval flow" + EmsPlanningPage.getExceptionDesc());
		}
	}

	// ----------------------------------------------------------------------------------

	@Test(enabled = true, priority = 10)
	public void EMS_010() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether the policies button is clickable or not if clicked then it will redirect to the policies page or not. ");

		MinopEMS_PoliciesPage EmsPolicyPage = new MinopEMS_PoliciesPage(driver);

		if (EmsPolicyPage.GotoPolicyPage()) {
			logResults.createLogs("Y", "PASS", "User able to redirect to policies page");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User able to redirect to policies page" + EmsPolicyPage.getExceptionDesc());
		}
	}

	// ----------------------------------------------------------------------------------

	@Test(enabled = true, priority = 11)
	public void EMS_012() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether the user able to click on add Policies button or not, if clicked then side panel will open or not ");

		MinopEMS_PoliciesPage EmsPolicyPage = new MinopEMS_PoliciesPage(driver);

		if (EmsPolicyPage.AddPolicyBtn()) {
			logResults.createLogs("Y", "PASS", "User able to Click on Add policy button");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User not able to Click on Add policy button" + EmsPolicyPage.getExceptionDesc());
		}
	}

	// ----------------------------------------------------------------------------------

	@Test(enabled = true, priority = 12)
	public void EMS_013() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether the without entering the mandatory filed click on save button then validation message is displaying or not ");

		MinopEMS_PoliciesPage EmsPolicyPage = new MinopEMS_PoliciesPage(driver);

		if (EmsPolicyPage.ValidationMsg()) {
			logResults.createLogs("Y", "PASS", "Validation message is displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Validation message is not displaying" + EmsPolicyPage.getExceptionDesc());
		}
	}

	// --------------------------------------------------------------------

	@Test(enabled = true, priority = 13)
	public void EMS_014() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether In add policy page user able to write these fields like policy name, Effective date & Till days or not  ");

		MinopEMS_PoliciesPage EmsPolicyPage = new MinopEMS_PoliciesPage(driver);
		ArrayList<String> data = initBase.loadExcelData("EMS", currTC, "policyName,flowName");

		String policyName = data.get(0);
		String flowName = data.get(1);

		if (EmsPolicyPage.AddPolicyDetails(policyName)) {
			logResults.createLogs("Y", "PASS", "User Able to Added Policy Details");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User Not Able to Added Policy Details" + EmsPolicyPage.getExceptionDesc());
		}
	}

	// ----------------------------------------------------------------------------------

	@Test(enabled = true, priority = 14)
	public void EMS_015() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether, Approval flow filed is clickable or not if clicked in that filed all active workflow displaying or not ");

		MinopEMS_PoliciesPage EmsPolicyPage = new MinopEMS_PoliciesPage(driver);
		ArrayList<String> data = initBase.loadExcelData("EMS", currTC, "flowName");

		String flowName = data.get(0);

		if (EmsPolicyPage.EnterAppflow(flowName)) {
			logResults.createLogs("Y", "PASS", "User Able to Added workflow");
		} else {
			logResults.createLogs("Y", "FAIL", "User Not Able to Added workflow" + EmsPolicyPage.getExceptionDesc());
		}
	}

	// ----------------------------------------------------------------------------------

	@Test(enabled = true, priority = 15)
	public void EMS_016() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Check whether the user can upload the image or pdf in upload policy filed or not ");

		MinopEMS_PoliciesPage EmsPolicyPage = new MinopEMS_PoliciesPage(driver);
		ArrayList<String> data = initBase.loadExcelData("EMS", currTC, "uploadPolicy");

		String uploadPolicy = data.get(0);

		if (EmsPolicyPage.UploadPolicy()) {
			logResults.createLogs("Y", "PASS", "User Able to Upload Document");
		} else {
			logResults.createLogs("Y", "FAIL", "User Not Able to Upload Document" + EmsPolicyPage.getExceptionDesc());
		}
	}

	// ----------------------------------------------------------------------------------

	@Test(enabled = true, priority = 16)
	public void EMS_017() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Check whether the user able to fill up the step 2-Assign policy fields or not ");

		MinopEMS_PoliciesPage EmsPolicyPage = new MinopEMS_PoliciesPage(driver);
		ArrayList<String> data = initBase.loadExcelData("EMS", currTC, "assignBranch");

		String assignBranch = data.get(0);

		if (EmsPolicyPage.AssignPolicy(assignBranch)) {
			logResults.createLogs("Y", "PASS", "User Able fill up assign policy details");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User Able fill up assign policy detailss" + EmsPolicyPage.getExceptionDesc());
		}
	}

	// ----------------------------------------------------------------------------------

	@Test(enabled = true, priority = 17)
	public void EMS_018() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether after enter all the field then user able to click on save button if yes then policy create success full or not  ");

		MinopEMS_PoliciesPage EmsPolicyPage = new MinopEMS_PoliciesPage(driver);

		if (EmsPolicyPage.SavePolicy()) {
			logResults.createLogs("Y", "PASS", "Policy Created Successfully");
		} else {
			logResults.createLogs("Y", "FAIL", "Policy Not Created Successfully" + EmsPolicyPage.getExceptionDesc());
		}
	}

	// ----------------------------------------------------------------------------------

	@Test(enabled = true, priority = 18)
	public void EMS_019() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether after created the policy then in approval flow page added policy on that selected approval workflow or not ");

		MinopEMS_PoliciesPage EmsPolicyPage = new MinopEMS_PoliciesPage(driver);
		MinopEMS_Approvalpage EmsPlanningPage = new MinopEMS_Approvalpage(driver);

		ArrayList<String> data = initBase.loadExcelData("EMS", currTC, "flowName");

		String flowName = data.get(0);

		if (EmsPlanningPage.ApprovalPage_VeryfyPolicy(flowName)) {
			logResults.createLogs("Y", "PASS", "Policy Created Successfully");
		} else {
			logResults.createLogs("Y", "FAIL", "Policy Not Created Successfully" + EmsPlanningPage.getExceptionDesc());
		}
	}

	// ----------------------------------------------------------------------------------

	@Test(enabled = true, priority = 19)
	public void EMS_020() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults
				.setScenarioName("Check whether the user able to create both policy expense as well as travel or not ");

		MinopEMS_PoliciesPage EmsPolicyPage = new MinopEMS_PoliciesPage(driver);
		MinopEMS_Approvalpage EmsPlanningPage = new MinopEMS_Approvalpage(driver);

		ArrayList<String> data = initBase.loadExcelData("EMS", currTC, "policyName,flowName,assignBranch");

		String policyName = data.get(0);
		String flowName = data.get(1);
		String assignBranch = data.get(2);

		if (EmsPolicyPage.TravelPolicy(policyName, flowName, assignBranch)) {
			logResults.createLogs("Y", "PASS", "Policy Created Successfully");
		} else {
			logResults.createLogs("Y", "FAIL", "Policy Not Created Successfully" + EmsPolicyPage.getExceptionDesc());
		}
	}

	// ----------------------------------------------------------------------------------

	@Test(enabled = true, priority = 20)
	public void EMS_021() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether the after created the policy verifying the all the employee is displaying in created policy or not ");

		MinopEMS_PoliciesPage EmsPolicyPage = new MinopEMS_PoliciesPage(driver);
		MinopEMS_Approvalpage EmsPlanningPage = new MinopEMS_Approvalpage(driver);

		ArrayList<String> data = initBase.loadExcelData("EMS", currTC, "policyName");

		String policyName = data.get(0);

		if (EmsPolicyPage.VerifyEmp(policyName)) {
			logResults.createLogs("Y", "PASS", "Employee is displaying properly");
		} else {
			logResults.createLogs("Y", "FAIL", "Employee is not displaying" + EmsPolicyPage.getExceptionDesc());
		}
	}

	// ----------------------------------------------------------------------------------

	@Test(enabled = true, priority = 21)
	public void EMS_022() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether Expense category menu clickable or not if clicked then it will redirect to the expense category page or not. ");

		MinopEMS_ExpenseCategoryPage CategoryPage = new MinopEMS_ExpenseCategoryPage(driver);

		if (CategoryPage.GoToExpenceCategory()) {
			logResults.createLogs("Y", "PASS", "User is redirect to the expence category page");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User not redirect to the expence category page" + CategoryPage.getExceptionDesc());
		}
	}

	// --------------------------------------------------

	@Test(enabled = true, priority = 22)
	public void EMS_023() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether Expense category menu clickable or not if clicked then it will redirect to the expense category page or not. ");

		MinopEMS_ExpenseCategoryPage CategoryPage = new MinopEMS_ExpenseCategoryPage(driver);
		ArrayList<String> data = initBase.loadExcelData("EMS", currTC, "expenseCategory");

		String expenseCategory = data.get(0);

		if (CategoryPage.addExpenceBtn(expenseCategory)) {
			logResults.createLogs("Y", "PASS", "Expense Category added successfully");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Expense Category not added successfully" + CategoryPage.getExceptionDesc());
		}
	}

	// -----------------------------------------------------------------------------
	// -----------------------

	@Test(enabled = true, priority = 23)
	public void EMS_024() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Check whether, user able to edit expense category or not ");

		MinopEMS_ExpenseCategoryPage CategoryPage = new MinopEMS_ExpenseCategoryPage(driver);
		ArrayList<String> data = initBase.loadExcelData("EMS", currTC, "expenseCategory");

		String expenseCategory = data.get(0);

		if (CategoryPage.EditExpenceBtn(expenseCategory)) {
			logResults.createLogs("Y", "PASS", "Expense Category updated successfully");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Expense Category not updated successfully" + CategoryPage.getExceptionDesc());
		}
	}

	// Logout TC
//	MinopEmpDashboardPage minopEmpDash = new MinopEmpDashboardPage(driver); 

	@Test(enabled = true, priority = 24)
	public void Logout_Method() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopEmpDashboardPage minopEmpDash = new MinopEmpDashboardPage(driver);

		logResults.setScenarioName("User Able to logout the account or not");

		if (minopEmpDash.Logoutbtn()) {
			logResults.createLogs("Y", "PASS", "Account Logout successfully");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while click on logout button" + minopEmpDash.getExceptionDesc());
		}

	}

//	-------------------------------------------------------------------------------------------------
//	Employee Login

	@Test(enabled = true, priority = 25)
	public void EMP_Login() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Employee Login");

		ArrayList<String> data = initBase.loadExcelData("EMS", currTC, "cmpcode,user,password");

		String cmpcode = data.get(0);
		String user = data.get(1);
		String pass = data.get(2);

		MinopLoginPage minopLoginPage = new MinopLoginPage(driver);
		MinopEmpDashboardPage minopEmpDash = new MinopEmpDashboardPage(driver);

		if (minopLoginPage.onlyNavigate("PayTime/LoginPage")) {
			logResults.createLogs("Y", "PASS", "Navigated to the Login Page");
		} else {
			logResults.createLogs("Y", "FAIL", "Navigation to Login Page failed. " + minopLoginPage.getExceptionDesc());
		}
		if (minopLoginPage.clickOnEmplogin()) {
			logResults.createLogs("Y", "PASS", "clicked succesfully on employee ");
		} else {
			logResults.createLogs("Y", "FAIL", "Not clicked on employee " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.cmpCode(cmpcode)) {
			logResults.createLogs("Y", "PASS", "company codeEntered in Text Box: " + cmpcode);
		} else {
			logResults.createLogs("Y", "FAIL",
					"Error while entering company code: " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.enterEmpUser(user)) {
			logResults.createLogs("Y", "PASS", "User Name Entered in Text Box: " + user);
		} else {
			logResults.createLogs("Y", "FAIL", "Error while entering user name: " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.enterEmpPassword(pass)) {
			logResults.createLogs("Y", "PASS", "Password Entered in Text Box: " + pass);
		} else {
			logResults.createLogs("Y", "FAIL",
					"Error while entering user password: " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.clickEmpLogin(cmpcode, user, pass, true)) {
			logResults.createLogs("Y", "PASS", "Click on Sign In Button");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while Clicking Sign In: " + minopLoginPage.getExceptionDesc());
		}

	}

//	-------------------------------------------------------------------------------------------------------------

	@Test(enabled = true, priority = 26)
	public void EMS_025() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Check whether the Employee user able to click on add expense request button "
				+ "or not if yes then expense request side panel is displaying or not  ");

		MinopEMS_ExpenseReqPage ExpenseReq = new MinopEMS_ExpenseReqPage(driver);

		if (ExpenseReq.GotoExpReqPage()) {
			logResults.createLogs("Y", "PASS", "User is redirect to the expense request page");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User is not redirect to the expense request page" + ExpenseReq.getExceptionDesc());
		}

		if (ExpenseReq.AddReqBtn()) {
			logResults.createLogs("Y", "PASS", "Add expense request button is clickable");
		} else {
			logResults.createLogs("Y", "FAIL", "Add expense request is not clickable" + ExpenseReq.getExceptionDesc());
		}
	}

// --------------------------------------------------------------------------------------
	@Test(enabled = true, priority = 27)
	public void EMS_026() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether without entering mandatory filed and click on save as draft or save button then validation message is displaying or not  ");

		MinopEMS_ExpenseReqPage ExpenseReq = new MinopEMS_ExpenseReqPage(driver);

		if (ExpenseReq.SaveBtn()) {
			logResults.createLogs("Y", "PASS", "Validation message is displaying");
		} else {
			logResults.createLogs("Y", "FAIL", "Validation message is not displaying" + ExpenseReq.getExceptionDesc());
		}
	}

//	-----------------------------------------------------------------------------------------------------
	@Test(enabled = true, priority = 28)
	public void EMS_027() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Verify all created expense categories are displayed when user clicks Expense Type field ");

		MinopEMS_ExpenseReqPage ExpenseReq = new MinopEMS_ExpenseReqPage(driver);

		if (ExpenseReq.ExpenseType()) {
			logResults.createLogs("Y", "PASS", "Expense Catogry is displaying properly");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Expense Catogry is not displaying properly" + ExpenseReq.getExceptionDesc());
		}
	}

//	-----------------------------------------------------------------------------------------------------
	@Test(enabled = true, priority = 29)
	public void EMS_028() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Verify City and State fields are displayed and functional after selecting Site Location.");

		MinopEMS_ExpenseReqPage ExpenseReq = new MinopEMS_ExpenseReqPage(driver);

		if (ExpenseReq.Location()) {
			logResults.createLogs("Y", "PASS", "When user click on site then it is displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"When user click on site then it's not displaying" + ExpenseReq.getExceptionDesc());
		}
	}

//	-----------------------------------------------------------------------------------------------------

	@Test(enabled = true, priority = 30)
	public void EMS_029() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify user can enter data in all displayed fields on Add Expense Request page. ");

		MinopEMS_ExpenseReqPage ExpenseReq = new MinopEMS_ExpenseReqPage(driver);
		ArrayList<String> data = initBase.loadExcelData("EMS", currTC, "description,amount,title");

		String description = data.get(0);
		String amount = data.get(1);
		String title = data.get(2);

		if (ExpenseReq.EnterExpenseDetails(description, amount, title)) {
			logResults.createLogs("Y", "PASS", "Expense Details added successfully");
		} else {
			logResults.createLogs("Y", "FAIL", "Expense Details not added properly" + CategoryPage.getExceptionDesc());
		}

		if (ExpenseReq.UploadExpense()) {
			logResults.createLogs("Y", "PASS", "Expense Category added successfully");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Expense Category not added successfully" + CategoryPage.getExceptionDesc());
		}

	}

//	------------------------------------------------------------------------------------------------------

	@Test(enabled = true, priority = 31)
	public void EMS_030() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify additional field appears when user clicks ‘Add More’ button ");

		MinopEMS_ExpenseReqPage ExpenseReq = new MinopEMS_ExpenseReqPage(driver);

		if (ExpenseReq.AddMoreExpense()) {
			logResults.createLogs("Y", "PASS", "When user click on add more then another expense will come");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User not able to click  on add more button" + ExpenseReq.getExceptionDesc());
		}
	}

//	---------------------------------------------------------------------------------------------------------

	@Test(enabled = true, priority = 32)
	public void EMS_031() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify expense request is created successfully after clicking Save button.");

		MinopEMS_ExpenseReqPage ExpenseReq = new MinopEMS_ExpenseReqPage(driver);

		if (ExpenseReq.Savebtn()) {
			logResults.createLogs("Y", "PASS", "Expense Requested created Successfully");
		} else {
			logResults.createLogs("Y", "FAIL", "Expense request not created propelry" + ExpenseReq.getExceptionDesc());
		}
	}

//	------------------------------------------------------------------------------------------------

	@Test(enabled = true, priority = 33)
	public void EMS_033() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Check whether the view receipt button is working properly or not  ");

		MinopEMS_ExpenseReqPage ExpenseReq = new MinopEMS_ExpenseReqPage(driver);

		if (ExpenseReq.ViewReceipt()) {
			logResults.createLogs("Y", "PASS", "View receipt button it is working properly");
		} else {
			logResults.createLogs("Y", "FAIL",
					"View receipt button it's not working properly" + ExpenseReq.getExceptionDesc());
		}
	}

//	------------------------------------------------------------------------------------------------
	@Test(enabled = true, priority = 34)
	public void EMS_034() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether the view expense button is clickable or not if clicked then view expense page is displaying or not ");

		MinopEMS_ExpenseReqPage ExpenseReq = new MinopEMS_ExpenseReqPage(driver);

		if (ExpenseReq.ViewExpense()) {
			logResults.createLogs("Y", "PASS", "In this page data is displaying properly");
		} else {
			logResults.createLogs("Y", "FAIL", "Data is not displaying properly" + ExpenseReq.getExceptionDesc());
		}
	}

//	------------------------------------------------------------------------------------------------

	@Test(enabled = true, priority = 35)
	public void EMS_035() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether the back button is clickable or not id clicked then it will redirect to the expense request page or not ");

		MinopEMS_ExpenseReqPage ExpenseReq = new MinopEMS_ExpenseReqPage(driver);

		if (ExpenseReq.VerifyExpenseData()) {
			logResults.createLogs("Y", "PASS", "Expense Data is displaying");
		} else {
			logResults.createLogs("Y", "FAIL", "Expense Data is not displaying" + ExpenseReq.getExceptionDesc());
		}

		if (ExpenseReq.BackButton()) {
			logResults.createLogs("Y", "PASS", "Back button is click and will redirect to the previous screen");
		} else {
			logResults.createLogs("Y", "FAIL", "Back button is not clickable" + ExpenseReq.getExceptionDesc());
		}

	}

//	------------------------------------------------------------------------------------------------

	@Test(enabled = true, priority = 36)
	public void EMS_036() throws InterruptedException

	{
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Check whether the 1st level reporting person getting the mail or not ");

		Avadh mail = new Avadh(driver);
//		YopmailPage yopMailPage = new YopmailPage(driver);
		MinopLoginTest minopLoginTest = new MinopLoginTest();
		ArrayList<String> data = initBase.loadExcelData("EMS", currTC, "Mailheading,url,Mail");

		String Mailheading = data.get(0);
		String url = data.get(1);
		String Mail = data.get(2);

		if (mail.openYopmail(url)) {
			logResults.createLogs("Y", "PASS", " Yop mail tab open ");
		} else {
			logResults.createLogs("Y", "FAIL", "Yop mail tab is not open" + mail.getExceptionDesc());
		}

		if (mail.ClickOnEnterinmail(Mail)) {
			logResults.createLogs("Y", "PASS", " Open reporting person mail ");
		} else {
			logResults.createLogs("Y", "FAIL", " reporting person mail is not open" + mail.getExceptionDesc());
		}

		if (mail.SwitchToFrame()) {
			logResults.createLogs("Y", "PASS", "Switch to iframe ");
		} else {
			logResults.createLogs("Y", "FAIL", "Not Switch to iframe " + mail.getExceptionDesc());
		}

		if (mail.validateMailBodyItems(Mailheading)) {
			logResults.createLogs("Y", "PASS", "Mail is comng propelry");
		} else {
			logResults.createLogs("Y", "FAIL", "Mail is not comng propelry" + mail.getExceptionDesc());
		}

		if (mail.SwitchToMinop()) {
			logResults.createLogs("Y", "PASS", "Tab switch to minop");
		} else {
			logResults.createLogs("Y", "FAIL", "Tab not switched" + mail.getExceptionDesc());
		}

	}

//	----------------------------------------------------------------------------------------------------------------------

	@Test(enabled = true, priority = 37)
	public void Logout_method() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopEmpDashboardPage minopEmpDash = new MinopEmpDashboardPage(driver);

		logResults.setScenarioName("User Able to logout the account or not");
//
		if (minopEmpDash.Logoutbtn()) {
			logResults.createLogs("Y", "PASS", "Account Logout successfully");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while click on logout button" + minopEmpDash.getExceptionDesc());
		}
	}

//	----------------------------------------------------------------------------------------------------------------------

	@Test(enabled = true, priority = 38)
	public void EMS_037() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults
				.setScenarioName("1st level person able to see the user expense request in expense review page or not");

		MinopEMS_ReviewExpPage ReviewExp = new MinopEMS_ReviewExpPage(driver);
		MinopLoginPage minopLoginPage = new MinopLoginPage(driver);
		MinopEmpDashboardPage minopEmpDash = new MinopEmpDashboardPage(driver);

		ArrayList<String> data = initBase.loadExcelData("EMS", currTC, "cmpcode,user,password,empName");

		String cmpcode = data.get(0);
		String user = data.get(1);
		String pass = data.get(2);
		String empName = data.get(3);

		if (minopLoginPage.onlyNavigate("PayTime/LoginPage")) {
			logResults.createLogs("Y", "PASS", "Navigated to the Login Page");
		} else {
			logResults.createLogs("Y", "FAIL", "Navigation to Login Page failed. " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.clickOnEmplogin()) {
			logResults.createLogs("Y", "PASS", "clicked succesfully on employee ");
		} else {
			logResults.createLogs("Y", "FAIL", "Not clicked on employee " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.cmpCode(cmpcode)) {
			logResults.createLogs("Y", "PASS", "company codeEntered in Text Box: " + cmpcode);
		} else {
			logResults.createLogs("Y", "FAIL",
					"Error while entering company code: " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.enterEmpUser(user)) {
			logResults.createLogs("Y", "PASS", "User Name Entered in Text Box: " + user);
		} else {
			logResults.createLogs("Y", "FAIL", "Error while entering user name: " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.enterEmpPassword(pass)) {
			logResults.createLogs("Y", "PASS", "Password Entered in Text Box: " + pass);
		} else {
			logResults.createLogs("Y", "FAIL",
					"Error while entering user password: " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.clickEmpLogin(cmpcode, user, pass, true)) {
			logResults.createLogs("Y", "PASS", "Click on Sign In Button");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while Clicking Sign In: " + minopLoginPage.getExceptionDesc());
		}

		if (ReviewExp.GotoReviewExpReqPage()) {
			logResults.createLogs("Y", "PASS", "User is redirecting to Expense request page");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User is not redirecting to Expense request page" + minopLoginPage.getExceptionDesc());
		}

		if (ReviewExp.SearchBtn(empName)) {
			logResults.createLogs("Y", "PASS", "Click on Search In Button");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while Clicking Sign In: " + minopLoginPage.getExceptionDesc());
		}
	}

//		-------------------------------------------------------------------------------------------------------------
//1st level reporting person
	@Test(enabled = true, priority = 39)
	public void EMS_038() {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("1st Level person able to do approve or reject the request or not");

//		MinopEmpDashboardPage minopEmpDash = new MinopEmpDashboardPage(driver);
		MinopEMS_ReviewExpPage ReviewExp = new MinopEMS_ReviewExpPage(driver);

//
		if (ReviewExp.ActionRequest()) {
			logResults.createLogs("Y", "PASS", "User able to approve the request");
		} else {
			logResults.createLogs("Y", "FAIL", "User not able to approve the request" + ReviewExp.getExceptionDesc());
		}
	}

//	---------------------------------------------------------------------------------------------------------

//	2nd level mail
	@Test(enabled = true, priority = 40)
	public void EMS_039() throws InterruptedException

	{
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"1st Level person if approved then automatically getting the mail 2nd level person or not");

		Avadh mail = new Avadh(driver);
		MinopLoginTest minopLoginTest = new MinopLoginTest();
		ArrayList<String> data = initBase.loadExcelData("EMS", currTC, "Mailheading,url,Mail");

		String Mailheading = data.get(0);
		String url = data.get(1);
		String Mail = data.get(2);

		if (mail.openYopmail(url)) {
			logResults.createLogs("Y", "PASS", " Yop mail tab open ");
		} else {
			logResults.createLogs("Y", "FAIL", "Yop mail tab is not open" + mail.getExceptionDesc());
		}

		if (mail.ClickOnEnterinmail(Mail)) {
			logResults.createLogs("Y", "PASS", " Open reporting person mail ");
		} else {
			logResults.createLogs("Y", "FAIL", " reporting person mail is not open" + mail.getExceptionDesc());
		}

		if (mail.SwitchToFrame()) {
			logResults.createLogs("Y", "PASS", "Switch to iframe ");
		} else {
			logResults.createLogs("Y", "FAIL", "Not Switch to iframe " + mail.getExceptionDesc());
		}

		if (mail.validateMailBodyItems(Mailheading)) {
			logResults.createLogs("Y", "PASS", "Mail is comng propelry");
		} else {
			logResults.createLogs("Y", "FAIL", "Mail is not comng propelry" + mail.getExceptionDesc());
		}

		if (mail.SwitchToMinop()) {
			logResults.createLogs("Y", "PASS", "Tab switch to minop");
		} else {
			logResults.createLogs("Y", "FAIL", "Tab not switched" + mail.getExceptionDesc());
		}

	}

//	-------------------------------------------------------------------------------------------------------------------

//	2nd level approval person 

	@Test(enabled = true, priority = 41, dependsOnMethods = ("Logout_method"))
	public void EMS_040() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether the login 2nd level person and go to the expense review page request is displaying or not ");

//		MinopEmpDashboardPage minopEmpDash = new MinopEmpDashboardPage(driver);

		Logout_method();

		MinopEMS_ReviewExpPage ReviewExp = new MinopEMS_ReviewExpPage(driver);
		MinopLoginPage minopLoginPage = new MinopLoginPage(driver);
		MinopEmpDashboardPage minopEmpDash = new MinopEmpDashboardPage(driver);

		ArrayList<String> data = initBase.loadExcelData("EMS", currTC, "cmpcode,user,password,empName");

		String cmpcode = data.get(0);
		String user = data.get(1);
		String pass = data.get(2);
		String empName = data.get(3);

		if (minopLoginPage.onlyNavigate("PayTime/LoginPage")) {
			logResults.createLogs("Y", "PASS", "Navigated to the Login Page");
		} else {
			logResults.createLogs("Y", "FAIL", "Navigation to Login Page failed. " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.clickOnEmplogin()) {
			logResults.createLogs("Y", "PASS", "clicked succesfully on employee ");
		} else {
			logResults.createLogs("Y", "FAIL", "Not clicked on employee " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.cmpCode(cmpcode)) {
			logResults.createLogs("Y", "PASS", "company codeEntered in Text Box: " + cmpcode);
		} else {
			logResults.createLogs("Y", "FAIL",
					"Error while entering company code: " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.enterEmpUser(user)) {
			logResults.createLogs("Y", "PASS", "User Name Entered in Text Box: " + user);
		} else {
			logResults.createLogs("Y", "FAIL", "Error while entering user name: " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.enterEmpPassword(pass)) {
			logResults.createLogs("Y", "PASS", "Password Entered in Text Box: " + pass);
		} else {
			logResults.createLogs("Y", "FAIL",
					"Error while entering user password: " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.clickEmpLogin(cmpcode, user, pass, true)) {
			logResults.createLogs("Y", "PASS", "Click on Sign In Button");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while Clicking Sign In: " + minopLoginPage.getExceptionDesc());
		}

		if (ReviewExp.GotoReviewExpReqPage()) {
			logResults.createLogs("Y", "PASS", "User is redirecting to Expense request page");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User is not redirecting to Expense request page" + minopLoginPage.getExceptionDesc());
		}

		if (ReviewExp.SearchBtn(empName)) {
			logResults.createLogs("Y", "PASS", "Click on Search In Button");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while Clicking Sign In: " + minopLoginPage.getExceptionDesc());
		}

	}

//	------------------------------------------------------------------------------------------------------------------

//	2nd level approval person

	@Test(enabled = true, priority = 42)
	public void EMS_041() {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("2nd Level person able to do approve or reject the request or not");

//		MinopEmpDashboardPage minopEmpDash = new MinopEmpDashboardPage(driver);
		MinopEMS_ReviewExpPage ReviewExp = new MinopEMS_ReviewExpPage(driver);

//
		if (ReviewExp.ActionRequest()) {
			logResults.createLogs("Y", "PASS", "User able to approve the request");
		} else {
			logResults.createLogs("Y", "FAIL", "User not able to approve the request" + ReviewExp.getExceptionDesc());
		}
	}

//	----------------------------------------------------------------------------------------

//	3rd level mail
	@Test(enabled = true, priority = 43)
	public void EMS_042() throws InterruptedException

	{
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"2nd  Level person if approved then automatically getting the mail 3rd level person or not");

		Avadh mail = new Avadh(driver);
		MinopLoginTest minopLoginTest = new MinopLoginTest();
		ArrayList<String> data = initBase.loadExcelData("EMS", currTC, "Mailheading,url,Mail");

		String Mailheading = data.get(0);
		String url = data.get(1);
		String Mail = data.get(2);

		if (mail.openYopmail(url)) {
			logResults.createLogs("Y", "PASS", " Yop mail tab open ");
		} else {
			logResults.createLogs("Y", "FAIL", "Yop mail tab is not open" + mail.getExceptionDesc());
		}

		if (mail.ClickOnEnterinmail(Mail)) {
			logResults.createLogs("Y", "PASS", " Open reporting person mail ");
		} else {
			logResults.createLogs("Y", "FAIL", " reporting person mail is not open" + mail.getExceptionDesc());
		}

		if (mail.SwitchToFrame()) {
			logResults.createLogs("Y", "PASS", "Switch to iframe ");
		} else {
			logResults.createLogs("Y", "FAIL", "Not Switch to iframe " + mail.getExceptionDesc());
		}

		if (mail.validateMailBodyItems(Mailheading)) {
			logResults.createLogs("Y", "PASS", "Mail is comng propelry");
		} else {
			logResults.createLogs("Y", "FAIL", "Mail is not comng propelry" + mail.getExceptionDesc());
		}

		if (mail.SwitchToMinop()) {
			logResults.createLogs("Y", "PASS", "Tab switch to minop");
		} else {
			logResults.createLogs("Y", "FAIL", "Tab not switched" + mail.getExceptionDesc());
		}

	}

//	-------------------------------------------------------------------------------------------------------------------

//	3rd level approval person 

	@Test(enabled = true, priority = 44, dependsOnMethods = ("Logout_method"))
	public void EMS_043() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether the login 3rd level person and go to the expense review page request is displaying or not ");

//		MinopEmpDashboardPage minopEmpDash = new MinopEmpDashboardPage(driver);

		Logout_method();

		MinopEMS_ReviewExpPage ReviewExp = new MinopEMS_ReviewExpPage(driver);
		MinopLoginPage minopLoginPage = new MinopLoginPage(driver);
		MinopEmpDashboardPage minopEmpDash = new MinopEmpDashboardPage(driver);

		ArrayList<String> data = initBase.loadExcelData("EMS", currTC, "cmpcode,user,password,empName");

		String cmpcode = data.get(0);
		String user = data.get(1);
		String pass = data.get(2);
		String empName = data.get(3);

		if (minopLoginPage.onlyNavigate("PayTime/LoginPage")) {
			logResults.createLogs("Y", "PASS", "Navigated to the Login Page");
		} else {
			logResults.createLogs("Y", "FAIL", "Navigation to Login Page failed. " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.clickOnEmplogin()) {
			logResults.createLogs("Y", "PASS", "clicked succesfully on employee ");
		} else {
			logResults.createLogs("Y", "FAIL", "Not clicked on employee " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.cmpCode(cmpcode)) {
			logResults.createLogs("Y", "PASS", "company codeEntered in Text Box: " + cmpcode);
		} else {
			logResults.createLogs("Y", "FAIL",
					"Error while entering company code: " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.enterEmpUser(user)) {
			logResults.createLogs("Y", "PASS", "User Name Entered in Text Box: " + user);
		} else {
			logResults.createLogs("Y", "FAIL", "Error while entering user name: " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.enterEmpPassword(pass)) {
			logResults.createLogs("Y", "PASS", "Password Entered in Text Box: " + pass);
		} else {
			logResults.createLogs("Y", "FAIL",
					"Error while entering user password: " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.clickEmpLogin(cmpcode, user, pass, true)) {
			logResults.createLogs("Y", "PASS", "Click on Sign In Button");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while Clicking Sign In: " + minopLoginPage.getExceptionDesc());
		}

		if (ReviewExp.GotoReviewExpReqPage()) {
			logResults.createLogs("Y", "PASS", "User is redirecting to Expense request page");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User is not redirecting to Expense request page" + minopLoginPage.getExceptionDesc());
		}

		if (ReviewExp.SearchBtn(empName)) {
			logResults.createLogs("Y", "PASS", "Click on Search In Button");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while Clicking Sign In: " + minopLoginPage.getExceptionDesc());
		}

	}

//	------------------------------------------------------------------------------------------------------------------

//	3rd level approval person

	@Test(enabled = true, priority = 45)
	public void EMS_044() {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("3rd Level person able to do approve or reject the request or not");

//		MinopEmpDashboardPage minopEmpDash = new MinopEmpDashboardPage(driver);
		MinopEMS_ReviewExpPage ReviewExp = new MinopEMS_ReviewExpPage(driver);

//
		if (ReviewExp.ActionRequest()) {
			logResults.createLogs("Y", "PASS", "User able to approve the request");
		} else {
			logResults.createLogs("Y", "FAIL", "User not able to approve the request" + ReviewExp.getExceptionDesc());
		}
	}

//	----------------------------------------------------------------------------------------

//	3rd level mail
	@Test(enabled = true, priority = 46)
	public void EMS_045() throws InterruptedException

	{
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"3rd  Level person if approved then automatically getting the mail Admin level person or not");

		Avadh mail = new Avadh(driver);
		MinopLoginTest minopLoginTest = new MinopLoginTest();
		ArrayList<String> data = initBase.loadExcelData("EMS", currTC, "Mailheading,url,Mail");

		String Mailheading = data.get(0);
		String url = data.get(1);
		String Mail = data.get(2);

		if (mail.openYopmail(url)) {
			logResults.createLogs("Y", "PASS", " Yop mail tab open ");
		} else {
			logResults.createLogs("Y", "FAIL", "Yop mail tab is not open" + mail.getExceptionDesc());
		}

		if (mail.ClickOnEnterinmail(Mail)) {
			logResults.createLogs("Y", "PASS", " Open reporting person mail ");
		} else {
			logResults.createLogs("Y", "FAIL", " reporting person mail is not open" + mail.getExceptionDesc());
		}

		if (mail.SwitchToFrame()) {
			logResults.createLogs("Y", "PASS", "Switch to iframe ");
		} else {
			logResults.createLogs("Y", "FAIL", "Not Switch to iframe " + mail.getExceptionDesc());
		}

		if (mail.validateMailBodyItems(Mailheading)) {
			logResults.createLogs("Y", "PASS", "Mail is comng propelry");
		} else {
			logResults.createLogs("Y", "FAIL", "Mail is not comng propelry" + mail.getExceptionDesc());
		}

		if (mail.SwitchToMinop()) {
			logResults.createLogs("Y", "PASS", "Tab switch to minop");
		} else {
			logResults.createLogs("Y", "FAIL", "Tab not switched" + mail.getExceptionDesc());
		}

	}

//	-------------------------------------------------------------------------------------------------------------------

//	Admin level approval person 

	@Test(enabled = true, priority = 47, dependsOnMethods = ("Logout_method"))
	public void EMS_046() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether the login 3rd level person and go to the expense review page request is displaying or not ");

//		MinopEmpDashboardPage minopEmpDash = new MinopEmpDashboardPage(driver);

		Logout_method();

		MinopLoginPage minopLoginPage = new MinopLoginPage(driver);
		MinopEmpDashboardPage minopEmpDash = new MinopEmpDashboardPage(driver);

		MinopAdminDashPage minopAdminDashPage = new MinopAdminDashPage(driver);
		MinopEMS_ExpensePaymentPage ExpPaymentPage = new MinopEMS_ExpensePaymentPage(driver);

		ArrayList<String> data = initBase.loadExcelData("EMS", currTC, "user,password,empName");

		String user = data.get(0);
		String pass = data.get(1);
		String empName = data.get(2);

		MinopLoginTest minopLoginTest = new MinopLoginTest();
		minopLoginTest.loginAdmin(user, pass, driver, logResults);

		if (ExpPaymentPage.GotoExpPaymentPage()) {
			logResults.createLogs("Y", "PASS", "User is redirecting to Expense request page");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User is not redirecting to Expense request page" + minopLoginPage.getExceptionDesc());
		}

		if (ExpPaymentPage.AdminAction(empName)) {
			logResults.createLogs("Y", "PASS", "Request is displaying");
		} else {
			logResults.createLogs("Y", "FAIL", "Request is not displaying " + minopLoginPage.getExceptionDesc());
		}

	}

//	------------------------------------------------------------------------------------------------------------------

//	3rd level approval person

	@Test(enabled = true, priority = 48)
	public void EMS_047() {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Admin able to approved or reject the request or not");

		MinopEMS_ExpensePaymentPage ExpPaymentPage = new MinopEMS_ExpensePaymentPage(driver);

//
		if (ExpPaymentPage.ApproveAdmin()) {
			logResults.createLogs("Y", "PASS", "Admin able to approve the request");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Admin not able to approve the request" + ExpPaymentPage.getExceptionDesc());
		}
	}

//	----------------------------------------------------------------------------------------

	@Test(enabled = true, priority = 49)
	public void EMS_048() {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"After Approved the request then status is is displaying properly or not [Settled or Rejected]");

//		MinopEmpDashboardPage minopEmpDash = new MinopEmpDashboardPage(driver);
		MinopEMS_ExpensePaymentPage ExpPaymentPage = new MinopEMS_ExpensePaymentPage(driver);

		ArrayList<String> data = initBase.loadExcelData("EMS", currTC, "empName");

		String empName = data.get(0);

//
		if (ExpPaymentPage.VerifyStatus(empName)) {
			logResults.createLogs("Y", "PASS", "Admin able to approve the request");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Admin not able to approve the request" + ExpPaymentPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

//	Verifying status of user
	@Test(enabled = true, priority = 50, dependsOnMethods = { "Logout_method", "EMP_Login" })
	public void EMS_049() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether, After Admin Approved or reject the request then user side change the status or not");

		Logout_method();
		EMP_Login();

		MinopEMS_ExpenseReqPage ExpenseReq = new MinopEMS_ExpenseReqPage(driver);

		if (ExpenseReq.GotoExpReqPage()) {
			logResults.createLogs("Y", "PASS", "User is redirect to the expense request page");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User is not redirect to the expense request page" + ExpenseReq.getExceptionDesc());
		}

		if (ExpenseReq.VerifyingStatus()) {
			logResults.createLogs("Y", "PASS", "User request status is displaying Approved");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User request status is not displaying Approved" + ExpenseReq.getExceptionDesc());
		}
	}

//	-----------------------------------------------------------------------------------------------------------

//	User Updated mail
	@Test(enabled = true, priority = 51)
	public void EMS_050() throws InterruptedException

	{
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether the after Admin approved or reject the request then user getting the email or not");

		Avadh mail = new Avadh(driver);
//		YopmailPage yopMailPage = new YopmailPage(driver);
		MinopLoginTest minopLoginTest = new MinopLoginTest();
		ArrayList<String> data = initBase.loadExcelData("EMS", currTC, "Mailheading,url,Mail");

		String Mailheading = data.get(0);
		String url = data.get(1);
		String Mail = data.get(2);

		if (mail.openYopmail(url)) {
			logResults.createLogs("Y", "PASS", " Yop mail tab open ");
		} else {
			logResults.createLogs("Y", "FAIL", "Yop mail tab is not open" + mail.getExceptionDesc());
		}

		if (mail.ClickOnEnterinmail(Mail)) {
			logResults.createLogs("Y", "PASS", " Open reporting person mail ");
		} else {
			logResults.createLogs("Y", "FAIL", " reporting person mail is not open" + mail.getExceptionDesc());
		}

		if (mail.SwitchToFrame()) {
			logResults.createLogs("Y", "PASS", "Switch to iframe ");
		} else {
			logResults.createLogs("Y", "FAIL", "Not Switch to iframe " + mail.getExceptionDesc());
		}

		if (mail.validateMailBodyItems(Mailheading)) {
			logResults.createLogs("Y", "PASS", "Mail is comng propelry");
		} else {
			logResults.createLogs("Y", "FAIL", "Mail is not comng propelry" + mail.getExceptionDesc());
		}

		if (mail.SwitchToMinop()) {
			logResults.createLogs("Y", "PASS", "Tab switch to minop");
		} else {
			logResults.createLogs("Y", "FAIL", "Tab not switched" + mail.getExceptionDesc());
		}

	}

//	-------------------------------------------------------------------------------------------------------------------

//	------------------------------------------------------------------------------------------------------------------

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
