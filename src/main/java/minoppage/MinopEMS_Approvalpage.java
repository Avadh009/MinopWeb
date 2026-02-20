package minoppage;

import org.openqa.selenium.Keys;

// Avadh
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.initBase;
import utils.Utils;

public class MinopEMS_Approvalpage {

	private static WebDriver driver;
	private static String exceptionDesc;
	Utils utils = new Utils(driver);

	public MinopEMS_Approvalpage(WebDriver driver) {
		this.driver = driver;
		utils = new Utils(this.driver);
		PageFactory.initElements(driver, this);
	}

	public String getExceptionDesc() {
		return this.exceptionDesc;
	}

//	----------------------------------------------------------------------------------------
//	Page Factory 
//	Approval flow element
	@FindBy(xpath = "//li[@data-menu='ExpensePreparation']")
	private WebElement EMS_Menu;

	@FindBy(xpath = "//span[@id='page_title_name']")
	private WebElement PageTitle;

	@FindBy(xpath = "//a[@id='AddApprovalflowBtn']")
	private WebElement Appflowbtn;

//	Save button in appflow
	@FindBy(xpath = "//button[@id='btnSaveApprovalFlow']")
	private WebElement Savebtn;

	@FindBy(xpath = "//div[@class='toast-message']")
	private WebElement Validationmsg;

	@FindBy(xpath = "//input[@id='Approval_flow_name']")
	private WebElement FlowName;

//	level 1
	@FindBy(xpath = "//select[@id='ApproveLvl1']")
	private WebElement Level_1;

	@FindBy(xpath = "//select[@id='ApproveLvl1']//option[@value='1'][normalize-space()='Department HOD']")
	private WebElement Select_Level_1;

//	level 2
	@FindBy(xpath = "//select[@id='ApproveLvl2']")
	private WebElement Level_2;

	@FindBy(xpath = "//select[@id='ApproveLvl2']//option[@value='2'][normalize-space()='Reporting To']")
	private WebElement Select_Level_2;

//	level 3 
	@FindBy(xpath = "//input[@id='ApproveEmp']")
	private WebElement Level_3;

	@FindBy(xpath = "//ul[contains(@class,'ui-autocomplete')]//li[contains(text(),'Geeta(852)')]")
	private WebElement Name;

//	Seach button
	@FindBy(id = "btnsearch1")
	private WebElement Searchbtn;

//	search flow name
	@FindBy(xpath = "//th[2]//input[1]")
	private WebElement Seaching;

//	edit approval flow
	@FindBy(xpath = "//a[@id='btnEdit']")
	private WebElement Editbtn;

//	Inactive Button
	@FindBy(xpath = "//a[@id='btnDelete']")
	private WebElement CrossBtn;

//	Popup Yes Button
	@FindBy(xpath = "//button[normalize-space()='Yes']")
	private WebElement Yesbtn;

//	Active button
	@FindBy(xpath = "//a[@id='btnActive']")
	private WebElement Rightbtn;

//	Policy Count
	@FindBy(xpath = "//a[@class='assign_policy_count']")
	private WebElement PolicyCount;

//	--------------------------------------------------------------------------------------------

	public boolean VerifyMenu() {
		try {

			utils.waitForEle(EMS_Menu, "visible", null, 5);
			EMS_Menu.isDisplayed();
			System.out.println("EMS menu is displaying");

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	-------------------------------------------------------------------

	public boolean ApprovalFlowBtn() {
		try {

			driver.navigate().to(initBase.URL + "EMSApprovalFlow/ApprovalFlow");
			utils.waitForEle(PageTitle, "visible", null, 5);
			PageTitle.isDisplayed();
			System.out.println("Approval Flow is displaying");

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}
// ----------------------------------------------------------------------------

	public boolean AddAppFlowBtn() {
		try {

			utils.waitForEle(Appflowbtn, "visible", null, 5);
			Appflowbtn.click();
			utils.waitForEle(Savebtn, "visible", null, 5);
			Savebtn.isDisplayed();
			System.out.println("User click on Add Approvalflow button");

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

// ---------------------------------------------------------------------------------

	public boolean ValidationMsg() {
		try {

			utils.waitForEle(Savebtn, "visible", null, 5);
			Savebtn.click();
			utils.waitForEle(Validationmsg, "visible", null, 5);
			String Actualmsg = Validationmsg.getText();
			String Expectedmsg = "Please enter Approval Flow Title.";

			if (Actualmsg.equalsIgnoreCase(Expectedmsg)) {
				System.out.println("Validation message is displaying properly");
			}

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}
 
//	------------------------------------------------------------------------------------

	public boolean AddDetails(String flowName, String empName) {
		try {

//			Entering flow name
			utils.waitForEle(FlowName, "visible", null, 5);
			FlowName.sendKeys(flowName);

//			Approval Level
			utils.waitForEle(Level_1, "visible", null, 10);
			Level_1.click();
			Select_Level_1.click();

//			Approval Leve2
			utils.waitForEle(Level_2, "visible", null, 10);
			Level_2.click();
			Select_Level_2.click();

//			Approval Leve3
			utils.waitForEle(Level_3, "visible", null, 10);
			Level_3.sendKeys(empName);
			Thread.sleep(1200);
			utils.waitForEle(Name, "visible", null, 10);
			Name.click();

			Thread.sleep(1200);
//			Save Button
			Savebtn.click();

			System.out.println("Approval flow created successfully");

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	------------------------------------------------------------------------------------------

	public boolean EditAppFlow(String flowName) {
		try {

			utils.waitForEle(Searchbtn, "visible", null, 10);
			Searchbtn.click();
			Seaching.sendKeys(flowName);

			utils.waitForEle(Editbtn, "visible", null, 10);
			Editbtn.click();

			utils.waitForEle(Savebtn, "visible", null, 10);
			Savebtn.isDisplayed();
			Savebtn.click();

			utils.waitForEle(Validationmsg, "visible", null, 10);
			String Actualmsg = Validationmsg.getText();
			String Expectedmsg = "ApprovalFlow Updated Successfully";

			if (Actualmsg.equalsIgnoreCase(Expectedmsg)) {
				System.out.println("Updated message is displaying properly");
			}else {
				System.out.println(Actualmsg);
			}

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	--------------------------------------------------------------------------------------------------

	public boolean InActiveflow(String flowName) {
		try {

			utils.waitForEle(Searchbtn, "visible", null, 10);
			Searchbtn.click();
			Seaching.sendKeys(flowName);

			utils.waitForEle(CrossBtn, "visible", null, 10);
			CrossBtn.click();

			utils.waitForEle(Yesbtn, "visible", null, 10);
			Yesbtn.click();

			utils.waitForEle(Validationmsg, "visible", null, 10);
			String Actualmsg = Validationmsg.getText();
			String Expectedmsg = "InActive Successfully";

			if (Actualmsg.equalsIgnoreCase(Expectedmsg)) {
				System.out.println("Validation message is displaying properly");
			}else {
				System.out.println(Actualmsg);
			}

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	--------------------------------------------------------------------------------------------------

	public boolean InToActiveflow(String flowName) {
		try {

			utils.waitForEle(Searchbtn, "visible", null, 10);
			Searchbtn.click();
			Seaching.sendKeys(flowName);

			utils.waitForEle(Rightbtn, "visible", null, 10);
			Rightbtn.click();

			utils.waitForEle(Validationmsg, "visible", null, 10);
			String Actualmsg = Validationmsg.getText();
			String Expectedmsg = "Activate Successfully";

			if (Actualmsg.equalsIgnoreCase(Expectedmsg)) {
				System.out.println("Activate Successfully");
			}else {
				System.out.println(Actualmsg);
			}

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	--------------------------------------------------------------------------------------------------

	public boolean ApprovalPage_VeryfyPolicy(String flowName) {
		try {

			ApprovalFlowBtn();

			utils.waitForEle(Searchbtn, "visible", null, 10);
			Searchbtn.click();
			Seaching.sendKeys(flowName);

			utils.waitForEle(PolicyCount, "visible", null, 10);
			String ActualCount = PolicyCount.getText();
			String ExpectedCount = "1";

			if (ActualCount.equalsIgnoreCase(ExpectedCount)) {
				System.out.println("Policy Is displaying in Approval Flow page");
			}

//		-----------------------------------------------------------------------------------------------------

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

}
