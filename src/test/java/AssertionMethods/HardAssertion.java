package AssertionMethods;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertNull;
//import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

public class HardAssertion {
@Test
public void main() {
	String expected_url = "https://demowebshop.tricentis.com/";
	String actual_url = "https://demowebshop.tricentis.com/";
	//assertEquals()
	assertEquals(actual_url, expected_url, "both url are not same");
	System.out.println("both url are same");
	
	//assertNotEquals()
	//assertNotEquals(actual_url, expected_url, "both url is same");
	//System.out.println("both url are not same");
	
	//assertTrue
	int a=10;
	int b=10;
	assertTrue(a==b);
	System.out.println("data is same");
	
	//assertFalse()

	int a1=10;
	int b1=5;
	assertFalse(a1==b1);
	System.out.println("data is not same");
	
	//assertNull
	String str = null;
	assertNull(str);
	System.out.println("data is null");
	
	//assertNotNull
	String str1 = "vaishnavi";
	assertNotNull(str1);
	System.out.println("data is not null");
	

	
	
}

}
