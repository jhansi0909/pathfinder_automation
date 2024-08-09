package org.aol.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage
{
	public LoginPage(WebDriver driver)
	{
		super(driver);
	}

	/************************* Elements *************************/
	
	@FindBy(xpath="//input[@name='username']") 
	WebElement usernameField;
	
	@FindBy(xpath="//input[@name='password']") 
	WebElement passwordField;
	
	@FindBy(xpath="//input[@name='login']") 
	WebElement loginBtn;
	
	/************************* Actions *************************/
	
	public void enterEmail(String value)
	{
		usernameField.sendKeys(value);
	}
	
	public void enterPassword(String value)
	{
		passwordField.sendKeys(value);
	}
	
	public void clickOnLoginBtn()
	{
		loginBtn.click();
	}
	
	public boolean isLoginPageDisplayed()
	{
		if (usernameField.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	
}
