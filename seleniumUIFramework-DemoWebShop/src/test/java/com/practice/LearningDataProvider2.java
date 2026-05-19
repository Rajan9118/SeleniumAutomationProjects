package com.practice;

import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LearningDataProvider2 {
	
	@Test(dataProvider = "data2")
	public void fetchData(String name,String num) {
		Reporter.log(name+" "+num,true);
	}
	
	@DataProvider(name="data1")
	public Object[][] getData1(){
		return new Object[][] {
			{"Apple","sweet"},
			{"mangon","sour"}
		};
		}
	
	@DataProvider(name="data2")
	public Object[][] getdata2(){
		return new Object[][] {
			{"Pune",12},
			{"Puri",34}
		};
		}
	}

}
