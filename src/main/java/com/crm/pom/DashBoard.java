package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashBoard {
	 WebDriver driver;
	    
	    @FindBy(xpath = "//h1[text()='Dashboard']")
	    private WebElement dashboardHeader;
	    
	    
	    
	    public DashBoard(WebDriver driver) {
	       // this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

}
