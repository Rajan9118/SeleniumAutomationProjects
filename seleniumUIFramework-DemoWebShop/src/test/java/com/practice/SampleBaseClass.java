package com.practice;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SampleBaseClass {
  @BeforeSuite
  public void configBeforeSuit() {
	  System.out.println("---Executing Before Suite---");
	  
  }
  @BeforeTest
  public void configBeforeTest() {
	  System.out.println("---Executing Before Test---");
	  
  }
  @BeforeClass
  public void configBeforeClass() {
	  System.out.println("--Executing Before Class---");
  }
  @BeforeMethod
  public void configBeforeMethod() {
	  System.out.println("---Executing Before Method---");
  }
  
  @Test
  public void configAfterTest() {
	  System.out.println("---Executing Before Method---");
  }
  @AfterMethod
  @AfterClass
  @AfterTest
  @AfterSuite
  
}
