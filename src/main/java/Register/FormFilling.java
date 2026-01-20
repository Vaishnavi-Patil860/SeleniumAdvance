package Register;

import java.time.Duration;

import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FormFilling {
	public static void main(String[] args) throws InterruptedException {
		
		
		 ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

	        driver.get("https://demo.automationtesting.in/Register.html");

	        driver.findElement(By.xpath("//input[@placeholder='First Name']"))
	              .sendKeys("Vaishnavi");

	        
	        driver.findElement(By.xpath("//input[@placeholder='Last Name']"))
	              .sendKeys("Patil");

	       
	        driver.findElement(By.xpath("//textarea[@ng-model='Adress']"))
	              .sendKeys("Solapur, Maharashtra");
	        
	        
	        driver.findElement(By.xpath("//input[@type='email']"))
	              .sendKeys("vaishnavi@test.com");

	      
	        driver.findElement(By.xpath("//input[@type='tel']"))
	              .sendKeys("9876543210");

	   
	        driver.findElement(By.xpath("//input[@value='FeMale']")).click();
	        
	     // 7. Hobbies
	        driver.findElement(By.id("checkbox1")).click(); // Cricket
	        driver.findElement(By.id("checkbox2")).click(); // Movies

	        // 8. Languages
	        driver.findElement(By.id("msdd")).click();
	        driver.findElement(By.xpath("//a[text()='English']")).click();
	        driver.findElement(By.xpath("//a[text()='Hindi']")).click();
	        driver.findElement(By.xpath("//body")).click();

	        // 9. Skills Dropdown
	        Select skills = new Select(driver.findElement(By.id("Skills")));
	        skills.selectByVisibleText("Java");

	        // 10. Country Dropdown
	        Select country = new Select(driver.findElement(By.id("countries")));
	        country.selectByVisibleText("India");
	        
	     // 11. Select Country (searchable dropdown)
	        driver.findElement(By.xpath("//span[@role='combobox']")).click();
	        driver.findElement(By.xpath("//li[text()='Australia']")).click();

	        // 12. Date of Birth
	        Select year = new Select(driver.findElement(By.id("yearbox")));
	        year.selectByVisibleText("1999");

	        Select month = new Select(driver.findElement(By.xpath("//select[@placeholder='Month']")));
	        month.selectByVisibleText("April");

	        Select day = new Select(driver.findElement(By.id("daybox")));
	        day.selectByVisibleText("15");
	        
	        // 13. Password
	        driver.findElement(By.id("firstpassword")).sendKeys("Vaish@123");

	        // 14. Confirm Password
	        driver.findElement(By.id("secondpassword")).sendKeys("Vaish@123");

	        // 15. Click Submit Button
	        driver.findElement(By.id("submitbtn")).click();

	        Thread.sleep(3000);
	        driver.quit();

	}

}



