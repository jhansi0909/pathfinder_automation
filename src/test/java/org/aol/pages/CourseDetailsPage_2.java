package org.aol.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;


public class CourseDetailsPage_2 extends BasePage
{
	public CourseDetailsPage_2(WebDriver driver)
	{
		super(driver);
	}

	/************************* Elements *************************/

	@FindBy(xpath="//div[contains(@class,'text-[33px]')]") 
	public WebElement courseDetailsHeading;
	
	@FindBy(xpath="//span[text()='Actions']/parent::button") 
	public WebElement actionButton;
	
	@FindBys(@FindBy(xpath="//div[@role='option']")) 
	public List<WebElement> listOfActions;
	
	@FindBy(xpath="//a[contains(@href,'programs')]")
	public WebElement registrationlink;
	
	@FindBy(xpath="//div[text()='Course Accounting Form']/parent::button")
	public WebElement courseAccountingFormButton;
	
	@FindBy(xpath="//div[normalize-space()='Participants']")
	WebElement participantTab;
	
	/************************* Actions *************************/
	
	public void selectAction(int index)
	{
		listOfActions.get(index).click();
	}
	
	public void selectAction(String value)
	{
		for (WebElement action : listOfActions)
		{
			if (action.getText().equals(value))
			{
				action.click();
				break;
			}
		}
	}
	
	public void clickOnActionButton()
	{
		actionButton.click();
	}

	public boolean isCourseDetailsPage_2Displayed() 
	{
		if(courseDetailsHeading.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	
	public void clickOnRegistrationLink()
	{
		registrationlink.click();
	}
	public void clickOnCourseAccountingFormButton()
	{
		courseAccountingFormButton.click();
	}
	public void clickOnParticipantTab() 
	{
		Actions actions = new Actions(driver);
		actions.moveToElement(participantTab).click().perform();
	}

}
