package AssertionMethods;

//import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotEquals;

import org.testng.annotations.Test;

public class HardAssertionMethod {
	
		@Test
		public void main() {
			String Expected_data="Mani";
			String actual_data="Money";
			assertNotEquals(actual_data, Expected_data,"TestCase fail");
			System.out.println("TestCase pass");
			System.out.println("next steps");
			System.out.println("Click");
			System.out.println("Close");
			
		}
	}


