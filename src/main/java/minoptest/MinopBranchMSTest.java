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
import minoppage.MinopCompanyPage;
import minoppage.MinopEMS_Approvalpage;
import minoppage.MinopLoginPage;

public class MinopBranchMSTest {

	WebDriver driver;
	LoadDriver loadDriver = new LoadDriver();
	LogResults logResults = new LogResults();
	MinopLoginPage minopLoginePage = new MinopLoginPage(driver);
	MinopAdminDashPage minopHomeChromePage = new MinopAdminDashPage(driver);

	@Parameters({ "device", "hubnodeip" })
	@BeforeClass
	public void launchDriver(int device, @Optional String hubnodeip) { // String param1
		initBase.browser = "chrome";
		driver = loadDriver.getDriver(device, hubnodeip);
		minopLoginePage = new MinopLoginPage(driver);
		minopHomeChromePage = new MinopAdminDashPage(driver);
		MinopBranchMsPage BranchMsPage = new MinopBranchMsPage(driver);

		logResults.setDriver(driver);
		logResults.setScenarioName("");
	}

	@Parameters({ "device", "hubnodeip" })
	@BeforeClass
	void runOnce(int device, @Optional String hubnodeip) {
		logResults.createReport(device);
		logResults.setTestMethodErrorCount(0);
	}

//	------------------------------------------------------------------------------------------------------------

//	DB Clear 
	MinopBranchMsPage BranchMsPage = new MinopBranchMsPage(driver);

	@Test(enabled = true, priority = 0)
	public void deleteEmployeeDataHardCoded() throws InterruptedException

	{
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();

		logResults.createExtentReport(currTC);
		logResults.setScenarioName(" Scenario: Delete Existing Data [Branch]");

		if (BranchMsPage.DeleteExixstingDAta()) {
			logResults.createLogs("Y", "PASS", " Delete existing data ");
		} else {
			logResults.createLogs("Y", "FAIL", "Not Delete existing data" + BranchMsPage.getExceptionDesc());
		}
	}

//	-----------------------------------------------------------------------------------------

//	-----------------------------------------------------------------------------------------------------------

	@Test(enabled = true, priority = 1)
	public void Login() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Login As a super admin ");

		MinopAdminDashPage minopAdminDashPage = new MinopAdminDashPage(driver);

		ArrayList<String> data = initBase.loadExcelData("Branch", currTC, "user,password");

		String user = data.get(0);
		String pass = data.get(1);

		MinopLoginTest minopLoginTest = new MinopLoginTest();
		minopLoginTest.loginAdmin(user, pass, driver, logResults);

	}

//	--------------------------------------------------------------------------------------------------------

	@Test(enabled = true, priority = 2)
	public void Br_01() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Check whether, User will redirect to the branch page or not");

		MinopBranchMsPage BranchMsPage = new MinopBranchMsPage(driver);

		if (BranchMsPage.GotoBranchPage()) {
			logResults.createLogs("Y", "PASS", "User is redirct to the branch master");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User is not redirct to the branch master" + BranchMsPage.getExceptionDesc());
		}
	}

//	-----------------------------------------------------------------------------------------------------------

	@Test(enabled = true, priority = 3)
	public void Br_02() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Check whether user able to click on add branch button or not");

		MinopBranchMsPage BranchMsPage = new MinopBranchMsPage(driver);

		if (BranchMsPage.AddBranchBtn()) {
			logResults.createLogs("Y", "PASS", "User able to click on Add branch btn");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User is not able to click on brnach btn" + BranchMsPage.getExceptionDesc());
		}
	}

//	-----------------------------------------------------------------------------------------------------------

	@Test(enabled = true, priority = 4)
	public void Br_03() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether after click on add branch button then branch details panel will displaying or not");

		MinopBranchMsPage BranchMsPage = new MinopBranchMsPage(driver);

		if (BranchMsPage.BranchBtn()) {
			logResults.createLogs("Y", "PASS", "Branch button is clicked and branch details panle is displayed");
		} else {
			logResults.createLogs("Y", "FAIL", "Branch button is not clickable" + BranchMsPage.getExceptionDesc());
		}
	}

//	-----------------------------------------------------------------------------------------------------------

	@Test(enabled = true, priority = 5)
	public void Br_04() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether if user click on save button without entering any field then validation message is displaying or not");

		MinopBranchMsPage BranchMsPage = new MinopBranchMsPage(driver);

		if (BranchMsPage.ValidationMsg()) {
			logResults.createLogs("Y", "PASS", "Validation message is displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Validation message is not displaying" + BranchMsPage.getExceptionDesc());
		}
	}

//	-----------------------------------------------------------------------------------------------------------

	@Test(enabled = true, priority = 6)
	public void Br_05() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether the company field is clickable or not if clicked then user able to select the company or not  ");

		MinopBranchMsPage BranchMsPage = new MinopBranchMsPage(driver);

		ArrayList<String> data = initBase.loadExcelData("Branch", currTC, "comapnyName");

		String comapnyName = data.get(0);

		if (BranchMsPage.SelectCompany(comapnyName)) {
			logResults.createLogs("Y", "PASS", "User able to select the company");
		} else {
			logResults.createLogs("Y", "FAIL",
					"user not able to fillup the company field" + BranchMsPage.getExceptionDesc());
		}
	}

//	-----------------------------------------------------------------------------------------------------------

	@Test(enabled = true, priority = 7)
	public void Br_06() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Check whether the another field user able to fill-up or not");

		MinopBranchMsPage BranchMsPage = new MinopBranchMsPage(driver);

		ArrayList<String> data = initBase.loadExcelData("Branch", currTC, "branchName,address");

		String branchName = data.get(0);
		String address = data.get(1);

		if (BranchMsPage.AnotherAllField(branchName, address)) {
			logResults.createLogs("Y", "PASS", "All field are fillup");
		} else {
			logResults.createLogs("Y", "FAIL",
					"user not able to enter all the fields" + BranchMsPage.getExceptionDesc());
		}
	}

//	------------------------------------------------------------------------------
	@Test(enabled = true, priority = 8)
	public void Br_07() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether after completed all those field after clicked the save button it will displaying branch grid or not");

		MinopBranchMsPage BranchMsPage = new MinopBranchMsPage(driver);

		if (BranchMsPage.SaveBtn()) {
			logResults.createLogs("Y", "PASS", "Save button iss clickable");
		} else {
			logResults.createLogs("Y", "FAIL", "Save button is not clickable" + BranchMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 9)
	public void Br_08() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Check whether the created branch is displaying in the grid or not");

		MinopBranchMsPage BranchMsPage = new MinopBranchMsPage(driver);

		ArrayList<String> data = initBase.loadExcelData("Branch", currTC, "branchName");

		String branchName = data.get(0);

		if (BranchMsPage.VerifyingBranch(branchName)) {
			logResults.createLogs("Y", "PASS", "created branch is displaying in the grid");
		} else {
			logResults.createLogs("Y", "FAIL",
					"created branch is not displaying in the grid" + BranchMsPage.getExceptionDesc());
		}
	}

//	------------------------------------------------------------------------------

	@Test(enabled = true, priority = 10)
	public void Br_09() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Check whether the user able to edit the branch or not ");

		MinopBranchMsPage BranchMsPage = new MinopBranchMsPage(driver);

		if (BranchMsPage.EditBranch()) {
			logResults.createLogs("Y", "PASS", "User able to edit the branch");
		} else {
			logResults.createLogs("Y", "FAIL", "User not able to edit the branch" + BranchMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 11)
	public void Br_10() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults
				.setScenarioName("Check whether the after edit the branch then in grid is displaying properly or not");

		MinopBranchMsPage BranchMsPage = new MinopBranchMsPage(driver);

		ArrayList<String> data = initBase.loadExcelData("Branch", currTC, "branchName");

		String branchName = data.get(0);

		if (BranchMsPage.VerifyingBranch(branchName)) {
			logResults.createLogs("Y", "PASS", "After edit the branch in grid is displaying properly");
		} else {
			logResults.createLogs("Y", "FAIL", "Brach is not displaying proeprly" + BranchMsPage.getExceptionDesc());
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
