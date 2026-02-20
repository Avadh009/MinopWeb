package minoptest;

//Avadh

import org.testng.annotations.Test;
import org.testng.annotations.Optional;
import java.util.ArrayList;
import org.openqa.selenium.WebDriver;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import base.LoadDriver;
import base.LogResults;
import base.initBase;
import minoppage.MinopAdhocPage;
import minoppage.MinopAdminDashPage;
import minoppage.MinopAnalyticsdashPage;
import minoppage.MinopEmpDashboardPage;
import minoppage.MinopLoginPage;

public class MinopAdhocTest {

	WebDriver driver;
	LoadDriver loadDriver = new LoadDriver();
	LogResults logResults = new LogResults();

	MinopLoginPage minopLoginPage = new MinopLoginPage(driver);
	MinopAdminDashPage admindashpage = new MinopAdminDashPage(driver);
	MinopEmpDashboardPage minopEmpDashPage = new MinopEmpDashboardPage(driver);
	MinopAnalyticsdashPage analyticsDashPage = new MinopAnalyticsdashPage(driver);
	MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);
	MinopLoginTest minopLoginTest = new MinopLoginTest();

	@Parameters({ "device", "hubnodeip" })
	@BeforeMethod
	public void launchDriver(int device, @Optional String hubnodeip) {  

		if (driver == null) { // Initialize only once
			initBase.browser = "chrome";
			driver = loadDriver.getDriver(device, hubnodeip);

			minopLoginPage = new MinopLoginPage(driver);
			minopLoginTest = new MinopLoginTest();

			logResults.setDriver(driver);
			logResults.setScenarioName("");
		}
	}

	@Parameters({ "device" })
	@BeforeClass
	void runOnce(int device) throws InterruptedException {

		logResults.createReport(device);
		logResults.setTestMethodErrorCount(0);

	}

	@Test(enabled = true, priority = 1)
	public void Admin_Login() throws InterruptedException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);
		logResults.setScenarioName("Login As a super admin ");

		ArrayList<String> data = initBase.loadExcelData("AdminDashobard", currTC, "user,password");

		String user = data.get(0);
		String pass = data.get(1);

		MinopLoginTest minopLoginTest = new MinopLoginTest();
		minopLoginTest.loginAdmin(user, pass, driver, logResults);

	}

	@Test(enabled = true, priority = 2)
	public void M_3510_Minop_Admin_Dashboard_21() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdminDashPage minopAdminDashPage = new MinopAdminDashPage(driver);

		logResults.setScenarioName("Check whether The In Admin Dashboard page have the attendance "
				+ "overview page if it's an empty then background image & Text  is displaying properly or not.  ");

		if (minopAdminDashPage.attendanceoverview_BGimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + minopAdminDashPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 3)
	public void M_3511_Minop_Admin_Dashboard_22() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdminDashPage minopAdminDashPage = new MinopAdminDashPage(driver);

		logResults.setScenarioName("Check whether The In Admin Dashboard page have the Announcements "
				+ "box if it's an empty then background image & Text  is displaying properly or not.\r\n");

		if (minopAdminDashPage.Announcements()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + minopAdminDashPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 4)
	public void M_3512_Minop_Admin_Dashboard_23() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdminDashPage minopAdminDashPage = new MinopAdminDashPage(driver);

		logResults.setScenarioName("Check whether The In Admin Dashboard page have the Punch Type box if it's an "
				+ "empty then background image & Text  is displaying properly or not. \r\n" + " ");

		if (minopAdminDashPage.PunchType()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + minopAdminDashPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 5)
	public void M_3513_Minop_Admin_Dashboard_24() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdminDashPage minopAdminDashPage = new MinopAdminDashPage(driver);

		logResults.setScenarioName("Check whether The In Admin Dashboard page have the Leave type"
				+ " Bifurcation page if it's an empty then background image & Text  is displaying properly or not.");

		if (minopAdminDashPage.LeaveType()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + minopAdminDashPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 6)
	public void M_3514_Minop_Admin_Dashboard_25() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdminDashPage minopAdminDashPage = new MinopAdminDashPage(driver);

		logResults.setScenarioName(
				"Check whether The In Admin Dashboard page have the Attendance Summary page if it's an empty then background image "
						+ "& Text  is displaying properly or not. \r\n");

		if (minopAdminDashPage.AttSummary()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + minopAdminDashPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 7)
	public void M_3515_Minop_Admin_Dashboard_26() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdminDashPage minopAdminDashPage = new MinopAdminDashPage(driver);

		logResults.setScenarioName("Check whether The In Admin Dashboard page have the Overtime page "
				+ "if it's an empty then background image & Text  is displaying properly or not.");

		if (minopAdminDashPage.OverTime()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + minopAdminDashPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 8)
	public void M_3516_Minop_Admin_Dashboard_27() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdminDashPage minopAdminDashPage = new MinopAdminDashPage(driver);

		logResults.setScenarioName(
				"Check whether The In Admin Dashboard page have the attendance Upcoming Holidays if it's an empty then"
						+ " background image & Text  is displaying properly or not. ");

		if (minopAdminDashPage.Upholiday()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + minopAdminDashPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 9)
	public void M_3517_Minop_Admin_Dashboard_28() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdminDashPage minopAdminDashPage = new MinopAdminDashPage(driver);

		logResults.setScenarioName("Check whether The In Admin Dashboard page have the"
				+ "Gender Wise Chart page if it's an empty then background image & Text  is displaying properly or not. \r\n");

		if (minopAdminDashPage.GenderWise()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + minopAdminDashPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 10)
	public void M_3518_Minop_Admin_Dashboard_29() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdminDashPage minopAdminDashPage = new MinopAdminDashPage(driver);

		logResults.setScenarioName("Check whether The In Admin Dashboard page have the Employee "
				+ "Attrition page if it's an empty then background image & Text  is displaying properly or not \r\n");

		if (minopAdminDashPage.EmpAttrition()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + minopAdminDashPage.getExceptionDesc());
		}
	}

//	Employee Dashboard Page

	@Test(enabled = true, priority = 11)
	public void RedirectToEmpDashboard() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopEmpDashboardPage minopEmpDashPage = new MinopEmpDashboardPage(driver);

		logResults.setScenarioName("Redirect to the dashboard");

		if (minopEmpDashPage.RedirectEmpDashpage()) {
			logResults.createLogs("Y", "PASS", "User will redirect tot the employee dashboard");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User not able to redirect to the emp dashboard" + minopEmpDashPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 12)
	public void M_3521_Minop_Emp_Dashboard_15() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopEmpDashboardPage minopEmpDashPage = new MinopEmpDashboardPage(driver);

		logResults.setScenarioName("Check whether The In Employee Dashboard page have the Announcements page if "
				+ "it's an empty then background image & Text  is displaying properly or not. ");

		if (minopEmpDashPage.Announcements()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + minopEmpDashPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 13)
	public void M_3522_Minop_Emp_Dashboard_16() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopEmpDashboardPage minopEmpDashPage = new MinopEmpDashboardPage(driver);

		logResults.setScenarioName("Check whether The In Employee Dashboard page have the Leave"
				+ " Monitor Box if it's an empty then background image & Text  is displaying properly or not. ");

		if (minopEmpDashPage.LeaveMonitor()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + minopEmpDashPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 14)
	public void M_3523_Minop_Emp_Dashboard_17() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopEmpDashboardPage minopEmpDashPage = new MinopEmpDashboardPage(driver);

		logResults.setScenarioName("Check whether The In Employee Dashboard page have the "
				+ "Upcoming Holidays Box if it's an empty then background image & Text  is displaying properly or not. \r\n");

		if (minopEmpDashPage.UpcomingHoliday()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + minopEmpDashPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 15)
	public void M_3524_Minop_Emp_Dashboard_18() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopEmpDashboardPage minopEmpDashPage = new MinopEmpDashboardPage(driver);

		logResults.setScenarioName(
				"Check whether The In Employee Dashboard page have the Leave Balance Box if it's an empty then"
						+ " background image & Text  is displaying properly or not. \r\n");

		if (minopEmpDashPage.LeaveBalance()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + minopEmpDashPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 16)
	public void M_3525_Minop_Emp_Dashboard_19() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopEmpDashboardPage minopEmpDashPage = new MinopEmpDashboardPage(driver);

		logResults.setScenarioName("Check whether The In Employee Dashboard page have the Upcoming Moments "
				+ "Box if it's an empty then background image & Text  is displaying properly or not. \r\n");

		if (minopEmpDashPage.Moments()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + minopEmpDashPage.getExceptionDesc());
		}
	}

//	Analytics Dashboard Page

	@Test(enabled = true, priority = 17)
	public void RedirectToAnalytics() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAnalyticsdashPage analyticsDashPage = new MinopAnalyticsdashPage(driver);

		logResults.setScenarioName("Redirect to the dashboard");

		if (analyticsDashPage.RedirectAnalyticsDash()) {
			logResults.createLogs("Y", "PASS", "User will redirect tot the Analytics dashboard");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User not able to redirect to the Analytics dashboard" + analyticsDashPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 18)
	public void M_3526_Minop_Analytics_Reports_17() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAnalyticsdashPage analyticsDashPage = new MinopAnalyticsdashPage(driver);

		logResults.setScenarioName(
				"Check whether the In daliy in-out reports page when data is not there or after applying"
						+ "the filter data is not there in that case background image is displaying properly or not \r\n");

		if (analyticsDashPage.DailyInOutReport()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + analyticsDashPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 19)
	public void M_3527_Minop_Analytics_Reports_18() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAnalyticsdashPage analyticsDashPage = new MinopAnalyticsdashPage(driver);

		logResults.setScenarioName("Check whether the In Early & Late In/Out reports page when data is not there or "
				+ "after applying the filter data is not there in that case background image is displaying properly or not.");

		if (analyticsDashPage.EarlyInOut()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + analyticsDashPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 20)
	public void M_3528_Minop_Analytics_Reports_19() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAnalyticsdashPage analyticsDashPage = new MinopAnalyticsdashPage(driver);

		logResults.setScenarioName("Check whether the In Early & Late In/Out reports page when data is not there or "
				+ "after applying the filter data is not there in that case background image is displaying properly or not.");

		if (analyticsDashPage.AttendanceTrand()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + analyticsDashPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 21)
	public void M_3529_Minop_Analytics_Reports_20() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAnalyticsdashPage analyticsDashPage = new MinopAnalyticsdashPage(driver);

		logResults.setScenarioName(
				"Check whether the In Overtime reports page when data is not there or after applying the "
						+ "filter data is not there in that case background image is displaying properly or not. \r\n");

		if (analyticsDashPage.Overtime()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + analyticsDashPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 22)
	public void M_3530_Minop_Analytics_Reports_21() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAnalyticsdashPage analyticsDashPage = new MinopAnalyticsdashPage(driver);

		logResults.setScenarioName(
				"Check whether the In Monthly Workforce Summary reports page when data is not there or "
						+ "after applying the filter data is not there in that case background image is displaying properly or not");

		if (analyticsDashPage.Monthlyworkforce()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + analyticsDashPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 23)
	public void M_3531_Minop_Analytics_Reports_22() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAnalyticsdashPage analyticsDashPage = new MinopAnalyticsdashPage(driver);

		logResults.setScenarioName(
				"Check whether the In Irregular Attendance reports page when data is not there or after applying the filter"
						+ " data is not there in that case background image is displaying properly or not. \r\n");

		if (analyticsDashPage.IrregularAtt()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + analyticsDashPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 24)
	public void M_3532_Minop_Analytics_Reports_23() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAnalyticsdashPage analyticsDashPage = new MinopAnalyticsdashPage(driver);

		logResults.setScenarioName("Check whether the In Face Web punch reports page when data is not there"
				+ " or after applying the filter data is not there in that case background image is displaying properly or not. \r\n");

		if (analyticsDashPage.Facewebpunch()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + analyticsDashPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 25)
	public void M_3533_Minop_Analytics_Reports_24() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAnalyticsdashPage analyticsDashPage = new MinopAnalyticsdashPage(driver);

		logResults.setScenarioName("Check whether the In Department Workforce Summary reports page when data is "
				+ "not there or after applying the filter data is not there in that case background image is displaying properly or not.");

		if (analyticsDashPage.DeptWorkforcesum()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + analyticsDashPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 26)
	public void M_3534_Minop_Analytics_Reports_25() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAnalyticsdashPage analyticsDashPage = new MinopAnalyticsdashPage(driver);

		logResults.setScenarioName(
				"Check whether the In Leave Balance reports page when data is not there or after applying the "
						+ "filter data is not there in that case background image is displaying properly or not.");

		if (analyticsDashPage.LeaveBalanceSum()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + analyticsDashPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 27)
	public void M_3535_Minop_Analytics_Reports_26() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAnalyticsdashPage analyticsDashPage = new MinopAnalyticsdashPage(driver);

		logResults.setScenarioName("Check whether the In Punch Wise reports page when data is not "
				+ "there or after applying the filter data is not there in that case background image is displaying properly or not.");

		if (analyticsDashPage.PunchWise()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + analyticsDashPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 28)
	public void M_3536_Minop_Analytics_Reports_27() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAnalyticsdashPage analyticsDashPage = new MinopAnalyticsdashPage(driver);

		logResults.setScenarioName("Check whether the In Monthly Workforce Summery reports page when data is not there "
				+ "or after applying the filter data is not there in that case background image is displaying properly or not. ");

		if (analyticsDashPage.MonthlyWorkSum()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + analyticsDashPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 29)
	public void M_3537_Minop_Analytics_Reports_28() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAnalyticsdashPage analyticsDashPage = new MinopAnalyticsdashPage(driver);

		logResults
				.setScenarioName("Check whether the In Flexi reports page when data is not there or after applying the "
						+ "filter data is not there in that case background image is displaying properly or not. ");

		if (analyticsDashPage.Flexi()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + analyticsDashPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 30)
	public void M_3538_Minop_Analytics_Reports_29() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAnalyticsdashPage analyticsDashPage = new MinopAnalyticsdashPage(driver);

		logResults.setScenarioName("Check whether the In Leave Used Summary reports page when data is not there or"
				+ " after applying the filter data is not there in that case background image is displaying properly or not.  ");

		if (analyticsDashPage.Leaveused()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + analyticsDashPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 31)
	public void M_3539_Minop_Analytics_Reports_30() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAnalyticsdashPage analyticsDashPage = new MinopAnalyticsdashPage(driver);

		logResults.setScenarioName("Check whether the In Face Web Details reports page when data is not there or after "
				+ "applying the filter data is not there in that case background image is displaying properly or not. ");

		if (analyticsDashPage.FaceWebDetails()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + analyticsDashPage.getExceptionDesc());
		}
	}

//	Company Master

	@Test(enabled = true, priority = 32)
	public void RedirectToBranchMs() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Redirect to the dashboard");

		if (AdhocPage.RedBranchMs()) {
			logResults.createLogs("Y", "PASS", "User will redirect tot the Branch Master");
		} else {
			logResults.createLogs("Y", "FAIL",
					"User not able to redirect to the Branch Master" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 33)
	public void M_3542_Branch_Ms_01() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the in branch master page no data found image and text is"
				+ " displaying or not when this page is empty.");

		if (AdhocPage.BranchMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 34)
	public void M_3543_Branch_Ms_02() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the After Refreshing the branch master page no data found image"
				+ " and text is displaying or not when this page is empty. ");

		if (AdhocPage.RBranchMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 35)
	public void M_3544_Department_Ms_03() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the in Department master page no data found image and text is "
				+ "displaying or not when this page is empty. ");

		if (AdhocPage.DeptMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 36)
	public void M_3545_Department_Ms_04() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the in Department master page no data found image and text"
				+ " is displaying or not when this page is empty. ");

		if (AdhocPage.RDeptMsimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 37)
	public void M_3546_Designation_Ms_05() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the in Designation master page no data found image and text "
				+ "is displaying or not when this page is empty.");

		if (AdhocPage.DesigMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 38)
	public void M_3547_Designation_Ms_06() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName(
				"Check whether the After Refreshing the Designation master page no data found image and "
						+ "text is displaying or not when this page is empty.");

		if (AdhocPage.RDesigMsimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 39)
	public void M_3548_Emp_Ms_07() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the in Employee master page no data found image and text is "
				+ "displaying or not when this page is empty.");

		if (AdhocPage.EmpMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 40)
	public void M_3549_Emp_Ms_08() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the After Refreshing the Employee master page no data found "
				+ "image and text is displaying or not when this page is empty. ");

		if (AdhocPage.REmpMsimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 41)
	public void M_3550_Device_Ms_09() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the in Device master page no data found image and text is displaying"
				+ " or not when this page is empty.  ");

		if (AdhocPage.DeviceMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 42)
	public void M_3551_Device_Ms_10() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the After Refreshing the Device  master page no data found image and "
				+ "text is displaying or not when this page is empty.");

		if (AdhocPage.RDeviceMsimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 43)
	public void M_3552_Religion_Ms_11() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the in Religion master page no data found image "
				+ "and text is displaying or not when this page is empty. ");

		if (AdhocPage.ReligionMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 44)
	public void M_3553_Religion_Ms_12() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the After Refreshing the Religion master page no data"
				+ " found image and text is displaying or not when this page is empty. ");

		if (AdhocPage.RReligionMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 45)
	public void M_3554_EnrollUser_Ms_13() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the in Enroll User master page no data found image and text "
				+ "is displaying or not when this page is empty.  ");

		if (AdhocPage.EnrollUsernMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 46)
	public void M_3555_EnrollUser_Ms_14() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName(
				"Check whether the After Refreshing the Enroll User master page no data found image and text "
						+ "is displaying or not when this page is empty.");

		if (AdhocPage.REnrollUsernMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 47)
	public void M_3556_Audit_Ms_15() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the in Audit master page no data found image and text is displaying"
				+ " or not when this page is empty. ");

		if (AdhocPage.AuditMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 48)
	public void M_3557_Audit_Ms_16() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the After Refreshing the Audit master page no data found image and "
				+ "text is displaying or not when this page is empty. ");

		if (AdhocPage.RAuditMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 49)
	public void M_3560_ShiftGroup_Ms_19() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the in Shift Group master page no data found image and text"
				+ " is displaying or not when this page is empty ");

		if (AdhocPage.ShiftGrpMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 50)
	public void M_3561_ShiftGroup_Ms_20() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the After Refreshing the Shift group master page no data found image "
				+ "and text is displaying or not when this page is empty.  ");

		if (AdhocPage.RShiftGrpMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 51)
	public void M_3562_Shift_Ms_21() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the in Shift master page no data found image and text"
				+ " is displaying or not when this page is empty ");

		if (AdhocPage.ShiftMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 52)
	public void M_3563_Shift_Ms_22() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the After Refreshing the Shift master page no data found image "
				+ "and text is displaying or not when this page is empty.  ");

		if (AdhocPage.RShiftMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 53)
	public void M_3564_LeaveType_Ms_23() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the in Leave type  master page no data found image and text is "
				+ "displaying or not when this page is empty. ");

		if (AdhocPage.LeaveTypeMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 54)
	public void M_3565_LeaveType_Ms_24() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the After Refreshing the  Leave type  master page no data found image"
				+ "and text is displaying or not when this page is empty.");

		if (AdhocPage.RLeaveTypeMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 55)
	public void M_3566_OD_LeaveEntry_Ms_25() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the in  On duty /leave entry master page no data found image and "
				+ "text is displaying or not when this page is empty. ");

		if (AdhocPage.ODLeaveMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 56)
	public void M_3567_OD_LeaveEntry_Ms_26() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the After Refreshing the Onduty  LeaveEntry master page no "
				+ "data found image and text is displaying or not when this page is empty.");

		if (AdhocPage.RODLeaveMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 57)
	public void M_3568_LeaveSanction_Ms_27() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the in  Leave sanction master page no data found image and text is "
				+ "displaying or not when this page is empty. ");

		if (AdhocPage.LeaveSanMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 58)
	public void M_3569_LeaveSanction_Ms_28() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName(
				"Check whether the After Refreshing the  Leave sanction master page no data found image "
						+ "and text is displaying or not when this page is empty. ");

		if (AdhocPage.RLeaveSanMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 59)
	public void M_3570_LeaveCarryforward_Ms_29() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the in  leave carry forward master page no data found image "
				+ "and text is displaying or not when this page is empty.  ");

		if (AdhocPage.LeaveCarryMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 60)
	public void M_3571_LeaveCarryforward_Ms_30() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the After Refreshing the leave carryforward master page "
				+ "no data found image and text is displaying or not when this page is empty. ");

		if (AdhocPage.RLeaveCarryMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 61)
	public void M_3572_Holiday_Ms_31() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName(
				"Check whether the in Holiday master page no data found image and text is displaying or "
						+ "not when this page is empty.");

		if (AdhocPage.HolidayMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 62)
	public void M_3573_Holiday_Ms_32() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the After Refreshing the Holiday master page no data found"
				+ " image and text is displaying or not when this page is empty. ");

		if (AdhocPage.RHolidayMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 63)
	public void M_3574_HRPolicyAllocation_Ms_33() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the in  HRPolicy Allocation master page no data found "
				+ "image and text is displaying or not when this page is empty.");

		if (AdhocPage.HRPolicyMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 64)
	public void M_3575_HRPolicyAllocation_Ms_34() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the After Refreshing the HRPolicy Allocation master page no data "
				+ "found image and text is displaying or not when this page is empty. ");

		if (AdhocPage.HRPolicyMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 65)
	public void M_3576_ApprovalLeave_Ms_35() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the in  Approval Leave  master page no data found image and text is "
				+ "displaying or not when this page is empty. ");

		if (AdhocPage.ApprovalLeave()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 66)
	public void M_3577_ApprovalLeave_Ms_36() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the After Refreshing the Approval leave  master page "
				+ "no data found image and text is displaying or not when this page is empty. ");

		if (AdhocPage.RApprovalLeave()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 67)
	public void M_3578_ApprovalAttendance_Ms_37() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the in  Approval Attendance master page no data found image "
				+ "and text is displaying or not when this page is empty. ");

		if (AdhocPage.ApprovalAttendance()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 68)
	public void M_3579_ApprovalAttendance_Ms_38() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the After Refreshing the  Approval Attendance master "
				+ "page no data found image and text is displaying or not when this page is empty. ");

		if (AdhocPage.RApprovalAttendance()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 69)
	public void M_3580_ApprovalLeave_Ms_39() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the in  Approve Attendance  master page no data found"
				+ " image and text is displaying or not when this page is empty. ");

		if (AdhocPage.ApprovalWebPunch()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 70)
	public void M_3581_ApprovalLeave_Ms_40() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the After Refreshing the Approval Attendance master page no "
				+ "data found image and text is displaying or not when this page is empty.");

		if (AdhocPage.RApprovalWebPunch()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 71)
	public void M_3582_InsuranceCreate_Ms_41() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the in Insurance Create master page no data found image and"
				+ " text is displaying or not when this page is empty. ");

		if (AdhocPage.InsCreateMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 72)
	public void M_3583_InsuranceCreate_Ms_42() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the After Refreshing the  insuranceCreate master page no "
				+ "data found image and text is displaying or not when this page is empty. ");

		if (AdhocPage.RInsCreateMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 73)
	public void M_3584_ImportInsuranceDetails_Ms_43() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the in Import Insurance Details master page no data found image"
				+ " and text is displaying or not when this page is empty.  ");

		if (AdhocPage.InsDetailsMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 74)
	public void M_3585_ImportInsuranceDetails_Ms_44() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the After Refreshing the Import Insurance Details master "
				+ "page no data found image and text is displaying or not when this page is empty. ");

		if (AdhocPage.RInsDetailsMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 75)
	public void M_3586_EmailSmtpConfiguration_Ms_45() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the in Email Smtp Configuration master page no data found image and "
				+ "text is displaying or not when this page is empty. ");

		if (AdhocPage.EmailsmtMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 76)
	public void M_3587_EmailSmtpConfiguration_Ms_46() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults
				.setScenarioName("Check whether the After Refreshing the Email Smtp Configuration master page no data "
						+ "found image and text is displaying or not when this page is empty.");

		if (AdhocPage.REmailsmtMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 77)
	public void M_3588_SendMail_Ms_47() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the in Send Mail master page no data found image and text is "
				+ "displaying or not when this page is empty.");

		if (AdhocPage.SendmailMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 78)
	public void M_3589_SendMail_Ms_48() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the After Refreshing the Send Mail master page no data found "
				+ "image and text is displaying or not when this page is empty. ");

		if (AdhocPage.RSendmailMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 79)
	public void M_3590_Devices_Ms_49() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the in Devices master page no data found image and text is "
				+ "displaying or not when this page is empty.");

		if (AdhocPage.DevicelMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 80)
	public void M_3591_Devices_Ms_50() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the in Devices master page no data found image and text is "
				+ "displaying or not when this page is empty.");

		if (AdhocPage.RDevicelMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 81)
	public void M_3603_Exit_Emp_Req_Ms_62() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the in Exit Employee Request master page no data found image and "
				+ "text is displaying or not when this page is empty. ");

		if (AdhocPage.ExitempReqMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@Test(enabled = true, priority = 82)
	public void M_3604_Exit_Emp_Req_Ms_63() throws InterruptedException, SkipException {
		String currTC = Thread.currentThread().getStackTrace()[1].getMethodName();
		logResults.createExtentReport(currTC);

		MinopAdhocPage AdhocPage = new MinopAdhocPage(driver);

		logResults.setScenarioName("Check whether the After Refreshing the Exit Employee Request master page "
				+ "no data found image and text is displaying or not when this page is empty. ");

		if (AdhocPage.RExitempReqMSimg()) {
			logResults.createLogs("Y", "PASS", "Background image and text are displaying");
		} else {
			logResults.createLogs("Y", "FAIL",
					"Background image and text are not displaying" + AdhocPage.getExceptionDesc());
		}
	}

	@AfterMethod
	void Aftermethod() throws InterruptedException {
		logResults.onlyLog();
		if (driver != null) {
//			driver.quit();
			driver.navigate().refresh();
			Thread.sleep(1200);
		}
	}

	@AfterTest
	void cleanUp() {
		if (driver != null) {
//			driver.quit();

		}
	}

}
