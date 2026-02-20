package minoppage;

import java.util.ArrayList;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.Utils;

//Avadh

public class YopmailPage {

	private static WebDriver driver;
	private static String exceptionDesc;
	Utils utils = new Utils(driver);

	public YopmailPage(WebDriver driver) {
		this.driver = driver;
		utils = new Utils(this.driver);
		PageFactory.initElements(driver, this);
	}

	public String getExceptionDesc() {
		return this.exceptionDesc;
	}

//	----------------------------------------------------------------------------------------
//	Page Factory 

	@FindBy(xpath = "//a[@class='hlink bl'")
	private WebElement hometab;
	
	@FindBy(xpath = "//input[@class='ycptinput']")
	private WebElement Enterinmail;
	
	@FindBy(xpath = "//button[@class='md']")
	private WebElement ArrowTab;
	
	@FindBy(xpath = "(//button[@type='button'])[2]")
	private WebElement notibutton;
	@FindBy(id = "ifmail")
	private WebElement Iframe1;
	
	@FindBy(xpath = "//div[@class='ellipsis nw b f18']")
	private WebElement MailHeadings;

	public boolean openYopmail(String url) {
		try {

			((JavascriptExecutor) driver).executeScript("window.open('" + url + "','blank');");

			ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
			driver.switchTo().window(tabs.get(tabs.size() - 1));
			System.out.println("yopmail is open");
			return true;

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
	}

	public boolean ClickOnEnClickonHome() {
		try {
			utils.waitForEle(hometab, "enable", null, 5);
			hometab.click();
			System.out.println("Home button is working");
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean ClickOnEnterinmail(String Mail) {
		try {

			utils.waitForEle(Enterinmail, "enable", "", 5);
			Enterinmail.clear();
			System.out.println("Enter Email field was clear");

			Enterinmail.sendKeys(Mail);
			System.out.println("User entered the email");

			utils.waitForEle(ArrowTab, "enable", "", 5);
			ArrowTab.click();
			System.out.println("Arror button is working");

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean SwitchToFrame() {
		try {
			driver.switchTo().frame(Iframe1);
			System.out.println(Iframe1);

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

	public boolean validateMailBodyItems(String Mailheading) {
		try {

			String mailText = MailHeadings.getText();

			Thread.sleep(1200);
			if (mailText.equals(Mailheading)) {
				return true;
			} else {
				System.out.println(mailText);
				return false;
			}
		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
	}

	public boolean SwitchToMinop() {
		try {

			// Get all tabs
			ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());

			// Switch to second tab (Yopmail)
			driver.switchTo().window(tabs.get(1));

			// Now switch back to first tab (ExpenseRequest)
			driver.switchTo().window(tabs.get(0));

		} catch (Exception e) {
			exceptionDesc = e.getMessage().toString();
			return false;
		}
		return true;
	}

}
