package org.aol.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;


public class CourseDetailsPage extends BasePage
{
	public CourseDetailsPage(WebDriver driver)
	{
		super(driver);
	}

	/************************* Elements *************************/

	@FindBy(xpath="//p[text()='Course Type']") 
	public WebElement courseType;
	
	@FindBy(xpath = "//*[@id='courses-add-course-details-course-type-select']")
	public WebElement courseTypeDropDownBtn;
	
	@FindBys(@FindBy(xpath="//div[@cmdk-item]/div")) 
	List<WebElement> listOfCourseTypes;

	@FindBy(xpath="//div[text()='Sahaj Samadhi Meditation']") 
	public WebElement sahajSamadhiMeditation;
	
	@FindBy(xpath="//div[@class='truncate']") 
	public WebElement selectedCourseType;
	
	@FindBy(xpath="(//div[contains(text(),'Online')])[1]") 
	public WebElement onlineCourse;
	
	@FindBy(xpath="//div[@data-value='14']") 
	public WebElement artOfLivingIntensiveOnline;

	@FindBy(xpath="//span[text()='Course type is a required field']") 
	public WebElement courseTypeIsRequiredErrorMsg;

	@FindBy(xpath="(//select)[2]") 
	public WebElement selectCourseNameDropDown;

	@FindBy(xpath="//span[text()='Course Name is a required field']") 
	public WebElement courseNameIsRequiredErrorMsg;
	
	@FindBy(xpath="//input[contains(@class,'font-normal')]") 
	public WebElement teacherFieldDisabled;

	@FindBy(xpath="//input[@placeholder='Search']") 
	public WebElement teacherField;

	@FindBy(xpath="//input[@placeholder='Search']") 
	public WebElement assistantTeacherFiled;
	
	@FindBy(xpath="//div[@id='step-2-teacher-dropdown']//div[contains(@class,'relative flex ')]")
	public WebElement TeacherAddBtn;
	
	@FindBys(@FindBy(xpath="//div[@role='option']")) 
	List<WebElement> listOfTeachers;

	@FindBy(xpath="//div[@id='step-2-assistant-teacher-dropdown']//div[contains(@class,'relative flex ')]") 
	WebElement addAssistantTeacherBtn;

	@FindBys(@FindBy(xpath="//div[contains(@class,'truncate font')]")) 
	List<WebElement> listOfAssistantTeachers;
	
	@FindBys(@FindBy(xpath="//abbr[contains(@class,'text-3')]")) 
	List<WebElement> listOfSelectedAssistantTeachers;

	@FindBy(xpath="(//button[text()='Add'])[2]") 
	WebElement addTaughtLanguageBtn;

	@FindBys(@FindBy(xpath="//div[contains(@class,'relative flex')]")) 
	public List<WebElement> listOfTaughtLanguges;

	@FindBy(xpath="(//button[text()='Add'])[3]") 
	WebElement addTranslationLanguageBtn;

	@FindBy(xpath="//div[text()='Select translation languages']") 
	WebElement translationLanguageField;

	@FindBys(@FindBy(xpath="//div[contains(@class,'relative flex')]")) 
	public List<WebElement> listOfTranslationLanguges;

	@FindBy(xpath="//input[@placeholder='Enter no. of attendees']") 
	WebElement maxCapacityField;
	
	@FindBy(xpath="//button[@id='PUBLIC']")
	WebElement publicRadioBtn;
	
	@FindBy(xpath="//button[@id='PRIVATE']")
	WebElement privateRadioBtn;

	@FindBy(xpath="//input[@type='radio' and @value='PUBLIC']") 
	WebElement publicRadioCheck;

	@FindBy(xpath="//input[@type='radio' and @value='PRIVATE']") 
	WebElement privateRadioCheck;

	@FindBy(xpath="//button[text()='Next']") 
	WebElement nextBtn;

	@FindBy(xpath="//button[text()='Previous']") 
	WebElement previousBtn;
	
	@FindBy(xpath="//div[contains(@class,'flex-wrap')]") 
	WebElement emptySpace;

	@FindBy(xpath="//span[text()='Minimum two teachers required for co-teaching']") 
	WebElement minimum2TeachersRequiredErrorMsg;
	
	@FindBy(xpath="//button[@id='true']") 
	WebElement geoRestrictionYesButton;
	
	@FindBy(xpath="//div[@id='step-2-geo-restriction-toggle']//button[@id='false']") 
	WebElement geoRestrictionNoButton;
	
	/************************* Actions *************************/
	
	public void clickOnCourseTypeDropdownBtn()
	{
		courseTypeDropDownBtn.click();
	}
	public boolean isCourseTypeDisplayed()
	{
		if(courseType.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	
	public void clickOnSahajSamadhiMeditation()
	{
		sahajSamadhiMeditation.click();
	}
	
	public void selectCourseType(int index)
	{
		listOfCourseTypes.get(index).click();
	}
	
	public void clickOnArtOfLivingIntensiveOnline()
	{
		artOfLivingIntensiveOnline.click();
	}
	
	public void clickOnOnlineCourse()
	{
		onlineCourse.click();
	}
	
	public void clickOnTeacherAddBtn()
	{
		TeacherAddBtn.click();
	}
	
	public void selectTeacher(String teacherName)
	{
		for (WebElement teacher : listOfTeachers)
		{
			if (teacher.getText().equals(teacherName))
			{
				teacher.click();
				break;
			}
		}
	}
	public void selectTeacher(int index)
	{
		listOfTeachers.get(index).click();
	}
	public void enterTeacherName(String name)
	{
		teacherField.sendKeys(name);
	}
	public void clickOnAddAssistantTeacherBtn()
	{
		addAssistantTeacherBtn.click();
	}
	public void selectAssistantTeacher(int index)
	{
		listOfAssistantTeachers.get(index).click();
	}
	public void enterAssistantTeacherName(String name)
	{
		assistantTeacherFiled.sendKeys(name);
	}
	public void clickOnAddTaughtLanguageBtn()
	{
		addTaughtLanguageBtn.click();
	}
	public void clickOnAddTranslationLanguageBtn()
	{
		addTranslationLanguageBtn.click();
	}
	public void clickOnTranslationLangugeField()
	{
		translationLanguageField.click();
	}
	public void enterTheMaxCapcity(String value)
	{
		maxCapacityField.sendKeys(value);
	}
	public void clickOnPublicRadioBtn()
	{
		publicRadioBtn.click();
	}
	public void clickOnPrivateRadioBtn()
	{
		privateRadioBtn.click();
	}
	public void clickOnPreviousBtn()
	{
		previousBtn.click();
	}
	public void clickOnNextBtn()
	{
		nextBtn.click();
	}
	public void clickOnEmptySpaceForEscape()
	{
		emptySpace.click();
	}
	public void clickOnGeoRestrictionNoButton()
	{
		geoRestrictionNoButton.click();
	}
	public void clickOnGeoRestrictionYesButton()
	{
		geoRestrictionYesButton.click();
	}
	public void selectAssistantTeacher(String teacher)
	{
		for (WebElement assitantTeacher : listOfAssistantTeachers) 
		{
			if (assitantTeacher.getText().equals(teacher)) 
			{
				assitantTeacher.click();
				break;
			}
		}
	}
	public void selectTaughtLanguage(String language) 
	{
		List<WebElement> languages = listOfTaughtLanguges;
		for (WebElement lang : languages) 
		{
			if (lang.getText().equals(language)) 
			{
				lang.click();
				break;
			}
		}
	}
	public void selectTranslationLanguage(String language) 
	{
		List<WebElement> languages = listOfTranslationLanguges;
		for(WebElement lang : languages) 
		{
			if (lang.getText().equals(language)) 
			{
				lang.click();
				break;
			}
		}
	}


	public boolean isCourseTypeIsRequiredFieldErrorMsgDisplayed() 
	{
		if(courseTypeIsRequiredErrorMsg.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public boolean isCourseNameIsRequiredFieldErrorMsgDisplayed() 
	{
		if(courseNameIsRequiredErrorMsg.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public boolean isTeacherFieldIsDisabled() 
	{
		if(teacherFieldDisabled.isEnabled()) 
		{
			return false;
		}
		return true;
	}
	public boolean isMinimum2TeachersRequiredErrorMsgDisplayed() 
	{
		if(minimum2TeachersRequiredErrorMsg.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public boolean isAssistantTeacherFieldIsDisplayed() 
	{
		if(addAssistantTeacherBtn.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	
	public boolean isAssistantTeacherSelected() 
	{
		if(listOfSelectedAssistantTeachers.size()>0) 
		{
			return true;
		}
		return false;
	}
	public boolean isLanguagesTaughtFieldIsDisplayed() 
	{
		if(addTaughtLanguageBtn.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public boolean isTranslationLanguagesFieldIsDisplayed() 
	{
		if(addTranslationLanguageBtn.isDisplayed()) 
		{
			return true;
		}
		return false;
	}

	public boolean isMaxCapacityFieldIsDisplayedAndEnabled() 
	{
		if(maxCapacityField.isDisplayed() && maxCapacityField.isEnabled()) 
		{
			return true;
		}
		return false;
	}
	public boolean isPublicRadioBtnSelected() 
	{
		if(publicRadioCheck.isSelected()) 
		{
			return true;
		}
		return false;
	}
	public boolean isPrivateRadioBtnSelected() 
	{
		if(privateRadioCheck.isSelected()) 
		{
			return true;
		}
		return false;
	}
	
	public String selectedCourseType() 
	{
		return selectedCourseType.getText();
	}
	public String maxCapacityValue() 
	{
		return maxCapacityField.getAttribute("value");
	}
	public String selectedTeacher() 
	{
		return teacherFieldDisabled.getAttribute("disabled value");
	}
	public void selectCourseType(String courseType)
	{
		courseTypeDropDownBtn.click();
		for (WebElement course : listOfCourseTypes) {
			if (course.getText().trim().equals(courseType)) {
				course.click();
				break;
			}
		}

	}
}
