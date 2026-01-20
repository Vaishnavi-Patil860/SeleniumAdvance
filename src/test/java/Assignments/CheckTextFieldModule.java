package Assignments;


	import static org.testng.Assert.assertEquals;

	import java.time.Duration;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.annotations.Test;

	public class CheckTextFieldModule {
		
	    @Test
		public void main() throws InterruptedException {
			String expectString="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
			String testData="Admin";
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			assertEquals(driver.getCurrentUrl(), expectString,"we are not in orangehrm login");
			System.out.println("we are at orangehrm login");
			
			WebElement username = driver.findElement(By.name("username"));
			Thread.sleep(2000);
			username.sendKeys("Admin");
			Thread.sleep(2000);
			String value = username.getAttribute("value");
			Thread.sleep(2000);
			assertEquals(value,testData,"data is not present");
			System.out.println("data is present");
			driver.quit();

	}
}


