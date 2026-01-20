package Assignments;

	import static org.testng.Assert.assertEquals;

	import java.time.Duration;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.annotations.Test;

	public class CheckLogin {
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
			Thread.sleep(2000);
			driver.findElement(By.name("password")).sendKeys("admin123");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[contains(@class,'oxd-button oxd-button')]")).click();
			assertEquals(driver.getTitle(),titleString,"login failed");
			System.out.println("login successfull");
			driver.quit();
			
	}
}


