package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginHRM {
	@FindBy(name="username")
	public WebElement username;
	@FindBy(css = "input[name='password']")
	public WebElement passward;
	@FindBy(xpath = "//button[@type='submit']")
	public WebElement login_button;
	
	public LoginHRM(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public WebElement username() {
		return username;
	}
	public  WebElement passward() {
		return passward;
		
	}
	public WebElement Login_button() {
		return login_button;
		
	}

}
