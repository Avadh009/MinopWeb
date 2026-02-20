package minoppage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.initBase;
import utils.Utils;

public class MinopLoginPage extends initBase {

	private static WebDriver driver;
	private String exceptionDesc;
	static Utils utils = new Utils(driver);

	public MinopLoginPage(WebDriver driver) {
		this.driver = driver;
		utils = new Utils(this.driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[text()='Login']")
	private WebElement loginBtn;

	@FindBy(xpath = "//span[text()='Sign In']")
	private WebElement signInBtn;

	// User or Admin Section

	@FindBy(xpath = "//span[text()='Admin']")
	private WebElement adminlogin;

	@FindBy(id = "UserEmail")
	private WebElement adminemail;

	@FindBy(id = "Password")
	private WebElement adminpassword;

	@FindBy(xpath = "(//button[contains(text(),'Login​')])[1]")
	private WebElement btn_signin;

	@FindBy(xpath = "(//strong[text()='Error !'])[2]")
	private WebElement lblAdminError;

	@FindBy(xpath = "(//span[text()='User Not Exist.'])[2]")
	private WebElement lblUserAdminNotExr;

	@FindBy(xpath = "(//span[text()='Invalid Email/Password.'])[2]")
	private WebElement invalidAdminpass;

	@FindBy(xpath = "//*[@id='adminLogin']/div")
	private static WebElement errorMsg;

	// Employee Related Section

	@FindBy(xpath = "//span[text()='Employee']")
	private static WebElement emplogin;

	@FindBy(xpath = "//input[@id=\"CompanyCode\"]")
	private static WebElement cmpcode;

	@FindBy(id = "empemail")
	private static WebElement empemail;

	@FindBy(id = "emppassword")
	private static WebElement emppassword;

	@FindBy(xpath = "//button[text()='Login']")
	private static WebElement btnemployee;

	@FindBy(xpath = "(//strong[text()='Info !'])[2]")
	private static WebElement lblEmpError;

	@FindBy(xpath = "(//span[text()='User Not Exist.'])[2]")
	private static WebElement lblUserEmpNotExr;

	@FindBy(xpath = "(//span[text()='Invalid Email/PunchID/EmployeeCode/Password.'])[2]")
	private static WebElement invalidEmppass;

	@FindBy(xpath = "(//span[text()='Invalid Account Code'])[2]")
	private static WebElement lblinvalidCmpCodeError;

	@FindBy(xpath = "(//label[text()='Remember me'])[2]")
	private static WebElement rememberMeCheckbox;

	MinopEmpDashboardPage MinopEmpDashboardPage = new MinopEmpDashboardPage(driver);

//	public static boolean errorMessage() {
//		try {
//			utils.waitForEle(errorMsg, "visible", null);
//			errorMsg.isDisplayed();
//		} catch (Exception e) {
//			exceptionDesc = e.getMessage().toString();
//			return false;
//		}
//		return true;
//
//	}

	public boolean LoginBtn() {
		try {
			utils.waitForEle(loginBtn, "visible", null, 2);
			loginBtn.click();
			return true;

		} catch (Exception e) {
			this.exceptionDesc = e.getMessage().toString();
			return false;
		}
	}

	public boolean SigninBtn() {
		try {
			utils.waitForEle(signInBtn, "visible", null, 2);
			signInBtn.click();
			return true;

		} catch (Exception e) {
			this.exceptionDesc = e.getMessage().toString();
			return false;
		}
	}

	public boolean clickOnAdminlogin() {
		try {
			utils.waitForEle(adminlogin, "visible", "", 5);
			adminlogin.click();
			return true;

		} catch (Exception e) {
			this.exceptionDesc = e.getMessage().toString();
			return false;
		}
	}

	public boolean enterAdminUser(String user) {
		try {
			utils.waitForEle(adminemail, "visible", user);
			adminemail.sendKeys(user);
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;

	}

	public boolean enterAdminPassword(String pass) {
		try {
			utils.waitForEle(adminpassword, "visible", pass);
			adminpassword.sendKeys(pass);

		} catch (Exception e) {
			// TODO: handle exception
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

/*
	Tapan 21 July 25
*/
	public boolean clickLoginBtn(String user, String pass, Boolean btry) {
		MinopAdminDashPage minopAdminDashPage = new MinopAdminDashPage(driver);

		try {
			utils.waitForEle(btn_signin, "visible", null, 5);
			System.out.println(btn_signin.isDisplayed());
			try {
				btn_signin.click();
			} catch (Exception e) {
			}
			if (btry != true) {
				return true;
			}
			for (int i = 0; i < 3; i++) {
				System.out.println("Iteration " + (i+1));
				if (minopAdminDashPage.verifyDashboard()) {
					break;
				}
				navigate("PayTime/LoginPage#Admin_Sign_In");
				Thread.sleep(2000);
				adminemail.sendKeys(user);
				adminpassword.sendKeys(pass);
				btn_signin.click();
			}

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}

		return true;
	}

	public String getExceptionDesc() {
		return exceptionDesc;
	}

	public void setExceptionDesc(String exceptionDesc) {
		this.exceptionDesc = exceptionDesc;
	}

	public boolean loginValidation(String message) {
		try {
			WebElement loginValidate = null;
			utils.waitForEle(loginValidate, "visible", message);
			loginValidate.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;

	}

	public boolean verifyMessage() {
		try {
			utils.waitForEle(lblAdminError, "visible", null, 2);
			lblAdminError.isDisplayed();
			lblUserAdminNotExr.isDisplayed();
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;

	}

	public boolean invalidpass() {
		try {
			utils.waitForEle(lblAdminError, "visible", null, 2);
			lblAdminError.isDisplayed();
			invalidAdminpass.isDisplayed();
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;

	}

	public boolean verifypasswordFieldMessage(String message) {
		try {
			String errMessage = adminpassword.getAttribute("validationMessage");
			if (errMessage.contains(message) != true) {
				return false;
			}
		} catch (Exception e) {
			return false;
		}
		return true;
	}

	public boolean verifyEmailFieldMessage(String message) {
		try {
			String errMessage = adminemail.getAttribute("validationMessage");
			if (errMessage.contains(message) != true) {
				return false;
			}
		} catch (Exception e) {
			return false;
		}
		return true;
	}

	public boolean clickOnEmplogin() {
		try {
			utils.waitForEle(emplogin, "visible", null, 3);
			emplogin.click();
			return true;

		} catch (Exception e) {
			this.exceptionDesc = e.getMessage().toString();
			return false;
		}
	}

	public boolean cmpCode(String code) {
		try {
			utils.waitForEle(cmpcode, "visible", code,5);
			cmpcode.sendKeys(code);
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	/// Employee SIDE methods
	public boolean enterEmpUser(String user) {
		try {
			utils.waitForEle(empemail, "visible", user,5);
			empemail.sendKeys(user);
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean enterEmpPassword(String pass) {
		try {
			utils.waitForEle(emppassword, "visible", pass,5);
			emppassword.sendKeys(pass);

		} catch (Exception e) {
			// TODO: handle exception
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

/*
	Tapan 21 July 25
*/
	public boolean clickEmpLogin(String cmp, String user, String pass, Boolean btry) {
		try {
			utils.waitForEle(btnemployee, "visible", "", 5);
			try {
				btnemployee.click();
			} catch (Exception e) {
				this.exceptionDesc = e.getMessage().toString();
				return false;
			}
			if (btry != true) {
				return true;
			}
			if (MinopEmpDashboardPage.verifyEmpDashboard()) {
				return true;
			}
			for (int i = 0; i < 3; i++) {
				System.out.println("Iteration " + (i+1));
					if (MinopEmpDashboardPage.verifyEmpDashboard()) {
						break;
					}else {
					onlyNavigate("PayTime/LoginPage#Employee_Sign_In");
					Thread.sleep(2000);
					cmpcode.sendKeys(cmp);
					empemail.sendKeys(user);
					emppassword.sendKeys(pass);
					btnemployee.click();
					}
			}

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}

		return true;
	}

	public boolean verifyEmpUserMsg() {
		try {
			utils.waitForEle(lblEmpError, "visible", null, 2);
			lblEmpError.isDisplayed();
			lblUserEmpNotExr.isDisplayed();

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;

	}

	public boolean verifyEmpPasswordMsg() {
		try {
			utils.waitForEle(invalidEmppass, "visible", null, 2);
			lblEmpError.isDisplayed();
			invalidEmppass.isDisplayed();
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean verifyCmpCodeFieldMessage(String message) {
		try {
			String errMessage = cmpcode.getAttribute("validationMessage");
			if (errMessage.contains(message) != true) {
				return false;
			}
		} catch (Exception e) {
			return false;
		}
		return true;
	}

	public boolean verifyInvalidCmpCodeMsg() {
		try {
			utils.waitForEle(lblEmpError, "visible", null, 2);
			lblEmpError.isDisplayed();
			lblinvalidCmpCodeError.isDisplayed();
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;

	}

	public boolean rememberMecheckbox() {
		try {
			utils.waitForEle(rememberMeCheckbox, "clickable", null, 2);
			rememberMeCheckbox.click();

		} catch (Exception e) {
			this.exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean navigate(String navigate) {
		try {
			driver.navigate().to(initBase.URL + navigate);
			adminlogin.click();
		} catch (Exception e) {
			this.exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean onlyNavigate(String navigate) {
		try {
			driver.navigate().to(initBase.URL + navigate);
		} catch (Exception e) {
			this.exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

} /// End