package com.vtiger.generic.fileutility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {
	/* This method reads data from the common property file */
	public String getDataFromPropertyFile(String key) throws IOException {
	String obj = "./src/test/resources/commonData.properties";
	FileInputStream fis = new FileInputStream(obj);
	
	Properties prop = new Properties();
	prop.load(fis);
	return prop.getProperty(key);
	}

	public Properties loadProperties(String string) {
		// Return null for now, as the implementation is not provided in the original code snippet
		return null;
	}
}
