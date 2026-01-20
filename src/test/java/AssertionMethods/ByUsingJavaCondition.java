package AssertionMethods;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ByUsingJavaCondition {
	public static void main(String[] args) {
		
		String expected_landingPage="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        String actual_landPage = driver.getCurrentUrl();
        if(expected_landingPage.equals(actual_landPage)) {
          System.out.println("i am in login");   
        }
        else {
        	System.out.println("i am not in login");
        }
	}

}
