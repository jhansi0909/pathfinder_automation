package org.aol.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

public class AccommodationPage extends BasePage
{
	public AccommodationPage(WebDriver driver)
	{
		super(driver);
	}
	/************************* Elements *************************/

	@FindBy(xpath="//div[text()='Accommodation Type']")
	public WebElement accommodationTypeHeading;

	@FindBy(xpath="//button[@id='courses-add-course-details-accommodation_type-dropdown-yes-button']")
	public WebElement yesresidensialCourseBtn;

	@FindBy(xpath="(//button[@role='radio'])[2]")
	public WebElement noResidentialCourseBtn;

	@FindBy(xpath="(//input[@type='radio'])[2]")
	public WebElement noResidentialCourseRadioCheck;

	@FindBy(xpath="//button[@id='courses-add-course-details-accommodation_type-dropdown']") 
	public WebElement accomodationTypeDropdown;

	@FindBy(xpath="(//button[@id='courses-add-course-details-accommodation_type-dropdown'])[2]") 
	public WebElement newAccomodationTypeDropdown;

	@FindBys(@FindBy(xpath="//div[@cmdk-item]/div"))
	public List<WebElement> listOfAccomodationType;
	
	@FindBy(xpath="//div[@class='truncate']")
	public WebElement selectedAccomodationType;

	@FindBy(xpath="//div[@id='step-5-fee-per-person-input-0']//input") 
	public WebElement feePerPersonField;

	@FindBy(xpath="//div[@id='step-5-fee-per-person-input-1']//input") 
	public WebElement newFeePerPersonField;

	@FindBy(xpath="//div[@id='step-5-accomodation-spots-0']//input") 
	public WebElement numberOfSpotField;

	@FindBy(xpath="//div[@id='step-5-accomodation-spots-1']//input") 
	public WebElement newNumberOfSpotField;

	@FindBy(xpath="//div[text()='Accommodation type is required field']") 
	public WebElement accommodationTypeIsRequiredFieldErrorMsg;

	@FindBy(xpath="//span[text()='Fee per person is a required field']") 
	public WebElement feePerPersonIsRequiredFieldErrorMsg;

	@FindBy(xpath="//span[text()='Number of spots is a required field']") 
	public WebElement numberOfSpotIsRequiredFieldErrorMsg;

	@FindBy(xpath="//div[text()='Add']") 
	WebElement addAccomodationBtn;

	@FindBy(xpath="//button[text()='Delete']") 
	WebElement deleteAccomodationBtn;

	@FindBy(xpath="//button[text()='No']") 
	WebElement deleteAccomodationAsNoBtn;

	@FindBy(xpath="//button[text()='Yes']") 
	WebElement deleteAccomodationAsYesBtn;

	@FindBy(xpath="//button[@id='51']")
	public WebElement payOnlineBtn;

	@FindBy(xpath="//input[@value='51']")
	public WebElement payOnlineRadioCheck;

	@FindBy(xpath="//button[@id='52']")
	public WebElement payOfflineBtn;

	@FindBy(xpath="//input[@value='52']")
	public WebElement payOffineRadioCheck;

	@FindBy(xpath="//button[text()='Previous']") 
	WebElement previousBtn;

	@FindBy(xpath="//button[text()='Next']") 
	WebElement nextBtn;

	/************************* Actions *************************/

	public boolean isAccommodationPageDisplayed()
	{
		if(accommodationTypeHeading.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public void clickOnPreviousBtn()
	{
		previousBtn.click();
	}
	public void clickOnNextBtn()
	{
		nextBtn.click();
	}
	public boolean isNoResidentialCourseBtnIsSelected()
	{
		if(noResidentialCourseRadioCheck.isSelected())
		{
			return true;
		}
		return false;
	}
	public boolean isYesResidentialCourseBtnIsDisabled()
	{
		if(yesresidensialCourseBtn.isEnabled())
		{
			return false;
		}
		return true;
	}
	public void clickOnYesResidential() {
		yesresidensialCourseBtn.click();
	}
	public void enterFeePerPerson(String fee)
	{
		feePerPersonField.sendKeys(fee);
	}
	public void enterNewFeePerPerson(String fee)
	{
		newFeePerPersonField.sendKeys(fee);
	}
	public void enterNumberOfSpot(String numberOfSpot)
	{
		numberOfSpotField.sendKeys(numberOfSpot);
	}
	public void enterNewNumberOfSpot(String numberOfSpot)
	{
		newNumberOfSpotField.sendKeys(numberOfSpot);
	}

	public boolean isAccommodationTypeIsRequiredFieldErrorMsgDisplayed()
	{
		if(accommodationTypeIsRequiredFieldErrorMsg.isDisplayed())
		{
			return true;
		}
		return false;
	}
	public boolean isFeePerPersonIsRequiredFieldErrorMsgDisplayed()
	{
		if(feePerPersonIsRequiredFieldErrorMsg.isDisplayed())
		{
			return true;
		}
		return false;
	}
	public boolean isNumberOfSpotIsRequiredFieldErrorMsgDisplayed()
	{
		if(numberOfSpotIsRequiredFieldErrorMsg.isDisplayed())
		{
			return true;
		}
		return false;
	}
	public void clickOnAddAccomodationBtn()
	{
		addAccomodationBtn.click();
	}
	public void clickOnDeleteAccomodationBtn()
	{
		deleteAccomodationBtn.click();
	}
	public void clickOnDeleteAccomodationAsNoBtn()
	{
		deleteAccomodationAsNoBtn.click();
	}
	public void clickOnDeleteAccomodationAsYesBtn()
	{
		deleteAccomodationAsYesBtn.click();
	}
	public boolean isPayOnlineRadioBtnIsSelected()
	{
		if(payOnlineRadioCheck.isSelected())
		{
			return true;
		}
		return false;
	}
	public boolean isPayOfflineRadioBtnIsSelected()
	{
		if(payOffineRadioCheck.isSelected())
		{
			return true;
		}
		return false;
	}
	public void clickOnPayOfflineBtn()
	{
		payOfflineBtn.click();
	}
	public void clickOnPayOnlineBtn()
	{
		payOnlineBtn.click();
	}
	public boolean isDeleteButtonIsDisplayed()
	{
		if(deleteAccomodationBtn.isDisplayed())
		{
			return true;
		}
		return false;
	}
	public boolean isNewAccmmodationDeleted()
	{
		if(listOfAccomodationType.size()<=1)
		{
			return true;
		}
		return false;
	}
	public void clickOnAccomodationTypeDropdown()
	{
		accomodationTypeDropdown.click();
	}
	public void clickOnNewAccomodationTypeDropdown()
	{
		newAccomodationTypeDropdown.click();
	}
	public void selectAccomodationType() {

	    if (listOfAccomodationType.isEmpty()) {
	        throw new RuntimeException("No accommodation types found.");
	    }

	    WebElement firstOption = listOfAccomodationType.get(0);
	    firstOption.click();

	    System.out.println("Selected first accommodation type: " + firstOption.getText());
	}

	public void selectAccomodationType(int index)
	{
		listOfAccomodationType.get(index).click();
	}
	public String selectedAccomodationType()
	{
		return selectedAccomodationType.getText();
	}
	public String feePerPersonValue() 
	{
		return feePerPersonField.getAttribute("value");
	}
	public String numberOfSpotValue() 
	{
		return numberOfSpotField.getAttribute("value");
	}
}
