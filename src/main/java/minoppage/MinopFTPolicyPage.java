package minoppage;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import base.initBase;
import utils.Utils;

public class MinopFTPolicyPage {

	WebDriver driver;
	private static String exceptionDesc;
	Utils utils = new Utils(driver);

	public MinopFTPolicyPage(WebDriver driver) {
		this.driver = driver;
		utils = new Utils(this.driver);
		PageFactory.initElements(driver, this);
	}

	public String getExceptionDesc() {
		return this.exceptionDesc;
	}

//	-------------------------------------------------------------------------------------

//	Page Factory
	@FindBy(xpath = "//span[@id='page_title_name']")
	private WebElement PageTitle;

//	Create Policy Button
	@FindBy(xpath = "//a[@id='btnCreateWorkPolicy']")
	private WebElement policybtn;

//	Policy Name
	@FindBy(xpath = "//input[@id='ConfigurationName']")
	private WebElement policyName;

//	Validation message
	@FindBy(xpath = "//div[@class='toast-message']")
	private WebElement v_msg;

//	Save button
	@FindBy(xpath = "//button[@id='btnSubmit']")
	private WebElement savebtn;

	@FindBy(xpath = "//h4[normalize-space()='Configuration Settings']")
	private WebElement ConfigHead;

//	Range lable 
	@FindBy(xpath = "//div[@class='range-labels']")
	private WebElement range;

	@FindBy(xpath = "//label[normalize-space()='Employee Can Create Task']")
	private WebElement EmpTask;

//	Drop down 
	@FindBy(xpath = "//select[@id='ProofOfWork']")
	private WebElement ddField;

	@FindBy(id = "DefaultRadius")
	WebElement slider;

	@FindBy(xpath = "//img[@id='btnsearch']")
	private WebElement searchbtn;

	@FindBy(xpath = "//a[@class='editclass seagreen_btnnew tooltips']")
	private WebElement editIcon;

	@FindBy(xpath = "//a[@class='previewclass blue_btnnew tooltips']")
	private WebElement viewbtn;

	@FindBy(xpath = "//a[@class='Inactiveclass red_btnnew tooltips']")
	private WebElement inActive;

	@FindBy(xpath = "//a[@class='Activeclass green_btnnew tooltips']")
	private WebElement activeBtn;

//	------------------------------------------------------------------------------

	public boolean GotoFTPolicy() {
		try {

			driver.navigate().to(initBase.URL + "FieldTracking/WorkPolicy");

			utils.waitForEle(PageTitle, "visible", null, 5);
			PageTitle.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	--------------------------------------------------------------------------------

	public boolean PolicyBtn() {
		try {

			utils.waitForEle(policybtn, "visible", null, 5);
			policybtn.click();

			utils.waitForEle(policyName, "visible", null, 5);
			policyName.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	--------------------------------------------------------------------------------

	public boolean validationMsg() {
		try {

			utils.waitForEle(savebtn, "visible", null, 5);
			savebtn.click();

			utils.waitForEle(v_msg, "visible", null, 5);
			v_msg.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	--------------------------------------------------------------------------------

	public boolean PolicyName(String policyname) {
		try {

			utils.waitForEle(policyName, "visible", null, 5);
			policyName.sendKeys(policyname);

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	--------------------------------------------------------------------------------

	public boolean configheading() {
		try {

			utils.waitForEle(ConfigHead, "visible", null, 5);
			ConfigHead.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	--------------------------------------------------------------------------------

	public boolean rangelable() {
		try {

			utils.waitForEle(range, "visible", null, 5);
			range.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------

	public boolean changeRange() {
		try {

			slider.click();
			slider.sendKeys(Keys.END); // goes to max = 1000

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	-------------------------------------------------------------------------

	public boolean EmpTask() {
		try {

			utils.waitForEle(EmpTask, "visible", null, 5);
			EmpTask.isDisplayed();
			EmpTask.click();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	-------------------------------------------------------------------------

	public boolean proofDD() {
		try {

			utils.waitForEle(ddField, "visible", null, 5);
			ddField.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	-------------------------------------------------------------------------

	public boolean Selectproof() {
		try {

			Select select = new Select(ddField);
			select.selectByVisibleText("Photo + Signature");

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	-------------------------------------------------------------------------

	public boolean Savebtn() {
		try {

			utils.waitForEle(savebtn, "visible", null, 5);
			savebtn.click();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	-------------------------------------------------------------------------
@FindBy(xpath = "//input[@placeholder='Search']")
private WebElement searching ;
	
	public boolean Searchbtn(String policyname) {
		try {

			utils.waitForEle(searchbtn, "visible", null, 5);
			searchbtn.click();
			Thread.sleep(1000);
			searching.sendKeys(policyname);

			utils.waitForEle(editIcon, "visible", null, 5);
			editIcon.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	-------------------------------------------------------------------------

	public boolean Editicon() {
		try {

			utils.waitForEle(editIcon, "visible", null, 5);
			editIcon.click();

			utils.waitForEle(savebtn, "visible", null, 10);
			savebtn.click();

			utils.waitForEle(v_msg, "visible", null, 5);
			v_msg.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	-------------------------------------------------------------------------

	public boolean searching() {
		try {

			utils.waitForEle(searchbtn, "visible", null, 5);
			searchbtn.click();
			searching.sendKeys("AutoFT");

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	-------------------------------------------------------------------------

	public boolean viewBtn() {
		try {

			utils.waitForEle(viewbtn, "visible", null, 5);
			viewbtn.isEnabled();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	-------------------------------------------------------------------------

	public boolean ActiveInActivebtn() {
		try {

			utils.waitForEle(inActive, "visible", null, 10);
			inActive.isDisplayed();
			inActive.click();

			utils.waitForEle(activeBtn, "visible", null, 10);
			activeBtn.isDisplayed();
			activeBtn.click();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	-------------------------------------------------------------------------
	
	public boolean DeleteExixstingDAta() {
		try {
			utils = new Utils(driver);

			utils.updateMYSQL(initBase.mySQLString, "USE qam73be;");
			utils.updateMYSQL(initBase.mySQLString, "SET SQL_SAFE_UPDATES=0;");

			// Expense Request
			utils.updateMYSQL(initBase.mySQLString,
					"DELETE FROM qam73be.tblfield_work_policy " + "WHERE PolicyName = 'AutoFT Policy';");

		} catch (Exception e) {
			exceptionDesc = e.getMessage();
			return false;
		}
		return true;
	}


}
