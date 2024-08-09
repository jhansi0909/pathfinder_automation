package org.aol.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class BasicDetailsPage extends BasePage
{

	public BasicDetailsPage(WebDriver driver)
	{
		super(driver);
	}
	/************************* Elements *************************/
	@FindBy(xpath="//span[text()='Basic Details']") 
	public WebElement basicDetailsHeading;
	
	@FindBy(xpath="//input[@type='radio' and @value='I_AM_TEACHING']") 
	WebElement teachingThisCourseRadioCheck;

	@FindBy(xpath="//button[@id='I_AM_TEACHING']") 
	WebElement teachingThisCourseRadioBtn;
	
	@FindBy(xpath="//button[@value='I_AM_CO_TEACHING']") 
	WebElement coTeachingThisCourseRadioBtn;
	
	@FindBy(xpath="//input[@type='radio' and @value='I_AM_CO_TEACHING']") 
	WebElement coTeachingThisCourseRadioCheck;
	
	@FindBy(xpath="//button[@value='I_AM_ORGANIZING']") 
	WebElement organizingThisCourseRadioBtn;
	
	@FindBy(xpath="//input[@type='radio' and @value='I_AM_ORGANIZING']") 
	WebElement organizingThisCourseRadioCheck;
	
	
	@FindBy(xpath="//button[contains(@class,'text-sm w-80')]") 
	public WebElement selectOrgnizationBtn;
	
	@FindBy(xpath="//div[text()='Art of Living Foundation Canada']") 
	public WebElement AOLFoundationCanada;
	
	@FindBy(xpath="//div[contains(text(),'Art de Vivre - Canada')]") 
	public WebElement CentralInternational;
	
	@FindBy(xpath="//button[text()='Add']") 
	WebElement programOrgnizerAddBtn;
	
	@FindBy(xpath="//button[text()='Next']") 
	public WebElement nextBtn;
	
	/************************* Actions *************************/

	public void clickOnTeachingThisCourseRadioBtn()
	{
		teachingThisCourseRadioBtn.click();
	}
	
	public void clickOnCoTeachingThisCourseRadioBtn()
	{
		coTeachingThisCourseRadioBtn.click();
	}
	public void clickOnOrganizingThisCourseRadioBtn()
	{
		organizingThisCourseRadioBtn.click();
	}
	
	public void clickOnSelectOrgnizationBtn()
	{
		selectOrgnizationBtn.click();
	}
	public void clickOnAOLFoundationCanada()
	{
		AOLFoundationCanada.click();
	}
	public void clickOnCentralInternational()
	{
		CentralInternational.click();
	}
	
	public void clickOnprogramOrgnizerAddBtn()
	{
		programOrgnizerAddBtn.click();
	}
	
	public void clickOnNextBtn()
	{
		nextBtn.click();
	}

	public boolean isBasicDetailsDisplayed() 
	{
		if(basicDetailsHeading.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	
	public boolean verifyTeachingThisCourseFieldIsDisplayed() 
	{
		if(teachingThisCourseRadioBtn.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	
	public boolean verifyTeachingThisCourseFieldIsSelected() 
	{
		if(teachingThisCourseRadioCheck.isSelected()) 
		{
			return true;
		}
		return false;
	}
	
	public boolean verifyCoTeachingThisCourseFieldIsDisplayed() 
	{
		if(coTeachingThisCourseRadioBtn.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	
	public boolean verifyCoTeachingThisCourseFieldIsSelected() 
	{
		if(coTeachingThisCourseRadioBtn.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	
	public boolean verifyOrganizingThisCourseFieldIsDiplayed() 
	{
		if(organizingThisCourseRadioBtn.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	
	public boolean verifyOrganizingThisCourseFieldIsSelected() 
	{
		if(organizingThisCourseRadioCheck.isSelected()) 
		{
			return true;
		}
		return false;
	}
}
