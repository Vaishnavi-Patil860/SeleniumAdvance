package AssertionMethods;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class MyntraAssert {
	@Test(enabled=false)
	public void hardAssert() throws InterruptedException {
		String expected_url = "https://www.myntra.com/";
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.myntra.com/");
		assertEquals(driver.getCurrentUrl(),expected_url,"i am not in targeted page");
		System.out.println("i am in my targated page");
		Actions act = new Actions(driver);
		WebElement men = driver.findElement(By.xpath("//a[@data-group='men']"));
		act.moveToElement(men).perform();
		Thread.sleep(2000);
		WebElement jackets = driver.findElement(By.xpath("//a[text()='Jackets' and @data-reactid='41']"));
		assertTrue(jackets.isDisplayed(),"jackets is not visible");
		System.out.println("jackets is visible");
	}
	
	public void softAssert() throws InterruptedException {
		String expected_url = "https://www.myntra.com/";
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.myntra.com/");
	    SoftAssert soft = new SoftAssert();
		soft.assertEquals(driver.getCurrentUrl(),expected_url,"i am not in targeted page");
		System.out.println("i am in my targated page");
		WebElement men = driver.findElement(By.xpath("//a[@data-group='men']"));
		Actions act = new Actions(driver);

		act.moveToElement(men).perform();
		Thread.sleep(2000);
		WebElement jackets = driver.findElement(By.xpath("//a[text()='Jackets' and @data-reactid='41']"));
		soft.assertTrue(jackets.isDisplayed(),"jackets is not visible");
		System.out.println("jackets is visible");
		driver.close();
		soft.assertAll();
	}

}
