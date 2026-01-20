package FileUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ReadXML {
	@Parameters("url")
	@Test
	
	public void main(String url) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
		driver.close();
		@parameters({"browser","url","username","password"})
		@Test
		
		
		public void main2(String browser, String url,String username, String password) {
			if(browser.equalsIgnoreCase("chrome")) {
				driver = new ChromeDriver();
				
			}
			else if(browser.equalsIgnore)
		}
		
		
		
		
			
		}
	}


