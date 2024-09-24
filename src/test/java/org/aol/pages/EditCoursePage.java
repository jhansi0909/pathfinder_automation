package org.aol.pages;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

public class EditCoursePage extends BasePage 
{

	public EditCoursePage(WebDriver driver) {
		super(driver);
	}

	/************************* Elements *************************/


	@FindBy(xpath = "//div[text()='Review Course Details']")
	public WebElement reviewCourseDetailsTitle;

	@FindBys(@FindBy(xpath = "//div[@class='cursor-pointer']"))
	List<WebElement> listOfEditBoxes;

	@FindBy(xpath = "//button[text()='Save']")
	WebElement saveButton;

	@FindBy(xpath = "//button[text()='Cancel']")
	WebElement cancelButton;

	@FindBy(xpath = "//button[text()='Continue']")
	public WebElement continueButton;

	@FindBy(xpath = "//p[normalize-space()='CAC40786']")
	public WebElement CourseId;

	@FindBy(xpath = "//button[@role='combobox']")
	public WebElement actionDropdown;

	@FindBy(xpath = "//button[@id='radix-:r72:']")
	public WebElement findCourseActiondropdown;

	@FindBy(xpath = "//span[text()='Edit Course']")
	public WebElement editCourseOption;

	@FindBy(xpath = "(//div[@class='cursor-pointer'])[1]")
	public WebElement basicDetails;

	@FindBy(xpath = "(//div[@class='cursor-pointer'])[2]")
	public WebElement editCourseDetails;

	@FindBy(xpath = "//input[@placeholder='Enter no. of attendees']")
	WebElement maxCapacityField;

	@FindBy(xpath = "(//div[@class='cursor-pointer'])[3]")
	public WebElement editTimeandVenueDetails;

	@FindBy(xpath = "(//button[@role='checkbox'])[2]")
	public WebElement venueSelection;

	@FindBy(xpath = "//div[text()='View All']")
	WebElement viewAllButton;

	@FindBy(xpath = "//div[contains(@class, 'text-[16px]') and contains(@class, 'font-normal') and contains(@class, 'text-[#666666]')]")
	WebElement selectedVenue;

	@FindBy(xpath = "//button[@type='submit' and text()='Save']")
	WebElement venueSaveButton;

	@FindBy(xpath = "//button[@role='combobox']")
	WebElement organizationDropdown;

	@FindBy(xpath = "//button[@role='combobox']")
	WebElement courseTypeDropdown;

	@FindBy(xpath = "(//button[@type='button' and @role='radio'])[2]")
	public List<WebElement> radioButtons;

	@FindBy(xpath = "(//div[@class='cursor-pointer'])[4]")
	WebElement feesInformationPage;

	@FindBy(xpath = "//table[@class='w-full caption-bottom text-sm']")
	WebElement feesSectionValues;

	@FindBy(xpath="//div[contains(text(),'There is no price set')]")
	public WebElement NoPriceSetForCurrentSettingsMsg;

	/************************* Actions *************************/

	public boolean isReviewDetailsPageDiplayed() 
	{
		if (reviewCourseDetailsTitle.isDisplayed()) 
		{
			return true;
		}
		return false;
	}

	public boolean verifyEditBoxes() throws InterruptedException 
	{
		for (WebElement editBox : listOfEditBoxes) 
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

	public boolean isContinueButtonDisplayed() 
	{
		if (continueButton.isDisplayed()) 
		{
			return true;
		}
		return false;
	}

	public void clickOnContinueButton() 
	{
		continueButton.click();
	}

	public void clickOnCourseID() {
		CourseId.click();
	}

	public void clickOnActiondropdown() 
	{
		actionDropdown.click();
	}

	public void clickOnFindCourseActiondropdown() 
	{
		findCourseActiondropdown.click();
	}
	
	public void clickOnEditCourseOption() 
	{
		editCourseOption.click();
	}

	public void clickOnBasicDetails() 
	{
		basicDetails.click();
	}

	public void clickOnEditCourseDetails() 
	{
		editCourseDetails.click();
	}

	public String getMaxCapacity() 
	{
		return maxCapacityField.getAttribute("value");
	}

	public void clickOnMaxCapacity() 
	{
		maxCapacityField.click();
	}

	public void clearMaxCapacity() 
	{
		maxCapacityField.clear();
	}

	public void MaxCapacity(String value) 
	{
		maxCapacityField.sendKeys(value);
	}

	public void clickOnSaveButton() 
	{
		saveButton.click();
	}

	public void clickOnTimeandVenue() 
	{
		editTimeandVenueDetails.click();
	}

	public void clickOnCancelButton() 
	{
		cancelButton.click();
	}

	public void selectVenue() 
	{
		venueSelection.click();
	}

	public void clickOnViewAllButton() 
	{
		viewAllButton.click();
	}

	public String verifySelectedVenue() 
	{
		return selectedVenue.getText();
	}

	public void selectNewVenue() 
	{

		boolean foundUnchecked = false; // Flag to track if an unchecked radio button is found

		// Iterate over the radio buttons
		for (WebElement radioButton : radioButtons) 
		{
			// Check if the radio button is unchecked (aria-checked = false)
			if ("false".equals(radioButton.getAttribute("aria-checked"))) 
			{
				// Click the unchecked radio button
				radioButton.click();
				System.out.println("Clicked the unchecked radio button with value: " + radioButton.getAttribute("value"));
				foundUnchecked = true;
				break; // Exit the loop after selecting a radio button
			}
		}

		// If no unchecked radio button is found, print a message
		if (!foundUnchecked) 
		{
			System.out.println("No unchecked radio button found.");
		}
	}

	public String verifySelectedNewVenue() 
	{
		return selectedVenue.getText();
	}

	public void clickOnVenueSaveButton() 
	{
		venueSaveButton.click();
	}

	public boolean isOrganizationButtonEnabled() {
		if (organizationDropdown.isEnabled()) {
			return false;
		}
		return true;
	}

	public boolean isCourseTypeDropdownEnabled() 
	{
		if (courseTypeDropdown.isEnabled()) 
		{
			return false;
		}
		return true;
	}

	public void clickOnFeesInformation() 
	{
		feesInformationPage.click();
	}

	public boolean isFeeDispalyed() 
	{
		if (feesInformationPage.isDisplayed()) 
		{
			return true;
		}
		else if(NoPriceSetForCurrentSettingsMsg.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
}
