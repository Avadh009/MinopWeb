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
import minoppage.MinopLoginPage;

public class MinopDeptMsTest {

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
		MinopDeptMsPage DeptMsPage = new MinopDeptMsPage(driver);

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
	MinopDeptMsPage DeptMsPage = new MinopDeptMsPage(driver);

	@Test(enabled = true, priority = 0)
	public void deleteEmployeeDataHardCoded() throws InterruptedException

	{
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();

		logResults.createExtentReport(currTC);
		logResults.setScenarioName(" Scenario: Delete Existing Data [Department]");

		if (DeptMsPage.DeleteExixstingDAta()) {
			logResults.createLogs("Y", "PASS", " Delete existing data ");
		} else {
			logResults.createLogs("Y", "FAIL", "Not Delete existing data" + DeptMsPage.getExceptionDesc());
		}
	}

//	-----------------------------------------------------------------------------------------

	@Test(enabled = true, priority = 1)
	public void Login() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Login As a super admin ");

		MinopAdminDashPage minopAdminDashPage = new MinopAdminDashPage(driver);

		ArrayList<String> data = initBase.loadExcelData("Department", currTC, "user,password");

		String user = data.get(0);
		String pass = data.get(1);

		MinopLoginTest minopLoginTest = new MinopLoginTest();
		minopLoginTest.loginAdmin(user, pass, driver, logResults);

	}

//	---------------------------------------------------------------------

	@Test(enabled = true, priority = 2)
	public void Dept_01() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Check whether the user will redirect to the department page or not");

		MinopDeptMsPage DeptMsPage = new MinopDeptMsPage(driver);

		if (DeptMsPage.GotoDepartmentPage()) {
			logResults.createLogs("Y", "PASS", "User is redirct to the department master");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User is not redirct to the department master" + DeptMsPage.getExceptionDesc());
		}
	}

//	-----------------------------------------------------------------------
	@Test(enabled = true, priority = 3)
	public void Dept_02() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Check whether user able to click on add department button or not");

		MinopDeptMsPage DeptMsPage = new MinopDeptMsPage(driver);

		if (DeptMsPage.AddDeptBtn()) {
			logResults.createLogs("Y", "PASS", "User able to click on Add department btn");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User is not able to click on department btn" + DeptMsPage.getExceptionDesc());
		}
	}

//	----------------------------------------------------------------------

	@Test(enabled = true, priority = 4)
	public void Dept_03() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether after click on add department button then Department details panel will displaying or not");

		MinopDeptMsPage DeptMsPage = new MinopDeptMsPage(driver);

		if (DeptMsPage.DeptBtn()) {
			logResults.createLogs("Y", "PASS",
					"Department add button is clicked and department details panle is displayed");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Department add button is not clickable" + DeptMsPage.getExceptionDesc());
		}
	}

//	-------------------------------------------------------------------------------

	@Test(enabled = true, priority = 5)
	public void Dept_04() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether if user click on save button without entering any field then validation message is displaying or not");

		MinopDeptMsPage DeptMsPage = new MinopDeptMsPage(driver);

		if (DeptMsPage.ValidationMsg()) {
			logResults.createLogs("Y", "PASS", "Validation message is displaying");
		} else {
			logResults.createLogs("Y", "FAIL", "Validation message is not displaying" + DeptMsPage.getExceptionDesc());
		}
	}

//	-----------------------------------------------------------------------------------

	@Test(enabled = true, priority = 6)
	public void Dept_05() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Check whether the user able to fill-up the all those field or not");

		MinopDeptMsPage DeptMsPage = new MinopDeptMsPage(driver);

		ArrayList<String> data = initBase.loadExcelData("Department", currTC, "deptName");

		String deptName = data.get(0);

		if (DeptMsPage.AddDeptDetails(deptName)) {
			logResults.createLogs("Y", "PASS", "User able to entring the department");
		} else {
			logResults.createLogs("Y", "FAIL",
					"user not able to fillup the department field" + DeptMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 7)
	public void Dept_06() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether after completed all those field then user able save the details or not");

		MinopDeptMsPage DeptMsPage = new MinopDeptMsPage(driver);

		if (DeptMsPage.SaveBtn()) {
			logResults.createLogs("Y", "PASS", "Save button iss clickable");
		} else {
			logResults.createLogs("Y", "FAIL", "Save button is not clickable" + DeptMsPage.getExceptionDesc());
		}
	}

//	------------------------------------------------------------------------------------

	@Test(enabled = true, priority = 8)
	public void Dept_07() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Check whether the created department is displaying in the grid or not");

		MinopDeptMsPage DeptMsPage = new MinopDeptMsPage(driver);

		ArrayList<String> data = initBase.loadExcelData("Department", currTC, "deptName");

		String deptName = data.get(0);

		if (DeptMsPage.VerifyingDept(deptName)) {
			logResults.createLogs("Y", "PASS", "created department is displaying in the grid");
		} else {
			logResults.createLogs("Y", "FAIL",
					"created department is not displaying in the grid" + DeptMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 9)
	public void Dept_08() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Check whether the user able to edit the Department or not ");

		MinopDeptMsPage DeptMsPage = new MinopDeptMsPage(driver);

		if (DeptMsPage.EditDept()) {
			logResults.createLogs("Y", "PASS", "User able to edit the department");
		} else {
			logResults.createLogs("Y", "FAIL", "User not able to edit the department" + DeptMsPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 10)
	public void Dept_09() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether the after edit the department then in grid is displaying properly or not");

		MinopDeptMsPage DeptMsPage = new MinopDeptMsPage(driver);

		ArrayList<String> data = initBase.loadExcelData("Department", currTC, "deptName");

		String deptName = data.get(0);

		if (DeptMsPage.VerifyingDept(deptName)) {
			logResults.createLogs("Y", "PASS", "After edit the department in grid is displaying properly");
		} else {
			logResults.createLogs("Y", "FAIL", "Department is not displaying proeprly" + DeptMsPage.getExceptionDesc());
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
