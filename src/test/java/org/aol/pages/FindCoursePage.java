package org.aol.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class FindCoursePage extends BasePage
{
	public FindCoursePage(WebDriver driver)
	{
		super(driver);
	}

	/************************* Elements *************************/
	
	@FindBy(xpath="(//p[text()='Find Courses'])[2]")
	public WebElement findCourseHeading;
	
	@FindBy(xpath="(//p[contains(@class,'cursor-pointer')])[1]")
	public WebElement courseIdHyperlink;
	
	@FindBy(xpath="(//div[@class='flex justify-center text-primary'])[1]")
	public WebElement actionButton;

    @FindBy(xpath = "//div[contains(@class,'relative flex')]")
    public List<WebElement> listOfActionButtonOptions;
    
    @FindBy(xpath = "//input[@placeholder='Search by Course ID']")
    public WebElement searchInputField;
    
    @FindBy(xpath = "//button[text()='Apply']")
    public WebElement applyButton;
    
    @FindBy(xpath = "//div[text()='Clear All']")
    public WebElement clearAllButton;
    
    @FindBy(xpath = "(//p[@class='text-sm cursor-pointer font-semibold text-[#7677F4]'])[2]")
    public WebElement takeFirstCourseId;
    
    @FindBy(xpath = "//p[@class='text-sm cursor-pointer font-semibold text-[#7677F4]']")
    public List<WebElement> listOfCourseIdsOption;

    @FindBy(xpath = "//div[text()='Select the Date Range']")
    public WebElement clickOnDateRange;
    
    @FindBy(xpath = "(//button[text()=15])[1]")
    public WebElement selectStateDate;
    
    @FindBy(xpath = "(//button[text()=20])[1]")
    public WebElement selectEndDate;
    
    @FindBy(xpath = "(//button[text()='Apply'])[2]")
    public WebElement clickOnApplyButtonInCalender;
    
    @FindBy(xpath = "//div[@class='min-w-[113px] capitalize']")
    public List<WebElement> listOfSelectedDateRangeCourses;
    
    @FindBy(xpath = "(//div[@role='listbox']//div[@role='option'])")
    public List<WebElement> listOfCourseTypes;
    
    @FindBy(xpath = "//div[text()='Select Course Type']")
    public WebElement clickOnCoursetype;
    
    @FindBy(xpath = "//div[@class='min-w-[228px]']")
    public List<WebElement> listOfSelectedCourseTypes;
    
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
		if("a".equals(courseIdHyperlink.getTagName())) 
		{
			return true;
		}
		return false;
	}
	public void clickOnCourseIdHyperlink()
	{
		courseIdHyperlink.click();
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
    public void verifyActionButtonOptions(String[] string) {
        for (WebElement actionOption : listOfActionButtonOptions) {
            String text = actionOption.getText();
            boolean isOptionPresent = false;

            for (String option : string) {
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
    public void searchInputField(String text) {
        String courseID = takeFirstCourseId.getText();
        searchInputField.sendKeys(courseID);
        System.out.println("The text in the <p> element is: " + courseID);
    }
	public void clickOnApplyButton()
	{  
		applyButton.click();
	}
	
	public void clickOnClearAllButton()
	{  
		clearAllButton.click();
	}
    public void verifyListOfCourseIds(String expectedCourseId) {
        // Convert the list of WebElements to a list of Strings for easier comparison
        List<String> courseIdTexts = listOfCourseIdsOption.stream()
            .map(WebElement::getText)
            .toList();

        // Check if the expected course ID is present in the list
        boolean found = courseIdTexts.stream().anyMatch(text -> text.contains(expectedCourseId));
        
        if (found) {
            System.out.println("Filtered data is matching with the search filtered data.");
        } else {
            System.out.println("Filtered data does not match the search filtered data.");
            Assert.fail("Expected course ID " + expectedCourseId + " not found in the list.");
        }
    }
	public void clickOnSelectDateRange()
	{
		clickOnDateRange.click();
	}
	public void selectStartDateFromCalender()
	{
		selectStateDate.click();
	}
	public void selectEndDateFromCalender()
	{
		selectEndDate.click();
	}
	public void clickOnApplyButtonCalender()
	{
		clickOnApplyButtonInCalender.click();
	}
	public void verifyListOfSelectedDateRangeCourses(int startDate, int endDate) {
	    List<Integer> dateNumbers = listOfSelectedDateRangeCourses.stream()
	        .map(element -> {
	            String dateText = element.getText().replaceAll("\\D", "");  // Extract only the numeric part
	            if (dateText.length() > 2) {
	                dateText = dateText.substring(0, 2);  // Take only the first two digits
	            }
	            System.out.println("Extracted date: " + dateText); // Debugging output
	            return Integer.parseInt(dateText);
	        })
	        .toList();

	    boolean isInRange = dateNumbers.stream().allMatch(date -> date >= startDate && date <= endDate);

	    if (isInRange) {
	        System.out.println("All filtered data is within the selected date range.");
	    } else {
	        System.out.println("Filtered data includes dates outside the selected range.");
	        System.out.println("Dates found: " + dateNumbers);  // Print out the list of dates for debugging
	        Assert.fail("Some dates are not within the range of " + startDate + " and " + endDate + ".");
	    }
	}
	
	public void clickOnSelectCoursetype()
	{
		clickOnCoursetype.click();
	}	
	
	public void getCourseNames() {
		// TODO Auto-generated method stub
	    List<String> courseNames = new ArrayList<>();
        
        for (WebElement optionElement : listOfCourseTypes) {
            // Extract the text of the option
            String courseName = optionElement.findElement(By.className("truncate")).getText();
            courseNames.add(courseName);
        }
        System.out.println("courseNames: " + courseNames);
        return;
	}
	
	public String selectFirstCourse() {
	    // Ensure that the list is not empty
	    if (listOfCourseTypes != null && !listOfCourseTypes.isEmpty()) {
	        // Get the first option element
	        WebElement firstOptionElement = listOfCourseTypes.get(0);
	        
	        // Extract the course name (optional, if you need the name)
	        String firstCourseName = firstOptionElement.findElement(By.className("truncate")).getText();
	        
	        // Click on the first option
	        firstOptionElement.click();
	        
	        // Return the name of the first course (optional)
	        System.out.println("Select first course name:"+ firstCourseName);
	        return firstCourseName;
	        
	    } else {
	        throw new NoSuchElementException("No course options available to select.");
	    }
	}
	public void verifyListOfCourseTypes(String expectedCourseType) {
	    // Convert the list of WebElements to a list of Strings for easier comparison
	    List<String> courseTypeTexts = listOfSelectedCourseTypes.stream()
	        .map(WebElement::getText)
	        .toList();

	    // Check if all the course types in the list match the expected course type
	    boolean allMatch = courseTypeTexts.stream().allMatch(text -> text.contains(expectedCourseType));
	    
	    if (allMatch) {
	        System.out.println("All filtered data matches the selected course type: " + expectedCourseType);
	    } else {
	        System.out.println("Filtered data does not match the selected course type.");
	        System.out.println("Expected: " + expectedCourseType);
	        System.out.println("Found: " + courseTypeTexts);  // Print out the list of course types for debugging
	        Assert.fail("Some course types do not match the expected course type: " + expectedCourseType);
	    }
	}


}
