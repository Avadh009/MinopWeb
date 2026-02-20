package minoppage;


import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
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

public class MinopDashNewAnlPage extends initBase {

	private static WebDriver driver;
	private static String exceptionDesc;
	static Utils utils= new Utils(driver);

	public MinopDashNewAnlPage(WebDriver driver) {
		this.driver = driver;
		utils= new Utils(this.driver);
		PageFactory.initElements(driver, this);
	}
	

	// Page factory  
	
	
	@FindBy(xpath = "//p[normalize-space()='Monthly Workforce Summary']")
    private WebElement monthlyWorkforceSummary;

    @FindBy(xpath = "//span[normalize-space()='Applied Filter']")
    private WebElement appliedFilterButton;
    
    @FindBy(xpath = "//button[@title='Select Company']")
    private WebElement companyDropdown;

    @FindBy(xpath = "//input[@class='form-control multiselect-search']")
    private WebElement companysearchname;

    @FindBy(xpath = "//label[normalize-space()='Company KK']")
    private WebElement companyname;

    @FindBy(xpath = "//button[@title='Select Branch']")
    private WebElement branchDropdown;

    @FindBy(xpath = "//div[@class='btn-group open']//input[@placeholder='Search']")
    private WebElement branchsearchname;
    
    @FindBy(xpath = "//input[@value='multiselect-all']")
    private WebElement branchCheckbox;

    @FindBy(xpath = "//button[@title='Select Department']")
    private WebElement departmentDropdown;

    @FindBy(xpath = "//div[@class='btn-group open']//input[@placeholder='Search']")
    private WebElement departmentSearchBox;
    
    @FindBy(xpath = "//li[@class='multiselect-item multiselect-all']//input[@value='multiselect-all']")
    private WebElement departmentCheckbox;
    
    
    @FindBy(xpath = "//a[@id='btnclearall']")
    private WebElement clearAllButton;

    @FindBy(xpath = "//button[@id='btn_save']")
    private WebElement saveButton;
    
    @FindBy(xpath = "//input[@type='search']")
    private WebElement SearchBar;
    
    @FindBy(xpath = "//input[@class='ClsChkEmp']")
    private WebElement empcheckbox;
    
    @FindBy(xpath = "//span[@id='select2-workflowDropdown-container']")
    private WebElement workforcesummaryDropdown;
    
    @FindBy(xpath = "//span[normalize-space()='Monthly Muster']")
    private WebElement monthlymuster;
    
    @FindBy(xpath = "//li[@role='treeitem']//span[contains(text(),'Monthly Working Duration')]")
    private WebElement workingduration;
    
    @FindBy(xpath = "//button[normalize-space()='Yes,Save it!']")
    private WebElement yesSaveItButton;
    
    @FindBy(xpath = "//input[@id='daterange']")
    private WebElement dateFilterDropdown;

    @FindBy(xpath = "//li[normalize-space()='Previous Month']")
    private WebElement previousMonthOption;

    
    @FindBy(xpath = "//i[@class='fa-light fa-memo-circle-check']")
    private WebElement viewReportButton;
    
    @FindBy(xpath = "//td[normalize-space()='A ( HCL ) ( Paid ) ( First )']")
    private WebElement d2Cell;

    @FindBy(xpath = "//td[normalize-space()='A ( HCL ) ( Paid ) ( Second )']")
    private WebElement d3Cell;

    @FindBy(xpath = "//td[normalize-space()='A ( HSL ) ( UnPaid ) ( First )']")
    private WebElement d4Cell;

    @FindBy(xpath = "//td[normalize-space()='A ( HSL ) ( UnPaid ) ( Second )']")
    private WebElement d5Cell;

    @FindBy(xpath = "//td[normalize-space()='LC ( HCL,HTL ) ( Paid )']")
    private WebElement d6Cell;
    
    @FindBy(xpath = "//span[@id='select2-workflowDropdown-container']")
    private WebElement reportDropdown;
    
    @FindBy(xpath = "//td[normalize-space()='A (HCL) ( Paid ) ( First )']") 
    private WebElement d2CellWorkingDuration;

    @FindBy(xpath = "//td[normalize-space()='A (HCL) ( Paid ) ( Second )']") 
    private WebElement d3CellWorkingDuration;

    @FindBy(xpath = "//td[normalize-space()='A (HSL) ( UnPaid ) ( First )']")
    private WebElement d4CellWorkingDuration;

    @FindBy(xpath = "//td[normalize-space()='A (HSL) ( UnPaid ) ( Second )']")
    private WebElement d5CellWorkingDuration;

    
  
	
	
	public String getExceptionDesc() {
		return this.exceptionDesc;
	}

	public void setExceptionDesc(String exceptionDesc) {
		exceptionDesc = exceptionDesc;
	}
	

	public boolean navigateToURL(String navigate) {
	    try {
	    	
	        driver.get(initBase.URL + navigate);
	        Thread.sleep(2000);
	   
	        return true;
	    } catch (Exception e) {
	        exceptionDesc = "Error navigating to "  + navigate + e.getMessage();
	        return false;
	    }
	}

public boolean clickMonthlyWorkforceSummary() {
    try {
        
        utils.waitForEle(monthlyWorkforceSummary, "clickable", null, 3);
        monthlyWorkforceSummary.click();
        return true;
    } catch (Exception e) {
        this.exceptionDesc = "Error clicking Monthly Workforce Summary tile: " + e.getMessage();
        return false;
    }
}

    public boolean clickAppliedFilter() {
        try {
            // Wait for the Applied Filter button to be clickable and click it
            utils.waitForEle(appliedFilterButton, "clickable", null, 4);
            appliedFilterButton.click();
            return true;
        } catch (Exception e) {
            this.exceptionDesc = "Error clicking Applied Filter button: " + e.getMessage();
            return false;
        }
    }
    public boolean clearAllFilters() {
        try {
            // Wait for the Clear All button to be clickable and click it
            utils.waitForEle(clearAllButton, "clickable", null, 3);
            clearAllButton.click();
            return true;
        } catch (Exception e) {
            this.exceptionDesc = "Error clicking Clear All button: " + e.getMessage();
            return false;
        }
    }
    public boolean selectCompany(String company) {
	    try {
	        utils.waitForEle(companyDropdown, "clickable", null, 5);
	        companyDropdown.click();

	        utils.waitForEle(companysearchname, "clickable", null, 2);
	        companysearchname.clear();
	        companysearchname.sendKeys(company);
	        utils.waitForEle(companyname, "clickable", null, 2);
            if (!companyname.isSelected()) {
            	companyname.click();
            }

	        return true; // Assuming success if no exception is thrown
	    } catch (Exception e) {
	        exceptionDesc = "Error selecting company '" + company + "' by name: " + e.getMessage();
	        return false;
	    }
	}

	public boolean selectBranch(String branch) {
	    try {
	        utils.waitForEle(branchDropdown, "clickable", null, 5);
	        branchDropdown.click();

	        utils.waitForEle(branchsearchname, "clickable", null, 2);
	        branchsearchname.clear();
	        branchsearchname.sendKeys(branch);
	        utils.waitForEle(branchCheckbox, "clickable", null, 2);
            if (!branchCheckbox.isSelected()) {
            	branchCheckbox.click();
            }
            Actions actions = new Actions(driver);
            actions.moveByOffset(0, 0).click().build().perform();

	        return true; // Assuming success if no exception is thrown
	    } catch (Exception e) {
	        exceptionDesc = "Error selecting branch '" + branch + "' by name: " + e.getMessage();
	        return false;
	    }
	}


	 public boolean selectDepartment(String department) {
	        try {
	            // Open the Department dropdown
	            utils.waitForEle(departmentDropdown, "clickable", null, 5);
	            departmentDropdown.click();
	 
	            utils.waitForEle(departmentSearchBox, "visible", null, 2); 
	            departmentSearchBox.clear();
	            departmentSearchBox.sendKeys(department);
	            utils.waitForEle(departmentCheckbox, "clickable", null, 2);
	            if (!departmentCheckbox.isSelected()) {
	                departmentCheckbox.click();
	            }
	            Actions actions = new Actions(driver);
	            actions.moveByOffset(0, 0).click().build().perform();

	            return true;
	        } catch (Exception e) {
	            exceptionDesc = "Error selecting department '" + department + "': " + e.getMessage();
	            return false;
	        }
	 }
        public boolean searchAndSelectEmployeeByemp(String employee) {
            try {
                utils.waitForEle(SearchBar, "visible", null, 5);
                SearchBar.click();
                SearchBar.sendKeys(employee);
                utils.waitForEle(empcheckbox, "clickable", null, 2);
                empcheckbox.click();
                if (empcheckbox.isSelected()) {
                    return true; // Return true if the checkbox is selected
                } else {
                    exceptionDesc = "Failed to select the employee checkbox for empcode: " + employee;
                    return false; // Return false if the checkbox is not selected
                }
            } catch (Exception e) {
                exceptionDesc = "Error searching and selecting employee by empcode: " + e.getMessage();
                return false;
            }
        }
        public boolean saveFilter() {
            try {
                // Wait for the Save button to be clickable and click it
                utils.waitForEle(saveButton, "clickable", null, 5);
                saveButton.click();
                return true;
            } catch (Exception e) {
                this.exceptionDesc = "Error clicking Save button: " + e.getMessage();
                return false;
            }
        }
        public boolean clickYesSaveItButton() {
            try {
                // Wait for the Yes, Save it button to be clickable and click it
                utils.waitForEle(yesSaveItButton, "clickable", null, 4);
                yesSaveItButton.click();
                return true;
            } catch (Exception e) {
                this.exceptionDesc = "Error clicking Yes, Save it button: " + e.getMessage();
                return false;
            }
        }
            public boolean ClickMonthlyMuster() {
                try {
                    utils.waitForEle(companyDropdown, "clickable", null, 4);
                    workforcesummaryDropdown.click();
                    utils.waitForEle(monthlymuster, "clickable", null, 2);
                    monthlymuster.click();
                    return true;
                } catch (Exception e) {
                    this.exceptionDesc = "Error selecting Company KK: " + e.getMessage();
                    return false;
                }
            }
           

            public boolean clickViewReportButton() {
                try {
                    // Wait for the View Report button to be clickable
                    utils.waitForEle(viewReportButton, "clickable", null, 5);

                    // Click the View Report button
                    viewReportButton.click();

                    // Wait for report content to load
                    Thread.sleep(3000); // or use utils.waitForEle(...)

                    // Scroll till D10 column is visible
                    WebElement d10Cell = driver.findElement(By.xpath("//th[contains(text(),'D10')]")); // Adjust locator if needed
                    JavascriptExecutor js = (JavascriptExecutor) driver;
                    js.executeScript("arguments[0].scrollIntoView({inline: 'center'});", d10Cell);

                    return true;
                } catch (Exception e) {
                    exceptionDesc = "Error clicking View Report button: " + e.getMessage();
                    return false;
                }
            }


            public boolean compareLeaveSummaryAndFromDate(List<String> leaveSummaries, LogResults logResults) {
                try {
                    if (leaveSummaries == null || leaveSummaries.size() != 4) {
                        logResults.createLogs("Y", "FAIL", "Invalid leaveSummaries list. Expected size 4, got " + (leaveSummaries == null ? "null" : leaveSummaries.size()));
                        return false;
                    }

                    WebElement[] dateCells = {d2Cell, d3Cell, d4Cell, d5Cell};
                    String[] dateColumns = {"D2", "D3", "D4", "D5"};
                    String[] testCases = {"M_3374_Minop_OnDuty_Leave_42", "M_3374_Minop_OnDuty_Leave_43", 
                                         "M_3374_Minop_OnDuty_Leave_44", "M_3374_Minop_OnDuty_Leave_45"};
                    boolean allMatched = true;

                    for (int i = 0; i < dateCells.length; i++) {
                        utils.waitForEle(dateCells[i], "visible", null, 10);
                        String musterLeave = dateCells[i].getText().trim();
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
            public boolean ClickMonthlyWorkingDuration() {
                try {
                    utils.waitForEle(companyDropdown, "clickable", null, 4);
                    workforcesummaryDropdown.click();
                    utils.waitForEle(workingduration, "clickable", null, 2);
                    workingduration.click();
                    return true;
                } catch (Exception e) {
                    this.exceptionDesc = "Error selecting Company KK: " + e.getMessage();
                    return false;
                }
            }
            public boolean compareLeaveDurationStatus(List<String> leaveSummaries, LogResults logResults) {
                try {
                    if (leaveSummaries == null || leaveSummaries.size() != 4) {
                        logResults.createLogs("Y", "FAIL", "Invalid workingDurations list. Expected size 4, got " + (leaveSummaries == null ? "null" : leaveSummaries.size()));
                        return false;
                    }
                    WebElement[] dateCells = {d2CellWorkingDuration, d3CellWorkingDuration, d4CellWorkingDuration, d5CellWorkingDuration};
                    String[] dateColumns = {"D2", "D3", "D4", "D5"};
                    String[] testCases = {"M_3374_Minop_OnDuty_Leave_42", "M_3374_Minop_OnDuty_Leave_43", 
                            "M_3374_Minop_OnDuty_Leave_44", "M_3374_Minop_OnDuty_Leave_45"};
                    boolean allMatched = true;

                    for (int i = 0; i < dateCells.length; i++) {
                        utils.waitForEle(dateCells[i], "visible", null, 10);
                        String musterLeave = dateCells[i].getText().trim();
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
           

            public String getExceptionDesc1() {
                return this.exceptionDesc;
            }

            public void setExceptionDesc1(String exceptionDesc) {
                MinopDashNewAnlPage.exceptionDesc = exceptionDesc;
            }

            // (Other methods like clickMonthlyWorkforceSummary etc. remain unchanged)

        }



            
            

                
            
           
            
