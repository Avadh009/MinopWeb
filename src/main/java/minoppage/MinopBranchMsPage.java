package minoppage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

//import com.codoid.products.fillo.Select;
import org.openqa.selenium.support.ui.Select;

import base.initBase;
import utils.Utils;

public class MinopBranchMsPage {

	WebDriver driver;
	private static String exceptionDesc;
	Utils utils = new Utils(driver);

	public MinopBranchMsPage(WebDriver driver) {
		this.driver = driver;
		utils = new Utils(this.driver);
		PageFactory.initElements(driver, this);
	}

	public String getExceptionDesc() {
		return this.exceptionDesc;
	}

//	-----------------------------------------------------------------------------------------------------
//	Page Factory 
	@FindBy(xpath = "//span[@id='page_title_name']")
	private WebElement PageTitle;

//	Add branch button
	@FindBy(xpath = "//a[@id='Add']")
	private WebElement Addbranchbtn;

//	Add close button
	@FindBy(xpath = "//div[@id='frmpopup']//button[@type='button'][normalize-space()='×']")
	private WebElement closeBtn;

//	save button
	@FindBy(xpath = "//button[@id='btnmainsubmit']")
	private WebElement Savebtn;

	@FindBy(xpath = "//select[@class='form-control input-sm field_error']")
	private WebElement Validation_msg;

//	Company Field
	@FindBy(xpath = "//select[@id='CompanyID']")
	private WebElement Companyfield;

//	Branch Field
	@FindBy(xpath = "//input[@id='BranchName']")
	private WebElement Branchfield;

//	Address Field
	@FindBy(xpath = "//textarea[@id='BranchAddress']")
	private WebElement Addressfield;

//	Verifying Branch

//	search
	@FindBy(xpath = "//img[@id='btnsearch1']")
	private WebElement Searchbtn;

//	Searching Branch
	@FindBy(xpath = "//input[@data-column='BranchName']")
	private WebElement Searchbranch;

//	Branch Edit button
	@FindBy(xpath = "//a[@class='editclass btn btn-xs seagreen_btnnew tooltips']")
	private WebElement Editbranchbtn;

//	-----------------------------------------------------------------------------------------------------

	public boolean GotoBranchPage() {
		try {

			driver.navigate().to(initBase.URL + "MasterData/BranchMaster");
			utils.waitForEle(PageTitle, "visible", null, 5);
			PageTitle.isDisplayed();

			System.out.println("Branch page is displaying");

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------------------

	public boolean AddBranchBtn() {
		try {

			utils.waitForEle(Addbranchbtn, "visible", null, 5);
			Addbranchbtn.isEnabled();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------------------

	public boolean BranchBtn() {
		try {

			utils.waitForEle(Addbranchbtn, "visible", null, 5);
			Addbranchbtn.click();
			closeBtn.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------------------

	public boolean ValidationMsg() {
		try {

			utils.waitForEle(Savebtn, "visible", null, 5);
			Savebtn.click();

			utils.waitForEle(Validation_msg, "visible", null, 10);
			Validation_msg.isDisplayed();
			Thread.sleep(1200);

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------------------

	public boolean SelectCompany(String comapnyName) {
		try {

			utils.waitForEle(Companyfield, "visible", null, 5);
			Companyfield.click();

//			Companyfield.sendKeys(comapnyName);
			Select select = new Select(Companyfield);
			select.selectByVisibleText("AimVision");

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------------------

	public boolean AnotherAllField(String branchName, String address) {
		try {

			utils.waitForEle(Branchfield, "visible", null, 5);
			Branchfield.click();
			Branchfield.sendKeys(branchName);

			utils.waitForEle(Addressfield, "visible", null, 5);
			Addressfield.click();
			Addressfield.sendKeys(address);

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------------------

	public boolean SaveBtn() {
		try {

			utils.waitForEle(Savebtn, "visible", null, 5);
			Savebtn.click();
			PageTitle.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------------------

	public boolean VerifyingBranch(String branchName) {
		try {

			utils.waitForEle(Searchbtn, "visible", null, 5);
			Searchbtn.click();

			utils.waitForEle(Searchbranch, "visible", null, 5);
			Searchbranch.sendKeys(branchName);

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	--------------------------------------------------------------------------------------

	public boolean EditBranch() {
		try {

			utils.waitForEle(Editbranchbtn, "visible", null, 5);
			Editbranchbtn.click();
			Thread.sleep(1200);
			if (Savebtn.isDisplayed() == false) {
				Editbranchbtn.click();
			}
			utils.waitForEle(Savebtn, "visible", null, 5);
			Savebtn.click();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------------------

	public boolean DeleteExixstingDAta() {
		try {
			utils = new Utils(driver);

			utils.updateMYSQL(initBase.mySQLString, "USE qam73be;");
			utils.updateMYSQL(initBase.mySQLString, "SET SQL_SAFE_UPDATES=0;");

			// Expense Request
			utils.updateMYSQL(initBase.mySQLString,
					"DELETE FROM qam73be.tblbranchmaster " + "WHERE BranchName = 'AB Branch';");

		} catch (Exception e) {
			exceptionDesc = e.getMessage();
			return false;
		}
		return true;
	}

}
