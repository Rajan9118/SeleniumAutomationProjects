package com.demowebshop.login;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.demowebhop.generic_utility.FileUtility;

public class LoginTest {

	public static void main(String[] args) throws IOException {
		//Readding data From Properties file
		FileUtility fu= new FileUtility();
		String ur = fu.fatchDataFromPropertyFile("URL");
		String email = fu.fatchDataFromPropertyFile("Email");
		String password = fu.fatchDataFromPropertyFile("Password");
		String title = fu.fatchDataFromPropertyFile("ExpectedTitle");

		
		
		// TODO Auto-generated method stub
        //1.Lunch Browser (Chrome)
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
        //2.Navigate to DemoWebShop
		driver.get(ur);
        //3.click on Login Link
		driver.findElement(By.linkText("Login in")).click();
        //4.Enter valid email and password
		driver.findElement(By.id("Email")).sendKeys(email);
		driver.findElement(By.id("Password")).sendKeys(password);
        //5.Click on login Button
		driver.findElement(By.cssSelector("[value='Log in']")).click();
        //6.Click on Account link (Email and Password)
		driver.findElement(By.xpath("//div[@class=\"header-links\"]/..//a[@class='account']"));
        //7.Verify if user is navigate to "my account" page
		WebElement myAccountFile = driver.findElement(By.xpath("//h1"));
		if(myAccountFile.isDisplayed()) {
			System.out.println("The my account page is Displayed: Pass");
		
		} else {
			System.out.println("The my account page is Displayed: fail");
		}
        //8.Click on Login Link
		driver.findElement(By.linkText("Log out")).click();
        //9.Verify if user is navigate to home page.
		String actualTitle=driver.getTitle();
		if (actualTitle.equals(title))
		{
			System.out.println("The test case status: pass");
		} else {
			System.out.println("The test casse status: fail.");
		}
		wdu.quitFromTheBrowser(driver);
	}
	@Test
	public void recoverPassword() throws IOException {
		FileUtility fu=new FileUtility();
		String browser = fu.fatchDataFromPropertyFile("Browser");
		
	}

}

