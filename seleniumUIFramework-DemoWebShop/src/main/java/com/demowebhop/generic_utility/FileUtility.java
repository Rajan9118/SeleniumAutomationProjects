package com.demowebhop.generic_utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {
	
    public final String filepath ="/.src/main/resources/CommonDetailsLogin.properties";
	public String fetchDataFromPropertyFile(String KeyName) throws IOException {
		
		//File file = new File("./src/test/resources/CommonDetailsLogin.properties");
		FileInputStream fis = new FileInputStream("filepath");
		Properties prop = new Properties();
		prop.load(fis);
		return prop.getProperty(KeyName);
		
	}

}
