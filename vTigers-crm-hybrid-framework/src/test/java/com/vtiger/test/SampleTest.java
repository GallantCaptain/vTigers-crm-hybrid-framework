package com.vtiger.test;

import com.vtiger.generic.excelutility.ExcelUtility;
import com.vtiger.generic.fileutility.FileUtility;

public class SampleTest {

	public static void main(String[] args) {
		/* This is meant to be a placeholder smoke test for the framework. 
		 * I have not created the actual files yet, so this will throw an exception if you run it as is.
		 * Furthermore, I have not implemented the actual logic to launch the browser and perform any actions on the web application.
		 * Lastly, the purpose of this test is to verify that the utility classes are working as expected and can read data from the configuration and test data files,
		 * and we test this without creating the TestNG annotations and test methods, just to verify that the utility classes are working as expected.
		 * This is a smoke test for Step 1 of the framework.*/
		try {
		//Create instances of utility classes
		FileUtility fUtility = new FileUtility();
		ExcelUtility excelUtility = new ExcelUtility();
		
		//1. Read configuration data.  
		System.out.println("Reading configuration data...");
		String url = fUtility.getDataFromPropertyFile("url");
		String browser = fUtility.getDataFromPropertyFile("browser");
		String username = fUtility.getDataFromPropertyFile("username");
		String password= fUtility.getDataFromPropertyFile("password");
		System.out.println("URL: " + url);
		System.out.println("Browser: " + browser);
		System.out.println("Username: " + username);
		System.out.println("Password: " + password);
		
		System.out.println("Properties file read successfully.");
		
		//2. Read test data from Excel. Assumption: Excel file has a sheet named "TestData" with columns "TestCaseID", "Input", "ExpectedResult"
		System.out.println("\nReading test data from Excel...");
		String orgName = excelUtility.getDataFromExcel("TestData", 1, 0); // Reads from row 1, column 1 (A2); *Remember: Index starts from 0*
		String phoneNum = excelUtility.getDataFromExcel("TestData", 1, 1); // Reads from row 1, column 2 (B2); *Remember: Index starts from 0*
		System.out.println("Organization Name: " + orgName);
		System.out.println("Phone Number# " + phoneNum);
		
		System.out.println("Excel file read successfully.");
		
		} catch (Exception e) {
			System.err.println("Critical Failure: Forget to create the files? " + e.getMessage());
			e.printStackTrace();
		}
		
	}

}
