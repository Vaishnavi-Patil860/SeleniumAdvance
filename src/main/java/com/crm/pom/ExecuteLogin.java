package com.crm.pom;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ExecuteLogin {
	@Test
	public void valid() throws S {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("");
		Login log = new Login(driver);
		log.username.sendKeys("Admin");
		log.password.sendKeys("admin123");
		log.login_button.click();
		Thread.sleep(3000);
		driver.close();
		

	}

}
