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
import minoppage.MinopAdminDashPage;
import minoppage.MinopEmpDashboardPage;
import minoppage.MinopLoginPage;

public class MinopEmpDashTest {

	WebDriver driver;
	LoadDriver loadDriver = new LoadDriver();
	LogResults logResults = new LogResults();

	MinopLoginPage minopLoginPage = new MinopLoginPage(driver);
	MinopAdminDashPage minopHomeChromePage = new MinopAdminDashPage(driver);
	MinopEmpDashboardPage minopEmpDash = new MinopEmpDashboardPage(driver);

	@Parameters({ "device", "hubnodeip" })
	@BeforeMethod(alwaysRun = true)
	public void launchDriver(int device, @Optional String hubnodeip) { // String param1
//		initBase.browser = "chrome";
//		driver = loadDriver.getDriver(device, hubnodeip);
//
//		minopEmpDash = new MinopEmpDashboardPage(driver);
//
//		logResults.setDriver(driver);
//		logResults.setScenarioName("");
		
		
		// 🔥 FAIL FAST
//	    if (driver == null) {
//	        throw new RuntimeException("WebDriver initialization failed");
//	    }

	    minopLoginPage       = new MinopLoginPage(driver);
	    minopHomeChromePage  = new MinopAdminDashPage(driver);
	    minopEmpDash         = new MinopEmpDashboardPage(driver);

	    logResults.setDriver(driver);
	    logResults.setScenarioName("");
	}

	@Parameters({ "device", "hubnodeip" })
	@BeforeClass
	void runOnce(int device, @Optional String hubnodeip) throws InterruptedException {

		logResults.createReport(device);
		logResults.setTestMethodErrorCount(0);

	}

//	------------------------------------------------------------------
	@Test(enabled = true, priority = 1)
	public void M_3392_Webpunch_Visibility_01() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Check whether the company admin as a employee in employee"
				+ " dashboard able to see the web punch button or not. ");

		ArrayList<String> data = initBase.loadExcelData("EmpDashbordPunchbtn", currTC, "cmpcode,user,password");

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

		if (minopEmpDash.Verifyadmin()) {
			logResults.createLogs("Y", "PASS", "Admin Dashboard displayed successfully");
		} else {
			logResults.createLogs("Y", "FAIL", "Admin Dashboard is not displayed: " + minopEmpDash.getExceptionDesc());
		}

		if (minopEmpDash.Dashbordbtn()) {
			logResults.createLogs("Y", "PASS", "Click on Dashbord");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while Clicking on Dashbord" + minopEmpDash.getExceptionDesc());
		}

		Thread.sleep(1500);
		if (minopEmpDash.EmpDashbordbtn()) {
			logResults.createLogs("Y", "PASS", "Click on EmpDashboard");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Error while clicking on Employee dashboard" + minopEmpDash.getExceptionDesc());
		}

		Thread.sleep(1500);
		if (minopEmpDash.Filterbtn()) {
			logResults.createLogs("Y", "PASS", "Click on filterbtn");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while clicking on filterbtn" + minopEmpDash.getExceptionDesc());
		}

		if (minopEmpDash.SearchTypebtn()) {
			logResults.createLogs("Y", "PASS", "Click on searchtype btn");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while click on searchtype btn" + minopEmpDash.getExceptionDesc());
		}

		if (minopEmpDash.Selectecode()) {
			logResults.createLogs("Y", "PASS", "select any one option");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Error while try to select the option " + minopEmpDash.getExceptionDesc());
		}

		if (minopEmpDash.SearchingCode(user)) {
			logResults.createLogs("Y", "PASS", "search the code");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while seaching the word " + minopEmpDash.getExceptionDesc());
		}

		if (minopEmpDash.Punchbtn()) {
			logResults.createLogs("Y", "PASS", "click on close button Then Punch button is displaying");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while clicking on closebtn & Punch Button is ot displaying "
					+ minopEmpDash.getExceptionDesc());
		}

	}

	@Test(enabled = true, priority = 2)
	public void M_3392_Webpunch_Visibility_02() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		logResults.setScenarioName(
				"Check whether the, As a company admin employee, able to click on web punch button or not ");

		if (minopEmpDash.clickOnPunchbtn()) {
			logResults.createLogs("Y", "PASS", "Company Admin Able to click on the Punch button");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Error while when company admin click on punch button" + minopEmpDash.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 3)
	public void M_3392_Webpunch_Visibility_03() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		logResults.setScenarioName(
				"Check whether the After click on web punch  button then success pop-up message is displaying or not ");

		if (minopEmpDash.popupdisplaying()) {
			logResults.createLogs("Y", "PASS",
					"After click on web punch button successfull popup message is displaying");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while popup is not displaying afte click on webpunch button"
					+ minopEmpDash.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 4)
	public void M_3392_Webpunch_Visibility_04() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		logResults.setScenarioName(
				"Check whether, in pop-up done button is click able or not if clicked then pop-up is went or not.");

		if (minopEmpDash.ClickOnDonebtn()) {
			logResults.createLogs("Y", "PASS", "pop-up done button is clikable and after clicked popup is went");
		} else {
			logResults.createLogs("Y", "FAIL",

					"Error while clicking on the done button" + minopEmpDash.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 5)
	public void M_3396_Webpunch_Visibility_05() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopEmpDashboardPage minopEmpDash = new MinopEmpDashboardPage(driver);

		logResults.setScenarioName("Veryfiyng the Punch status is changing or not");

		ArrayList<String> data = initBase.loadExcelData("EmpDashbordPunchbtn", currTC, "user");

		String user = data.get(0);

		if (minopEmpDash.verifyingPunchbtn(user)) {
			logResults.createLogs("Y", "PASS", "After Refresh the page status is displaying properly");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while After refresh the page" + minopEmpDash.getExceptionDesc());
		}

	}

	@Test(enabled = true, priority = 6)
	public void Logout_Method() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		logResults.setScenarioName("User Able to logout the account or not");

		if (minopEmpDash.Logoutbtn()) {
			logResults.createLogs("Y", "PASS", "Account Logout successfully");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while click on logout button" + minopEmpDash.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 7)
	public void M_3397_Webpunch_Visibility_06() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check whether the Branch admin as a employee in employee dashboard able to see the web punch button or not.");

		MinopLoginPage minopLoginPage = new MinopLoginPage(driver);
		MinopEmpDashboardPage minopEmpDash = new MinopEmpDashboardPage(driver);
		MinopAdminDashPage minopAdminDashPage = new MinopAdminDashPage(driver);

		ArrayList<String> data = initBase.loadExcelData("EmpDashbordPunchbtn", currTC, "cmpcode,user,password");

		String cmpcode = data.get(0);
		String user = data.get(1);
		String pass = data.get(2);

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

		if (minopEmpDash.Verifyadmin()) {
			logResults.createLogs("Y", "PASS", "Admin Dashboard displayed successfully");
		} else {
			logResults.createLogs("Y", "FAIL", "Admin Dashboard is not displayed: " + minopEmpDash.getExceptionDesc());
		}
		// Thread.sleep(1200);

		if (minopEmpDash.Dashbordbtn()) {
			logResults.createLogs("Y", "PASS", "Click on Dashbord");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while Clicking on Dashbord" + minopEmpDash.getExceptionDesc());
		}

		Thread.sleep(1500);
		if (minopEmpDash.EmpDashbordbtn()) {
			logResults.createLogs("Y", "PASS", "Click on EmpDashboard");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Error while clicking on Employee dashboard" + minopEmpDash.getExceptionDesc());
		}

		Thread.sleep(1500);
		if (minopEmpDash.Filterbtn()) {
			logResults.createLogs("Y", "PASS", "Click on filterbtn");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while clicking on filterbtn" + minopEmpDash.getExceptionDesc());
		}

		Thread.sleep(1300);
		if (minopEmpDash.SearchTypebtn()) {
			logResults.createLogs("Y", "PASS", "Click on searchtype btn");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while click on searchtype btn" + minopEmpDash.getExceptionDesc());
		}

		if (minopEmpDash.Selectecode()) {
			logResults.createLogs("Y", "PASS", "select any one option");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Error while try to select the option " + minopEmpDash.getExceptionDesc());
		}

		if (minopEmpDash.SearchingCode(user)) {
			logResults.createLogs("Y", "PASS", "search the code");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while seaching the word " + minopEmpDash.getExceptionDesc());
		}

		if (minopEmpDash.Punchbtn()) {
			logResults.createLogs("Y", "PASS", "click on close button Then Punch button is displaying");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while clicking on closebtn & Punch Button is ot displaying "
					+ minopEmpDash.getExceptionDesc());
		}

	}

	@Test(enabled = true, priority = 8)
	public void M_3398_Webpunch_Visibility_07() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		logResults.setScenarioName(
				"Check whether the, As a Branch admin employee, able to click on web punch button or not ");

		if (minopEmpDash.clickOnPunchbtn()) {
			logResults.createLogs("Y", "PASS", "Branch Admin Able to click on the Punch button");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Error while when Branch admin click on punch button" + minopEmpDash.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 9)
	public void M_3399_Webpunch_Visibility_08() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		logResults.setScenarioName(
				"Check whether the After click on web punch  button then success pop-up message is displaying or not ");

		if (minopEmpDash.popupdisplaying()) {
			logResults.createLogs("Y", "PASS",
					"After click on web punch button successfull popup message is displaying");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while popup is not displaying afte click on webpunch button"
					+ minopEmpDash.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 10)
	public void M_3400_Webpunch_Visibility_09() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		logResults.setScenarioName(
				"Check whether, in pop-up done button is click able or not if clicked then pop-up is went or not.");

		if (minopEmpDash.ClickOnDonebtn()) {
			logResults.createLogs("Y", "PASS", "pop-up done button is clikable and after clicked popup is went");
		} else {
			logResults.createLogs("Y", "FAIL",

					"Error while clicking on the done button" + minopEmpDash.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 11)
	public void M_3401_Webpunch_Visibility_10() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		logResults.setScenarioName("Veryfiyng the Punch status is changing or not");

		ArrayList<String> data = initBase.loadExcelData("EmpDashbordPunchbtn", currTC, "user");

		String user = data.get(0);

		if (minopEmpDash.verifyingPunchbtn(user)) {
			logResults.createLogs("Y", "PASS", "After Refresh the page status is displaying properly");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while After refresh the page" + minopEmpDash.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 12)
	public void Logout_Method1() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		logResults.setScenarioName("User Able to logout the account or not");

		if (minopEmpDash.Logoutbtn()) {
			logResults.createLogs("Y", "PASS", "Account Logout successfully");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while click on logout button" + minopEmpDash.getExceptionDesc());
		}
	}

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
