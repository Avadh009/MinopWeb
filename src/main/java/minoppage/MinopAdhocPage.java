package minoppage;

//Avadh

import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.initBase;
import utils.Utils;

public class MinopAdhocPage {

	private static WebDriver driver;
	private static String exceptionDesc;
	Utils utils = new Utils(driver);

	public static String executionRunTime = new SimpleDateFormat("ddMMyyHHmmss").format(new Date());

	public MinopAdhocPage(WebDriver driver) {
		this.driver = driver;
		utils = new Utils(this.driver);
		PageFactory.initElements(driver, this);
	}

//	Page Factory
	@FindBy(xpath = "//img[@alt='Nodata Found Icon']")
	private WebElement Bgimg;

	@FindBy(xpath = "//p[@class='datanotfound_title']")
	private WebElement Bgtext;
//  branch
	@FindBy(xpath = "//span[@id='page_title_name']")
	private WebElement MsPageheading;

	public String getExceptionDesc() {
		return this.exceptionDesc;
	}

	public void setExceptionDesc(String exceptionDesc) {
		exceptionDesc = exceptionDesc;
	}

	public boolean RedBranchMs() {
		try {

			driver.navigate().to(initBase.URL + "MasterData/BranchMaster");

			utils.waitForEle(MsPageheading, "visible", null, 15);
			if (MsPageheading.isDisplayed()) {
				System.out.println("User will redirect to the Branch Master page");
				Thread.sleep(2000);
			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean BranchMSimg() {
		try {

			utils.waitForEle(MsPageheading, "visible", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "visible", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "visible", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");
				driver.navigate().refresh();

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean RBranchMSimg() {
		try {

			driver.navigate().refresh();
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean DeptMSimg() {
		try {

			driver.navigate().to(initBase.URL + "MasterData/DepartmentMaster");

			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");
				driver.navigate().refresh();

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean RDeptMsimg() {
		try {

			driver.navigate().refresh();
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean DesigMSimg() {
		try {

			driver.navigate().to(initBase.URL + "MasterData/DesignationMaster");

			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");
				driver.navigate().refresh();

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean RDesigMsimg() {
		try {

			driver.navigate().refresh();
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean EmpMSimg() {
		try {

			driver.navigate().to(initBase.URL + "MasterData/EmployeeMaster");
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");
				driver.navigate().refresh();

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean REmpMsimg() {
		try {

			driver.navigate().refresh();
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean DeviceMSimg() {
		try {

			driver.navigate().to(initBase.URL + "MasterData/DeviceMaster");
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");
				driver.navigate().refresh();

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean RDeviceMsimg() {
		try {

			driver.navigate().refresh();
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean ReligionMSimg() {
		try {

			driver.navigate().to(initBase.URL + "MasterData/ReligionMaster");
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");
				driver.navigate().refresh();

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean RReligionMSimg() {
		try {

			driver.navigate().refresh();
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean EnrollUsernMSimg() {
		try {

			driver.navigate().to(initBase.URL + "Utilities/EnrollUser");
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");
				driver.navigate().refresh();

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean REnrollUsernMSimg() {
		try {

			driver.navigate().refresh();
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	@FindBy(xpath = "//div[@id='NotificationGrid-empty']//img[@alt='No Data Found Icon']")
	private WebElement AuditImg;

	public boolean AuditMSimg() {
		try {

			driver.navigate().to(initBase.URL + "MasterData/Audit");
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(AuditImg, "enabled", null, 15);
				AuditImg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");
				driver.navigate().refresh();

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean RAuditMSimg() {
		try {

			driver.navigate().refresh();
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(AuditImg, "enabled", null, 15);
				AuditImg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	Shift

	public boolean ShiftGrpMSimg() {
		try {

			driver.navigate().to(initBase.URL + "MasterData/ShiftGroupMaster");
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");
				driver.navigate().refresh();

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean RShiftGrpMSimg() {
		try {

			driver.navigate().refresh();
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean ShiftMSimg() {
		try {

			driver.navigate().to(initBase.URL + "MasterData/ShiftMaster");
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");
				driver.navigate().refresh();

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean RShiftMSimg() {
		try {

			driver.navigate().refresh();
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	Leave Module

	public boolean LeaveTypeMSimg() {
		try {

			driver.navigate().to(initBase.URL + "MasterData/LeaveTypeMaster");
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");
				driver.navigate().refresh();

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean RLeaveTypeMSimg() {
		try {

			driver.navigate().refresh();
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean ODLeaveMSimg() {
		try {

			driver.navigate().to(initBase.URL + "Transactions/OnDutyLeave");
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");
				driver.navigate().refresh();

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean RODLeaveMSimg() {
		try {

			driver.navigate().refresh();
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean LeaveSanMSimg() {
		try {
			driver.navigate().to(initBase.URL + "Transactions/LeaveSanction");
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");
				driver.navigate().refresh();
			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean RLeaveSanMSimg() {
		try {
			driver.navigate().refresh();
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");
			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	@FindBy(xpath = "//img[@alt='No Data Found Icon']")
	private WebElement LCBgimg;
	@FindBy(xpath = "//p[@class='datanotfound_title']")
	private WebElement LCBgtext;

	public boolean LeaveCarryMSimg() {
		try {
			driver.navigate().to(initBase.URL + "Transactions/LeaveCarryForward");
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(LCBgimg, "enabled", null, 15);
				LCBgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");
				driver.navigate().refresh();
			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean RLeaveCarryMSimg() {
		try {
			driver.navigate().refresh();
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(LCBgimg, "enabled", null, 15);
				LCBgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");
			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	Holiday 

	public boolean HolidayMSimg() {
		try {
			driver.navigate().to(initBase.URL + "MasterData/HolidayMaster");
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");
				driver.navigate().refresh();
			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean RHolidayMSimg() {
		try {
			driver.navigate().refresh();
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");
			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	// HR policy

	public boolean HRPolicyMSimg() {
		try {
			driver.navigate().to(initBase.URL + "PayTime/HRPolicyAllocation");
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");
				driver.navigate().refresh();
			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean RHRPolicyMSimg() {
		try {
			driver.navigate().refresh();
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");
			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	Approval

	public boolean ApprovalLeave() {
		try {
			driver.navigate().to(initBase.URL + "ESS/ApproveLeave");
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");
				driver.navigate().refresh();
			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean RApprovalLeave() {
		try {
//			driver.navigate().refresh();
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");
			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	Approval Attendance
	@FindBy(xpath = "//span[normalize-space()='Approve Attendance']")
	private WebElement AppAttendance;

	@FindBy(xpath = "//span[normalize-space()='Approve Webpunch']")
	private WebElement AppWebpunch;

	public boolean ApprovalAttendance() {
		try {
			Thread.sleep(2000);

			for (int i = 0; i < 4; i++) {
				try {
					AppAttendance.click();
					break; // exit if click is successful
				} catch (Exception e) {
					// wait and retry if needed
					Thread.sleep(500); // optional delay
				}
			}
//			AppAttendance.click();
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
//			if (MsPageheading.isDisplayed()) {

			utils.waitForEle(Bgimg, "enabled", null, 15);
			Bgimg.isDisplayed();
			utils.waitForEle(Bgtext, "enabled", null, 15);
			Bgtext.isDisplayed();
			System.out.println("image and text is displaying when page is empty");
			driver.navigate().refresh();
			Thread.sleep(2000);
//			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean RApprovalAttendance() {
		try {

			Thread.sleep(2000);

			for (int i = 0; i < 4; i++) {
				try {
					AppAttendance.click();
					break; // exit if click is successful
				} catch (Exception e) {
					// wait and retry if needed
					Thread.sleep(500); // optional delay
				}
			}
//			AppAttendance.click();
//			AppAttendance.click();
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
//			if (MsPageheading.isDisplayed()) {

			utils.waitForEle(Bgimg, "enabled", null, 15);
			Bgimg.isDisplayed();
			utils.waitForEle(Bgtext, "enabled", null, 15);
			Bgtext.isDisplayed();
			System.out.println("image and text is displaying when page is empty");
			driver.navigate().refresh();
//			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean ApprovalWebPunch() {
		try {

			Thread.sleep(2000);
			AppWebpunch.click();
//			AppWebpunch.click();
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
//			if (MsPageheading.isDisplayed()) {

			utils.waitForEle(Bgimg, "enabled", null, 15);
			Bgimg.isDisplayed();
			utils.waitForEle(Bgtext, "enabled", null, 15);
			Bgtext.isDisplayed();
			System.out.println("image and text is displaying when page is empty");
//			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean RApprovalWebPunch() {
		try {

			Thread.sleep(2000);
			AppWebpunch.click();
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
//			if (MsPageheading.isDisplayed()) {

			utils.waitForEle(Bgimg, "enabled", null, 15);
			Bgimg.isDisplayed();
			utils.waitForEle(Bgtext, "enabled", null, 15);
			Bgtext.isDisplayed();
			System.out.println("image and text is displaying when page is empty");
			driver.navigate().refresh();
			Thread.sleep(2000);
//			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean InsCreateMSimg() {
		try {

			Thread.sleep(2000);
			driver.navigate().to(initBase.URL + "ESS/InsuranceCreate");
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");
				driver.navigate().refresh();

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean RInsCreateMSimg() {
		try {

			driver.navigate().refresh();
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean InsDetailsMSimg() {
		try {

			driver.navigate().to(initBase.URL + "ESS/InsuranceDetails");
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");
				driver.navigate().refresh();

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean RInsDetailsMSimg() {
		try {

			driver.navigate().refresh();
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean EmailsmtMSimg() {
		try {

			driver.navigate().to(initBase.URL + "Alert/EmailSmtpConfiguration");
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");
				driver.navigate().refresh();

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean REmailsmtMSimg() {
		try {

			driver.navigate().refresh();
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean SendmailMSimg() {
		try {

			driver.navigate().to(initBase.URL + "Alert/SendReportMail");
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");
				driver.navigate().refresh();

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean RSendmailMSimg() {
		try {

			driver.navigate().refresh();
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean DevicelMSimg() {
		try {

			driver.navigate().to(initBase.URL + "DeviceManagement/Devices");
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");
				driver.navigate().refresh();

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean RDevicelMSimg() {
		try {

			driver.navigate().refresh();
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "enabled", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "enabled", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "enabled", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean ExitempReqMSimg() {
		try {

			driver.navigate().to(initBase.URL + "PayRoll/ExitEmployeeRequest");
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "visible", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "visible", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "visible", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");
				driver.navigate().refresh();

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean RExitempReqMSimg() {
		try {

			driver.navigate().refresh();
			Thread.sleep(2000);
			utils.waitForEle(MsPageheading, "visible", null, 15);
			if (MsPageheading.isDisplayed()) {

				utils.waitForEle(Bgimg, "visible", null, 15);
				Bgimg.isDisplayed();
				utils.waitForEle(Bgtext, "visible", null, 15);
				Bgtext.isDisplayed();
				System.out.println("image and text is displaying when page is empty");

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

}
