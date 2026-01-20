package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Admin {

    @FindBy(xpath = "//button[@class='oxd-button oxd-button--medium")
    private WebElement add_plus;

    @FindBy(xpath = "//div[@class='oxd-select-wrapper']")
    private WebElement userRole;

    @FindBy(xpath = "(//div[@class='oxd-select-wrapper'])[2]")
    private WebElement status;

    @FindBy(xpath = "//input[@type='password']")
    private WebElement password;

    @FindBy(xpath = "//div[@class='oxd-autocomplete-wrapper']")
    private WebElement employee_name;

    @FindBy(xpath = "//input[@class='oxd-input oxd-input--active']")
    private WebElement username;

    @FindBy(xpath = "(//input[@type='password'])[2]")
    private WebElement confirm_password;

    @FindBy(xpath = "//button[@type='submit' and text()=' Save ']")
    private WebElement save;

    public Admin(WebDriver driver) {
	PageFactory.initElements(driver, this);
    }
    
    public WebElement add_plus() {
		return add_plus;
		}
	
	public WebElement userRole() {
		return userRole;
		}
	
	public WebElement status() {
		return status;
		}
	

	public WebElement employee_name() {
		return employee_name;
		}
	
	public WebElement username() {
		return username;
		}
	
	public WebElement confirm_password() {
		return confirm_password;
		}
	
	public WebElement save() {
		return save;
		}
}