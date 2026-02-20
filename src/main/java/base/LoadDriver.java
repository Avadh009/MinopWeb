package base;

import java.io.File;
import java.net.URI;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.LocalFileDetector;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.android.AndroidDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import utils.GlobalSetup;
import utils.Utils;

/**
 * Tapan Gandhi 12/12/2021
 */
public class LoadDriver {
	WebDriver driver, driver1, driver2;
	DesiredCapabilities capabilities = new DesiredCapabilities(), capabilities1 = new DesiredCapabilities();
	private String hubNodeIP = "";
	private String suiteName = "";
	private Map<String, String> localPublicMap;// Tapan oct 25
	private Integer deviceExec = 0;

	public WebDriver getDriver(int device, String hubnodeIP) {
		hubNodeIP = hubnodeIP;
		String temp = Utils.getConfigValue("config.properties", "internet");
		if (temp.equals("true")) {
			String temp1 = initBase.hideBrowser;
			String sharedPath = "\\\\" + hubnodeIP.replaceAll(".*?([0-9]+\\.[0-9]+\\.[0-9]+\\.[0-9]+).*", "$1")
					+ "\\net\\";
			String checkForNet = sharedPath + "pathisthere.txt";
			String internetFlag = sharedPath + "internet.txt";
			Path source = Paths.get(sharedPath + "pathisthere.txt");
			Path dest = Paths.get(sharedPath + "internet.txt");

			if (new File(checkForNet).exists()) {
				if (new File(internetFlag).exists() != true) {
					initBase.hideBrowser = "Y"; // Hide brows
					Utils.isInternetAvailable(startFirefox());
					try {
						Files.copy(source, dest, StandardCopyOption.REPLACE_EXISTING);
					} catch (Exception e) {
						System.out.println("Issue creating internet flag file: " + e.getMessage());
					}
					initBase.hideBrowser = temp1;
				}
			}
		}
		if (hubNodeIP == null) {
			hubNodeIP = "";
		}
		return getDriver(device);
	}

	public WebDriver getDriver(int device) {
		deviceExec = device;
		this.localPublicMap = initBase.allmapPubVar;
		this.suiteName = localPublicMap.get("suiteName");
		URI uri = null;
		URL serverUrl;
		try {
			if (initBase.deviceNo == 0) {
				initBase.deviceNo = device;
			}
			int nrow = device - 1;
			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
			LocalDateTime now = LocalDateTime.now();
//			lockDevice();
			System.out.println("Launching Driver... " + dtf.format(now));
			if (device >= 1 && device <= 20) {
				try {
					Thread.sleep(2000);
				} catch (Exception e1) {
				}

				capabilities.setCapability("appium:newCommandTimeout", 600); // 10 minutes
				capabilities.setCapability("appium:adbExecTimeout", 10000); // 10 seconds
				// Core platform and device details
				capabilities.setCapability("platformName", initBase.arrDevices[nrow][0]);
				capabilities.setCapability("appium:deviceName", initBase.arrDevices[nrow][1]);
				capabilities.setCapability("appium:udid", initBase.arrDevices[nrow][1]);
				capabilities.setCapability("appium:platformVersion", initBase.arrDevices[nrow][4]);
				// Target app
				capabilities.setCapability("appium:appPackage", initBase.arrDevices[nrow][2]);
				capabilities.setCapability("appium:appActivity", initBase.arrDevices[nrow][3]);
				// Automation & permissions
				capabilities.setCapability("appium:automationName", initBase.arrDevices[nrow][6]);
				// 🚀 Force always fresh launch
				capabilities.setCapability("appium:noReset", true);
				capabilities.setCapability("appium:fullReset", false);
				capabilities.setCapability("appium:dontStopAppOnReset", false);
				// (Optional but helpful for reliability)
				capabilities.setCapability("appium:ensureWebviewsHavePages", true);
				capabilities.setCapability("appium:appWaitForLaunch", true);
				capabilities.setCapability("appium:appWaitActivity", "*");
				capabilities.setCapability("appium:appWaitForLaunch", true);

				try {
					uri = new URI("http://" + initBase.arrDevices[nrow][7] + ":" + initBase.arrDevices[nrow][8] + "/");
					serverUrl = uri.toURL();
					UnlockDevice(initBase.arrDevices[nrow][1]);
					// Kill App before launching
//					killApp(initBase.arrDevices[nrow][1]);
					killApp(device);
					driver = new AndroidDriver(serverUrl, capabilities);
				} catch (Exception e) {
					System.out.println("Issue loading driver, waiting for 10 seconds..:" + e.getMessage());
				}
				if (initBase.reportName.toLowerCase().contains("megh")) {
					System.out.println("Report Folder : http://172.18.105.101/Megh/RunID-" + GlobalSetup.getReportTime()
							+ "-" + suiteName);
				} else if (initBase.reportName.toLowerCase().contains("minop")) {
					System.out.println("Report Folder : http://172.18.105.101/Minop/RunID-" + GlobalSetup.getReportTime()
							+ "-" + suiteName);
				}
				return driver;
			} else if (device >= 21 && device <= 30) {
				launchBrowser();
				return driver;
			} else if (device == 69) {
				launchInBrowserStack();
				return driver;
			}
		} catch (Exception e) {
			System.out.println(
					"Issue loading driver, waiting for 10 seconds..:" + e.getMessage().toString() + " ,URL " + uri);
		}
		return null;
	}

	private void UnlockDevice(String deviceid) {
		List<String> command = new ArrayList<>();
		String adbPath = System.getProperty("user.home") + "\\AppData\\Local\\Android\\Sdk\\platform-tools\\adb.exe";
		command.add(adbPath);
		command.add("-s");
		command.add(deviceid);
		command.add("shell");
		command.add("input");
		command.add("keyevent");
		command.add("224");
		String result = Utils.runCommandPrompt(command, "");

	}

	/*
	 * private void killApp(String deviceId) { String adbPath =
	 * System.getProperty("user.home") +
	 * "\\AppData\\Local\\Android\\Sdk\\platform-tools\\adb.exe";
	 * 
	 * List<String> command = new ArrayList<>(); command.add(adbPath);
	 * command.add("-s"); command.add(initBase.arrDevices[deviceExec][1]);
	 * command.add("shell"); command.add("am"); command.add("force-stop");
	 * command.add(initBase.arrDevices[deviceExec][2]); String result =
	 * Utils.runCommandPrompt(command, ""); }
	 */

	private void killApp(int deviceId) {
		String adbPath = System.getProperty("user.home") + "\\AppData\\Local\\Android\\Sdk\\platform-tools\\adb.exe";
		String udid = initBase.arrDevices[deviceId - 1][1];
		String appPackage = initBase.arrDevices[deviceId - 1][2];

		try {
			System.out.println("🧹 Clearing and killing app: " + appPackage + " on device " + udid);
			// Step 1: Clear app data (guaranteed to stop all services)
			Utils.runCommandPrompt(Arrays.asList(adbPath, "-s", udid, "shell", "pm", "clear", appPackage), "");
			// Step 2: Force-stop the app to ensure it’s completely killed
			Utils.runCommandPrompt(Arrays.asList(adbPath, "-s", udid, "shell", "am", "force-stop", appPackage), "");
			// Optional: Verify PID (debugging/logging purpose)
			String pid = Utils.runCommandPrompt(Arrays.asList(adbPath, "-s", udid, "shell", "pidof", appPackage), "");
			if (pid != null && !pid.trim().isEmpty()) {
				System.out.println("⚠️ App may still be running. PID: " + pid.trim());
			} else {
				System.out.println("✅ App stopped successfully.");
			}
			// Step 3: Give OS time to settle
			Thread.sleep(1500);
		} catch (Exception e) {
			System.err.println("❌ Failed to kill app: " + e.getMessage());
		}
	}

	void lockDevice() {
		// Feb 25 Tapan this is added to avoid getting into Device related commands.
		int k = initBase.workbook.getSheetIndex("device");
		if (k > 0) {
			String adbPath = System.getProperty("user.home")
					+ "\\AppData\\Local\\Android\\Sdk\\platform-tools\\adb.exe";
			List<String> command = new ArrayList<>();
			command.add(adbPath);
			command.add("-s");
			command.add(initBase.arrDevices[deviceExec][1]); // Currently fixed to first as multiple devices can be done
																// later
			command.add("shell");
			command.add("input");
			command.add("keyevent");
			command.add("26");
			String result = Utils.runCommandPrompt(command, "");
		}
	}

	/*
	 * Launch browser based on configuration
	 */
	void launchBrowser() {
		if (driver != null) {
			driver.quit();
			driver = null;
		}
		try {
			if (initBase.browser.equals("firefox")) {
				startFirefox();
			} else if (initBase.browser.equals("chrome")) {
				try {
					WebDriverManager.chromedriver().setup(); // Tapan June 25
				} catch (Exception e) {
					System.err.println("WebDriverManager failed to download driver: " + e.getMessage());
				}
				// System.setProperty("webdriver.chrome.driver", initBase.userHome +
				// "chromedriver.exe");
				String driverPath = System.getProperty("webdriver.chrome.driver");
				ChromeDriverService service = new ChromeDriverService.Builder()
						.usingDriverExecutable(new File(driverPath)).withVerbose(true)
						.withLogFile(new File("chromedriver.log")).build();

				ChromeOptions options = new ChromeOptions();

				Map<String, Object> prefs = new HashMap<>();
				prefs.put("credentials_enable_service", false);
				prefs.put("profile.password_manager_enabled", false);
				prefs.put("profile.default_content_setting_values.notifications", 2);
				prefs.put("autofill.profile_enabled", false);
				prefs.put("autofill.credit_card_enabled", false);
				prefs.put("safebrowsing.enabled", false);
				options.setExperimentalOption("prefs", prefs);
				// Optional: Disable infobars and automation extension
				options.setPageLoadStrategy(PageLoadStrategy.NONE); // Don’t wait for full page load
				options.addArguments("--start-maximized", "disable-translate", "--disable-infobars",
						"--disable-notifications", "--disable-save-password-bubble",
						"--disable-password-manager-reauthentication", "--ignore-certificate-errors",
						"--allow-insecure-localhost", "--window-size=1920,1080",
						"--disable-features=PasswordCheck,AutofillServerCommunication,AutofillEnableAccountWallet");
				options.addArguments("--disable-dev-shm-usage"); // fix /dev/shm issues in docker/linux
				options.addArguments("--no-sandbox"); // required in some restricted environments
				options.addArguments("--disable-gpu");
				options.setAcceptInsecureCerts(true);
				if (initBase.pvtBrowser.equalsIgnoreCase("Y")) {
					options.addArguments("--incognito");
				}
				if (initBase.hideBrowser.equalsIgnoreCase("Y")) {
					options.addArguments("--headless"); // Hide the browser
				}
				if (initBase.launchChromeNewProf.equalsIgnoreCase("Y")) {
					String chromeProfilePath = System.getProperty("java.io.tmpdir") + "/chrome_" + UUID.randomUUID();
					options.addArguments("--user-data-dir=" + chromeProfilePath);
				}
				if ((initBase.remoteIP.length() > 5) || hubNodeIP.length() > 2) { // Remote execution in Chrome.
//					for (i = 0; i < 3; i++) {
//						URL gridUrl = null;
//						try {
//							gridUrl = new URL((hubNodeIP.length() > 2) ? hubNodeIP : initBase.remoteIP);
//							Thread.sleep(3000);
//							System.out.println("Starting Remote WebDriver on " + gridUrl.toString());
//							driver = new RemoteWebDriver(gridUrl, options);
//							((RemoteWebDriver) driver).setFileDetector(new LocalFileDetector());
//							driver.getCurrentUrl();
//							break;
//						} catch (Exception e) {
//							temp = e.getMessage().toLowerCase();
//							if (driver != null) {
//								try {
//									driver.quit();
//								} catch (Exception ex) {
//								}
//							}
//							driver = null;
//							Thread.sleep(3000);
//						}
//						if (i > 3) {
//							System.out.println("Critical- RemoteWebDriver: " + temp);
////							System.exit(0);
//						}
//					}
					String lastError = "";

					for (int i = 1; i <= 3; i++) {
						URL gridUrl = null;
						try {
							gridUrl = URI.create(
							        (hubNodeIP.length() > 2) ? hubNodeIP : initBase.remoteIP
							).toURL();
							System.out.println("Starting Remote WebDriver (attempt " + i + ") on " + gridUrl);
							driver = new RemoteWebDriver(gridUrl, options);
							((RemoteWebDriver) driver).setFileDetector(new LocalFileDetector());
							// 🔑 First navigation (important)
							driver.navigate().to(initBase.URL);
							// 🔒 One-time browser stabilization
							new WebDriverWait(driver, Duration.ofSeconds(15))
									.until((ExpectedCondition<Boolean>) wd -> ((JavascriptExecutor) wd)
											.executeScript("return document.readyState").equals("complete"));
							break;// If we reached here, driver is healthy
						} catch (Exception e) {
							lastError = e.getMessage();
							System.err.println("RemoteWebDriver launch failed (attempt " + i + "): " + lastError);

							if (driver != null) {
								try {
									driver.quit();
								} catch (Exception ignored) {
								}
							}
							driver = null;

							try {
								Thread.sleep(3000); // small backoff before retry
							} catch (InterruptedException ignored) {
							}
						}
					}// 🚨 Final failure handling
					if (driver == null) {
						System.out.println ("Critical: Unable to start RemoteWebDriver after 3 attempts. Last error: " + lastError);
					}
				} else {
					driver = new ChromeDriver(service, options);
				}
			} else {
				System.setProperty("webdriver.ie.driver", initBase.userHome + "IEDriverServer.exe");
				driver = new InternetExplorerDriver();
			}
			if (initBase.reportName.toLowerCase().contains("megh")) {
				System.out.println("Report Folder : http://172.18.105.101/Megh/RunID-" + GlobalSetup.getReportTime()
						+ "-" + suiteName);
			} else if (initBase.reportName.toLowerCase().contains("minop")) {
				System.out.println("Report Folder : http://172.18.105.101/Minop/RunID-" + GlobalSetup.getReportTime()
						+ "-" + suiteName);
			}
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Integer.parseInt(initBase.implicitlyWait)));
			driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(Integer.parseInt(initBase.pageLoadTimeout)));
			driver.navigate().to(initBase.URL);
			driver.manage().window().maximize();
			driver.manage().deleteAllCookies();
			System.out.println(driver.manage().window().getSize());
		} catch (

		Exception e) {
			System.out.println("Critical - Issue loading driver..:" + e.getMessage());
//			System.exit(0);
		}
	}

	/**
	 * Tapan July 25
	 * 
	 * @return
	 */
	boolean launchInBrowserStack() {
		String USERNAME = initBase.browserstackuser;
		String ACCESS_KEY = initBase.browserstackkey;
		String URL = "https://" + USERNAME + ":" + ACCESS_KEY + "@hub-cloud.browserstack.com/wd/hub";

		DesiredCapabilities caps = new DesiredCapabilities();
		caps.setCapability("browserName", "Chrome");
		caps.setCapability("browserVersion", "latest");
		Map<String, Object> browserstackOptions = new HashMap<>();
		browserstackOptions.put("os", "Windows");
		browserstackOptions.put("osVersion", "10");
		browserstackOptions.put("sessionName", initBase.reportName);
		browserstackOptions.put("resolution", "1920x1080");
		caps.setCapability("bstack:options", browserstackOptions);

		try {
			driver = new RemoteWebDriver(new URL(URL), caps);
		} catch (Exception e) {
			System.out.println("Error during launch for BrowserStack: " + e.getMessage());
			return false;
		}
		return true;
	}

	/**
	 * Tapan Dec 25 Launch Firefox locally or remotely.
	 * 
	 * @return WebDriver instance
	 */
	public WebDriver startFirefox() {
		try {
			FirefoxOptions options = new FirefoxOptions();
			FirefoxProfile profile = new FirefoxProfile();
			// --- SPEED BOOST: Disable heavy Firefox features ---
			profile.setPreference("browser.startup.homepage_override.mstone", "ignore");
			profile.setPreference("startup.homepage_welcome_url.additional", "");
			profile.setPreference("datareporting.policy.dataSubmissionEnabled", false);
			profile.setPreference("datareporting.healthreport.uploadEnabled", false);
			profile.setPreference("toolkit.telemetry.enabled", false);
			profile.setPreference("toolkit.telemetry.archive.enabled", false);
			profile.setPreference("toolkit.telemetry.updatePing.enabled", false);
			profile.setPreference("toolkit.telemetry.bhrPing.enabled", false);
			profile.setPreference("toolkit.telemetry.firstShutdownPing.enabled", false);
			// Disable password manager
			profile.setPreference("signon.rememberSignons", false);
			profile.setPreference("signon.autofillForms", false);
			profile.setPreference("extensions.formautofill.creditCards.enabled", false);
			profile.setPreference("extensions.formautofill.addresses.enabled", false);
			// Disable notifications
			profile.setPreference("dom.webnotifications.enabled", false);
			// Disable safebrowsing
			profile.setPreference("browser.safebrowsing.malware.enabled", false);
			profile.setPreference("browser.safebrowsing.phishing.enabled", false);
			// Accept insecure SSL
			options.setAcceptInsecureCerts(true);
			// Incognito
			if (initBase.pvtBrowser.equalsIgnoreCase("Y")) {
				profile.setPreference("browser.privatebrowsing.autostart", true);
			}
			// Headless
			if (initBase.hideBrowser.equalsIgnoreCase("Y")) {
				options.addArguments("-headless");
				options.addArguments("--width=1920");
				options.addArguments("--height=1080");
			}
			// New temp profile (match Chrome logic)
			if (initBase.launchChromeNewProf.equalsIgnoreCase("Y")) {
				String ffProfilePath = System.getProperty("java.io.tmpdir") + "/firefox_" + UUID.randomUUID();
				profile.setPreference("browser.cache.disk.parent_directory", ffProfilePath);
			}
			options.setProfile(profile);

			// Extra performance + prevent long waits
			options.setPageLoadStrategy(PageLoadStrategy.NONE);
			// Launch: Remote or Local
			try {
				if ((initBase.remoteIP.length() > 5) || hubNodeIP.length() > 2) {
					URL gridUrl = new URL((hubNodeIP.length() > 2) ? hubNodeIP : initBase.remoteIP);
					System.out.println("Starting Remote Firefox on Grid → " + gridUrl);
					driver = new RemoteWebDriver(gridUrl, options);
				} else {
					WebDriverManager.firefoxdriver().setup();
					driver = new FirefoxDriver(options);
				}
			} catch (Exception e) {
				System.out.println("Failed to launch Firefox: " + e.getMessage());
				return driver;
			}
			// Basic driver settings
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
			// Navigate
			driver.get(initBase.URL);
			driver.manage().deleteAllCookies();
		} catch (Exception e) {
			System.out.println("Firefox Browser Error : " + e.getMessage());
//			System.exit(0);
		}
		return driver;
	}

}// END Loaddriver
