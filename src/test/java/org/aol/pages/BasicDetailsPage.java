package org.aol.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

public class BasicDetailsPage extends BasePage
{

	public BasicDetailsPage(WebDriver driver)
	{
		super(driver);
	}
	/************************* Elements *************************/
	@FindBy(xpath="//*[normalize-space(text())='Basic Details']") 
	public WebElement basicDetailsHeading;
	
	@FindBy(xpath="//input[@type='radio' and @value='I_AM_TEACHING']") 
	WebElement teachingThisCourseRadioCheck;

	@FindBy(xpath="//button[@value='I_AM_TEACHING']")
	public WebElement teachingThisCourseRadioBtn;
	
	@FindBy(xpath="//button[@value='I_AM_CO_TEACHING']") 
	WebElement coTeachingThisCourseRadioBtn;
	
	@FindBy(xpath="//input[@type='radio' and @value='I_AM_CO_TEACHING']") 
	WebElement coTeachingThisCourseRadioCheck;
	
	@FindBy(xpath="//button[@value='I_AM_ORGANIZING']") 
	WebElement organizingThisCourseRadioBtn;
	
	@FindBy(xpath="//input[@type='radio' and @value='I_AM_ORGANIZING']") 
	WebElement organizingThisCourseRadioCheck;
	
	@FindBys(@FindBy(xpath="//div[@class='truncate']")) 
	List<WebElement> listOfOrganizations;
	
	@FindBy(xpath="//div[@class='truncate']") 
	WebElement selectedOrganization;
	
	@FindBy(xpath="//button[@id='courses-add-basic-details-organization-select']") 
	public WebElement selectOrgnizationBtn;

	@FindBy(id = "courses-add-basic-details-program-organizer-multi-select")
	public WebElement programOrganizer;	
	
	@FindBy(xpath="//div[text()='Art of Living Foundation Canada']") 
	public WebElement AOLFoundationCanada;
	
	@FindBy(xpath="//div[contains(text(),'Art de Vivre - Canada')]") 
	public WebElement CentralInternational;
	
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
		if(selectOrgnizationBtn.isEnabled()) {
			selectOrgnizationBtn.click();
		}
	}
	public void clickOnAOLFoundationCanada()
	{
		AOLFoundationCanada.click();
	}
	public void clickOnCentralInternational()
	{
		CentralInternational.click();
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
		return teachingThisCourseRadioBtn.getAttribute("aria-checked").equals("true");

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
		return coTeachingThisCourseRadioBtn.getAttribute("aria-checked").equals("true");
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
		return organizingThisCourseRadioBtn.getAttribute("aria-checked").equals("true");

	}
	
	public void selectOrganization(int index)
	{
		listOfOrganizations.get(index).click();
	}
	
	public String selectedOrganization()
	{
		return selectedOrganization.getText();
	}
}
