package com.crm.advancesel5;

import static org.testng.Assert.fail;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class withBaseClass extends BaseClass1{
	@Test
	public void tc_001(){
		String test_data="jwellery";
		WebElement searchfield = driver.findElement(By.id("small-searchterms"));
		//searchfield.sendKeys(test_data);
		if(test_data.equals(searchfield.getAttribute("value"))) {
			System.out.println("data is successfully passed");
			
		}
		else {
			fail("data is not present and defect is found");
			
		}
		
	}

}
