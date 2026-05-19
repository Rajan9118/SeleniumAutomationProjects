package com.demowebshop.register;
import java.io.IOException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.demowebhop.generic_utility.ExcelUtility;
import com.demowebhop.generic_utility.FileUtility;
import com.demowebhop.generic_utility.JavaUtility;
import com.demowebhop.generic_utility.WebDriverUtility;
import com.demowebshop.object_repository.RegisterPage;



public class RegisterNewUserTest {

	public static <RegisterResultPage> void main(String[] args) throws IOException {
		//Reading data from properties file
		FileUtility fu=new FileUtility();
		String browser = fu. fetchDataFromPropertyFile("Browser");
		String url = fu. fetchDataFromPropertyFile("URL");

		
		//Reading data from excel file
		ExcelUtility eu=new ExcelUtility();
		String fn = eu.fetchDataFromSingleCellInExcelFile("registerNewUser",5 , 0);
		String ln = eu.fetchDataFromSingleCellInExcelFile("registerNewUser",5 , 1);
		String emailpart1 = eu.fetchDataFromSingleCellInExcelFile("registerNewUser",5 , 2);
		String emailpart2 = eu.fetchDataFromSingleCellInExcelFile("registerNewUser",5 , 3);
		String password = eu.fetchDataFromSingleCellInExcelFile("registerNewUser",5 , 4);

		
		WebDriver driver=null;
		if (browser.contains("chrome")) {
			driver=new ChromeDriver();
		}else if (browser.contains("edge")) {
			driver=new EdgeDriver();
		}else if (browser.contains("firefox")) {
			driver=new FirefoxDriver();
		} 
		JavaUtility ju=new JavaUtility();
		WebDriverUtility wdu=new WebDriverUtility();
		wdu.maximizeBrowser(driver);
		wdu.addGlobalWaitToPage(driver, 10);
		wdu.openWebPage(driver, url);
		driver.findElement(By.linkText("Register")).click();
		driver.findElement(By.id("gender-male")).click();
		driver.findElement(By.id("FirstName")).sendKeys(fn);
		driver.findElement(By.id("LastName")).sendKeys(ln);
		driver.findElement(By.id("Email")).sendKeys(emailpart1+ju.getRandomNumber(9999999)+"@"+emailpart2);
		driver.findElement(By.id("Password")).sendKeys(password);
		driver.findElement(By.id("ConfirmPassword")).sendKeys(password);
		driver.findElement(By.id("register-button")).click();
		//Verifying account creation\
		RegisterPage rp=new RegisterPage(driver);
		RegisterResultPage rrp=new RegisterResultPage(driver);
		hp.clickOnresultPage();
		rp.registerAsNewUser(fn, emailpart1, emailpart2, password);
		String successMessage = rrp.fetchTextOfSuccessMessage();
		if (successMessage.contains("Your registration completed")) {
			System.out.println("Test case status: Pass");
		} else {
			System.out.println("Test case status: Fail");

		}


	}

}