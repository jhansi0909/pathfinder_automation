package org.aol.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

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
	
	@FindBy(xpath="//button[@id=':rd:-form-item']")
	public WebElement howDidYouKnowAboutTheCourseDropdownButton;
	
	@FindBy(xpath="//button[@id=':rd:-form-item']/parent::div/following-sibling::select")
	public WebElement referanceSourcesDropdown;
	
	@FindBy(xpath="//button[@id=':rb:-form-item']")
	public WebElement genderDropdownButton;
	
	@FindBy(xpath="//button[@id=':rb:-form-item']/parent::div/following-sibling::select")
	public WebElement genderDropdown;
	
	@FindBy(xpath="//div[@id=':rf:-form-item']//button[@role='checkbox']")
	public WebElement likeToReceiveUpdatesCheckbox;
	
	@FindBy(xpath="//button[text()='Continue']")
	public WebElement continueButton;
	
	@FindBy(xpath="(//p[text()='Course Type']//span)[2]")
	public WebElement courseTypeValue;
	
	@FindBy(xpath="(//p[text()='Venue']//span)[2]")
	public WebElement venueValue;
	
	@FindBy(xpath="(//p[text()='Date & Time']//p//span)[2]")
	public WebElement dateAndTimeValue;
	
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
	
	public void ClickOnGenderDropdownButton()
	{
		genderDropdownButton.click();
	}
	public void selectReferanceSourace(int index)
	{
		Select select = new Select(referanceSourcesDropdown);
		select.selectByIndex(index);
	}
	public void selectReferanceSourace(String value)
	{
		Select select = new Select(referanceSourcesDropdown);
		select.selectByVisibleText(value);
	}
	public void selectGender(int index)
	{
		Select select = new Select(genderDropdown);
		select.selectByIndex(index);
	}
	public void selectGender(String value)
	{
		Select select = new Select(genderDropdown);
		select.selectByVisibleText(value);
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
	
	public String getCourseType()
	{
		return courseTypeValue.getText();
	}
	public String getVenue() 
	{
		return venueValue.getText();
	}
	public String getDateAndTime()
	{
		return dateAndTimeValue.getText();
	}
}
