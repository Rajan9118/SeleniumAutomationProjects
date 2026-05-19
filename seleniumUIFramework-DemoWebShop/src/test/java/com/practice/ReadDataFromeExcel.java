package com.practice;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadDataFromeExcel {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
  
		File file = new File("/.src/main/resources/CommonDetailsLogin.properties");
		FileInputStream fis=new FileInputStream(file);
		Properties prop=new Properties();
		prop.load(fis);
		
	}

}
