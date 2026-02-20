package minoptest;

import java.util.ArrayList;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.annotations.Optional;

import base.LoadDriver;
import base.LogResults;
import base.initBase;
import minoppage.MinopAdminDashPage;
import minoppage.MinopEmpDashboardPage;
import minoppage.MinopEmpForgetPassPage;
import minoppage.MinopLoginPage;

public class MinopLoginTest {

	WebDriver driver;
	LoadDriver loadDriver = new LoadDriver();
	LogResults logResults = new LogResults();
	MinopLoginPage minopLoginePage = new MinopLoginPage(driver);
	MinopAdminDashPage minopHomeChromePage = new MinopAdminDashPage(driver);

	@Parameters({ "device", "hubnodeip" })
	@BeforeMethod
	public void launchDriver(int device, @Optional String hubnodeip) {   // String param1
		
		
		initBase.browser = "chrome";
		driver = loadDriver.getDriver(device, hubnodeip);
		
		minopLoginePage = new MinopLoginPage(driver);
		minopHomeChromePage = new MinopAdminDashPage(driver);
		
		
		logResults.setDriver(driver);
		logResults.setScenarioName("");
		
	}

	@Parameters({ "device", "hubnodeip" })
	@BeforeClass
	void runOnce(int device, @Optional String hubnodeip) {  
		logResults.createReport(device);
		logResults.setTestMethodErrorCount(0);
	}

	@Test(enabled = true, priority = 1, groups = { "Smoke" })
	public void M_689_Minop_Login_01() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check that user is able to do login for Admin Account with valid Email Address and valid password");

		ArrayList<String> data = initBase.loadExcelData("login", currTC, "user,password");

		String user = data.get(0);
		String pass = data.get(1);

		MinopLoginPage minopLoginPage = new MinopLoginPage(driver);
		MinopAdminDashPage minopHomeChromePage = new MinopAdminDashPage(driver);
		if (minopLoginPage.onlyNavigate("PayTime/LoginPage")) {
			logResults.createLogs("Y", "PASS", "Navigated to the Login Page");
		} else {
			logResults.createLogs("Y", "FAIL", "Navigation to Login Page failed. " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.clickOnAdminlogin()) {
			logResults.createLogs("Y", "PASS", "clicked succesfully on Admin ");
		} else {
			logResults.createLogs("Y", "FAIL", "Not clicked on Admin " + minopLoginPage.getExceptionDesc());
		}
		if (minopLoginPage.enterAdminUser(user)) {
			logResults.createLogs("Y", "PASS", "User Name Entered in Text Box: " + user);
		} else {
			logResults.createLogs("Y", "FAIL", "Error while entering user name: " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.enterAdminPassword(pass)) {
			logResults.createLogs("Y", "PASS", "Password Entered in Text Box: " + pass);
		} else {
			logResults.createLogs("Y", "FAIL",
					"Error while entering user password: " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.clickLoginBtn(user, pass, true)) {
			logResults.createLogs("Y", "PASS", "Click on Sign In Button");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while Clicking Sign In: " + minopLoginPage.getExceptionDesc());
		}

		if (minopHomeChromePage.verifyDashboard()) {
			logResults.createLogs("Y", "PASS", "Dashboard displayed successfully");
		} else {
			logResults.createLogs("Y", "FAIL", "Dashboard is not displayed: " + minopHomeChromePage.getExceptionDesc());
		}
	}

	public MinopLoginPage loginAdmin(String user, String pass, WebDriver driver) {
		MinopLoginPage minopLoginPage = new MinopLoginPage(driver);
		MinopAdminDashPage minopHomeChromePage = new MinopAdminDashPage(driver);

		if (minopLoginPage.onlyNavigate("PayTime/LoginPage")) {
			logResults.createLogs("Y", "PASS", "Navigated to the Login Page");
		} else {
			logResults.createLogs("Y", "FAIL", "Navigation to Login Page failed. " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.clickOnAdminlogin()) {
			logResults.createLogs("Y", "PASS", "clicked succesfully on Admin ");
		} else {
			logResults.createLogs("Y", "FAIL", "Not clicked on Admin " + minopLoginPage.getExceptionDesc());
		}
		if (minopLoginPage.enterAdminUser(user)) {
			logResults.createLogs("Y", "PASS", "User Name Entered in Text Box: " + user);
		} else {
			logResults.createLogs("Y", "FAIL", "Error while entering user name: " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.enterAdminPassword(pass)) {
			logResults.createLogs("Y", "PASS", "Password Entered in Text Box: " + pass);
		} else {
			logResults.createLogs("Y", "FAIL",
					"Error while entering user password: " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.clickLoginBtn(user, pass, true)) {
			logResults.createLogs("Y", "PASS", "Click on Sign In Button");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while Clicking Sign In: " + minopLoginPage.getExceptionDesc());
		}

		if (minopHomeChromePage.verifyDashboard()) {
			logResults.createLogs("Y", "PASS", "Dashboard displayed successfully");
		} else {
			logResults.createLogs("Y", "FAIL", "Dashboard is not displayed: " + minopHomeChromePage.getExceptionDesc());
		}
		return minopLoginPage;
	}

	@Test(enabled = true, priority = 2, groups = { "Smoke" })
	public void M_690_Minop_Login_02() throws Throwable {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check that user is able to do login for Admin Account with invalid Email Address and valid password");

		ArrayList<String> data = initBase.loadExcelData("login", currTC, "user,password");

		String user = data.get(0);
		String pass = data.get(1);

		MinopLoginPage minopLoginPage = new MinopLoginPage(driver);
		MinopAdminDashPage minopHomePage = new MinopAdminDashPage(driver);

		if (minopLoginPage.onlyNavigate("PayTime/LoginPage")) {
			logResults.createLogs("Y", "PASS", "Navigated to the Login Page");
		} else {
			logResults.createLogs("Y", "FAIL", "Navigation to Login Page failed. " + minopLoginPage.getExceptionDesc());
		}
		if (minopLoginPage.clickOnAdminlogin()) {
			logResults.createLogs("Y", "PASS", "clicked succesfully on Admin ");
		} else {
			logResults.createLogs("Y", "FAIL", "Not clicked on Admin " + minopLoginPage.getExceptionDesc());
		}
		if (minopLoginPage.enterAdminUser(user)) {
			logResults.createLogs("Y", "PASS", "User Name Entered in Text Box: " + user);
		} else {
			logResults.createLogs("Y", "FAIL", "Error while entering user name: " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.enterAdminPassword(pass)) {
			logResults.createLogs("Y", "PASS", "Password Entered in Text Box: " + pass);
		} else {
			logResults.createLogs("Y", "FAIL",
					"Error while entering user password: " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.clickLoginBtn(user, pass, false)) {
			logResults.createLogs("Y", "PASS", "Click on Sign In Button");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while Clicking Sign In: " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.verifyMessage()) {
			logResults.createLogs("Y", "PASS", "The message is displayed successfully");
		} else {
			logResults.createLogs("Y", "FAIL", "The message is NOT displayed : " + minopHomePage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 3, groups = { "Smoke" })
	public void M_691_Minop_Login_03() {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check that user is able to do login for Admin Account with valid Email Address and invalid password");

		ArrayList<String> data = initBase.loadExcelData("login", currTC, "user,password");

		String user = data.get(0);
		String pass = data.get(1);

		MinopLoginPage minopLoginPage = new MinopLoginPage(driver);
		MinopAdminDashPage minopHomePage = new MinopAdminDashPage(driver);

		if (minopLoginPage.onlyNavigate("PayTime/LoginPage")) {
			logResults.createLogs("Y", "PASS", "Navigated to the Login Page");
		} else {
			logResults.createLogs("Y", "FAIL", "Navigation to Login Page failed. " + minopLoginPage.getExceptionDesc());
		}
		if (minopLoginPage.clickOnAdminlogin()) {
			logResults.createLogs("Y", "PASS", "clicked succesfully on Admin ");
		} else {
			logResults.createLogs("Y", "FAIL", "Not clicked on Admin " + minopLoginPage.getExceptionDesc());
		}
		if (minopLoginPage.enterAdminUser(user)) {
			logResults.createLogs("Y", "PASS", "User Name Entered in Text Box: " + user);
		} else {
			logResults.createLogs("Y", "FAIL", "Error while entering user name: " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.enterAdminPassword(pass)) {
			logResults.createLogs("Y", "PASS", "Password Entered in Text Box: " + pass);
		} else {
			logResults.createLogs("Y", "FAIL",
					"Error while entering user password: " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.clickLoginBtn(user, pass, false)) {
			logResults.createLogs("Y", "PASS", "Click on Sign In Button");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while Clicking Sign In: " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.invalidpass()) {
			logResults.createLogs("Y", "PASS", "The validation message is displayed successfully");
		} else {
			logResults.createLogs("Y", "FAIL",
					"The validation message is NOT displayed : " + minopHomePage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 4, groups = { "Smoke" })
	public void M_692_Minop_Login_04() {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check that user is able to do login for Admin Account with blank Email Address and valid password");

		ArrayList<String> data = initBase.loadExcelData("login", currTC, "user,password,message");

		String user = data.get(0);
		String pass = data.get(1);
		String message = data.get(2);

		MinopLoginPage minopLoginPage = new MinopLoginPage(driver);
		MinopAdminDashPage minopHomePage = new MinopAdminDashPage(driver);

		if (minopLoginPage.onlyNavigate("PayTime/LoginPage")) {
			logResults.createLogs("Y", "PASS", "Navigated to the Login Page");
		} else {
			logResults.createLogs("Y", "FAIL", "Navigation to Login Page failed. " + minopLoginPage.getExceptionDesc());
		}
		if (minopLoginPage.clickOnAdminlogin()) {
			logResults.createLogs("Y", "PASS", "clicked succesfully on Admin ");
		} else {
			logResults.createLogs("Y", "FAIL", "Not clicked on Admin " + minopLoginPage.getExceptionDesc());
		}
		if (minopLoginPage.enterAdminUser(user)) {
			logResults.createLogs("Y", "PASS", "User Name Entered in Text Box: " + user);
		} else {
			logResults.createLogs("Y", "FAIL", "Error while entering user name: " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.enterAdminPassword(pass)) {
			logResults.createLogs("Y", "PASS", "Password Entered in Text Box: " + pass);
		} else {
			logResults.createLogs("Y", "FAIL",
					"Error while entering user password: " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.clickLoginBtn(user, pass, false)) {
			logResults.createLogs("Y", "PASS", "Click on Sign In Button");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while Clicking Sign In: " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.verifyEmailFieldMessage(message)) {
			logResults.createLogs("Y", "PASS", "The message is displayed successfully");
		} else {
			logResults.createLogs("Y", "FAIL", "The message is NOT displayed : " + minopHomePage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 5, groups = { "Smoke" })
	public void M_693_Minop_Login_05() {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check that user is able to do login for Admin Account with valid Email Address and blank password");

		ArrayList<String> data = initBase.loadExcelData("login", currTC, "user,password,message");

		String user = data.get(0);
		String pass = data.get(1);
		String message = data.get(2);

		MinopLoginPage minopLoginPage = new MinopLoginPage(driver);
		MinopAdminDashPage minopHomePage = new MinopAdminDashPage(driver);

		if (minopLoginPage.onlyNavigate("PayTime/LoginPage")) {
			logResults.createLogs("Y", "PASS", "Navigated to the Login Page");
		} else {
			logResults.createLogs("Y", "FAIL", "Navigation to Login Page failed. " + minopLoginPage.getExceptionDesc());
		}
		if (minopLoginPage.clickOnAdminlogin()) {
			logResults.createLogs("Y", "PASS", "clicked succesfully on Admin ");
		} else {
			logResults.createLogs("Y", "FAIL", "Not clicked on Admin " + minopLoginPage.getExceptionDesc());
		}
		if (minopLoginPage.enterAdminUser(user)) {
			logResults.createLogs("Y", "PASS", "User Name Entered in Text Box: " + user);
		} else {
			logResults.createLogs("Y", "FAIL", "Error while entering user name: " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.enterAdminPassword(pass)) {
			logResults.createLogs("Y", "PASS", "Password Entered in Text Box: " + pass);
		} else {
			logResults.createLogs("Y", "FAIL",
					"Error while entering user password: " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.clickLoginBtn(user, pass, false)) {
			logResults.createLogs("Y", "PASS", "Click on Sign In Button");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while Clicking Sign In: " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.verifypasswordFieldMessage(message)) {
			logResults.createLogs("Y", "PASS", "The message is displayed successfully");
		} else {
			logResults.createLogs("Y", "FAIL", "The message is NOT displayed : " + minopHomePage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 6, groups = { "Smoke" })
	public void M_694_Minop_Login_06() {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check that user is able to do login for Admin Account with blank Email Address and blank password");

		ArrayList<String> data = initBase.loadExcelData("login", currTC, "user,password,message");

		String user = data.get(0);
		String pass = data.get(1);
		String message = data.get(2);

		MinopLoginPage minopLoginPage = new MinopLoginPage(driver);
		MinopAdminDashPage minopHomePage = new MinopAdminDashPage(driver);

		if (minopLoginPage.onlyNavigate("PayTime/LoginPage")) {
			logResults.createLogs("Y", "PASS", "Navigated to the Login Page");
		} else {
			logResults.createLogs("Y", "FAIL", "Navigation to Login Page failed. " + minopLoginPage.getExceptionDesc());
		}
		if (minopLoginPage.clickOnAdminlogin()) {
			logResults.createLogs("Y", "PASS", "clicked succesfully on Admin ");
		} else {
			logResults.createLogs("Y", "FAIL", "Not clicked on Admin " + minopLoginPage.getExceptionDesc());
		}
		if (minopLoginPage.enterAdminUser(user)) {
			logResults.createLogs("Y", "PASS", "User Name Entered in Text Box: " + user);
		} else {
			logResults.createLogs("Y", "FAIL", "Error while entering user name: " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.enterAdminPassword(pass)) {
			logResults.createLogs("Y", "PASS", "Password Entered in Text Box: " + pass);
		} else {
			logResults.createLogs("Y", "FAIL",
					"Error while entering user password: " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.clickLoginBtn(user, pass, false)) {
			logResults.createLogs("Y", "PASS", "Click on Sign In Button");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while Clicking Sign In: " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.verifyEmailFieldMessage(message)) {
			logResults.createLogs("Y", "PASS", "The message is displayed successfully");
		} else {
			logResults.createLogs("Y", "FAIL", "The message is NOT displayed : " + minopHomePage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 7, groups = { "Smoke" })
	public void M_695_Minop_Login_07() {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check that user is able to do login for Employee Account with valid Company code,Email Address and valid password");

		ArrayList<String> data = initBase.loadExcelData("login", currTC, "cmpcode,user,password");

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
		if (minopEmpDash.verifyEmpDashboard()) {
			logResults.createLogs("Y", "PASS", "Employee Dashboard displayed successfully");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Employee Dashboard is not displayed: " + minopHomeChromePage.getExceptionDesc());
		}

	}

	@Test(enabled = true, priority = 8, groups = { "Smoke" })
	public void M_696_Minop_Login_08() {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check that user is able to do login for Employee Account with invalid Email Address and valid password and Company code");

		ArrayList<String> data = initBase.loadExcelData("login", currTC, "cmpcode,user,password");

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

		if (minopLoginPage.clickEmpLogin(cmpcode, user, pass, false)) {
			logResults.createLogs("Y", "PASS", "Click on Sign In Button");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while Clicking Sign In: " + minopLoginPage.getExceptionDesc());
		}
		if (minopLoginPage.verifyEmpUserMsg()) {
			logResults.createLogs("Y", "PASS", "validation message displayed successfully");
		} else {
			logResults.createLogs("Y", "FAIL",
					"validation message is not displayed: " + minopHomeChromePage.getExceptionDesc());
		}

	}

	@Test(enabled = true, priority = 9, groups = { "Smoke" })
	public void M_697_Minop_Login_09() {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check that user is able to do login for Employee Account with valid Company Code,Email Address and invalid password");

		ArrayList<String> data = initBase.loadExcelData("login", currTC, "cmpcode,user,password");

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
		if (minopLoginPage.clickEmpLogin(cmpcode, user, pass, false)) {
			logResults.createLogs("Y", "PASS", "Click on Sign In Button");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while Clicking Sign In: " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.verifyEmpPasswordMsg()) {
			logResults.createLogs("Y", "PASS", "validation message displayed successfully");
		} else {
			logResults.createLogs("Y", "FAIL",
					"validation message is not displayed: " + minopHomeChromePage.getExceptionDesc());
		}

	}

	@Test(enabled = true, priority = 10, groups = { "Smoke" })
	public void M_698_Minop_Login_10() {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check that user is able to do login for Employee Account with blank Email Address and valid password,Company Code");

		ArrayList<String> data = initBase.loadExcelData("login", currTC, "cmpcode,user,password,message");

		String cmpcode = data.get(0);
		String user = data.get(1);
		String pass = data.get(2);
		String message = data.get(3);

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

		if (minopLoginPage.clickEmpLogin(cmpcode, user, pass, false)) {
			logResults.createLogs("Y", "PASS", "Click on Sign In Button");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while Clicking Sign In: " + minopLoginPage.getExceptionDesc());
		}
		if (minopLoginPage.verifyEmailFieldMessage(message)) {
			logResults.createLogs("Y", "PASS", "The message displayed successfully");
		} else {
			logResults.createLogs("Y", "FAIL",
					"The message is not displayed: " + minopHomeChromePage.getExceptionDesc());
		}

	}

	@Test(enabled = true, priority = 11, groups = { "Smoke" })
	public void M_699_Minop_Login_11() {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check that user is able to do login for Employee Account with valid Email Address,Company Code and blank password");

		ArrayList<String> data = initBase.loadExcelData("login", currTC, "cmpcode,user,password,message");

		String cmpcode = data.get(0);
		String user = data.get(1);
		String pass = data.get(2);
		String message = data.get(3);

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

		if (minopLoginPage.clickEmpLogin(cmpcode, user, pass, false)) {
			logResults.createLogs("Y", "PASS", "Click on Sign In Button");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while Clicking Sign In: " + minopLoginPage.getExceptionDesc());
		}
		if (minopLoginPage.verifypasswordFieldMessage(message)) {
			logResults.createLogs("Y", "PASS", "The message displayed successfully");
		} else {
			logResults.createLogs("Y", "FAIL",
					"The message is not displayed: " + minopHomeChromePage.getExceptionDesc());
		}

	}

	@Test(enabled = true, priority = 12, groups = { "Smoke" })
	public void M_700_Minop_Login_12() {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check that user is able to do login for Employee Account with blank Email Address and blank password and valid Company Code");

		ArrayList<String> data = initBase.loadExcelData("login", currTC, "cmpcode,user,password,message");

		String cmpcode = data.get(0);
		String user = data.get(1);
		String pass = data.get(2);
		String message = data.get(3);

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

		if (minopLoginPage.clickEmpLogin(cmpcode, user, pass, false)) {
			logResults.createLogs("Y", "PASS", "Click on Sign In Button");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while Clicking Sign In: " + minopLoginPage.getExceptionDesc());
		}
		if (minopLoginPage.verifyEmailFieldMessage(message)) {
			logResults.createLogs("Y", "PASS", "The message displayed successfully");
		} else {
			logResults.createLogs("Y", "FAIL",
					"The message is not displayed: " + minopHomeChromePage.getExceptionDesc());
		}

	}

	@Test(enabled = true, priority = 13, groups = { "Smoke" })
	public void M_701_Minop_Login_13() {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check that user is able to do login for Employee Account with blank Company Code valid Email Address and valid password");

		ArrayList<String> data = initBase.loadExcelData("login", currTC, "cmpcode,user,password,message");

		String cmpcode = data.get(0);
		String user = data.get(1);
		String pass = data.get(2);
		String message = data.get(3);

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

		if (minopLoginPage.clickEmpLogin(cmpcode, user, pass, false)) {
			logResults.createLogs("Y", "PASS", "Click on Sign In Button");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while Clicking Sign In: " + minopLoginPage.getExceptionDesc());
		}
		if (minopLoginPage.verifyCmpCodeFieldMessage(message)) {
			logResults.createLogs("Y", "PASS", "The message displayed successfully");
		} else {
			logResults.createLogs("Y", "FAIL",
					"The message is not displayed: " + minopHomeChromePage.getExceptionDesc());
		}

	}

	@Test(enabled = true, priority = 14, groups = { "Smoke" })
	public void M_702_Minop_Login_14() {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check that user is able to do login for Employee Account with Invalid Company Code valid Email Address and valid password");

		ArrayList<String> data = initBase.loadExcelData("login", currTC, "cmpcode,user,password");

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

		if (minopLoginPage.clickEmpLogin(cmpcode, user, pass, false)) {
			logResults.createLogs("Y", "PASS", "Click on Sign In Button");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while Clicking Sign In: " + minopLoginPage.getExceptionDesc());
		}
		if (minopLoginPage.verifyInvalidCmpCodeMsg()) {
			logResults.createLogs("Y", "PASS", "The message is displayed successfully");
		} else {
			logResults.createLogs("Y", "FAIL", "The message is NOT displayed : " + minopLoginPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 15, groups = { "Smoke" })
	public void M_704_Minop_Login_15() {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check that If remember me checkbox is checked while login, browser should remember user credentials. Website homepage should load directly for next time. ");

		ArrayList<String> data = initBase.loadExcelData("login", currTC, "cmpcode,user,password");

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

		if (minopLoginPage.rememberMecheckbox()) {
			logResults.createLogs("Y", "PASS", "successfully remember me checkbox is checked");
		} else {
			logResults.createLogs("Y", "FAIL",
					"remember me checkbox is not checked : " + minopLoginPage.getExceptionDesc());
		}
		if (minopLoginPage.clickEmpLogin(cmpcode, user, pass, true)) {
			logResults.createLogs("Y", "PASS", "Click on Sign In Button");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while Clicking Sign In: " + minopLoginPage.getExceptionDesc());
		}
		if (minopEmpDash.verifyEmpDashboard()) {
			logResults.createLogs("Y", "PASS", "Employee Dashboard displayed successfully");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Employee Dashboard is not displayed: " + minopHomeChromePage.getExceptionDesc());
		}

	}

	@Test(enabled = true, priority = 16, groups = { "Smoke" })
	public void M_707_Minop_Login_16() {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check that when click on Forget Password link it is redirected to the Forget Password page ");

		ArrayList<String> data = initBase.loadExcelData("login", currTC, "cmpcode,user");

		String cmpcode = data.get(0);
		String user = data.get(1);
		// String pass = data.get(2);

		MinopLoginPage minopLoginPage = new MinopLoginPage(driver);
		MinopEmpForgetPassPage empForgetPasspage = new MinopEmpForgetPassPage(driver);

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

		if (empForgetPasspage.clickAndVerifyForgetPasswordPage()) {
			logResults.createLogs("Y", "PASS", "Forget Password page display successfully ");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Error while clicking forgetpassword link: " + minopLoginPage.getExceptionDesc());
		}
		if (empForgetPasspage.sendOtpInEmail("QAME66C", "anshuma.dani@yopmail.com")) {
			logResults.createLogs("Y", "PASS", "OTP sent successfully ");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while sending OTP " + minopLoginPage.getExceptionDesc());
		}

		if (empForgetPasspage.verifyEmpOtpForgetPassPage()) {
			logResults.createLogs("Y", "PASS", "Enter OTP page display successfully ");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Error while displaying Enter OTP page" + minopLoginPage.getExceptionDesc());
		}
	}

	// This is a public method for login to Admin, similarly use for Employee
	public MinopAdminDashPage loginAdmin(String user, String pass, WebDriver driver, LogResults logResults) {
		MinopLoginPage minopLoginPage = new MinopLoginPage(driver);
		MinopAdminDashPage minopAdminDashPage = new MinopAdminDashPage(driver);

		if (minopLoginPage.onlyNavigate("PayTime/LoginPage")) {
			logResults.createLogs("Y", "PASS", "Navigated to the Login Page");
		} else {
			logResults.createLogs("Y", "FAIL", "Navigation to Login Page failed. " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.clickOnAdminlogin()) {
			logResults.createLogs("Y", "PASS", "clicked succesfully on Admin ");
		} else {
			logResults.createLogs("Y", "FAIL", "Not clicked on Admin " + minopLoginPage.getExceptionDesc());
		}
		if (minopLoginPage.enterAdminUser(user)) {
			logResults.createLogs("Y", "PASS", "User Name Entered in Text Box: " + user);
		} else {
			logResults.createLogs("Y", "FAIL", "Error while entering user name: " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.enterAdminPassword(pass)) {
			logResults.createLogs("Y", "PASS", "Password Entered in Text Box: " + pass);
		} else {
			logResults.createLogs("Y", "FAIL",
					"Error while entering user password: " + minopLoginPage.getExceptionDesc());
		}

		if (minopLoginPage.clickLoginBtn(user, pass, true)) {
			logResults.createLogs("Y", "PASS", "Click on Sign In Button");
		} else {
			logResults.createLogs("Y", "FAIL", "Error while Clicking Sign In: " + minopLoginPage.getExceptionDesc());
		}

		if (minopAdminDashPage.verifyDashboard()) {
			logResults.createLogs("Y", "PASS", "Admin Dashboard displayed successfully");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Admin Dashboard is not displayed: " + minopAdminDashPage.getExceptionDesc());
		}
		return minopAdminDashPage;
	}

	// This is for employee login
	// This is for employee login
	public MinopEmpDashboardPage loginEmp(String cmpcode, String user, String pass, WebDriver driver,
			LogResults logResults) {
		MinopLoginPage minopLoginPage = new MinopLoginPage(driver);
		MinopEmpDashboardPage minopEmpDash = new MinopEmpDashboardPage(driver);

		if (minopLoginPage.onlyNavigate("PayTime/LoginPage#Employee_Sign_In")) {
			logResults.createLogs("Y", "PASS", "Navigated to Employee Login Page");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Error during Navigation to Employee Login Page " + minopLoginPage.getExceptionDesc());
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
		if (minopEmpDash.verifyEmpDashboard()) {
			logResults.createLogs("Y", "PASS", "Employee Dashboard displayed successfully");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Employee Dashboard is not displayed: " + minopHomeChromePage.getExceptionDesc());
		}
		return minopEmpDash;
	}

	@AfterMethod
	void Aftermethod() {
		logResults.onlyLog();
		if (driver != null) {
			driver.quit();
		}
	}

	@AfterTest
	void cleanUp() {
		if (driver != null) {
			driver.quit();
		}
	}

}
