package com.vtiger.generic.baseconfig;

import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.vtiger.generic.databaseutility.DatabaseUtility;
import com.vtiger.generic.fileutility.FileUtility;
import com.vtiger.generic.webdriverutility.WebDriverUtility;
import com.vtiger.pageobjects.LoginPage;

public class BaseClass {
	/**
	 * @author GallantCaptain
	 * @description This class is used to initialize the WebDriver and perform common setup and tear downs. 
	 * It will be extended by all the test classes to inherit the setup and, tear down methods. 
	 * The setup includes loading properties, launching the browser, and logging in to the application. 
	 * The tear down includes closing the browser, database connections, etc. and any other cleanup activities.
	 */

	// Declare WebDriver and other common variables here
	public WebDriver driver;
	public Properties properties;
	public FileUtility fileUtility = new FileUtility();
	public WebDriverUtility webDriverUtility = new WebDriverUtility();
	public DatabaseUtility databaseUtility = new DatabaseUtility(); //Initialize the DatabaseUtility
	public static final Logger log = LogManager.getLogger(BaseClass.class);
	
	//Initialize ExtentReports variables here (e.g., ExtentReports, ExtentTest)
	public ExtentReports report;
	public ExtentTest test;

	// This will run before the entire test suite starts
	@BeforeSuite
	public void configBeforeSuite() throws Exception {
		log.info("=== Before Suite: Setting up database connections, global configurations, abd ExtentReports ===");
		log.info("=== Step 1: Establishing database connection ===");
		databaseUtility.connectToDatabase();
		
		log.info("=== Step 2: Extent Reports Setup ===");
		ExtentSparkReporter spark = new ExtentSparkReporter("./test-output/ExtentReport.html");
		spark.config().setDocumentTitle("vTiger CRM Automation Report");
		report = new ExtentReports();
		report.attachReporter(spark);		
	}

	// This will run once before any test class starts
	@BeforeClass
	public void configBeforeClass() {
		System.out.println("=== Loading properties & launching the browser===");
		try {
			properties = fileUtility.loadProperties("./src/test/resources/commonData.properties");
			String browser = properties.getProperty("browser");
			String url = properties.getProperty("url");

			if (browser.equalsIgnoreCase("chrome")) 
				driver = new ChromeDriver();
			else if (browser.equalsIgnoreCase("firefox")) 
				driver = new FirefoxDriver();
			else 
				driver = new EdgeDriver();
			
			webDriverUtility.waitForPageToLoadThenMaximize(driver);
			driver.get(url);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// Additional setup like initializing page objects can be done here.
	@BeforeMethod
	public void configBeforeMethod() throws Exception {
		log.info("=== Before Method: Logging in to the application ===");
		// This step is done after creating atleast one POM class (login) and login method
		String USER = fileUtility.getDataFromPropertyFile("username");
		String PASS = fileUtility.getDataFromPropertyFile("password");
		
		log.info("Loggin into the application");
		LoginPage loginPage = new LoginPage(driver);
		loginPage.loginToCRM(USER, PASS);
	}

	// This will run once after all test methods in the class have run
	@AfterClass
	public void configAfterClass() {
		log.info("=== After Class: Closing the browser ===");
		if (driver != null) {
			driver.quit();
		}
	}

	/*
	 * // This will run after the entire test suite has finished. The Teardown of database connections,
	 * global configurations, and ExtentReports can be done here.
	 */
	@AfterSuite
	public void configAfterSuite() throws Exception {
		log.info("=== After Suite: Tearing down database connections, global configurations, and ExtentReports - Flush Reports ===");
		log.info("=== Step 3: Closing Database Connection ===");
		databaseUtility.closeDatabaseConnection();
		
		log.info("=== Step 4: Flushing Reports ===");
		report.flush(); //This generates the actual report *html* file. Mandatory to use to generate reports. 		
	}
}
