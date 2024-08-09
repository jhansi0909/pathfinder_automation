package org.aol.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage
{
	public HomePage(WebDriver driver)
	{
		super(driver);
	}
	
	/************************* Elements *************************/

	@FindBy(xpath="//button[text()='Hello']") 
	WebElement helloBtn;

	@FindBy(xpath="//button[text()='Courses']") 
	public WebElement courseLink;

	@FindBy(xpath="//a[text()='New Course']") 
	WebElement newCourseLink;
	
	@FindBy(xpath="//a[text()='Find Course']") 
	WebElement findCourseLink;
	
	@FindBy(xpath="//p[text()='Home']") 
	public WebElement homeHeading;
	
	/************************* Actions *************************/

	public void clickOnHelloBtn()
	{
		helloBtn.click();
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
		if(homeHeading.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
}
