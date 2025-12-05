package org.aol.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

public class TimeAndVenuePage extends BasePage
{
	public TimeAndVenuePage(WebDriver driver)
	{
		super(driver);
	}

	/************************* Elements *************************/

	@FindBy(xpath="//div[text()='Event Date and Time']")
	public WebElement eventDateAndTimeTitle;

	@FindBy(xpath="//div[text()='View All']")
	WebElement viewAllButton;

	@FindBy(xpath="//button[@value='3']")
	public WebElement checkboxSumeruMandap;

	@FindBys(@FindBy(xpath="//button[@role='radio']")) 
	List<WebElement> listOfVenues;

	@FindBy(xpath="//button[text()='Save']")
	WebElement exsitingVenueSaveButton;

	@FindBy(xpath="//div[contains(@class,'break-all')]")
	WebElement selectedVenue;

	@FindBy(xpath="//button[@id='existing-venue']")
	WebElement exsitingVenueRadioButton;

	@FindBy(xpath="//div[contains(text(),'sumeru')]")
	WebElement sumeruVenueHeading;

	@FindBy(xpath="//div[contains(text(),'Ajax')]")
	WebElement ajaxVenueHeading;

	@FindBy(xpath="//div[text()='Add New Venue']")
	WebElement addNewVenueButton;

	@FindBy(xpath="//input[@placeholder='Enter Venue Name']")
	WebElement venueNameField;

	@FindBy(xpath="//input[@placeholder='Enter Street Address']")
	WebElement streetAddressField;

	@FindBy(xpath="//input[@placeholder='Enter Postal Code']")
	WebElement postalCodeField;

	@FindBy(xpath="(//button[@role='combobox'])[1]")
	WebElement selectStateButton;

	@FindBy(xpath="(//button[@role='combobox'])[1]")
	WebElement selectStateButtonOnlinePgm;

	@FindBys(@FindBy(xpath="//div[@role='option']")) 
	List<WebElement> listOfStates;

	@FindBy(xpath="(//button[@role='combobox'])[2]")
	WebElement selectCityButton;

	@FindBy(xpath="(//button[@role='combobox'])[2]")
	WebElement selectCityButtonOnlinePgm;

	@FindBys(@FindBy(xpath="//div[@role='option']")) 
	List<WebElement> listOfCities;

	@FindBy(xpath="(//button[@role='combobox'])[3]")
	WebElement selectLocalCenterButton;

	@FindBy(xpath="(//button[@role='combobox'])[3]")
	WebElement selectLocalCenterButtonOnlinePgm;

	@FindBys(@FindBy(xpath="//div[@role='option']")) 
	List<WebElement> listOfCenters;

	@FindBy(xpath="//button[text()='Save']")
	WebElement newVenueSaveButton;

	@FindBy(xpath="//div[text()='Cranbrook']")
	WebElement newVenueInfo;

	@FindBy(xpath="//button[@id='new-venue']")
	WebElement newVenueRadioButton;

	@FindBy(xpath="//div[text()='Venue is a required field']")
	WebElement venueIsRequiredFieldErrorMsg;

	@FindBy(xpath="//button[text()='Previous']") 
	WebElement previousBtn;

	@FindBy(xpath="//button[text()='Next']") 
	WebElement nextBtn;

	@FindBy(xpath="(//button[@dir='ltr'])[1]")
	WebElement selectTimeZoneButton;

	@FindBy(xpath="(//button[@dir='ltr'])[4]")
	WebElement selectTimeZoneButtonOnlinePgm;

	@FindBys(@FindBy(xpath="//div[@role='option']")) 
	List<WebElement> listOfTimeZones;

	@FindBy(xpath="//button[@id='courses-add-time-and-venue-schedule-1-date-button']")
	WebElement selectDateButton;

	@FindBy(xpath="//div[@class='text-[20px] capitalize']")
	WebElement month;

	@FindBy(xpath="//div[@class='text-[12px] text-[#999999]']")
	WebElement year;

	@FindBy(xpath="//button[@name='next-month']")
	WebElement nextMonthButton;

	@FindBys(@FindBy(xpath="//button[@name='day']")) 
	List<WebElement> listOfDates;

	@FindBy(xpath="//button[text()='Save']")
	WebElement dateSaveButton;

	@FindBy(xpath="//div[@class='capitalize']")
	WebElement selectedDate;

	@FindBy(xpath="//button[contains(@name,'start')]//div//div//div")
	WebElement selectedStartTime;

	@FindBy(xpath="//button[contains(@name,'end')]//div//div//div")
	WebElement selectedEndTime;

	@FindBy(xpath="(//button[@id='step-3-timeselectordropdown-trigger'])[1]")
	WebElement startTimeInspectorButton;

	@FindBy(xpath="//input[@name='schedules[0].start-hours']")
	WebElement startHourField;

	@FindBy(xpath="//input[@name='schedules[0].start-minutes']")
	WebElement startMinutesField;

	@FindBy(xpath="(//button[@id='step-3-timeselectordropdown-trigger'])[2]")
	WebElement endTimeInspectorButton;

	@FindBy(xpath="//input[@name='schedules[0].end-hours']")
	WebElement endHourField;

	@FindBy(xpath="//input[@name='schedules[0].end-minutes']")
	WebElement endMinutesField;

	@FindBy(xpath="//div[contains(@class,'w-12')]")
	List<WebElement> listOfAMandPM;

	@FindBy(xpath="//button[@id='courses-add-time-and-venue-schedule-1-add-button']")
	WebElement addSessionButton;

	@FindBy(xpath="(//button[text()='Delete'])[2]")
	WebElement deleteSessionButton;

	@FindBy(xpath="//button[text()='Yes']")
	WebElement deleteSessionConfirmationAsYes;

	@FindBy(xpath="//button[text()='No']")
	WebElement deleteSessionConfirmationAsNo;

	@FindBy(xpath="//div[text()='Session']")
	List<WebElement> listOfSessions;

	@FindBy(xpath="//input[@placeholder='URL']")
	WebElement onlineURLField;

	@FindBy(xpath="//input[contains(@placeholder,'City')]")
	WebElement searchField;



	/************************* Actions *************************/

	public boolean isTimeAndVenuePageDisplayed()
	{
		if(eventDateAndTimeTitle.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public void clickOnViewAllButton()
	{
		viewAllButton.click();
	}
	public void clickOnSumeruMandapCheckbox()
	{
		checkboxSumeruMandap.click();
	}

	public void selectVenue(int index)
	{
		if(listOfVenues.get(index).getAttribute("data-state").equals("checked")) 
		{
			listOfVenues.get(index+1).click();
		}
		else 
		{
			listOfVenues.get(index).click();
		}
	}
	public void clickOnExistingVenueSaveButton()
	{
		exsitingVenueSaveButton.click();
	}
//	public boolean verifyVenueIsExisting() {
//
//	    if (exsitingVenueRadioButton.isSelected()) {
//	        System.out.println("Existing venue is already selected.");
//	        return true;   // venue already selected
//	    } 
//	    else {
//	        System.out.println("Existing venue is NOT selected. Clicking View All button...");
//	        viewAllButton.click();
//	        return false;  // venue was not selected
//	    }
//	}

	public boolean isExstingVenueSelected()
	{
		if(exsitingVenueRadioButton.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public void clickOnAddNewVenueButton()
	{
		addNewVenueButton.click();
	}
	public void enterVenueName(String venue)
	{
		venueNameField.sendKeys(venue);
	}
	public void enterStreetAddress(String address)
	{
		streetAddressField.sendKeys(address);
	}
	public void enterPostalCode(String postalCode)
	{
		postalCodeField.sendKeys(postalCode);
	}
	public void clickOnSelectStateButton()
	{
		selectStateButton.click();
	}
	public void clickOnSelectStateButtonOnlinePgm()
	{
		selectStateButtonOnlinePgm.click();
	}
	public void selectState(String stateName)
	{
		for (WebElement state : listOfStates) 
		{
			if (state.getText().equals(stateName)) 
			{
				state.click();
				break;
			}
		}
	}

	public void selectState(int index)
	{
		listOfStates.get(index).click();
	}

	public void selectCity(int index)
	{
		listOfCities.get(index).click();
	}

	public void selectCenter(int index)
	{
		listOfCenters.get(index).click();
	}

	public void clickOnSelectCityButton()
	{
		selectCityButton.click();
	}
	public void clickOnSelectCityButtonOnlinePgm()
	{
		selectCityButtonOnlinePgm.click();
	}
	public void selectCity(String cityName)
	{
		for (WebElement city : listOfCities) 
		{
			if (city.getText().equals(cityName)) 
			{
				city.click();
				break;
			}
		}
	}
	public void clickOnSelectLocalCenterButton()
	{
		selectLocalCenterButton.click();
	}
	public void clickOnSelectLocalCenterButtonOnlinePgm()
	{
		selectLocalCenterButtonOnlinePgm.click();
	}
	public void selectCenter(String centerName)
	{
		for (WebElement center : listOfCenters) 
		{
			if (center.getText().equals(centerName)) 
			{
				center.click();
				break;
			}
		}
	}
	public void clickOnNewVenueSaveButton()
	{
		newVenueSaveButton.click();
	}
	public boolean isNewVenueCreated()
	{
		if(newVenueRadioButton.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public boolean isVenueIsRequiredFieldErrorMsgDisplayed()
	{
		if(venueIsRequiredFieldErrorMsg.isDisplayed()) 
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
	public void clickOnSelectTimeZoneButton()
	{
		selectTimeZoneButton.click();
	}
	public void clickOnSelectTimeZoneButtonOnlinePgm()
	{
		selectTimeZoneButtonOnlinePgm.click();
	}
	public void selectTimeZone(String timeZoneName)
	{
		for (WebElement timeZone : listOfTimeZones) 
		{
			if (timeZone.getText().equals(timeZoneName)) 
			{
				timeZone.click();
				break;
			}
		}
	}

	public void clickOnSelectDateButton()
	{
		selectDateButton.click();
	}
	public void clickOnNextMonthButton()
	{
		nextMonthButton.click();
	}

	public void selectMonthAndYear(int number)
	{
		int n = 0;
		while (n<=number) 
		{
			clickOnNextMonthButton();
			n++;
		}
	}


	public void selectDate(String dateToSelect)
	{
		for (WebElement date : listOfDates) 
		{
			if (date.getText().equals(dateToSelect)) 
			{
				date.click();
				break;
			}
		}
	}
	public void clickOnDateSaveButton()
	{
		dateSaveButton.click();
	}
	public void clickOnStartTimeInspectorButton()
	{
		startTimeInspectorButton.click();
	}
	public void enterStartHour(String startHour)
	{
		startHourField.sendKeys(startHour);
	}
	public void enterStartMinutes(String startMinutes)
	{
		startMinutesField.sendKeys(startMinutes);
	}
	public void clickOnEndTimeInspectorButton()
	{
		endTimeInspectorButton.click();
	}
	public void enterEndHour(String endHour)
	{
		endHourField.sendKeys(endHour);
	}
	public void enterEndMinutes(String endMinutes)
	{
		endMinutesField.sendKeys(endMinutes);
	}
	public void selectAMOrPM(String AMOrPM)
	{
		for (WebElement AMPM : listOfAMandPM) 
		{
			if (AMPM.getText().equals(AMOrPM)) 
			{
				AMPM.click();
				break;
			}
		}
	}
	public void clickOnAddSessionButton()
	{
		addSessionButton.click();
	}
	public void clickOnDeleteSessionButton()
	{
		deleteSessionButton.click();
	}
	public void clickOnDeleteSessionConfirmationAsYesButton()
	{
		deleteSessionConfirmationAsYes.click();
	}
	public void clickOnDeleteSessionConfirmationAsNoButton()
	{
		deleteSessionConfirmationAsNo.click();
	}
	public boolean isMoreThanOneSessonAdded()
	{
		if(listOfSessions.size()>1) 
		{
			return true;
		}
		return false;
	}
	public void enterOnlineURL(String URL)
	{
		onlineURLField.sendKeys(URL);
	}

	public String selectedVenue()
	{
		return selectedVenue.getText();
	}

	public String selectedDate()
	{
		return selectedDate.getText();
	}
	public String selectedStartTime()
	{
		return selectedStartTime.getText();
	}
	public String selectedEndTime()
	{
		return selectedEndTime.getText();
	}
}
