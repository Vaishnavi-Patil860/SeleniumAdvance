package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {
	
	@FindBy(name="username")
	public WebElement username;
	
	@FindBy(css ="input[name = 'password']")
	public WebElement password;
	
	@FindBy(xpath ="//button[@type'submit']")
	public WebElement login_button;
	
	public Login(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public WebElement username() {
		return username;
		
	public WebElement passwoed() {
		return username;
		
	}
	}
	

}
