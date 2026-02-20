package minoppage;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.initBase;
import utils.Utils;

// Avadh

public class MinopEMS_ExpenseReqPage {

	private static WebDriver driver;
	private static String exceptionDesc;
	Utils utils = new Utils(driver);

	public MinopEMS_ExpenseReqPage(WebDriver driver) {
		this.driver = driver;
		utils = new Utils(this.driver);
		PageFactory.initElements(driver, this);
	}

	public String getExceptionDesc() {
		return this.exceptionDesc;
	}

//	----------------------------------------------------------------------------------------
//	Page Factory 

//	Page Heading
	@FindBy(xpath = "//span[@id='page_title_name']")
	private WebElement PageTitle;

//	Add Expense Request button
	@FindBy(xpath = "//a[@id='ExpRequest']")
	private WebElement AddReqBtn;

	@FindBy(xpath = "//h4[normalize-space()='Expense Request']")
	private WebElement ReqHeading;

//	Add Expense Request button
	@FindBy(xpath = "//button[@id='btnExprequest']")
	private WebElement SaveBtn;

//	Validation message
	@FindBy(xpath = "//div[@class='toast-message']")
	private WebElement VelidationMsg;

//	Site Location verifying
	@FindBy(xpath = "//label[normalize-space()='Site Location']")
	private WebElement SelectSiteOption;

	@FindBy(xpath = "//span[@id='select2-State-container']")
	private WebElement SelectState;

//	Expense Type
	@FindBy(xpath = "//select[@id='TripCategory']")
	private WebElement ExpenseType;

	@FindBy(xpath = "//option[@value='10002']")
	private WebElement SelectOption;

	@FindBy(xpath = "//label[normalize-space()='HO']")
	private WebElement HoOption;

//	Expense Date
	@FindBy(xpath = "//input[@id='ExpDate']")
	private WebElement ExpDate;

//	Select Expense Date
	@FindBy(xpath = "//td[@class='day'][normalize-space()='2']")
	private WebElement SelectDate;

//	Description
	@FindBy(xpath = "//textarea[@id='ExpDesc']")
	private WebElement Description;

//	Amount 
	@FindBy(xpath = "//input[@id='ExAmount']")
	private WebElement Amount;

//	Amount 
	@FindBy(xpath = "//input[@id='ExTitle']")
	private WebElement ExpTitle;

//	//	Uploading file
	@FindBy(id = "FileUpload")
	private WebElement UploadExpbtn;

//	Background image
	@FindBy(xpath = "//img[@alt='Nodata Found Icon']")
	private WebElement BgImg;

	@FindBy(xpath = "//a[@id='addMore']")
	private WebElement Addmorebtn;

	@FindBy(xpath = "//div[@id='er_details__boxdetail_2']//button[@id='Ec']")
	private WebElement closeExpBtn;

//	----------------------------------------------------------------------------------------

//	Redirect to page
	public boolean GotoExpReqPage() {
		try {

			driver.navigate().to(initBase.URL + "ExpenseRequestMaster/ExpenseRequest");
			utils.waitForEle(PageTitle, "visible", null, 5);
			PageTitle.isDisplayed();

			System.out.println("Request page is displaying");

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

// ---------------------------------------------------------------------------------------------

//	Add Expense Request button
	public boolean AddReqBtn() {
		try {

			utils.waitForEle(AddReqBtn, "visible", null, 5);
			AddReqBtn.click();

			utils.waitForEle(ReqHeading, "visible", null, 5);
			ReqHeading.isDisplayed();

			System.out.println("Add Expense Request is clickable");

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------------------------

//	Save button 
	public boolean SaveBtn() {
		try {

			utils.waitForEle(SaveBtn, "visible", null, 5);
			SaveBtn.click();

			utils.waitForEle(VelidationMsg, "visible", null, 5);
			String Actualmsg = VelidationMsg.getText();
			String Expectedmsg = "Please enter Expense Date.";

			if (Actualmsg.equalsIgnoreCase(Expectedmsg)) {
				System.out.println("Validation message is displaying properly");
			}

			System.out.println("Policy page is displaying");

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

// ---------------------------------------------------------------------------------------------

//	Add Expense Type
	public boolean ExpenseType() {
		try {

			utils.waitForEle(ExpenseType, "visible", null, 5);
			ExpenseType.click();

			utils.waitForEle(SelectOption, "visible", null, 5);
			SelectOption.click();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

// --------------------------------------------------------------------------------------------------

//	Verifying State & City [select site Option]
	public boolean Location() {
		try {

			utils.waitForEle(SelectSiteOption, "visible", null, 5);
			SelectSiteOption.click();

			utils.waitForEle(SelectState, "visible", null, 5);
			SelectState.isDisplayed();

			utils.waitForEle(HoOption, "visible", null, 5);
			HoOption.click();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------------------------------

//	Enter All those details
	public boolean EnterExpenseDetails(String description, String amount, String title) {
		try {

			Thread.sleep(1200);
			utils.waitForEle(ExpDate, "visible", null, 10);
			ExpDate.click();

			utils.waitForEle(SelectDate, "visible", null, 10);
			SelectDate.click();

			utils.waitForEle(Description, "visible", null, 5);
			Description.sendKeys(description);

			utils.waitForEle(Amount, "visible", null, 5);
			Amount.sendKeys(amount);

			utils.waitForEle(ExpTitle, "visible", null, 5);
			ExpTitle.sendKeys(title);

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	Uploading File
	public boolean UploadExpense() {
		try {
			utils.waitForEle(UploadExpbtn, "enabled", null, 10);

			// Ensure it's visible for Selenium
			((JavascriptExecutor) driver).executeScript(
					"arguments[0].style.display='block'; arguments[0].style.opacity='1'; arguments[0].removeAttribute('hidden');",
					UploadExpbtn);

			String filePath = "C:\\Users\\MN001772\\Downloads\\initBase.pdf";
			UploadExpbtn.sendKeys(filePath);
			System.out.println("✅ File path sent: " + filePath);

			System.out.println("✅ File upload triggered successfully.");
			return true;
		} catch (Exception e) {
			exceptionDesc = e.getMessage();
			e.printStackTrace();
			return false;
		}
	}

//	----------------------------------------------------------------------------------------------------

//	Add more expense
	public boolean AddMoreExpense() {
		try {

			utils.waitForEle(Addmorebtn, "visible", null, 5);
			Addmorebtn.click();

			utils.waitForEle(closeExpBtn, "visible", null, 5);
			closeExpBtn.isDisplayed();
			closeExpBtn.click();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------------------------------

//	Save button 
	public boolean Savebtn() {
		try {

			utils.waitForEle(SaveBtn, "visible", null, 5);
			SaveBtn.click();

			utils.waitForEle(BgImg, "visible", null, 5);

			if (BgImg.isDisplayed() == false) {
				System.out.println("Expense reques is created successfully");

			}

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------------------------------

	@FindBy(xpath = "//td[@class='downloadDoc']")
	private WebElement vireReceiptbtn;

// View Receipt button
	public boolean ViewReceipt() {
		try {

//			driver.navigate().to(initBase.URL + "ExpenseRequestMaster/ExpenseRequest");
			Thread.sleep(1200);

			utils.waitForEle(vireReceiptbtn, "visible", null, 5);
			vireReceiptbtn.isEnabled();

			System.out.println("View receipt button is working properly");
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------------------------------

//	View Expense Button
	@FindBy(xpath = "//a[@id='ViewTripReq_btn']")
	private WebElement ViewExpensebtn;

// Back Button
	@FindBy(xpath = "//a[@id='closebtn']")
	private WebElement Backbtn;

	// View Expense Button
	public boolean ViewExpense() {
		try {

			utils.waitForEle(ViewExpensebtn, "visible", null, 5);
			ViewExpensebtn.click();

			System.out.println("View Expense button is working properly");
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//		----------------------------------------------------------------------------------------------------

	// View Expense Button
	public boolean VerifyExpenseData() {
		try {

			utils.waitForEle(Backbtn, "visible", null, 5);
			Thread.sleep(1200);
			Backbtn.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------------------------------

	// Back Button
	public boolean BackButton() {
		try {

			utils.waitForEle(Backbtn, "visible", null, 5);
			Backbtn.click();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------------------------------

	@FindBy(xpath = "//td[@class='green_font']")
	private WebElement ActualReqStatus;

//		Verifying status
	public boolean VerifyingStatus() {
		try {

			driver.navigate().to(initBase.URL + "ExpenseRequestMaster/ExpenseRequest");
			utils.waitForEle(PageTitle, "visible", null, 5);
			PageTitle.isDisplayed();

			utils.waitForEle(ActualReqStatus, "visible", null, 5);

			String actualStatus = ActualReqStatus.getText().trim();
			String expectedStatus = "Approved";

			if (actualStatus.equalsIgnoreCase(expectedStatus)) {
				System.out.println("User Request is approved successfully");

			} else {
				System.out.println("User Request is NOT approved successfully" + actualStatus);

			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	-----------------------------------------------------------------------------------------------------------------

}
