package org.aol.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

public class ConfirmYourRegistrationDetailsPage extends BasePage
{
	public ConfirmYourRegistrationDetailsPage(WebDriver driver)
	{
		super(driver);
	}

	/************************* Elements *************************/

	@FindBy(xpath="//p[text()='Confirm your Registration Details']")
	public WebElement confirmYourRegistrationDetailsMsg;
	
	@FindBy(xpath="//button[@id=':r8e:-form-item']")
	public WebElement regularRadioButton;
	
	@FindBy(xpath="//p[text()='Regular']")
	public WebElement regularFeeText;
	
	@FindBy(xpath="//p[text()='Repeater']")
	public WebElement repeaterFeeText;
	
	@FindBy(xpath="//p[text()='Student']")
	public WebElement studentFeeText;

	@FindBy(xpath="//button[@id=':r8g:-form-item']")
	public WebElement studentRadioButton;

	@FindBy(xpath="//button[@id=':r8i:-form-item']")
	public WebElement repeaterRadioButton;

	@FindBy(xpath="//div[contains(text(),'Choose')]/parent::button")
	public WebElement chooseYourAccomodationButton;

	@FindBys(@FindBy(xpath="//div[@role='option']"))
	public List<WebElement> listOfAccomodationType;

	@FindBy(xpath="//input[@placeholder='Discount code ']")
	public WebElement discountCodeField;

	@FindBy(xpath="//button[@id=':r8l:-form-item']")
	public WebElement healthDeclarationCheckbox;

	@FindBy(xpath="//button[@id=':r8m:-form-item']")
	public WebElement privacyPoclicyCheckbox;

	@FindBy(xpath="//button[text()='Continue']")
	public WebElement continueButton;

	@FindBy(xpath="//button[text()='Back']")
	public WebElement backButton;

	@FindBy(xpath="//input[@name='studentId']")
	public WebElement studentIDField;

	@FindBy(xpath="//input[@name='studentAuthority']")
	public WebElement issuingAutharityField;

	@FindBy(xpath="//input[@name='repeaterCourseInstructor']")
	public WebElement courseInstructorField;

	@FindBy(xpath="//input[@name='repeaterCoursePlace']")
	public WebElement courseTimeAndVenueField;
	
	@FindBy(xpath="//p[text()='Course fee']/following-sibling::p")
	public WebElement courseFeeValue;
	
	@FindBy(xpath="//p[text()='Accommodation Fee']/following-sibling::p")
	public WebElement accommodationFeeValue;
	
	@FindBy(xpath="//p[text()='Total Fee']/following-sibling::p")
	public WebElement totalFeeValue;
	

	/************************* Actions *************************/

	public boolean isConfirmYourRegistrationDetailsPageDiplayed()
	{
		if(confirmYourRegistrationDetailsMsg.isDisplayed()) 
		{
			return true;
		}
		return false;
	}

	public void ClickOnRegularRadioButton()
	{
		regularRadioButton.click();
	}

	public void ClickOnStudentRadioButton()
	{
		studentRadioButton.click();
	}

	public void ClickOnRepeaterRadioButton()
	{
		repeaterRadioButton.click();
	}

	public void ClickOnChooseYourAccomodationButton()
	{
		chooseYourAccomodationButton.click();
	}

	public void ClickOnHealthDeclarationCheckbox()
	{
		healthDeclarationCheckbox.click();
	}

	public void ClickOnPrivacyPolicyCheckbox()
	{
		privacyPoclicyCheckbox.click();
	}
	public void ClickOnContinueButton()
	{
		continueButton.click();
	}
	public void ClickOnBackButton()
	{
		backButton.click();
	}
	public void enterDiscountCode(String value)
	{
		discountCodeField.sendKeys(value);
	}
	public void enterStudentID(String value)
	{
		studentIDField.sendKeys(value);
	}
	public void enterIssuingAutharity(String value)
	{
		issuingAutharityField.sendKeys(value);
	}
	public void enterCourseInstructor(String value)
	{
		courseInstructorField.sendKeys(value);
	}
	public void enterCourseTimeAndVenue(String value)
	{
		courseTimeAndVenueField.sendKeys(value);
	}
	public void selectAccomodationType(int index)
	{
		listOfAccomodationType.get(index).click();
	}
	public String getCourseFee() 
	{
		return courseFeeValue.getText().replace("$", "");
	}
	public String getAccommodationFee() 
	{
		return accommodationFeeValue.getText().replace("$","").replace(".00","");
	}
	public String getTotalFee() 
	{
		return totalFeeValue.getText().replace("$", "");
	}
}
