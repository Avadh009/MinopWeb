package minoppage;

import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.initBase;
import utils.Utils;

//Avadh

public class MinopEMS_ReviewExpPage {

	private static WebDriver driver;
	private static String exceptionDesc;
	Utils utils = new Utils(driver);

	public MinopEMS_ReviewExpPage(WebDriver driver) {
		this.driver = driver;
		utils = new Utils(this.driver);
		PageFactory.initElements(driver, this);
	}

	public String getExceptionDesc() {
		return this.exceptionDesc;
	}

//	----------------------------------------------------------------------------------------
//	Page Factory Elements

//	Page Heading
	@FindBy(xpath = "//span[@id='page_title_name']")
	private WebElement PageTitle;

//	Search Method
	@FindBy(xpath = "//img[@id='btnsearch1']")
	private WebElement Searchbtn;

//	searchName
	@FindBy(xpath = "//th[5]//input[1]")
	private WebElement AdminSearchName;

//	Admin [3rd level] searchName
	@FindBy(xpath = "//th[2]//input[1]")
	private WebElement SearchName;

//	Searching user name
	@FindBy(xpath = "//td[@class='EmpName']")
	private WebElement UserName;

//	Action Button
	@FindBy(xpath = "//a[@id='Approve_Btn']")
	private WebElement Actionbtn;

//	Approve Button
	@FindBy(xpath = "//a[@id='Send_Approve_Btn']")
	private WebElement Approvebtn;

//	Pop-up Yes button
	@FindBy(xpath = "//button[normalize-space()='Yes']")
	private WebElement Yesbtn;

//	Admin Approve button
	@FindBy(xpath = "//button[contains(@class,'approve_btn')]")
	private WebElement AdminApprovebtn;

//	-------------------------------------------------------------------------------------

//	Redirect to page
	public boolean GotoReviewExpReqPage() {
		try {

			driver.navigate().to(initBase.URL + "ExpenseRequestMaster/ReviewExpense");
			utils.waitForEle(PageTitle, "visible", null, 5);
			PageTitle.isDisplayed();

			System.out.println("Expense Review page is displaying");

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean SearchBtn(String empName) {
		try {

			utils.waitForEle(Searchbtn, "visible", null, 5);
			Searchbtn.click();

			utils.waitForEle(SearchName, "visible", null, 5);
			SearchName.sendKeys(empName);

			utils.waitForEle(UserName, "visible", null, 5);
			String userName = UserName.getText();

			String Uname = "Krish";

			if (userName.equals(Uname)) {
				System.out.println("Expense request is displaying");
			} else {
				System.out.println("Expense request is not displaying");
			}

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	------------------------------------------------------------------------------------------

	public boolean ActionRequest() {
		try {

			utils.waitForEle(Actionbtn, "visible", null, 5);
			Actionbtn.click();

			utils.waitForEle(Approvebtn, "visible", null, 5);
			Approvebtn.click();

			utils.waitForEle(Yesbtn, "visible", null, 5);
			Yesbtn.click();

			Actionbtn.isDisplayed();

			System.out.println("User able to approve the request");

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	--------------------------------------------------------------------------------------------------------

	public boolean DeleteExixstingDAta() {
		try {
			utils = new Utils(driver);

			utils.updateMYSQL(initBase.mySQLString, "USE min8b5e;");
			utils.updateMYSQL(initBase.mySQLString, "SET SQL_SAFE_UPDATES=0;");

			// Expense Request
			utils.updateMYSQL(initBase.mySQLString,
					"DELETE FROM min8b5e.tbl_expense_requestmaster " + "WHERE EmpName = 'Krish';");

			// Delete Approval Flow
			utils.updateMYSQL(initBase.mySQLString,
					"DELETE FROM min8b5e.tbl_expe_approvalflowmaster " + "WHERE FlowTitle = 'Automation EMS';");

			// Delete Employees assigned to policies
			utils.updateMYSQL(initBase.mySQLString,
					"DELETE FROM min8b5e.tbl_expe_policyassign_employee " + "WHERE PolicyID IN ( "
							+ " SELECT ExpPolicyID FROM min8b5e.tbl_expe_policy_request_master "
							+ " WHERE PolicyName IN ('Test Automation', 'Test Travel Automation')" + ");");

			// Delete Policy records
			utils.updateMYSQL(initBase.mySQLString, "DELETE FROM min8b5e.tbl_expe_policy_request_master "
					+ "WHERE PolicyName IN ('Test Automation', 'Test Travel Automation');");

		} catch (Exception e) {
			exceptionDesc = e.getMessage();
			return false;
		}
		return true;
	}

}
