package minoppage;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import base.initBase;
import utils.Utils;

// Avadh 

public class MinopEmpDashboardPage extends initBase {

	WebDriver driver;
	private static String exceptionDesc;
	Utils utils ;

	public MinopEmpDashboardPage(WebDriver driver) {
		this.driver = driver;
		utils = new Utils(this.driver);
		PageFactory.initElements(driver, this);
	}

	public String getExceptionDesc() {
		return this.exceptionDesc;
	}

//	Heading of box name
	@FindBy(xpath = "//p[normalize-space()='Announcements']")
	private WebElement Announcements;
	@FindBy(xpath = "//div[@id='annoucement-empty']//img[@alt='No Records Found']")
	private WebElement AnnBgImg;
	@FindBy(xpath = " //div[@id='annoucement-empty']//p[contains(text(),'No records found.')]")
	private WebElement AnnBgtxt;

//	Avadh 

//	Heading of box name
	@FindBy(xpath = "//p[normalize-space()='Leave Monitor']")
	private WebElement LeaveMonitor;
	@FindBy(xpath = "//div[@id='myleave-empty']//img[@alt='No Records Found']")
	private WebElement MyLeaveBgImg;
	@FindBy(xpath = " //div[@id='myleave-empty']//p[contains(text(),'No records found.')]")
	private WebElement MyLeaveBgtxt;

	@FindBy(xpath = "//div[@id='monitorleave']//li[@class='nav-item']//span[1]")
	private WebElement WhosLeave;
	@FindBy(xpath = "//div[@id='whosonleave-empty']//img[@alt='No Records Found']")
	private WebElement WhoLeaveBgImg;
	@FindBy(xpath = " //div[@id='whosonleave-empty']//p[contains(text(),'No records found.')]")
	private WebElement WhosleaveBgtxt;

//	Heading of box name
	@FindBy(xpath = "//p[normalize-space()='Upcoming Holidays']")
	private WebElement Upholiday;
	@FindBy(xpath = "//div[@id='holiday-empty']//img[@alt='No Records Found']")
	private WebElement UpholidayBgImg;
	@FindBy(xpath = " //div[@id='holiday-empty']//p[contains(text(),'No records found.')]")
	private WebElement UpholidayBgtxt;

//	Heading of box name
	@FindBy(xpath = "//p[normalize-space()='Leave Balance']")
	private WebElement LeaveBalance;
	@FindBy(xpath = "//div[@id='leavesummary-empty']//img[@alt='No Records Found']")
	private WebElement LeaveSumBgImg;
	@FindBy(xpath = " //div[@id='leavesummary-empty']//p[contains(text(),'No records found.')]")
	private WebElement LeaveSumBgtxt;

	@FindBy(xpath = "//span[normalize-space()='Leave Consume']")
	private WebElement LeaveCon;
	@FindBy(xpath = "//div[@id='summary1-empty']//img[@alt='No Records Found']")
	private WebElement LeaveConBgImg;
	@FindBy(xpath = " //div[@id='summary1-empty']//p[contains(text(),'No records found.')]")
	private WebElement LeaveConBgtxt;

//	Heading of box name
	@FindBy(xpath = "//a[@id='EventBtn']")
	private WebElement Moments;
	@FindBy(xpath = "//div[@id='divtblbirthday']//img[@alt='No Records Found']")
	private WebElement BirthBgimg;
	@FindBy(xpath = " //div[@id='divtblbirthday']//p[contains(text(),'No records found.')]")
	private WebElement BirthBgtxt;

	@FindBy(xpath = "//span[normalize-space()='Work Anniversary']")
	private WebElement WorkAnni;
	@FindBy(xpath = "//div[@id='divtblanniversary']//img[@alt='No Records Found']")
	private WebElement WorkAnniBgimg;
	@FindBy(xpath = "//div[@id='divtblanniversary']//p[contains(text(),'No records found.')]")
	private WebElement WorkAnniBgtxt;

	@FindBy(xpath = "//a[@href='#NewJoining']")
	private WebElement NewJoin;
	@FindBy(xpath = "//div[@id='divttbljoining']//img[@alt='No Records Found']")
	private WebElement NewJoinBgimg;
	@FindBy(xpath = "//div[@id='divttbljoining']//p[contains(text(),'No records found.')]")
	private WebElement NewJoinBgtxt;

//	4763
//	Page Factory element

//	Login btn
	@FindBy(xpath = "//button[text()='Login']")
	private WebElement btn_signin;

//	Verifying Admin Dashboard
	@FindBy(xpath = "//span[text()='Admin Dashboard']")
	private WebElement lblAdminDash;

//	Click on On Dashbord menu
	// li[@class='menu-item active']
//	@FindBy(linkText = "Dashboard")
	@FindBy(xpath = "//li[@data-menu='Dashboard']")
	private WebElement dashbordbtn;

//	 employee Dashbord menu
	@FindBy(xpath = "//a[contains(text(),'Employee Dashboard')]")
	private WebElement empDashboardbtn;

//	Click on the filter
	@FindBy(xpath = "//i[@class='fa-light fa-filter']")
//	@FindBy(xpath = "//button[@id='quick-search-switcher']")
	private WebElement filterbtn;

//	Click on searchTypebtn
	@FindBy(xpath = "//span[@id='select2-searchselection-container']")
	private WebElement searchTypebtn;

//	Select Search type
//	@FindBy(id = "select2-searchselection-result-10xkg-EmpID")
//	@FindBy(xpath = "//li[@id='select2-searchselection-result-10xkg-EmpID']")
//	search click
	@FindBy(xpath = "//input[@role='textbox']")
	private WebElement selectType;

//	Entering the keyword
	@FindBy(xpath = "//input[@id='SearchName']")
	private WebElement searching;

//	Search
	@FindBy(xpath = "//button[@id='btnsearch']")
	private WebElement Search;

//	Close Button in Personal Details
//	@FindBy(xpath = "//img[@src='/assets/images/icons/icon_close.svg']")
	@FindBy(xpath = "//img[@data-original-title='Close Profile']")
	private WebElement closebtn;

//	Punch button
//	@FindBy(xpath = "//a[@class='btn trans_btnnew margin-right-110']")
	@FindBy(xpath = "//a[@class='btn trans_btnnew margin-right-15']")
	private WebElement Punchbtn;
//	PunchIN
	@FindBy(xpath = "//a[@id='btnCheckIn']")
	private WebElement PunchIn;
//	PunchOut
	@FindBy(xpath = "//a[@id='btnCheckOut']")
	private WebElement PunchOut;

//	Pop-up Done button
	@FindBy(xpath = "//button[normalize-space()='Done']")
	private WebElement Donebtn;

//	profile Icon
	@FindBy(xpath = "//a[@class='dropdown-toggle']")
	private WebElement profilebtn;

//	Logout btn
	@FindBy(xpath = "//a[@id='logoff']")
	private WebElement logoutbtn;

	@FindBy(id = "page_title_name")
	private WebElement lblEmpDash;

//	--------------------------------------------------------------------------------
//	public String getExceptionDesc() {
//		return this.exceptionDesc;
//	}
//
//	public void setExceptionDesc(String exceptionDesc) {
//		this.exceptionDesc = exceptionDesc;
//	}

//	----------------------------------------------------------------------------
	public boolean verifyEmpDashboard() {
		try {
			utils.waitForEle(lblEmpDash, "enabled", null, 10);
			lblEmpDash.isDisplayed();
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean Moments() {
		try {
			utils.waitForEle(Moments, "enabled", null, 10);

			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollTo(0, 0);");

			if (Moments.isDisplayed()) {

				utils.waitForEle(Moments, "enabled", null, 10);
				Moments.click();
				utils.waitForEle(BirthBgimg, "enabled", null, 10);
				BirthBgimg.isDisplayed();
				utils.waitForEle(BirthBgtxt, "enabled", null, 10);
				BirthBgtxt.isDisplayed();

				System.out.println("In Birthday Background image and text is displaying");

				utils.waitForEle(WorkAnni, "enabled", null, 10);
				WorkAnni.click();
				utils.waitForEle(WorkAnniBgimg, "enabled", null, 10);
				WorkAnniBgimg.isDisplayed();
				utils.waitForEle(WorkAnniBgtxt, "enabled", null, 10);
				WorkAnniBgtxt.isDisplayed();

				System.out.println("In Work Anniversary Background image and text is displaying");

				utils.waitForEle(NewJoin, "enabled", null, 10);
				NewJoin.click();
				utils.waitForEle(NewJoinBgimg, "enabled", null, 10);
				NewJoinBgimg.isDisplayed();
				utils.waitForEle(NewJoinBgtxt, "enabled", null, 10);
				NewJoinBgtxt.isDisplayed();

				System.out.println("In New Joining Background image and text is displaying");

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean LeaveBalance() {
		try {
			utils.waitForEle(LeaveBalance, "enabled", null, 10);

			if (LeaveBalance.isDisplayed()) {

				utils.waitForEle(LeaveSumBgImg, "enabled", null, 10);
				LeaveSumBgImg.isDisplayed();
				utils.waitForEle(LeaveSumBgtxt, "enabled", null, 10);
				LeaveSumBgtxt.isDisplayed();
				utils.waitForEle(LeaveCon, "enabled", null, 10);
				LeaveCon.click();
				utils.waitForEle(LeaveConBgImg, "enabled", null, 10);
				LeaveConBgImg.isDisplayed();
				utils.waitForEle(LeaveConBgtxt, "enabled", null, 10);
				LeaveConBgtxt.isDisplayed();

				System.out.println("Here Background image and text is displaying");
			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean UpcomingHoliday() {
		try {
			utils.waitForEle(Upholiday, "enabled", null, 10);

			if (Upholiday.isDisplayed()) {

				utils.waitForEle(UpholidayBgImg, "enabled", null, 10);
				UpholidayBgImg.isDisplayed();
				utils.waitForEle(UpholidayBgtxt, "enabled", null, 10);
				UpholidayBgtxt.isDisplayed();

				System.out.println("Here Background image and text is displaying");
			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean LeaveMonitor() {
		try {
			utils.waitForEle(LeaveMonitor, "enabled", null, 10);

			if (LeaveMonitor.isDisplayed()) {

				utils.waitForEle(MyLeaveBgImg, "enabled", null, 10);
				MyLeaveBgImg.isDisplayed();
				utils.waitForEle(MyLeaveBgtxt, "enabled", null, 10);
				MyLeaveBgtxt.isDisplayed();
				utils.waitForEle(WhosLeave, "enabled", null, 10);
				WhosLeave.click();
				utils.waitForEle(WhoLeaveBgImg, "enabled", null, 10);
				WhoLeaveBgImg.isDisplayed();
				utils.waitForEle(WhosleaveBgtxt, "enabled", null, 10);
				WhosleaveBgtxt.isDisplayed();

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

			utils.waitForEle(Announcements, "enabled", null, 10);

			if (Announcements.isDisplayed()) {

				utils.waitForEle(AnnBgImg, "enabled", null, 10);
				AnnBgImg.isDisplayed();
				utils.waitForEle(AnnBgtxt, "enabled", null, 10);
				AnnBgtxt.isDisplayed();

				System.out.println("Here Background image and text is displaying");
			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean RedirectEmpDashpage() {
		try {
			driver.navigate().to(initBase.URL + "Dashboard/EmployeeDashboard");

			Thread.sleep(11000);
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;

	}

//	Avadh 
//	21/07/20210   //MPD_4763

	public boolean Verifyadmin() {
		try {

			utils.waitForEle(btn_signin, "enabled", null, 10);
			btn_signin.click();

//			utils.waitForEle(lblAdminDash, "enabled", null, 10);
//			lblAdminDash.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean Dashbordbtn() {
		try {
			utils.waitForEle(dashbordbtn, "enabled", null, 10);
			dashbordbtn.click();
//			driver.navigate().to(initBase.URL + "Dashboard/EmployeeDashboard");
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean EmpDashbordbtn() {
		try {

			Thread.sleep(1200);
			utils.waitForEle(empDashboardbtn, "enabled", null, 10);
			empDashboardbtn.click();
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean Filterbtn() {
		try {
			utils.waitForEle(filterbtn, "enabled", null, 20);
			for (int i = 0; i < 4; i++) {
				try {
					filterbtn.click();
					System.out.println("Clicked on attempt " + (i + 1));
					break;
				} catch (Exception clickEx) {
					System.out.println("Click failed on attempt " + (i + 1));
					Thread.sleep(2000);
				}
			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean SearchTypebtn() {
		try {

			utils.waitForEle(searchTypebtn, "enabled", null, 7);
			searchTypebtn.click();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean Selectecode() {
		try {

			utils.waitForEle(selectType, "enabled", null, 7);
			selectType.click();
			selectType.sendKeys("code");
			Thread.sleep(2000);
			selectType.sendKeys(Keys.ENTER);

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean SearchingCode(String user) {
		try {

			utils.waitForEle(searching, "enabled", null, 15);
			searching.click();
			searching.sendKeys(user);

			Thread.sleep(2000);
			Search.click();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean Punchbtn() {
		try {

			utils.waitForEle(closebtn, "enabled", null, 10);
			closebtn.click();

			utils.waitForEle(Punchbtn, "enabled", null, 10);
			Punchbtn.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean clickOnPunchbtn() {
		try {

			if (PunchIn.isDisplayed()) {
				utils.waitForEle(Punchbtn, "enabled", null, 7);
				Punchbtn.click();
			} else {
				PunchOut.click();
			}

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean popupdisplaying() {
		try {

			utils.waitForEle(Donebtn, "enabled", null, 10);
			Donebtn.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean ClickOnDonebtn() {
		try {

			utils.waitForEle(Donebtn, "enabled", null, 10);
			Donebtn.click();
			Thread.sleep(1200);

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean verifyingPunchbtn(String user) {
		try {

//			driver.navigate().refresh();
			Thread.sleep(1200);
			String BeforeRefreshPunchstatus;
			String AfterRfreshPunchstatus;

			if (PunchIn.isDisplayed()) {
				Thread.sleep(1200);
				BeforeRefreshPunchstatus = PunchIn.getText();
				System.out.println("Before Refresh :" + BeforeRefreshPunchstatus);
			} else {
				Thread.sleep(1200);
				BeforeRefreshPunchstatus = PunchOut.getText();
				System.out.println("Before Refresh :" + BeforeRefreshPunchstatus);
			}

			driver.navigate().refresh();
			utils.waitForEle(filterbtn, "enabled", null, 20);
			Thread.sleep(21000);

			Filterbtn();
			Thread.sleep(11000);
			System.out.println("Filter Button is clicked");

			SearchTypebtn();
			Thread.sleep(11000);
			System.out.println("clicked on Search ");

			Selectecode();
			Thread.sleep(11000);
			System.out.println("Selected the code");

			utils.waitForEle(searching, "enabled", null, 15);
			searching.click();
			Thread.sleep(21000);
			System.out.println("clciked on the search code");

			SearchingCode(user);
			System.out.println("Employee Searched");

			for (int i = 0; i < 4; i++) {
				utils.waitForEle(closebtn, "enabled", null, 15);
				closebtn.click();
				System.out.println("Trying to click on close btn :" + i);
				break;
			}

			Thread.sleep(5000);

			if (PunchIn.isDisplayed()) {
				Thread.sleep(1200);
				AfterRfreshPunchstatus = PunchIn.getText();
				System.out.println("After Refresh: " + AfterRfreshPunchstatus);
			} else {
				Thread.sleep(1200);
				AfterRfreshPunchstatus = PunchOut.getText();
				System.out.println("After Refresh: " + AfterRfreshPunchstatus);
			}

			if (BeforeRefreshPunchstatus.equals(AfterRfreshPunchstatus)) {
				System.out.println("Punch status is the same after refresh.");
			} else {
				System.out.println("Punch status changed after refresh.");
			}

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean Logoutbtn() {
		try {

			utils.waitForEle(profilebtn, "enabled", null, 10);
			profilebtn.click();

			utils.waitForEle(logoutbtn, "enabled", null, 10);
			logoutbtn.click();

			Thread.sleep(2000);
//			driver.navigate().refresh();
//			Thread.sleep(2000);

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

}