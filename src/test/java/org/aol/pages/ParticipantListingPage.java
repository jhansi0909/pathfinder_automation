package org.aol.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ParticipantListingPage extends BasePage
{

	public ParticipantListingPage(WebDriver driver) 
	{
		super(driver);
	}

	/************************* Elements *************************/

	@FindBy(xpath="//div[@class='flex gap-4']/child:: button")
	public WebElement registerParticipantButton;
	
	@FindBy(xpath="//div[text()='Overall Participants']")
	public WebElement overallParticipantHeading;

	/************************* Actions *************************/

	public void ClickOnParticipantRegisterButton() 
	{
		registerParticipantButton.click();
	}
	public boolean isParticipantPageDisplayed() 
	{
		if (overallParticipantHeading.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
}
