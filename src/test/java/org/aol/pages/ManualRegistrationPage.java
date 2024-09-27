package org.aol.pages;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ManualRegistrationPage extends BasePage
{

	public ManualRegistrationPage(WebDriver driver) 
	{
		super(driver);
	}

	/************************* Elements *************************/

	@FindBy(xpath="//p[text()='Manual Registration']")
	public WebElement manualRegistrationHeading;

	@FindBy(xpath="//p[text()='New participant successfully created']")
	public WebElement newParticipantSuccessfullyCreatedMsg;

	@FindBy(xpath="//div[@class='mb-[30px] text-[33px] font-semibold']")
	WebElement courseNameValue;

	@FindBy(xpath="//div/..//span[@class='ml-[5px] font-normal']")
	WebElement courseIdValue;

	@FindBy(xpath="//div[normalize-space()='Select Contact']")
	WebElement selectContactDropdown;

	@FindBy(xpath="//div[@class='flex h-[44px] items-center rounded-[12px] border-b border-gray-200 px-3']/child::input")
	WebElement searchContact;

	@FindBy(xpath="//div[@class='max-h-[224px] overflow-y-auto overflow-x-hidden']/.//div[contains(@class,'truncate')]")
	List<WebElement> contactList;

	@FindBy(xpath="//button[@type='button' and @aria-controls='radix-:rf2:']")
	WebElement registrationDate;

	@FindBy(xpath="//div[normalize-space()='Select Fee Level']")
	WebElement feeLevel;

	@FindBy(xpath="//div[text()='Regular']")
	WebElement regularFeeLevel;

	@FindBy(xpath="//div[@class='flex flex-col gap-1']/..//input")
	WebElement feeLevelAmount;

	@FindBy(xpath="//div[normalize-space()='Select Accommodation Type']")
	WebElement accommodationDrodpown;

	@FindBy(xpath="//div[contains(@class,'min-w-69 z-50 mt-0.5 rounded-xl')]/..//div[@class='truncate']")
	List<WebElement> accommodationsList;

	@FindBy(xpath="//div[contains(text(),'Do you snore?')]/..//label[text()='No']")
	WebElement snoreAsNo;

	@FindBy(xpath="//div[contains(text(),'Would you object to having room mate who snores?')]/..//label[text()='No']")
	WebElement roomPreferenceAsNo;

	@FindBy(xpath="//label[text()='Online']/preceding-sibling::button")
	WebElement onlinePaymentButton;

	@FindBy(xpath="//label[text()='Offline']/preceding-sibling::button")
	WebElement offlinePaymentButton;

	@FindBy(xpath="//div[contains(text(),'Select Payment Method')]")
	WebElement offlinePaymentMethodDropdown;

	@FindBy(xpath="//div[@role='option']")
	List<WebElement> offlinePaymentMethodList;

	@FindBy(xpath="//div[contains(text(),'Course Fee')]/..//input")
	WebElement orgFee;

	@FindBy(xpath="//div[contains(text(),'Fee Per Person')]/..//input")
	WebElement accommodationFee;

	@FindBy(xpath="//div[contains(text(),'Total Fee')]/..//input")
	WebElement totalFee;

	@FindBy(xpath="//div[contains(text(), 'Payment Date')]/..//div[contains(text(),'Select Date')]")
	WebElement paymentDateDropdown;

	@FindBy(xpath="(//button[starts-with(@class,'flex w-full')])[1]")
	WebElement monthsDropdownButton;

	@FindBy(xpath="//div[@class='max-h-[200px] overflow-y-auto']")
	List<WebElement> monthsList;

	@FindBy(xpath="//td//button[@tabindex='0']")
	WebElement dateSelection;

	@FindBy(xpath="//input[@placeholder='Enter Details here.']")
	WebElement enterPaymentDetails;

	@FindBy(xpath="//button[text()='Save']")
	WebElement saveButton;

	@FindBy(xpath="//button[text()='Close']")
	WebElement closeButton;

	@FindBy(xpath="//div[@class='truncate']")
	WebElement selectedContact;

	@FindBy(xpath="//p[text()='Participant Name']")
	WebElement participantName;

	@FindBy(xpath="//p[text()='Registration ID']")
	WebElement registrationID;

	@FindBy(xpath="//span[text()='Participant already registered for the course']")
	WebElement participantAlreadyRegisteredMsg;

	@FindBy(xpath="//button[contains(@class,'[#FF6D6D]')]/div[2]/button")
	WebElement removeContactCrossButton;

	/************************* Actions *************************/
	public boolean isManualRegistrationPageDisplayed() 
	{
		if (manualRegistrationHeading.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public boolean isNewParticipantSuccessfullyCreatedMsgDisplayed() 
	{
		if (newParticipantSuccessfullyCreatedMsg.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public String getCourseName() 
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement name = wait.until(ExpectedConditions.visibilityOf(courseNameValue));
		String courseValue=name.getText();
		System.out.println("Course name in manual registration : " + courseValue);
		return courseValue;
	}
	public String getCourseID() 
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement id=wait.until(ExpectedConditions.visibilityOf(courseIdValue));
		String Courseid=id.getText();
		return Courseid;
	}
	public void ClickOnSelectConatctDropdown() 
	{
		selectContactDropdown.click();
	}
	public void searchContact(String email) 
	{
		searchContact.sendKeys(email);
	}
	public boolean isDisplayed(WebElement element) 
	{
        try 
        {
            return element.isDisplayed();
        } 
        catch (NoSuchElementException e) 
        {
            return false;
        }
    }
	public void selectContact(int index)
	{
		int size = contactList.size();
		System.out.println("contact list count:"+ size);
		contactList.get(index).click();
	}
	public String getSelectedContact() 
	{
		return selectedContact.getText();
	}

	public void clickOnRegistrationDate() 
	{
		registrationDate.click();
	}

	public void clickOnFeeLevel() 
	{
		feeLevel.click();
	}

	public void clickOnRegularFeeLevel() 
	{
		regularFeeLevel.click();
	}

	public float getSelectedFeeLevelAmount() 
	{
		WebElement org= orgFee;
		String orgAmount=org.getAttribute("value");
		System.out.println("Fee level amount : " +orgAmount);	
		float orgFeeAmount = Float.parseFloat(orgAmount);
		return orgFeeAmount;
	}

	public float getSelectedAccommodationfee() 
	{
		WebElement accommodationAmount = accommodationFee;
		String accomFee = accommodationAmount.getAttribute("value");
		System.out.println("accommodation amount" + accomFee);	
		float accommodationFee=Float.parseFloat(accomFee);
		return accommodationFee;
	}

	public double getTotalFee() 
	{
		WebElement totalAmount = totalFee;
		String total = totalAmount.getAttribute("value").replaceAll(",", "");
		double totalAmount1=Double.parseDouble(total);
		return totalAmount1;
	}

	public void compareTotalFee() 
	{
		double orgFeeAmount = getSelectedFeeLevelAmount(); 
		double accomFeeAmount= getSelectedAccommodationfee();
		double totalAmount = getTotalFee();
		double totalcount = orgFeeAmount + accomFeeAmount;

		if(totalAmount==totalcount)
		{
			System.out.println("Total amount are same of adding the accom and org fee");
		}
		else
		{
			System.out.println("additon of accom and org fee is not equal to total fee");
		}
	}

	public void clickOnAccommodationDrodpown() 
	{
		accommodationDrodpown.click();
	}
	public void selectAccommodation(int index) 
	{
		System.out.println("Number of contacts found: " + accommodationsList.size());
		WebElement selectedAccommodation = accommodationsList.get(index);
		String text = selectedAccommodation.getText();
		System.out.println("Selected Accommodation : " + text);
		selectedAccommodation.click();
	}

	public void clickOnNoSnore() 
	{
		snoreAsNo.click();
	}
	public void clickOnNoRoommatePreference() 
	{
		roomPreferenceAsNo.click();
	}

	public void clickOnOnlinePayment() 
	{
		onlinePaymentButton.click();
	}
	public void clickOnOfflinePayment() 
	{
		offlinePaymentButton.click();
	}
	public void clickOnOfflinePaymentMethodDropdown() 
	{
		offlinePaymentMethodDropdown.click();
	}

	public void selectOfflinePaymentMethods(int index) 
	{
		System.out.println("Offline Payment Menthods Count : " + offlinePaymentMethodList.size());
		WebElement selectedPaymentMethod = offlinePaymentMethodList.get(index);
		String paymenttext = selectedPaymentMethod.getText();
		System.out.println("Selected  payment method: " + paymenttext);
		selectedPaymentMethod.click();
	}

	public void clickOnPaymentDateDropdown() 
	{
		paymentDateDropdown.click();
	}
	public void clickOnMonthDropdownButton() 
	{
		monthsDropdownButton.click();
	}
	public void selectPaymentMonth(int index) 
	{
		System.out.println("Total months : "+monthsList.size());
		WebElement selectedMonth = monthsList.get(index);
		String monthName= selectedMonth.getText();
		System.out.println("Selected Month : "+ monthName );
		selectedMonth.click();
	}
	public void clickOnPaymentDate() 
	{
		dateSelection.click();
	}
	public void enterPaymentDetails(String value) 
	{
		enterPaymentDetails.sendKeys(value);
	}
	public void clickOnSaveButton() 
	{
		saveButton.click();
	}
	public void clickOnCloseButton() 
	{
		closeButton.click();
	}
	public String getParticipantName() 
	{
		return participantName.getText();
	}
	public String getRegistrationID() 
	{
		return registrationID.getText();
	}

}
