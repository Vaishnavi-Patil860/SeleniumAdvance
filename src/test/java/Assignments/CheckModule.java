package Assignments;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class CheckModule {
	@Test
	public void main() throws InterruptedException {
		String expectString="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
		String titleString="OrangeHRM";
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		assertEquals(driver.getCurrentUrl(), expectString,"we are not in orangehrm login");
		System.out.println("we are at orangehrm login");
		
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[contains(@class,'oxd-button oxd-button')]")).click();
		
		assertEquals(driver.getTitle(),titleString,"login failed");
		System.out.println("login successfull");
		Thread.sleep(2000);
		
		WebElement admin = driver.findElement(By.xpath("//span[text()='Admin']"));
		assertTrue(admin.isDisplayed(),"admin module is not present");
		System.out.println("admin module is present");
		driver.quit();
		
}

}

