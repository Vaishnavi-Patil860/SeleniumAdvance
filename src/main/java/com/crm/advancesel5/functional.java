/*package com.crm.advancesel5;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class functional {
	
	@Test(priority = 0)
	public void testCase1() throws Exception {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		WebElement userNameTextField = driver.findElement(By.name("username"));
		userNameTextField.sendKeys("Admin");
		WebElement passwordTextField = driver.findElement(By.name("password"));
		passwordTextField.sendKeys("admin123");
		driver.findElement(By.cssSelector("button[type='submit']")).click();
		
		WebElement assignLeave = driver.findElement(By.xpath("//button[@title='Assign Leave']"));
		if(assignLeave.isDisplayed()) {
			System.out.println("Assign leave Button is Displayong Test Case Pass");
		}else {
			driver.close();
			throw new Exception("Assign leave Button is Not Displayong Test Case Fail");
		}
		driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();
		driver.findElement(By.xpath("//ul[@class='oxd-dropdown-menu']/li[4]/a")).click();
		driver.close();
		
	}
	
	@Test(priority = 1)
	public void testCase2() throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		WebElement userNameTextField = driver.findElement(By.name("username"));
		userNameTextField.sendKeys("Admin");
		WebElement passwordTextField = driver.findElement(By.name("password"));
		passwordTextField.sendKeys("admin123");
		driver.findElement(By.cssSelector("button[type='submit']")).click();
		
		driver.findElement(By.xpath("//input[@placeholder='Search']")).sendKeys("admin");
		WebElement AdminBut = driver.findElement(By.xpath("//span[text()='Admin']"));
		
		if(AdminBut.isDisplayed()) {
			System.out.println("Admin Button is Displaying Test Case Pass");
		}else {
			driver.close();
			throw new Exception("Admin Button  Button is Not Displayong Test Case Fail");
		}
		
		AdminBut.click();
		
		driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();
		driver.findElement(By.xpath("//ul[@class='oxd-dropdown-menu']/li[4]/a")).click();
		
		 driver.close();

	}
	
	
	
	
	@Test(priority = 2)
	public void testCase3() throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		WebElement userNameTextField = driver.findElement(By.name("username"));
		userNameTextField.sendKeys("Admin");
		WebElement passwordTextField = driver.findElement(By.name("password"));
		passwordTextField.sendKeys("admin123");
		driver.findElement(By.cssSelector("button[type='submit']")).click();
		
		WebElement applyLeave = driver.findElement(By.xpath("//div[@title='Apply Leave']"));
		if(applyLeave.isEnabled()) {
			System.out.println("Apply leave Button is Displayong Test Case Pass");
		}else {
			driver.close();
			throw new Exception ("Apply leave Button is Not Displayong Test Case Fail");
		}
		
		applyLeave.click();
		driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();
		driver.findElement(By.xpath("//ul[@class='oxd-dropdown-menu']/li[4]/a")).click();
		
		driver.close();
		
	}

}*/

package com.crm.advancesel5;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class functional {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    public void login() {
        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
    }

    @Test(priority = 0)
    public void testCase1() throws Exception {
        login();

        WebElement assignLeave = driver.findElement(By.xpath("//button[@title='Assign Leave']"));

        if (assignLeave.isDisplayed()) {
            System.out.println("Assign Leave button is displaying — Test Case PASS");
        } else {
            throw new Exception("Assign Leave button is NOT displaying — Test Case FAIL");
        }

        driver.findElement(By.cssSelector("span.oxd-userdropdown-tab")).click();
        driver.findElement(By.xpath("//ul[@class='oxd-dropdown-menu']/li[4]/a")).click();
    }

    @Test(priority = 1)
    public void testCase2() throws Exception {
        login();

        driver.findElement(By.xpath("//input[@placeholder='Search']")).sendKeys("admin");
        WebElement adminBtn = driver.findElement(By.xpath("//span[text()='Admin']"));

        if (adminBtn.isDisplayed()) {
            System.out.println("Admin button is displaying — Test Case PASS");
        } else {
            throw new Exception("Admin button is NOT displaying — Test Case FAIL");
        }

        adminBtn.click();

        driver.findElement(By.cssSelector("span.oxd-userdropdown-tab")).click();
        driver.findElement(By.xpath("//ul[@class='oxd-dropdown-menu']/li[4]/a")).click();
    }

    @Test(priority = 2)
    public void testCase3() throws Exception {
        login();

        WebElement applyLeave = driver.findElement(By.xpath("//div[@title='Apply Leave']"));

        if (applyLeave.isDisplayed()) {
            System.out.println("Apply Leave button is displaying — Test Case PASS");
        } else {
            throw new Exception("Apply Leave button is NOT displaying — Test Case FAIL");
        }

        applyLeave.click();

        driver.findElement(By.cssSelector("span.oxd-userdropdown-tab")).click();
        driver.findElement(By.xpath("//ul[@class='oxd-dropdown-menu']/li[4]/a")).click();
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
