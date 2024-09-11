package org.aol.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;


public class CourseDetailsPage_2 extends BasePage
{
	public CourseDetailsPage_2(WebDriver driver)
	{
		super(driver);
	}

	/************************* Elements *************************/

	@FindBy(xpath="//div[contains(@class,'text-[32px]')]") 
	public WebElement courseDetailsHeading;
	
	@FindBy(xpath="//span[text()='Actions']/parent::button") 
	public WebElement actionButton;
	
	@FindBys(@FindBy(xpath="//div[@role='option']")) 
	public List<WebElement> listOfActions;
	
	@FindBy(xpath="//a[contains(@href,'https://qa-enroll.artofliving.org/ca-en/programs')]")
	public WebElement registrationlink;
	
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
}
