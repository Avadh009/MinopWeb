package minoppage;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import base.initBase;
import utils.Utils;

public class MinopAdminDashPage extends initBase {

	WebDriver driver;
	private static String exceptionDesc;
	Utils utils = new Utils(driver);

	public MinopAdminDashPage(WebDriver driver) {
		this.driver = driver;
		utils = new Utils(this.driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[text()='Admin Dashboard']")
	private WebElement lblAdminDash;

	/////
	@FindBy(xpath = "//body/div[@class=\"page-wrapper\"]/div[@class=\"page-container\"]/div[@class=\"page-sidebar-wrapper\"]/div[contains(@class,\"page-sidebar navbar-collapse collapse\")]/div[@class=\"slimScrollDiv\"]/ul[@class=\"page-sidebar-menu page-header-fixed page-sidebar-menu-closed\"]/li[3]/a[1]")
	private WebElement verifyWized;

	@FindBy(xpath = "//span[normalize-space()='System Setting Wizard']")
	private WebElement verifySystemWiz;

	@FindBy(xpath = "//ul[@class='page-breadcrumb']//span[contains(text(),'Wizard')]")
	private WebElement verifyPageName;

	@FindBy(xpath = "//button[normalize-space()=\"Next\"]")
	private WebElement clickOnNextbtn;

	@FindBy(xpath = "//select[@id='lockAttDay']")
	private WebElement verifyLocAtt;

	@FindBy(xpath = "//button[@id=\"btnfin\"]")
	private WebElement verifySubmitBtn;

	@FindBy(xpath = "//button[normalize-space()='Ok']")
	private WebElement verifyOkbtn;

	@FindBy(xpath = "(//span[@role='presentation'])[1]")
	private WebElement dateFormatDrp;

	@FindBy(xpath = "//span[normalize-space()=\"Payroll Preperation\"]")
	private WebElement clickPayrollPreperationLink;

	@FindBy(xpath = "//span[normalize-space()=\"Salary Heads\"]")
	private WebElement clickSalaryHeads;

//	Avadh 

//	Heading of box name
	@FindBy(xpath = "//p[normalize-space()='Attendance Overview']")
	private WebElement attendanceoverview;
//	BG Image Attendance
	@FindBy(xpath = "//div[@id='attendence-empty']//img[@alt='No Records Found']")
	private WebElement AttendanceBgImg;
//	Img Text
	@FindBy(xpath = " //div[@id='attendence-empty']//p[contains(text(),'No records found.')]")
	private WebElement AttText;

//	Heading of box name
	@FindBy(xpath = "//p[normalize-space()='Announcements']")
	private WebElement Announcements;
	@FindBy(xpath = "//div[@id='annoucement-empty']//img[@alt='No Records Found']")
	private WebElement annoucementBgImg;
	@FindBy(xpath = " //div[@id='annoucement-empty']//p[contains(text(),'No records found.')]")
	private WebElement AnnText;

//	Heading of box name
	@FindBy(xpath = "//p[normalize-space()='Punch Type']")
	private WebElement PunchType;
	@FindBy(xpath = "//div[@id='punchchart-empty']//img[@alt='No Records Found']")
	private WebElement PunchBgImg;
	@FindBy(xpath = " //div[@id='punchchart-empty']//p[contains(text(),'No records found.')]")
	private WebElement PunchText;

//	Heading of box name
	@FindBy(xpath = "//p[normalize-space()='Leave type Bifurcation']")
	private WebElement LeaveTypeB;
	@FindBy(xpath = "//div[@id='leave-empty']//img[@alt='No Records Found']")
	private WebElement leaveTypeBgimg;
	@FindBy(xpath = " //div[@id='leave-empty']//p[contains(text(),'No records found.')]")
	private WebElement leaveTypeText;

//	Heading of box name
	@FindBy(xpath = "//p[normalize-space()='Attendance Summary']")
	private WebElement Attendancesum;
	@FindBy(xpath = "//div[@id='summary-empty']//img[@alt='No Records Found']")
	private WebElement AttsummaryBgImg;
	@FindBy(xpath = " //div[@id='summary-empty']//p[contains(text(),'No records found.')]")
	private WebElement AttsummaryBgtxt;

//	Heading of box name
	@FindBy(xpath = "//p[normalize-space()='Overtime']")
	private WebElement Overtime;
	@FindBy(xpath = "//div[@id='overtime-empty']//img[@alt='No Records Found']")
	private WebElement OvertimeBgImg;
	@FindBy(xpath = " //div[@id='overtime-empty']//p[contains(text(),'No records found.')]")
	private WebElement OvertimeBgtxt;

//	Heading of box name
	@FindBy(xpath = "//p[normalize-space()='Upcoming Holidays']")
	private WebElement Upcominholiday;
	@FindBy(xpath = "//div[@id='holiday-empty']//img[@alt='No Records Found']")
	private WebElement UpholidayBgImg;
	@FindBy(xpath = " //div[@id='holiday-empty']//p[contains(text(),'No records found.')]")
	private WebElement UpholidayBgtxt;

//	Heading of box name
	@FindBy(xpath = "//div[@id='Genderwise_11']//div[@class='d-flex align-items-center']")
	private WebElement Genderwise;
	@FindBy(xpath = "//div[@id='gender-empty']//img[@alt='No Records Found']")
	private WebElement GenderwiseBgImg;
	@FindBy(xpath = " //div[@id='gender-empty']//p[contains(text(),'No records found.')]")
	private WebElement GenderwiseBgtxt;

//	Heading of box name
	@FindBy(xpath = "//p[normalize-space()='Employee Attrition']")
	private WebElement EmployeeAttrition;
	@FindBy(xpath = "//div[@id='attration-empty']//img[@alt='No Records Found']")
	private WebElement EmpAttBgImg;
	@FindBy(xpath = " //div[@id='attration-empty']//p[contains(text(),'No records found.')]")
	private WebElement EmpAttBgTxt;

	public boolean ClickOnPayrollPreperationLink() {
		try {
			WebElement Element = driver.findElement(By.xpath("//span[normalize-space()='Payroll Preperation']"));

			// Scrolling down the page till the element is found
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollIntoView();", Element);
			utils.waitForEle(clickPayrollPreperationLink, "visible", "", 3);
			System.out.println("Scroll Down");
			clickPayrollPreperationLink.isDisplayed();
			clickPayrollPreperationLink.click();

		} catch (Exception e) {
			// TODO: handle exception
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean ClickOnSalaryHeadsLink() {
		try {
			utils.waitForEle(clickSalaryHeads, "visible", "", 3);
			clickSalaryHeads.isDisplayed();
			clickSalaryHeads.click();
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;

	}

	public boolean verifyDashboard() {
		try {
			utils.waitForEle(lblAdminDash, "visible", null, 10);
			lblAdminDash.isDisplayed();
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;

	}

	public boolean clickdateFormatDrp(String dateFormat) {
		try {
			utils.waitForEle(dateFormatDrp, "visible", "", 3);
			dateFormatDrp.isDisplayed();
			dateFormatDrp.click();

//			List<WebElement> options = driver
//					.findElements(By.xpath("(//ul[@id='select2-DatetimeFormat-results'])[1]//li"));
//			for (WebElement ele : options) {
//				String value = ele.getText();
//				System.out.println(value);

			driver.findElement(By.xpath("//input[@role=\"textbox\"]")).sendKeys(dateFormat);
			Thread.sleep(2000);
			Actions act = new Actions(driver);
//				act.sendKeys(Keys.DOWN).perform();
			act.sendKeys(Keys.ENTER).perform();
			Thread.sleep(2000);
			System.out.println("Dateformat change...");

//				if (value.equalsIgnoreCase(dateFormat)) {
//					ele.click();
//					System.out.println("The test...");
//					System.out.println(ele);
//					break;
//				}

		} catch (Exception e) {
			exceptionDesc = e.getMessage();
			return false;
		}
		return true;
	}

	public boolean SelectDrpLockAtt() {
		try {
			// Assuming waitForEle is a method to wait for an element to be in a specific
			// state
			utils.waitForEle(verifyLocAtt, "visible", "", 5);
			verifyLocAtt.click();

			if (verifyLocAtt != null && verifyLocAtt.isDisplayed()) {
				Select attenDropdown = new Select(verifyLocAtt);
				attenDropdown.selectByIndex(5); // Assuming selecting the first index, modify as needed
				System.out.println(attenDropdown);

			} else {
				throw new Exception("verifyLocAtt is not visible");
			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage();
			return false;
		}
		return true;
	}

	public boolean ClickokBtn() {
		try {
//			driver.switchTo().alert().accept();
			utils.waitForEle(verifyOkbtn, "visible", "", 5);
			verifyOkbtn.isDisplayed();
			verifyOkbtn.click();
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;

	}

	public boolean ClickSubmitBtn() {
		try {
			utils.waitForEle(verifySubmitBtn, "visible", "", 5);
			verifySubmitBtn.click();
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;

	}

	public boolean ClickOnNextBtn() {
		try {
			utils.waitForEle(clickOnNextbtn, "visible", "", 5);
			clickOnNextbtn.isDisplayed();
			clickOnNextbtn.click();
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;

	}

	public boolean ClickOnWized() {
		try {
			utils.waitForEle(verifyWized, "visible", null, 5);
			verifyWized.click();

			utils.waitForEle(verifySystemWiz, "visible", null, 5);
			verifySystemWiz.click();

			utils.waitForEle(verifyPageName, "visible", null, 5);
			verifyPageName.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;

	}

	public String getExceptionDesc() {
		return this.exceptionDesc;
	}

	public void setExceptionDesc(String exceptionDesc) {
		exceptionDesc = exceptionDesc;
	}

	public boolean verifyempDashboard() {
		// TODO Auto-generated method stub
		return false;
	}

// Avadh 

	public boolean EmpAttrition() {
		try {
			utils.waitForEle(Upcominholiday, "visible", null, 5);

			if (Overtime.isDisplayed()) {

				utils.waitForEle(EmpAttBgImg, "visible", null, 5);
				EmpAttBgImg.isDisplayed();
				utils.waitForEle(EmpAttBgTxt, "visible", null, 5);
				EmpAttBgTxt.isDisplayed();

				System.out.println("Here Background image and text is displaying");
			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean GenderWise() {
		try {
			utils.waitForEle(Upcominholiday, "visible", null, 5);

			if (Overtime.isDisplayed()) {

				utils.waitForEle(GenderwiseBgtxt, "visible", null, 5);
				GenderwiseBgtxt.isDisplayed();
				utils.waitForEle(GenderwiseBgImg, "visible", null, 5);
				GenderwiseBgImg.isDisplayed();

				System.out.println("Here Background image and text is displaying");
			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean Upholiday() {
		try {
			utils.waitForEle(Upcominholiday, "visible", null, 5);

			if (Overtime.isDisplayed()) {

				utils.waitForEle(UpholidayBgtxt, "visible", null, 5);
				UpholidayBgtxt.isDisplayed();
				utils.waitForEle(UpholidayBgImg, "visible", null, 5);
				UpholidayBgImg.isDisplayed();

				System.out.println("Here Background image and text is displaying");
			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean OverTime() {
		try {
			utils.waitForEle(Overtime, "visible", null, 5);

			if (Overtime.isDisplayed()) {

				utils.waitForEle(OvertimeBgtxt, "visible", null, 5);
				OvertimeBgtxt.isDisplayed();
				utils.waitForEle(OvertimeBgImg, "visible", null, 5);
				OvertimeBgImg.isDisplayed();

				System.out.println("Here Background image and text is displaying");
			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean AttSummary() {
		try {
			utils.waitForEle(Attendancesum, "visible", null, 5);

			if (Attendancesum.isDisplayed()) {

				utils.waitForEle(AttsummaryBgtxt, "visible", null, 5);
				AttsummaryBgtxt.isDisplayed();
				utils.waitForEle(AttsummaryBgImg, "visible", null, 5);
				AttsummaryBgImg.isDisplayed();

				System.out.println("Here Background image and text is displaying");
			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean attendanceoverview_BGimg() {
		try {
			utils.waitForEle(attendanceoverview, "visible", null, 5);

			if (attendanceoverview.isDisplayed()) {

				utils.waitForEle(AttText, "visible", null, 5);
				AttText.isDisplayed();
				utils.waitForEle(AttendanceBgImg, "visible", null, 5);
				AttendanceBgImg.isDisplayed();

				System.out.println("Here Background image and text is displaying");
			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean Announcements() {
		try {
			utils.waitForEle(Announcements, "visible", null, 5);

			if (Announcements.isDisplayed()) {

				utils.waitForEle(AnnText, "visible", null, 5);
				AnnText.isDisplayed();
				utils.waitForEle(annoucementBgImg, "visible", null, 5);
				annoucementBgImg.isDisplayed();

				System.out.println("Here Background image and text is displaying");
			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean PunchType() {
		try {
			utils.waitForEle(PunchType, "visible", null, 5);

			if (PunchType.isDisplayed()) {

				utils.waitForEle(PunchText, "visible", null, 5);
				PunchText.isDisplayed();
				utils.waitForEle(PunchBgImg, "visible", null, 5);
				PunchBgImg.isDisplayed();

				System.out.println("Here Background image and text is displaying");
			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean LeaveType() {
		try {
			utils.waitForEle(LeaveTypeB, "visible", null, 5);

			if (LeaveTypeB.isDisplayed()) {

				utils.waitForEle(leaveTypeText, "visible", null, 5);
				leaveTypeText.isDisplayed();
				utils.waitForEle(leaveTypeBgimg, "visible", null, 5);
				leaveTypeBgimg.isDisplayed();

				System.out.println("Here Background image and text is displaying");
			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

}