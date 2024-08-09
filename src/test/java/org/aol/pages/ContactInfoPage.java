package org.aol.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

public class ContactInfoPage extends BasePage
{
	public ContactInfoPage(WebDriver driver)
	{
		super(driver);
	}
	/************************* Elements *************************/
	@FindBy(xpath=" //span[text()='Contact Info']")
	public WebElement contactInfoHeading;
	
	@FindBy(xpath="//input[@placeholder='Select contact name']")
	public WebElement contactNameField;
	
	@FindBy(xpath="//input[@placeholder='Select contact email']")
	public WebElement contactEmailField;
	
	@FindBy(xpath="//input[@placeholder='Select contact number']")
	public WebElement contactNumberField;
	
	@FindBy(xpath="//textarea[@placeholder='Select course email']")
	public WebElement courseEmailField;
	
	@FindBy(xpath="//span[text()='Only Alaphabets are allowed']")
	public WebElement onlyAlaphabetsAreAllowedErrorMsg;
	
	@FindBy(xpath="//span[text()='Please enter correct Email']")
	public WebElement pleaseEnterCorrectEmailErrorMsg;
	
	@FindBy(xpath="//span[text()='Contact number must only contain numbers.']")
	public WebElement contactNumberContainsOnlyNumbersErrorMsg;
	
	@FindBy(xpath="//span[text()='One of the Bcc email you entered is not in correct format']")
	public WebElement OneOfTheBCCEmailIsNotInCorrectFormatErrorMsg;
	
	@FindBy(xpath="//span[text()='Contact email is a required field.']")
	public WebElement contactEmailRequiredFieldErrorMsg;
	
	@FindBy(xpath="//div[text()='Add']")
	public WebElement addContactButton;
	
	@FindBy(xpath="//button[text()='Delete']")
	public WebElement deleteContactButton;
	
	@FindBy(xpath="//button[text()='No']") 
	WebElement deleteContactAsNoBtn;
	
	@FindBy(xpath="//button[text()='Yes']") 
	WebElement deleteContactAsYesBtn;

	@FindBys(@FindBy(xpath="//input[@placeholder='Select contact name']")) 
	List<WebElement> listOfContactNames;

	@FindBy(xpath="//button[text()='Previous']") 
	WebElement previousBtn;

	@FindBy(xpath="//button[text()='Review Details']") 
	WebElement reviewDetailsBtn;
	
	/************************* Actions *************************/
	public boolean isContactInfoPageDisplayed()
	{
		if(contactInfoHeading.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public boolean isContactNameFieldDisplayed()
	{
		if(contactNameField.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public void enterContactName(String name)
	{
		contactNameField.sendKeys(name);
	}
	public void enterContactEmail(String email)
	{
		contactEmailField.sendKeys(email);
	}
	public void enterContactNumber(String number)
	{
		contactNumberField.sendKeys(number);
	}
	public void enterCourseEmail(String courseEmail)
	{
		courseEmailField.sendKeys(courseEmail);
	}
	public void clickOnAddContactButton()
	{
		addContactButton.click();
	}
	public void clickOnDeleteContactButton()
	{
		deleteContactButton.click();
	}
	public void clickOnPreviousButton()
	{
		previousBtn.click();
	}
	public void clickOnDeleteContactAsNoBtn()
	{
		deleteContactAsNoBtn.click();
	}
	public void clickOnDeleteContactAsYesBtn()
	{
		deleteContactAsYesBtn.click();
	}
	public void clickOnReviewDetailsButton()
	{
		reviewDetailsBtn.click();
	}
	public boolean onlyAlaphabetsAreAllowedErrorMsgIsDisplayed()
	{
		if(onlyAlaphabetsAreAllowedErrorMsg.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public boolean pleaseEnterCorrectEmailErrorMsgIsDisplayed()
	{
		if(pleaseEnterCorrectEmailErrorMsg.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public boolean contactNumberContainsOnlyNumbersErrorMsgIsDisplayed()
	{
		if(contactNumberContainsOnlyNumbersErrorMsg.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public boolean OneOfTheBCCEmailIsNotInCorrectFormatErrorMsgIsDisplayed()
	{
		if(OneOfTheBCCEmailIsNotInCorrectFormatErrorMsg.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public boolean contactEmailRequiredFieldErrorMsgIsDisplayed()
	{
		if(contactEmailRequiredFieldErrorMsg.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public boolean isNewContactAdded()
	{
		if(listOfContactNames.size()>1)
		{
			return true;
		}
		return false;
	}
	
	public boolean isNewContactDeleted()
	{
		if(listOfContactNames.size()<=1)
		{
			return true;
		}
		return false;
	}
}
