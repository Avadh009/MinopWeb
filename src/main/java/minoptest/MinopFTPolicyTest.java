package minoptest;

import java.util.ArrayList;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import base.LoadDriver;
import base.LogResults;
import base.initBase;
import minoppage.MinopAdminDashPage;
import minoppage.MinopCompanyPage;
import minoppage.MinopEmpMsPage;
import minoppage.MinopFTPolicyPage;
import minoppage.MinopFTpolicyAllocationPage;
import minoppage.MinopLoginPage;

public class MinopFTPolicyTest {

	WebDriver driver;
	LoadDriver loadDriver = new LoadDriver();
	LogResults logResults = new LogResults();
	MinopLoginPage minopLoginePage = new MinopLoginPage(driver);
	MinopAdminDashPage minopHomeChromePage = new MinopAdminDashPage(driver);
	MinopFTPolicyPage FTpolicy = new MinopFTPolicyPage(driver);
	MinopFTpolicyAllocationPage allocationPage = new MinopFTpolicyAllocationPage(driver);

	@Parameters({ "device", "hubnodeip" })
	@BeforeClass
	public void launchDriver(int device, @Optional String hubnodeip) { // String param1

		initBase.browser = "chrome";
		driver = loadDriver.getDriver(device, hubnodeip);

		minopLoginePage = new MinopLoginPage(driver);
		minopHomeChromePage = new MinopAdminDashPage(driver);
		FTpolicy = new MinopFTPolicyPage(driver);
		allocationPage = new MinopFTpolicyAllocationPage(driver);

		logResults.setDriver(driver);
		logResults.setScenarioName("");
	}

	@Parameters({ "device", "hubnodeip" })
	@BeforeClass
	void runOnce(int device, @Optional String hubnodeip) {
		logResults.createReport(device);
		logResults.setTestMethodErrorCount(0);
	}

//	----------------------------------------------------------------------
	/*
//	DB Clear 

	@Test(enabled = true, priority = 0)
	public void deleteEmployeeDataHardCoded() throws InterruptedException

	{
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();

		logResults.createExtentReport(currTC);
		logResults.setScenarioName(" Scenario: Delete Existing Data [Field Policy]");

		if (FTpolicy.DeleteExixstingDAta()) {
			logResults.createLogs("Y", "PASS", " Delete existing data ");
		} else {
			logResults.createLogs("Y", "FAIL", "Not Delete existing data" + FTpolicy.getExceptionDesc());
		}
	}
*/
//	-----------------------------------------------------------------------------------------------------------

//	-----------------------------------------------------------------------

	@Test(enabled = true, priority = 1)
	public void Login() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Login As a super admin");

		MinopFTPolicyPage FTpolicy = new MinopFTPolicyPage(driver);

		ArrayList<String> data = initBase.loadExcelData("FieldTracking", currTC, "user,password");

		String user = data.get(0);
		String pass = data.get(1);

		MinopLoginTest minopLoginTest = new MinopLoginTest();
		minopLoginTest.loginAdmin(user, pass, driver, logResults);

	}

//	---------------------------------------------------------------------------------
	/*
	@Test(enabled = true, priority = 2)
	public void FT_01() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify the Policy page loads successfully without errors. ");

		MinopFTPolicyPage FTpolicy = new MinopFTPolicyPage(driver);

		if (FTpolicy.GotoFTPolicy()) {
			logResults.createLogs("Y", "PASS", "User is redirct to the policy page");
		} else {
			logResults.createLogs("Y", "FAIL", "User is not redirct to the policy page " + FTpolicy.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 3)
	public void FT_02() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify Create Policy button navigates to the Create Policy page ");

		MinopFTPolicyPage FTpolicy = new MinopFTPolicyPage(driver);

		if (FTpolicy.PolicyBtn()) {
			logResults.createLogs("Y", "PASS", "User is redirct to the policy page");
		} else {
			logResults.createLogs("Y", "FAIL", "User is not redirct to the policy page " + FTpolicy.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 4)
	public void FT_03() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify Create Policy button navigates to the Create Policy page ");

		MinopFTPolicyPage FTpolicy = new MinopFTPolicyPage(driver);

		if (FTpolicy.validationMsg()) {
			logResults.createLogs("Y", "PASS", "Verify validation message is shown when left the mandatory field");
		} else {
			logResults.createLogs("Y", "FAIL", "Validation message is not displaying" + FTpolicy.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 5)
	public void FT_04() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify Employee Code field accepts valid numeric value only");

		MinopFTPolicyPage FTpolicy = new MinopFTPolicyPage(driver);

		ArrayList<String> data = initBase.loadExcelData("FieldTracking", currTC, "policyname");

		String policyname = data.get(0);

		if (FTpolicy.PolicyName(policyname)) {
			logResults.createLogs("Y", "PASS", "User able to enter EmpCode :- " + policyname);
		} else {
			logResults.createLogs("Y", "FAIL", "User not able to enter EmpCode" + FTpolicy.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 6)
	public void FT_05() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify Configuration Settings section is displayed. ");

		MinopFTPolicyPage FTpolicy = new MinopFTPolicyPage(driver);

		if (FTpolicy.configheading()) {
			logResults.createLogs("Y", "PASS", "Configuration is displaying");
		} else {
			logResults.createLogs("Y", "FAIL", "Configuration not displaying" + FTpolicy.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 7)
	public void FT_06() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify Default Radius slider is displayed with min, mid, and max values. ");

		MinopFTPolicyPage FTpolicy = new MinopFTPolicyPage(driver);

		if (FTpolicy.rangelable()) {
			logResults.createLogs("Y", "PASS", "Default radius range is displaying");
		} else {
			logResults.createLogs("Y", "FAIL", "Default radius range is not displaying" + FTpolicy.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 8)
	public void FT_07() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify user can change Default Radius using the slider. ");

		MinopFTPolicyPage FTpolicy = new MinopFTPolicyPage(driver);

		if (FTpolicy.changeRange()) {
			logResults.createLogs("Y", "PASS", "Default radius range user cam change");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Default radius range user can not change" + FTpolicy.getExceptionDesc());
		}
	}

//	-----------------------------------------------------------------------------

	@Test(enabled = true, priority = 9)
	public void FT_08() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults
				.setScenarioName("Verify Employee Can Create Task checkbox is displayed and able to select checkbox. ");

		MinopFTPolicyPage FTpolicy = new MinopFTPolicyPage(driver);

		if (FTpolicy.EmpTask()) {
			logResults.createLogs("Y", "PASS", "User can able to click on checkbox");
		} else {
			logResults.createLogs("Y", "FAIL", "User can not able to click on chekbox" + FTpolicy.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 10)
	public void FT_09() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify Proof of Work dropdown is displayed. ");

		MinopFTPolicyPage FTpolicy = new MinopFTPolicyPage(driver);

		if (FTpolicy.proofDD()) {
			logResults.createLogs("Y", "PASS", "proof of work drop down is displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"proof of work drop down is not displaying" + FTpolicy.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 11)
	public void FT_10() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify selecting Proof of Work option saves correctly. ");

		MinopFTPolicyPage FTpolicy = new MinopFTPolicyPage(driver);

		if (FTpolicy.Selectproof()) {
			logResults.createLogs("Y", "PASS", "proof of work drop down is displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"proof of work drop down is not displaying" + FTpolicy.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 12)
	public void FT_11() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify clicking Save creates a new policy successfully. ");

		MinopFTPolicyPage FTpolicy = new MinopFTPolicyPage(driver);

		if (FTpolicy.Savebtn()) {
			logResults.createLogs("Y", "PASS", "User saved the policy");
		} else {
			logResults.createLogs("Y", "FAIL", "User not able to save the policy" + FTpolicy.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 13)
	public void FT_12() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify search icon allows searching policies by policy name. ");

		MinopFTPolicyPage FTpolicy = new MinopFTPolicyPage(driver);
		ArrayList<String> data = initBase.loadExcelData("FieldTracking", currTC, "policyname");

		String policyname = data.get(0);

		if (FTpolicy.Searchbtn(policyname)) {
			logResults.createLogs("Y", "PASS", "User able to search the policy :-" + policyname);
		} else {
			logResults.createLogs("Y", "FAIL", "User not able to search the policy" + FTpolicy.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 14)
	public void FT_13() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify search icon allows searching policies by policy name. ");

		MinopFTPolicyPage FTpolicy = new MinopFTPolicyPage(driver);

		if (FTpolicy.Editicon()) {
			logResults.createLogs("Y", "PASS", "User saved the policy");
		} else {
			logResults.createLogs("Y", "FAIL", "User not able to save the policy" + FTpolicy.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 15)
	public void FT_14() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify View icon displays policy details in read-only mode. ");

		MinopFTPolicyPage FTpolicy = new MinopFTPolicyPage(driver);

		if (FTpolicy.searching()) {
			logResults.createLogs("Y", "PASS", "User searching policy");
		} else {
			logResults.createLogs("Y", "FAIL", "Policy is not displaying" + FTpolicy.getExceptionDesc());
		}

		if (FTpolicy.viewBtn()) {
			logResults.createLogs("Y", "PASS", "User saved the policy");
		} else {
			logResults.createLogs("Y", "FAIL", "User not able to save the policy" + FTpolicy.getExceptionDesc());
		}
	}

//	-----------------------------------------------------------------------------------

	@Test(enabled = true, priority = 16)
	public void FT_15() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify policy is inactive – active button working properly. ");

		MinopFTPolicyPage FTpolicy = new MinopFTPolicyPage(driver);

		if (FTpolicy.ActiveInActivebtn()) {
			logResults.createLogs("Y", "PASS", "Active-Inactive button it is working");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Active-Inactive button it is not working" + FTpolicy.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------
*/
	@Test(enabled = true, priority = 17)
	public void FT_16() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify the user is redirect to the policy allocation page ");

		MinopFTpolicyAllocationPage allocationPage = new MinopFTpolicyAllocationPage(driver);

		if (allocationPage.gotoAllocationpage()) {
			logResults.createLogs("Y", "PASS", "user is redirect to the allocation page");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User is not redirect to the allocation page" + allocationPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 18)
	public void FT_17() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify the Work Policy Assignment modal opens on clicking the right-side button. ");

		MinopFTpolicyAllocationPage allocationPage = new MinopFTpolicyAllocationPage(driver);

		if (allocationPage.allocationBtn()) {
			logResults.createLogs("Y", "PASS", "Work policy allocation model is open");
		} else {
			logResults.createLogs("Y", "FAIL",
					"work policy allocation model is not open" + allocationPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 19)
	public void FT_18() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify the modal title is displayed correctly. ");

		MinopFTpolicyAllocationPage allocationPage = new MinopFTpolicyAllocationPage(driver);

		if (allocationPage.modelTitle()) {
			logResults.createLogs("Y", "PASS", "Model tile is displaying");
		} else {
			logResults.createLogs("Y", "FAIL", "model title is not displaying" + allocationPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------
 
	@Test(enabled = true, priority = 20)
	public void FT_19() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify the close (X) button closes the modal successfully. ");

		MinopFTpolicyAllocationPage allocationPage = new MinopFTpolicyAllocationPage(driver);

		if (allocationPage.closeModel()) {
			logResults.createLogs("Y", "PASS", "when click on close btn then model is close");
		} else {
			logResults.createLogs("Y", "FAIL", "Close button is not working" + allocationPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------
	
	@Test(enabled = true, priority = 21)
	public void FT_20() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Verify the validation message is display when entered the save button without entering mandatory field");

		MinopFTpolicyAllocationPage allocationPage = new MinopFTpolicyAllocationPage(driver);

		if (allocationPage.Validationmsg()) {
			logResults.createLogs("Y", "PASS", "Validation message is displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Validation message is not displaying" + allocationPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 22)
	public void FT_21() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify Work Policy field is displayed and user able to select");

		MinopFTpolicyAllocationPage allocationPage = new MinopFTpolicyAllocationPage(driver);

		if (allocationPage.WorkPolicyfield()) {
			logResults.createLogs("Y", "PASS", "User able to select the work policy");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User not able to select the work policy" + allocationPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 23)
	public void FT_22() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify Company field is displayed and user able to select");

		MinopFTpolicyAllocationPage allocationPage = new MinopFTpolicyAllocationPage(driver);

		if (allocationPage.companyfield()) {
			logResults.createLogs("Y", "PASS", "User able to select the company field");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User not able to select the company field" + allocationPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 24)
	public void FT_23() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify Company field is displayed and user able to select");

		MinopFTpolicyAllocationPage allocationPage = new MinopFTpolicyAllocationPage(driver);

		if (allocationPage.branchfield()) {
			logResults.createLogs("Y", "PASS", "User able to select the branch field");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User not able to select the branch field" + allocationPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 25)
	public void FT_24() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Verify Employee field is displayed and user able to select");

		MinopFTpolicyAllocationPage allocationPage = new MinopFTpolicyAllocationPage(driver);

		if (allocationPage.Empfield()) {
			logResults.createLogs("Y", "PASS", "User able to select the Employee field");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User not able to select the branch field" + allocationPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@Test(enabled = true, priority = 26)
	public void FT_25() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName(
				"Verify the  after entered all those field apply policy button it clickable and data will displaying on screen ");

		MinopFTpolicyAllocationPage allocationPage = new MinopFTpolicyAllocationPage(driver);

		if (allocationPage.applybtn()) {
			logResults.createLogs("Y", "PASS", "Apply button is clickable and data displaying in the drid");
		} else {
			logResults.createLogs("Y", "FAIL", "Apply button is not clickable" + allocationPage.getExceptionDesc());
		}
	}

//	--------------------------------------------------------------------------------

	@AfterMethod
	void Aftermethod() {
		logResults.onlyLog();
	}

	@AfterClass
	void cleanUp() {
		if (driver != null) {
//			driver.quit();
		}
	}

}
