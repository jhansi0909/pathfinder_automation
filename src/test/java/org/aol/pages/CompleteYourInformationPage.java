package org.aol.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CompleteYourInformationPage extends BasePage
{
	public CompleteYourInformationPage(WebDriver driver)
	{
		super(driver);
	}

	/************************* Elements *************************/

	@FindBy(xpath="//p[text()='Complete your Personal Information']")
	public WebElement CompleteYourPersonalInformationMsg;
	
	@FindBy(xpath="//p[contains(text(),'course is not available')]")
	public WebElement thisCourseIsNotAvailableInYourCountryMsg;
	
	
	/************************* Actions *************************/

	public boolean isCompleteYourPersonalInformationPageDiplayed()
	{
		if(CompleteYourPersonalInformationMsg.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	
	public boolean isCourseIsNotAvailableInYourCountryMsgDiplayed()
	{
		if(thisCourseIsNotAvailableInYourCountryMsg.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
}
