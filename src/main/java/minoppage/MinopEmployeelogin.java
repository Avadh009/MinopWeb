package minoppage;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.Utils;

public class MinopEmployeelogin 
{
	private static WebDriver driver;
	private static String exceptionDesc;
	static Utils utils= new Utils(driver);
	 WebDriverWait wait ;

	public MinopEmployeelogin(WebDriver driver) {
		this.driver = driver;
		utils= new Utils(this.driver);
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, null);
	}

	// Page factory for Login Page Android
	// ']
	@FindBy(xpath="//input[@id='CompanyCode']")
	private  WebElement companycode; 
	
	@FindBy(xpath = "//input[@id='empemail']")
	private WebElement email;

	@FindBy(xpath = "//input[@id='emppassword']")
	private WebElement password;

	@FindBy(xpath = "//button[text()='Login']")
	private WebElement btn_signin;

 
	
	
	public boolean enteremployeecode(String employeecode) {
		try {
			utils.waitForEle(companycode, "visible", employeecode);
			companycode.click();
			companycode.sendKeys(employeecode);
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;

	
	}
 

	public boolean enterUser(String user) {
		try {
			utils.waitForEle(email, "visible", user);
			email.click();
			email.sendKeys(user);
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;

	}

	public boolean enterPassword(String pass) {
		try {
			utils.waitForEle(password, "visible", pass);
			
			password.click();
			password.sendKeys(pass);

		} catch (Exception e) {
			// TODO: handle exception
			exceptionDesc = e.getMessage().toString();
			return false;
		}

		return true;

	}

	public boolean clickLoginBtn(String employeecode , String user, String pass) {

		try {
			utils.waitForEle(btn_signin, "visible", null, 5);
			System.out.println(btn_signin.isDisplayed());
			try {
				btn_signin.click();
			} catch (Exception e) {
			}
			// Retry logic for failed case of Login in Minop
			// WebElement accCode =
			// driver.findElement(By.xpath("//li[@class='account_code'])[1]"));
			for (int i = 0; i < 3; i++) {
				System.out.println("Iteration" + i);
				try {
					WebElement ele = driver.findElement(By.xpath("//div[@class='menu_header_Account_details']//li[1]"));
					break;
				} catch (Exception e)
				{
					System.out.println(e.getMessage().toString());
				    companycode.sendKeys(employeecode);
					email.sendKeys(user);
					password.sendKeys(pass);
					btn_signin.click();
				}
			}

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

	public boolean navigateAdmin(String user) {
		// TODO Auto-generated method stub
		return false;
	}


	public boolean feedbackframe() {
		// TODO Auto-generated method stub
		return false;
	}
}
