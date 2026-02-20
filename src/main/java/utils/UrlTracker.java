package utils;

import java.io.FileWriter;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

import org.openqa.selenium.WebDriver;

public class UrlTracker {

	private static Set<String> visitedUrls = new HashSet<>();

	public static void capture(WebDriver driver) {
		visitedUrls.add(driver.getCurrentUrl());
	}

	public static Set<String> getUrls() {
		return visitedUrls;
	}

	// Save all URLs into a file
	public static void saveToFile() {
		try (FileWriter writer = new FileWriter("ConsolidatedURLs.txt")) {
			for (String url : visitedUrls) {
				writer.write(url + System.lineSeparator());
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}

// How to use of test class

//   driver.get("https://stage.minopcloud.com");
//   UrlTracker.capture(driver);

// How use in page class 

//	public class LoginPage {
//
//	WebDriver driver;
//
//	public LoginPage(WebDriver driver) {
//		this.driver = driver;
//		UrlTracker.capture(driver); // capture page load URL
//	}
//
//	public void clickLogin() {
//		driver.findElement(By.id("loginBtn")).click();
//		UrlTracker.capture(driver); // capture URL after click
//	}


//  In a test class
//public class UrlReport {
//
//    @AfterSuite
//    public void generateReport() {
//        UrlTracker.saveToFile(); // Save all URLs from all tests
//    }
//}


//}