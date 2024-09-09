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
	
	@FindBy(xpath="//p[@class='cursor-pointer font-semibold text-primary underline']")
	public WebElement courseID;
	
	@FindBy(xpath="//p[text()='Course ID']")
	public WebElement courseIDText;
	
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
	
	public String course_ID()
	{
		String course_ID = courseID.getText();
		return course_ID;
	}
	
	public String course_ID_Text()
	{
		String courseID_Text = courseIDText.getText();
		return courseID_Text;
	}
}
