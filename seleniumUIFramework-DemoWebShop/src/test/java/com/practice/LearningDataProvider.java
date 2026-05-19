package com.practice;

import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LearningDataProvider {
	
	    @Test(dataProvider = "DemoData")
	      public void readDatafromprovider(String name,int age) {
	    	Reporter.log("My name is"+name+" and my age is"+age);
		
	    }
	    
	    
		@DataProvider(name ="DemoData")
		public Object getData() {
			 Object[][] data = new Object[][]{
				{"Rajan", 23},
				{"Abhi",25},
				{"Amit",27},
			};
			return data;
	}
		@Test(dataProvider = "registerData")
		public void printData(String fn,String ln,String email1, String email2, String password) {
			System.out.println(fn+" "+ln+" "+email1+" "+email2+" "+password);
		}

}
