package minoppage;


import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.Point;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.LogResults;
import base.initBase;
import utils.Utils;

/**
 * RAM KUMAWAT
 * 11/06/2025
 */

public class MinopEmpDashAttWizPage extends initBase {

	private static WebDriver driver;
	private static String exceptionDesc;
	static Utils utils= new Utils(driver);

	public MinopEmpDashAttWizPage(WebDriver driver) {
		this.driver = driver;
		utils= new Utils(this.driver);
		PageFactory.initElements(driver, this);
	}
	

	// Page factory  
	
	  @FindBy(xpath = "//i[@class='fa-light fa-filter']")
	    public WebElement FilterButton;
	  
	  @FindBy(xpath = "//span[@id='select2-searchselection-container']")
	    private WebElement searchDropdown;

	    @FindBy(xpath = "//input[@role='textbox']")
	    private WebElement dropdownsearchBar;

	    @FindBy(xpath = "//input[@id='SearchName']")
	    private WebElement searchBar;

	    @FindBy(xpath = "//i[@class='fa-light fa-list']")
	    private WebElement listButton;
	    
	    @FindBy(xpath = "//i[@class='fa-solid fa-magnifying-glass']")
	    private WebElement searchButton;
	    
	    @FindBy(xpath = "//td[normalize-space()='A ( HCL ) ( Paid ) ( First )']")
	    public WebElement CellD2;

	    @FindBy(xpath = "//td[normalize-space()='A ( HCL ) ( Paid ) ( Second )']")
	    public WebElement CellD3;

	    @FindBy(xpath = "//td[normalize-space()='A ( HSL ) ( UnPaid ) ( First )']")
	    public WebElement CellD4;

	    @FindBy(xpath = "//td[normalize-space()='A ( HSL ) ( UnPaid ) ( Second )']")
	    public WebElement CellD5;
    
  
	
	
	public String getExceptionDesc() {
		return this.exceptionDesc;
	}

	public void setExceptionDesc(String exceptionDesc) {
		exceptionDesc = exceptionDesc;
	}

	public boolean navigateToURL(String navigate) {
	    try {
//	        
	        driver.get(initBase.URL + navigate);
	        Thread.sleep(2000);
	 
	        return true;
	    } catch (Exception e) {
	        exceptionDesc = "Error navigating to " + navigate + e.getMessage();
	        return false;
	    }
	}
	 public boolean clickFilterButton() {
 	    try {
 	        // Wait for the Filter button to be clickable
 	        utils.waitForEle(FilterButton, "clickable", null, 10);
 	        
 	        // Click the Filter button
 	       FilterButton.click();
 	        
 	        return true;
 	    } catch (Exception e) {
 	        exceptionDesc = "Error clicking Search Button: " + e.getMessage();
 	        return false;
 	    }
     }
	 public boolean searchEmployeeByName(String employee) {
	        try {
	            // Wait for the dropdown input field to be clickable and type "BY EMPLOYEE NAME"
	            utils.waitForEle(searchDropdown, "clickable", null, 3);
	            searchDropdown.click();
	            dropdownsearchBar.sendKeys("BY EMPLOYEE NAME");
	            dropdownsearchBar.sendKeys(Keys.ENTER);
	            
	            // Wait for the search bar to be visible and enter the employee name
	            utils.waitForEle(searchBar, "visible", null, 3);
	            searchBar.sendKeys(employee);
	            
	            // Wait for the search button to be clickable and click it
	            utils.waitForEle(searchButton, "clickable", null, 3);
	            searchButton.click();
	            
	            utils.waitForEle(listButton, "clickable", null, 3);
	            listButton.click();
	            
	            return true;
	        } catch (Exception e) {
	            exceptionDesc = "Error searching employee: " + e.getMessage();
	            return false;
	        }
	    }
	 public boolean compareleaveStatus(List<String> leaveSummaries, LogResults logResults) {
         try {
             if (leaveSummaries == null || leaveSummaries.size() != 4) {
                 logResults.createLogs("Y", "FAIL", "Invalid leaveDurations list. Expected size 4, got " + (leaveSummaries == null ? "null" : leaveSummaries.size()));
                 return false;
             }

             WebElement[] statusCells = {CellD2, CellD3, CellD4, CellD5};
             String[] dateColumns = {"2025-06-02", "2025-06-03", "2025-06-04", "2025-06-05"};
             String[] testCases = {"M_3374_Minop_OnDuty_Leave_42", "M_3374_Minop_OnDuty_Leave_43", 
                                  "M_3374_Minop_OnDuty_Leave_44", "M_3374_Minop_OnDuty_Leave_45"};
             boolean allMatched = true;

             for (int i = 0; i < statusCells.length; i++) {
                 utils.waitForEle(statusCells[i], "visible", null, 10);
                 String musterLeave = statusCells[i].getText().trim();
                 logResults.createLogs("Y", "INFO", "Fetched leave data for " + dateColumns[i] + ": " + musterLeave);

                 String leaveSummary = leaveSummaries.get(i).equalsIgnoreCase("First Half") ? "First" : "Second";
                 String[] musterParts = musterLeave.split("\\s+");

                 for (String part : musterParts) {
                     part = part.replace("(", "").replace(")", "");
                     if (part.equalsIgnoreCase(leaveSummary)) {
                         logResults.createLogs("Y", "PASS", testCases[i] + " matched for " + dateColumns[i] + ". Matching word: " + part);
                         break;
                     }
                 }
                 if (!musterLeave.contains(leaveSummary)) {
                     logResults.createLogs("Y", "FAIL", testCases[i] + " mismatch for " + dateColumns[i] + ". Expected: " + leaveSummary + ", Found: " + musterLeave);
                     allMatched = false;
                 }
             }
             return allMatched;
         } catch (Exception e) {
             logResults.createLogs("Y", "FAIL", "Error comparing leave summary: " + e.getMessage());
             return false;
         }
     }
    
 }