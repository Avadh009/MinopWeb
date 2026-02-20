package minoppage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.initBase;
import utils.Utils;

//  Avadh

public class MinopEMS_ExpenseCategoryPage {

	private static WebDriver driver;
	private static String exceptionDesc;
	Utils utils = new Utils(driver);

	public MinopEMS_ExpenseCategoryPage(WebDriver driver) {
		this.driver = driver;
		utils = new Utils(this.driver);
		PageFactory.initElements(driver, this);
	}

	public String getExceptionDesc() {
		return this.exceptionDesc;
	}

//	----------------------------------------------------------------------------------------
//	Page Factory 

//	Page Title
	@FindBy(xpath = "//span[@id='page_title_name']")
	private WebElement PageTitle;

//	Add Expense category
	@FindBy(xpath = "//a[@id='AddcategorymasterBtn']")
	private WebElement AddExpenceBtn;

//	Add Expense category Name
	@FindBy(xpath = "//input[@id='txtcategoryname']")
	private WebElement CategoryName;

//	Add Expense category Description
	@FindBy(xpath = "//input[@id='txtDescription']")
	private WebElement CategoryDiscription;

//	Save button
	@FindBy(xpath = "//button[@id='btnSavecategory']")
	private WebElement SaveBtn;

//	Search Button
	@FindBy(xpath = "//img[@id='btnsearch']")
	private WebElement SearchBtn;
//	Searching Button
	@FindBy(xpath = "//input[@placeholder='Search']")
	private WebElement SearchingBtn;
	
//	Edit Expense
	@FindBy(xpath = "//a[@class='editclass btn btn-xs seagreen_btnnew tooltips']")
	private WebElement EditBtn;

//	----------------------------------------------------------------------------------------

	public boolean GoToExpenceCategory() {
		try {

			driver.navigate().to(initBase.URL + "EMS/ExpenseCategoryMaster");
			utils.waitForEle(PageTitle, "visible", null, 5);
			PageTitle.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------------------

	public boolean addExpenceBtn(String expenseCategory) {
		try {

			utils.waitForEle(AddExpenceBtn, "visible", null, 5);
			AddExpenceBtn.click();

			utils.waitForEle(CategoryName, "visible", null, 5);
			CategoryName.sendKeys(expenseCategory);

			utils.waitForEle(CategoryDiscription, "visible", null, 10);
			CategoryDiscription.sendKeys("Testing for Automation");

			utils.waitForEle(SaveBtn, "visible", null, 5);
			SaveBtn.click();
			
			System.out.println("Expense category is created successfully");

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------------------

	public boolean EditExpenceBtn(String expenseCategory) {
		try {

			utils.waitForEle(SearchBtn, "visible", null, 5);
			SearchBtn.click();

			utils.waitForEle(SearchingBtn, "visible", null, 5);
			SearchingBtn.sendKeys(expenseCategory);
			
			utils.waitForEle(EditBtn, "visible", null, 5);
			EditBtn.click();
			
			utils.waitForEle(SaveBtn, "visible", null, 5);
			SaveBtn.click();
			
			System.out.println("Expense category is Updated successfully");

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	----------------------------------------------------------------------------------------

}
