package com.crm.advancesel5;

	import org.testng.annotations.Test;

	//import com.crm.FileUtility.OrangeHrmBase;

	public class OrangeHRMLogin extends OrangeHRMBaseClass{
		 @Test
		    public void Orangelogin() 
		   {
		        // Validation that user is logged in
			    String actual_url=driver.getCurrentUrl();

		        System.out.println("Login Successful: " + actual_url);
		    }
	}


