package org.aol.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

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
	
	@FindBy(xpath="//input[@name='firstName']")
	public WebElement firstNameField;
	
	@FindBy(xpath="//input[@name='lastName']")
	public WebElement lastNameField;
	
	@FindBy(xpath="//input[@name='emailId']")
	public WebElement emailIDField;
	
	@FindBy(xpath="//input[@name='phoneNumber']")
	public WebElement phoneNumberField;
	
	@FindBy(xpath="//abbr[@title='How did you know about the course?']")
	public WebElement howDidYouKnowAboutTheCourseDropdownButton;
	
	@FindBy(xpath="//div[@id=':rd:-form-item']//button[@role='checkbox']")
	public WebElement likeToReceiveUpdatesCheckbox;
	
	@FindBys(@FindBy(xpath="//div[@role='option']"))
	public List<WebElement> listOfReferanceSources;
	
	@FindBy(xpath="//button[text()='Continue']")
	public WebElement continueButton;
	
	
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
	
	public void enterFirstName(String value)
	{
		firstNameField.sendKeys(value);
	}
	
	public void enterLastName(String value)
	{
		lastNameField.sendKeys(value);
	}
	
	public void enterEmailID(String value)
	{
		emailIDField.sendKeys(value);
	}
	
	public void enterPhoneNumber(String value)
	{
		phoneNumberField.sendKeys(value);
	}
	
	public void ClickOnHowDidYouKnowAboutTheCourseDropdownButton()
	{
		howDidYouKnowAboutTheCourseDropdownButton.click();
	}
	
	public void selectRefferanceSource(int index)
	{
		listOfReferanceSources.get(index).click();
	}
	
	public void ClickOnLikeReceiveUpdatesCheckBox()
	{
		likeToReceiveUpdatesCheckbox.click();
	}
	public void clickOnContinueButton()
	{
		continueButton.click();
	}
	public String enteredFirstName()
	{
		return firstNameField.getAttribute("value");
	}
	public String enteredLastName()
	{
		return lastNameField.getAttribute("value");
	}
	public String enteredEmailID()
	{
		return emailIDField.getAttribute("value");
	}
	public String enteredPhoneNumber()
	{
		return phoneNumberField.getAttribute("value");
	}
}
