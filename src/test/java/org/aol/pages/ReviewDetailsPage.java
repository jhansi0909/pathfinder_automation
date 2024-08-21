package org.aol.pages;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

public class ReviewDetailsPage extends BasePage
{
	public ReviewDetailsPage(WebDriver driver)
	{
		super(driver);
	}

	/************************* Elements *************************/

	@FindBy(xpath="//div[text()='Review Course Details']")
	public WebElement reviewCourseDetailsTitle;
	
	@FindBys(@FindBy(xpath="//div[@class='cursor-pointer']")) 
	List<WebElement> listOfEditBoxes;
	
	@FindBy(xpath="//button[text()='Save']")
	WebElement saveButton;
	
	@FindBy(xpath="//button[text()='Cancel']")
	WebElement cancelButton;
	
	@FindBy(xpath="//button[text()='Continue']")
	public WebElement continueButton;
	
	/************************* Actions *************************/

	public boolean isReviewDetailsPageDiplayed()
	{
		if(reviewCourseDetailsTitle.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	
	public boolean verifyEditBoxes() throws InterruptedException
	{
		for (WebElement  editBox : listOfEditBoxes) 
		{
			editBox.click();
			Thread.sleep(1000);
			cancelButton.click();
			Thread.sleep(1000);
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollBy(0,150)");
		}
		if (reviewCourseDetailsTitle.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public boolean isContinueBtnDisplayed()
	{
		if(continueButton.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public void clickOnContinueButton()
	{
		continueButton.click();
	}

}
