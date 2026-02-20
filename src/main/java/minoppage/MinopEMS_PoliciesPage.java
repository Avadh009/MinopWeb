package minoppage;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.initBase;
import utils.Utils;

//Avadh

public class MinopEMS_PoliciesPage {

	private static WebDriver driver;
	private static String exceptionDesc;
	Utils utils = new Utils(driver);

	public MinopEMS_PoliciesPage(WebDriver driver) {
		this.driver = driver;
		utils = new Utils(this.driver);
		PageFactory.initElements(driver, this);
	}

	public String getExceptionDesc() {
		return this.exceptionDesc;
	}

//	----------------------------------------------------------------------------------------
//	Page Factory 
	@FindBy(xpath = "//span[@id='page_title_name']")
	private WebElement PageTitle;

//	Add Policy button
	@FindBy(xpath = "//a[@id='AddPolicyBtn']")
	private WebElement AddPolicybtn;

//	Save Policy Button
	@FindBy(xpath = "//button[@id='BtnSubmitPolicy']")
	private WebElement SavePolicyBtn;

//	
	@FindBy(xpath = "//div[@class='toast toast-error']")
	private WebElement ValidationMsg;

//	Policy Name
	@FindBy(xpath = "//input[@id='PolicyName']")
	private WebElement PolicyName;

//	Click on Calendar
	@FindBy(xpath = "//i[@class='fa-light fa-calendar-days']")
	private WebElement EffectiveDate;

//	Select Date
	@FindBy(xpath = "//td[@class='day'][normalize-space()='1']")
	private WebElement SelectDate;

//	Approve till days
	@FindBy(xpath = "//span[@id='select2-App_till-container']")
	private WebElement ApprovalTill;

	@FindBy(xpath = "//input[@role='textbox']")
	private WebElement Searching;

//	Approvalflow field
	@FindBy(xpath = "//span[@id='select2-Approvaflow-container']")
	private WebElement Approvalflowbtn;

//	Uploading file
	@FindBy(id = "FileUpload")
	private WebElement Uploadbtn;

//	Assign policy branch 
	@FindBy(xpath = "(//button[contains(@class, 'multiselect dropdown-toggle')])[1]")
	private WebElement Branchbtn;

//	Branch searching
	@FindBy(xpath = "//input[@class='form-control multiselect-search']")
	private WebElement SearchBranch;
//	Checkbox
	@FindBy(xpath = "//input[@value='24624']")
	private WebElement CheckBox;

//	Travell adio button
	@FindBy(xpath = "//label[normalize-space()='Travel']//span")
	private WebElement TravelBtn;

	@FindBy(id = "btnsearch1")
	private WebElement Searchbtn;

//	search flow name
	@FindBy(xpath = "//th[8]//input[1]")
	private WebElement Seaching;

//	----------------------------------------------------------------------------------------

	public boolean GotoPolicyPage() {
		try {

			driver.navigate().to(initBase.URL + "ExpensePreparation/Policies");
			utils.waitForEle(PageTitle, "visible", null, 5);
			PageTitle.isDisplayed();

			System.out.println("Policy page is displaying");

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------------------

	public boolean AddPolicyBtn() {
		try {

			utils.waitForEle(AddPolicybtn, "visible", null, 5);
			AddPolicybtn.click();
			utils.waitForEle(SavePolicyBtn, "visible", null, 5);
			SavePolicyBtn.isDisplayed();

			System.out.println("Add Policy page is displayed");

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	------------------------------------------------------------------------------------------

	public boolean ValidationMsg() {
		try {

			utils.waitForEle(SavePolicyBtn, "visible", null, 5);
			SavePolicyBtn.click();

			utils.waitForEle(ValidationMsg, "visible", null, 5);
			String Actualmsg = ValidationMsg.getText();
			String Expectedmsg = "Please enter PolicyName.";

			if (Actualmsg.equalsIgnoreCase(Expectedmsg)) {
				System.out.println("Validation message is displaying properly");
			}

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	------------------------------------------------------------------------------------------

	public boolean AddPolicyDetails(String policyName) {
		try {

			utils.waitForEle(PolicyName, "visible", null, 5);
			PolicyName.sendKeys(policyName);

			utils.waitForEle(EffectiveDate, "visible", null, 5);
			EffectiveDate.click();

			utils.waitForEle(SelectDate, "visible", null, 5);
			SelectDate.click();

			utils.waitForEle(ApprovalTill, "visible", null, 5);
			ApprovalTill.click();

			utils.waitForEle(Searching, "visible", null, 5);
			Searching.sendKeys("30", Keys.ENTER);

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	---------------------------------------------------------------------------------------------

	public boolean EnterAppflow(String flowName) {
		try {

			utils.waitForEle(Approvalflowbtn, "visible", null, 5);
			Approvalflowbtn.click();

			utils.waitForEle(Searching, "visible", null, 10);
			Searching.sendKeys(flowName, Keys.ENTER);

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	--------------------------------------------------------------------------------------------

	public boolean UploadPolicy() {
		try {
			utils.waitForEle(Uploadbtn, "enabled", null, 10);

			// Ensure it's visible for Selenium
			((JavascriptExecutor) driver).executeScript(
					"arguments[0].style.display='block'; arguments[0].style.opacity='1'; arguments[0].removeAttribute('hidden');",
					Uploadbtn);

			String filePath = "C:\\Users\\MN001772\\Downloads\\initBase.pdf";
			Uploadbtn.sendKeys(filePath);
			System.out.println("✅ File path sent: " + filePath);

			System.out.println("✅ File upload triggered successfully.");
			return true;
		} catch (Exception e) {
			exceptionDesc = e.getMessage();
			e.printStackTrace();
			return false;
		}
	}

//	-------------------------------------------------------------------------------------------------

	public boolean AssignPolicy(String assignBranch) {
		try {

			utils.waitForEle(Branchbtn, "visible", null, 5);
			Branchbtn.click();

			utils.waitForEle(SearchBranch, "visible", null, 10);
			SearchBranch.sendKeys(assignBranch);

			utils.waitForEle(CheckBox, "visible", null, 10);
			CheckBox.click();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	-----------------------------------------------------------------------------------------------

	public boolean SavePolicy() {
		try {

			utils.waitForEle(SavePolicyBtn, "visible", null, 5);
			SavePolicyBtn.click();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	-------------------------------------------------------------------------------------------

	public boolean TravelPolicy(String policyName, String flowName, String assignBranch) {
		try {

			GotoPolicyPage();
			AddPolicyBtn();

			utils.waitForEle(TravelBtn, "visible", null, 5);
			TravelBtn.click();

			AddPolicyDetails(policyName);
			EnterAppflow(flowName);
			UploadPolicy();
			AssignPolicy(assignBranch);
			SavePolicy();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	-------------------------------------------------------------------------------------------

	@FindBy(xpath = "//tr[@class='gradeX odd']//a[@class='employeeCount']")
	private WebElement PolicyEMPCount;

	public boolean VerifyEmp(String policyName) {
		try {

			utils.waitForEle(Searchbtn, "visible", null, 10);
			Searchbtn.click();
			Thread.sleep(1200);
			Seaching.sendKeys(policyName);

			utils.waitForEle(PolicyEMPCount, "visible", null, 10);
			String ActualPolicyCount = PolicyEMPCount.getText();
			String ExpectedPolicyCount = "3";

			if (ActualPolicyCount.equalsIgnoreCase(ExpectedPolicyCount)) {
				System.out.println("Employee is displaying");
			}

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

}
