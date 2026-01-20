package com.crm.advancesel5;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;


public class BaseClass1 {
	public static WebDriver driver = null;
	//public static String username1="Admin";
	//public static String username ="admin123";
	public static String browser = "chrome";
	@BeforeClass
	
	public void precondition() {
		if(browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
			
		}
		else if(browser.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver();
			
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
			
			
		}
		else {
			driver = new ChromeDriver();
		}
	
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("url");
	

}
@BeforeMethod
public void login() throws IOException {
	driver.findElement(By.className("ico-login")).click();
	driver.findElement(By.id("Email")).sendKeys("admin02gmail.com");
	driver.findElement(By.id("Password")).sendKeys("Admin02");;
	driver.findElement(By.cssSelector("input[value='Log in']")).click();
	System.out.println("login is successful");
}
	
	@AfterMethod
	public void logout() {
		driver.findElement(By.className("ico-logout")).click();
		System.out.println("Logout is Successfull");
		
		
	}
@AfterClass
public void postCondition() throws InterruptedException {
	Thread.sleep(1000);
	driver.quit();
}
	
    }
