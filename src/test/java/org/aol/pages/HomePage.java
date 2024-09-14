package org.aol.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

public class HomePage extends BasePage
{
	public HomePage(WebDriver driver)
	{
		super(driver);
	}
	
	/************************* Elements *************************/

	@FindBy(xpath="//button[text()='Hello']") 
	WebElement helloBtn;
	
	@FindBy(xpath="//span[contains(@class,'flex h-full')]") 
	WebElement profileButton;
	
	@FindBy(xpath="//div[@role='menuitem']//p[text()='My Profile']") 
	WebElement myProfileButton;
	
	@FindBy(xpath="//button[contains(@class,'flex h-10 items-center')]") 
	WebElement selectRoleButton;
	
	@FindBys(@FindBy(xpath="//div[@role='option']")) 
	List<WebElement> listOfRoles;
	
	@FindBy(xpath="//div[contains(@class,'flex h-16')]") 
	WebElement emptySpace;

	@FindBy(xpath="//button[text()='Courses']") 
	public WebElement courseLink;

	@FindBy(xpath="//a[text()='New Course']") 
	WebElement newCourseLink;
	
	@FindBy(xpath="//a[text()='Find Course']") 
	WebElement findCourseLink;
	
	@FindBy(xpath="//p[text()='Home']") 
	public WebElement homeHeading;
	
	/************************* Actions *************************/

	public void clickOnEmptySpace()
	{
		emptySpace.click();
	} 
	
	public void clickOnHelloBtn()
	{
		helloBtn.click();
	} 
	
	public void clickOnProfileButton()
	{
		profileButton.click();
	} 
	public void clickOnMyProfileButton()
	{
		myProfileButton.click();
	} 
	public void clickOnSelectRoleButton()
	{
		selectRoleButton.click();
	} 
	public void clickOnCourseLink()
	{
		courseLink.click();
	}
	public void clickOnNewCourseLink()
	{
		newCourseLink.click();
	}
	
	public void clickOnFindCourseLink()
	{
		findCourseLink.click();
	}

	public boolean isHomePageDisplayed() 
	{
		if(courseLink.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public void selectRole(String persona)
	{
		for (WebElement role : listOfRoles)
		{
			if (role.getText().equals(persona))
			{
				role.click();
				break;
			}
		}
	}
}
