package minoppage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.initBase;
import utils.Utils;

// Avadh

public class MinopEMS_ExpensePaymentPage {

	private static WebDriver driver;
	private static String exceptionDesc;
	Utils utils = new Utils(driver);

	public MinopEMS_ExpensePaymentPage(WebDriver driver) {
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

//	Admin [3rd level] searchName
	@FindBy(xpath = "//th[5]//input[1]")
	private WebElement AdminSearchName;


//	Pop-up Yes button
	@FindBy(xpath = "//button[normalize-space()='Yes']")
	private WebElement Yesbtn;

//	Admin Approve button
	@FindBy(xpath = "//button[contains(@class,'approve_btn')]")
	private WebElement AdminApprovebtn;

//	--------------------------------------------------------------------------------------------------

//	Admin Expense payment sheet 
	public boolean GotoExpPaymentPage() {
		try {

			driver.navigate().to(initBase.URL + "EMS/ExpensePaymentSheet");
			utils.waitForEle(PageTitle, "visible", null, 5);
			PageTitle.isDisplayed();

			System.out.println("Expense Payement sheet page is displaying");

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

//	--------------------------------------------------------------------------------------------------------

//	Admin Action

	public boolean AdminAction(String empName) {
		try {

			utils.waitForEle(Searchbtn, "visible", null, 5);
			Searchbtn.click();

			utils.waitForEle(AdminSearchName, "visible", null, 5);
			AdminSearchName.sendKeys(empName);

			System.out.println("Employee is displaying in payment sheet page");

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}
	
//	-------------------------------------------------------------------------------------------------
	
	public boolean ApproveAdmin( ) {
		try {


			utils.waitForEle(AdminApprovebtn, "visible", null, 5);
			AdminApprovebtn.click();

			utils.waitForEle(Yesbtn, "visible", null, 5);
			Yesbtn.click();

			System.out.println("Admin able to approve the request");

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}
	
	
	
	
//	-------------------------------------------------------------------------------------------------
	
	@FindBy(xpath = "//td[@class='green_font fixed-column-1']")
	private WebElement VerifyingStatus ;
	
	public boolean VerifyStatus(String empName) {
		try {

			
			utils.waitForEle(Searchbtn, "visible", null, 5);
			Searchbtn.click();
			
			utils.waitForEle(AdminSearchName, "visible", null, 5);
			AdminSearchName.sendKeys(empName);
			
			Thread.sleep(1500);
			
			utils.waitForEle(VerifyingStatus, "visible", null, 5);
			String Status = VerifyingStatus.getText();
			
			String status = "Settled" ;
			
			if(Status.equals(status)) {
				System.out.println("Request is Approved Successfully");
			}else {
				System.out.println("Request is not Approved Successfully");
			}
			

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

}
