package minoptest;

import java.util.ArrayList;

import org.openqa.selenium.WebDriver;
import org.testng.SkipException;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.annotations.Optional;

import base.LoadDriver;
import base.LogResults;
import base.initBase;
import minoppage.MinopAdminDashPage;
import minoppage.MinopCompanyPage;
import minoppage.MinopLoginPage;
import utils.Utils;
/*
 * Nitesh Singh
 * 
 * */

public class MinopCompanyTest {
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
	MinopCompanyPage minopCompanyPage = new MinopCompanyPage(driver);

	@Test(enabled = true, priority = 0)
	public void deleteEmployeeDataHardCoded() throws InterruptedException

	{
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();

		logResults.createExtentReport(currTC);
		logResults.setScenarioName(" Scenario: Delete Existing Data [Company]");

		if (minopCompanyPage.DeleteExixstingDAta()) {
			logResults.createLogs("Y", "PASS", " Delete existing data ");
		} else {
			logResults.createLogs("Y", "FAIL", "Not Delete existing data" + minopCompanyPage.getExceptionDesc());
		}
	}

//	-----------------------------------------------------------------------------------------------------------

	// TC_01
	@Test(enabled = true, priority = 1)
	public void Paytime_Company_01() throws InterruptedException {

		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Check that Company page opens when click on Company link in the Menu");

		ArrayList<String> data = initBase.loadExcelData("company", currTC, "user,password");

		String user = data.get(0);
		String pass = data.get(1);

		MinopLoginTest minopLoginTest = new MinopLoginTest();

		minopLoginTest.loginAdmin(user, pass, driver, logResults);
		MinopCompanyPage minopCompanyPage = new MinopCompanyPage(driver);

		if (minopCompanyPage.navigateOnCompany()) {
			logResults.createLogs("Y", "PASS", "Successfully Company page opened ");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Error while opening company page" + minopCompanyPage.getExceptionDesc());
		}

		if (minopCompanyPage.verifyCompanyPageTitle()) {
			logResults.createLogs("Y", "PASS", "Company page display successfully ");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Company Not display successfully " + minopCompanyPage.getExceptionDesc());
		}

	}

	// TC_02
	@Test(enabled = true, priority = 2)
	@Parameters({ "device", "hubnodeip" })
	public void Paytime_Company_02() throws InterruptedException {

		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check that Add Window opens when click on Add Company button and data added successfully after filled the valid detail");

		if (initBase.stopNewData) {
			String result = Utils.propsReadWrite("data/addmaster.properties", "get", "cmpName", "");
			if (result.equalsIgnoreCase("pass")) {
				logResults.createLogs("Y", "INFO", "Skip Adding New Data. Continue with Old Test Data.");
				return;
			}
		}
		ArrayList<String> data = initBase.loadExcelData("company", currTC, "cmpName,email,website,mobno,address");

		String cmpName = data.get(0);
		String email = data.get(1);
		String website = data.get(2);
		String mobno = data.get(3);
		String address = data.get(4);

		MinopCompanyPage minopCompanyPage = new MinopCompanyPage(driver);

		if (minopCompanyPage.clickOnAddCmp()) {
			logResults.createLogs("Y", "PASS", "Clicked succesfully add company button ");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Not clicked on add company button " + minopCompanyPage.getExceptionDesc());
		}
		if (minopCompanyPage.verifyAddCmpPage()) {
			logResults.createLogs("Y", "PASS", "Add company window open successfully ");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Error while opening add company window " + minopCompanyPage.getExceptionDesc());
		}

		if (minopCompanyPage.addCmpDetails(cmpName, email, website, mobno, address)) {
			logResults.createLogs("Y", "PASS", "Details added successfully ");
		} else {
			logResults.createLogs("Y", "FAIL", "Details not added " + minopCompanyPage.getExceptionDesc());
		}
		// Verify by searching the added new company.
		if (minopCompanyPage.verifyAddCmp(cmpName)) {
			logResults.createLogs("Y", "PASS", "Company name is visible in grid ");
			if (initBase.stopNewData) {
				System.out.println(Utils.propsReadWrite("data/addmaster.properties", "set", "cmpmst", "pass"));
			}
		} else {
			logResults.createLogs("Y", "FAIL",
					"Company name is not visible in grid " + minopCompanyPage.getExceptionDesc());
		}
	}

	// TC_03
	@Test(enabled = true, priority = 3)
	public void Paytime_Company_03() throws Throwable {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check that validation message display if mandatory fields are kept blank in Add Company Window");

		ArrayList<String> data = initBase.loadExcelData("company", currTC, "cmpName,email,website,mobno,address");

		String email = data.get(1);
		String website = data.get(2);
		String mobno = data.get(3);
		String address = data.get(4);

		MinopCompanyPage minopCompanyPage = new MinopCompanyPage(driver);

		if (minopCompanyPage.clickOnAddCmp()) {
			logResults.createLogs("Y", "PASS", "Clicked succesfully add company button ");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Not clicked on add company button " + minopCompanyPage.getExceptionDesc());
		}
		if (minopCompanyPage.verifyAddCmpPage()) {
			logResults.createLogs("Y", "PASS", "Add company window open successfully ");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Error while opening add company window " + minopCompanyPage.getExceptionDesc());
		}

		if (minopCompanyPage.keepMandatoryFieldBlankInAddCompany(website, mobno, address)) {
			logResults.createLogs("Y", "PASS",
					"After keep mandatory field blank then Validation display successfully ");
		} else {
			logResults.createLogs("Y", "FAIL",
					"After keep mandatory field blank then Validation not display successfully"
							+ minopCompanyPage.getExceptionDesc());
		}

	}

	// TC_04
	@Test(enabled = true, priority = 4)
	public void Paytime_Company_04() throws Throwable {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check that when click on Edit button of any record then Edit window display with data and"
						+ " edited record should updated successfully");

		if (initBase.stopNewData) {
			String result = Utils.propsReadWrite("data/addmaster.properties", "get", "cmpName", "");
			if (result.equalsIgnoreCase("pass")) {
				logResults.createLogs("Y", "INFO", "Skip Adding New Data. Continue with Old Test Data.");
				return;
			}
		}
		ArrayList<String> data = initBase.loadExcelData("company", currTC, "cmpName");

		String cmpName = data.get(0);
		MinopCompanyPage minopCompanyPage = new MinopCompanyPage(driver);

		if (minopCompanyPage.editCompanyDetail(cmpName)) {
			logResults.createLogs("Y", "PASS", " Company details edited successfully");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Error while editing the Company details" + minopCompanyPage.getExceptionDesc());
		}

		if (minopCompanyPage.verifyEditCmpDetails(cmpName)) {
			logResults.createLogs("Y", "PASS", " Updated record is displaying in grid");
			if (initBase.stopNewData) {
				System.out.println(Utils.propsReadWrite("data/addmaster.properties", "set", "cmpmst", "pass"));
			}
		} else {
			logResults.createLogs("Y", "FAIL", "Error while editing the Company details and record is not updated "
					+ minopCompanyPage.getExceptionDesc());
		}

	}

	// TC_05
	@Test(enabled = true, priority = 5)
	public void Paytime_Company_05() throws Throwable {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Check that validation message display when invalid email address is entered");

		if (initBase.stopNewData) {
			String result = Utils.propsReadWrite("data/addmaster.properties", "get", "cmpName", "");
			if (result.equalsIgnoreCase("pass")) {
				logResults.createLogs("Y", "INFO", "Skip Adding New Data. Continue with Old Test Data.");
				return;
			}
		}
		ArrayList<String> data = initBase.loadExcelData("company", currTC, "cmpName,email,message,classerror");

		String cmpName = data.get(0);
		String email = data.get(1);
		String message = data.get(2);
		String classerror = data.get(3);

		MinopCompanyPage minopCompanyPage = new MinopCompanyPage(driver);

		if (minopCompanyPage.clickOnAddCmp()) {
			logResults.createLogs("Y", "PASS", "Clicked succesfully add company button ");
		} else {
			logResults.createLogs("Y", "Info",
					"Not clicked on add company button " + minopCompanyPage.getExceptionDesc());
		}
		if (minopCompanyPage.verifyAddCmpPage()) {
			logResults.createLogs("Y", "PASS", "Add company window open successfully ");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Error while opening add company window " + minopCompanyPage.getExceptionDesc());
		}
		if (minopCompanyPage.enterInvalidEmail(cmpName, email)) {
			logResults.createLogs("Y", "PASS", "Entered successfully invalid email");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Error while entering invalid email" + minopCompanyPage.getExceptionDesc());
		}
		if (minopCompanyPage.verifyInvalidEmail(message, classerror)) {
			logResults.createLogs("Y", "PASS",
					"After entering the invalid email successfully validation message is display");
		} else {
			logResults.createLogs("Y", "FAIL",
					"After entering the invalid email successfully validation message is not display"
							+ minopCompanyPage.getExceptionDesc());
		}

	}

	// TC_06
	@Test(enabled = true, priority = 6)
	public void Paytime_Company_06() throws Throwable {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Check that validation message display invalid URL is entered");

		if (initBase.stopNewData) {
			String result = Utils.propsReadWrite("data/addmaster.properties", "get", "cmpName", "");
			if (result.equalsIgnoreCase("pass")) {
				logResults.createLogs("Y", "INFO", "Skip Adding New Data. Continue with Old Test Data.");
				return;
			}
		}
		ArrayList<String> data = initBase.loadExcelData("company", currTC, "cmpName,email,website,message,classerror");

		String cmpName = data.get(0);
		String email = data.get(1);
		String website = data.get(2);
		String message = data.get(3);
		String classerror = data.get(4);

		MinopCompanyPage minopCompanyPage = new MinopCompanyPage(driver);

		if (minopCompanyPage.enterInvalidWebsite(cmpName, email, website)) {
			logResults.createLogs("Y", "PASS", "Entered successfully inavalid company wesite");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Error while entering invalid company website " + minopCompanyPage.getExceptionDesc());
		}
		if (minopCompanyPage.verifyInvalidwebsite(message, classerror)) {
			logResults.createLogs("Y", "PASS",
					"After entering the invalid company website successfully validation message is display");
		} else {
			logResults.createLogs("Y", "FAIL", "After entering the invalid website validation message is not display"
					+ minopCompanyPage.getExceptionDesc());
		}

	}

	// TC_07
	@Test(enabled = true, priority = 7)
	public void Paytime_Company_07() throws Throwable {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Check that validation message display when mobile number entered is less than 10 numbers");

		if (initBase.stopNewData) {
			String result = Utils.propsReadWrite("data/addmaster.properties", "get", "cmpName", "");
			if (result.equalsIgnoreCase("pass")) {
				logResults.createLogs("Y", "INFO", "Skip Adding New Data. Continue with Old Test Data.");
				return;
			}
		}
		ArrayList<String> data = initBase.loadExcelData("company", currTC, "cmpName,email,website,mobno,message");

		String cmpName = data.get(0);
		String email = data.get(1);
		String website = data.get(2);
		String mobno = data.get(3);
		String message = data.get(4);

		MinopCompanyPage minopCompanyPage = new MinopCompanyPage(driver);

		if (minopCompanyPage.enterInvalidContactNo(cmpName, email, website, mobno)) {
			logResults.createLogs("Y", "PASS", "Entered successfully less than 10 digit contact number ");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Error while entering contact number less than 10 digit " + minopCompanyPage.getExceptionDesc());
		}
		if (minopCompanyPage.verifyInvalidContactNo(message)) {
			logResults.createLogs("Y", "PASS",
					"After entering the less than 10 digit contact number successfully validation message is display");
		} else {
			logResults.createLogs("Y", "Info",
					"After entering the less than 10 digit contact number validation message is not display"
							+ minopCompanyPage.getExceptionDesc());
		}

	}

	@AfterMethod
	void Aftermethod() {
		logResults.onlyLog();
	}

	@AfterClass
	void AfterTest() {
		logResults.onlyLog();
		if (driver != null) {
//		 	driver.quit();
		}
	}

}
