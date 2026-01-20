package DataProvider;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import DDT.ReadFromExcelFile;

public class Simple {
		@DataProvider(name="login")
	public Object[][] sender(){
		Object[][] obj =new Object[2][2];
		obj[0][0]=ReadFromExcelFile.getData("C:\\Users\\91876\\OneDrive\\Documents\\OrangeHRM.xlsx","login",0,0);
		obj[0][1]=ReadFromExcelFile.getData("C:\\Users\\91876\\OneDrive\\Documents\\OrangeHRM.xlsx","login",0,1);
		obj[1][0]=ReadFromExcelFile.getData("C:\\Users\\91876\\OneDrive\\Documents\\OrangeHRM.xlsx","login",1,0);
		obj[1][1]=ReadFromExcelFile.getData("C:\\Users\\91876\\OneDrive\\Documents\\OrangeHRM.xlsx","login",1,1);
		obj[2][0]=ReadFromExcelFile.getData("C:\\Users\\91876\\OneDrive\\Documents\\OrangeHRM.xlsx","login",2,0);
		obj[2][1]=ReadFromExcelFile.getData("C:\\Users\\91876\\OneDrive\\Documents\\OrangeHRM.xlsx","login",2,1);

		return obj;

	}
	@Test (dataProvider = "login")
	public void receiver(String user,String pass) throws InterruptedException  {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.name("username")).sendKeys(user);
		driver.findElement(By.name("password")).sendKeys(pass);
		
		Thread.sleep(2000);
		driver.quit();
		
	}
	
	}


