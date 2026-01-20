package com.crm.advancesel5;

	import java.time.Duration;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.edge.EdgeDriver;
	import org.openqa.selenium.firefox.FirefoxDriver;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;
	import org.testng.annotations.AfterClass;
	import org.testng.annotations.AfterMethod;
	import org.testng.annotations.BeforeClass;
	import org.testng.annotations.BeforeMethod;

	public class OrangeHRMBaseClass 
	{

	    public static WebDriver driver;
	    public static WebDriverWait wait;
	    String browser = "chrome";

	    @BeforeClass
	    public void preCondition() 
	    {
	        if (browser.equalsIgnoreCase("chrome")) 
	        {
	            driver = new ChromeDriver();
	        } 
	        else if (browser.equalsIgnoreCase("edge")) 
	        {
	            driver = new EdgeDriver();
	        } 
	        else if (browser.equalsIgnoreCase("firefox")) 
	        {
	            driver = new FirefoxDriver();
	        } 
	        else 
	        {
	            driver = new ChromeDriver();
	        }

	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        driver.get("https://opensource-demo.orangehrmlive.com/");
	    }

	    @BeforeMethod
	    public void login() 
	    {
	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username"))).sendKeys("Admin");

	        driver.findElement(By.name("password")).sendKeys("admin123");

	        driver.findElement(By.xpath("//button[@type='submit']")).click();

	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Dashboard']")));
	    }

	    @AfterMethod
	    public void logout() 
	    {
	        driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();
	        
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Logout']"))).click();
	    }

	    @AfterClass
	    public void postCondition() 
	    {
	        driver.quit();
	    }
	}

