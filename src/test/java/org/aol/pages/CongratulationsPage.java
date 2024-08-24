package org.aol.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CongratulationsPage extends BasePage
{
	public CongratulationsPage(WebDriver driver)
	{
		super(driver);
	}

	/************************* Elements *************************/

	@FindBy(xpath="//p[text()='Congratulations!']")
	public WebElement congratulationsMsg;
	
	@FindBy(xpath="//a[contains(@href,'https://qa-enroll.artofliving.org/ca-en/programs')]")
	public WebElement registrationlink;
	
	
	/************************* Actions *************************/

	public boolean isCongratulationsPageDiplayed()
	{
		if(congratulationsMsg.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public void clickOnRegistrationLink()
	{
		registrationlink.click();
	}
	
}
