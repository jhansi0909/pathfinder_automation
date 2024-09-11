package org.aol.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ConfirmYourRegistrationDetailsPage extends BasePage
{
	public ConfirmYourRegistrationDetailsPage(WebDriver driver)
	{
		super(driver);
	}

	/************************* Elements *************************/

	@FindBy(xpath="//p[text()='Confirm your Registration Details']")
	public WebElement confirmYourRegistrationDetailsMsg;
	
	
	/************************* Actions *************************/

	public boolean isConfirmYourRegistrationDetailsPageDiplayed()
	{
		if(confirmYourRegistrationDetailsMsg.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
}
