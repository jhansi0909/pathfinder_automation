package org.aol.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

public class FindCoursePage extends BasePage
{
	public FindCoursePage(WebDriver driver)
	{
		super(driver);
	}

	/************************* Elements *************************/
	
	@FindBy(xpath="//p[contains(@class,'ml-8')][text()='Find Courses']")
	public WebElement findCourseHeading;
	
	@FindBy(xpath="//p[contains(text(),'CAC')]")
	public WebElement courseIdHyperlink;
	
	@FindBy(xpath="//p[@id='findCourse-course-id']")
	public WebElement courseIDLink;
	
	@FindBy(xpath="(//div[@class='flex justify-center text-primary'])[1]")
	public WebElement actionButton;

    @FindBy(xpath = "//div[contains(@class,'relative flex')]")
    public List<WebElement> listOfActionButtonOptions;
    
    @FindBy(xpath = "//input[@placeholder='Search by Course ID']")
    public WebElement searchInputField;
    
    @FindBy(xpath = "//button[text()='Apply']")
    public WebElement applyButton;
    
    @FindBy(xpath = "//p[text()='CAC00006']")
    public WebElement seacrhFilteredData;
    
    @FindBy(xpath = "//div[text()='Select the Date Range']")
    public WebElement SelectDateRange;
    
	/************************* Actions *************************/

	public boolean isFindCoursePageDisplayed()
	{
		if(findCourseHeading.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	// Check if the element is a hyperlink
	public boolean isCourseIdHyperlink()
	{
		if("p".equals(courseIdHyperlink.getTagName())) 
		{
			return true;
		}
		return false;
	}
	public void clickOnCourseIdHyperlink()
	{
		courseIdHyperlink.click();
	}
	public void clickOnFilteredCourseIDLink()
	{
		courseIDLink.click();
	}
	public boolean isActionButtonDisplayed()
	{
		if(actionButton.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public void clickOnActionButton()
	{
		actionButton.click();
	}
    public void verifyActionButtonOptions(String[] options) {
        for (WebElement actionOption : listOfActionButtonOptions) {
            String text = actionOption.getText();
            boolean isOptionPresent = false;

            for (String option : options) {
                if (text.contains(option)) {
                    isOptionPresent = true;
					System.out.println(option + " options");
                    break;
                }
            }

            if (isOptionPresent && text.length() > 1) {
                System.out.println("course status is active");
            } else {
                System.out.println("course status is pending review");
            }
        }
    }
	public void enterCourseID(String value)
	{
		searchInputField.sendKeys(value);
	}
	public void clickOnApplyButton()
	{
		applyButton.click();
	}
	public void verifySearchFilteredData(WebElement courseID)
	{
		if(seacrhFilteredData == courseID) 
		{
			System.out.println("User Getting the Search Results");
		}
		else {
			System.out.println("User Does Not Getting the Search Results");
		}
	}
	public void clickOnSelectDateRange()
	{
		SelectDateRange.click();
	}
}