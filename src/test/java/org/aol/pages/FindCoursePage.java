package org.aol.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

import java.util.NoSuchElementException;

public class FindCoursePage extends BasePage
{
	public Logger logger;
	public FindCoursePage(WebDriver driver)
	{
		super(driver);
		// Loading log4j
		logger = LogManager.getLogger(this.getClass());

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
    
    @FindBy(xpath = "//input[@id='findCourse-course-id-search-input']")
    public WebElement searchInputField;
    
    @FindBy(xpath = "//button[text()='Apply']")
    public WebElement applyButton;
    
    @FindBy(xpath = "//div[text()='Clear All']")
    public WebElement clearAllButton;
    
    @FindBy(xpath = "//p[@id='findCourse-course-id']")
    public List<WebElement> listOfCourseIdsOption;

    @FindBy(xpath = "//button[@id='findCourse-date-range-picker']")
    public WebElement clickOnDateRange;

    @FindBy(xpath = "(//button[text()=15])[1]")
    public WebElement selectStateDate;
    
    @FindBy(xpath = "(//button[text()=20])[1]")
    public WebElement selectEndDate;
    
    @FindBy(xpath = "(//button[text()='Apply'])[2]")
    public WebElement clickOnApplyButtonInCalender;
    
    @FindBy(xpath = "//td[text()='There are no courses']")
    public WebElement thereAreNoCourses;
    
    @FindBy(xpath = "//div[@id='findCourse-start-date']")
    public List<WebElement> listOfSelectedDateRangeCourses;
    
    @FindBy(xpath = "(//div[@role='listbox']//div[@role='option'])")
    public List<WebElement> listOfCourseTypesInDropdown;
    
    @FindBy(xpath = "//div[@id='findCourse-course-type-dropdown']")
    public WebElement clickOnCoursetype;
    
    @FindBy(xpath = "//div[@id='findCourse-course-type']")
    public List<WebElement> listOfSelectedCourseTypes;
    
    @FindBy(xpath = "(//button[@id='findCourse-advanceFilter-button'])")
    public WebElement allFilterButton;
    
    @FindBy(xpath = "//p[text()='Filter By']")
    public WebElement verifyFilterByTextInAllFilterSection;
    
    @FindBy(xpath = "(//div[text()='Course Status'])[2]")
    public WebElement verifyCourseStatusFilterInAllFilterSection;
    
    @FindBy(xpath = "//button[@id='findCourse-advance-filter-apply-button']")
    public WebElement applyButtonInAllFilterSection;
    
    @FindBy(xpath = "//div[@id='findCourse-course-status']")
    public List<WebElement> listOfSelectedCourseStatus;
    
    @FindBy(xpath = "//div[@id='radix-:r9:' and @data-state='open']")
    public WebElement verifyAllFilterSectionOpen;
    
    @FindBy(xpath = "(//div[text()='Course Accounting Status'])[2]")
    public WebElement verifyCourseAccountingStatusFilterInAllFilterSection;
    
    @FindBy(xpath = "//div[@id='findCourse-accounting-status']")
    public List<WebElement> listOfSelectedCourseAccountingStatus;
    
	@FindBy(xpath="//div[@class='relative flex flex-col justify-between']") 
	public WebElement findcourseVerticalScrollbar;
	
	@FindBy(xpath="//div[contains(@class,'scrollbar')]") 
	public WebElement findcourseHorizontallScrollbar;
	
	@FindBy(xpath = "//div[text()='Course Visibility']")
	public WebElement verifyCourseVisibilityFilterInAllFilterSection;
	
	@FindBy(xpath = "(//div[@class='grid gap-2'])[1]")
	public WebElement visibilityOptions;
	
	@FindBy(xpath = "//div[@id='findCourse-visibility']")
	public List<WebElement> listOfSelectedVisibilityCourses;
	
	@FindBy(xpath = "(//div[text()='State'])[2]")
	public WebElement verifyStateDropdownFilter;
	
	@FindBy(xpath = "//div[text()='Select State']")
	public WebElement stateDropdown;
	
	@FindBy(xpath = "//div[contains(@class,'overflow-y-auto overflow-x-hidden')]")
	public List<WebElement> listOfDropdownOptions;
	
	@FindBy(xpath = "//input[@placeholder='Search']")
	public WebElement SearchInputField;
	
	@FindBy(xpath = "//div[@id='findCourse-state']")
	public List<WebElement> listOfSelectedStateCourses;
	
	@FindBy(xpath = "//div[text()='Select City']")
	public WebElement cityDropdown;
	
	@FindBy(xpath = "//div[text()='No search results found']")
	public WebElement noSearchResultTextInDropdown;
	
	@FindBy(xpath = "(//div[text()='City'])[2]")
	public WebElement verifyCityDropdownFilter;
	
	@FindBy(xpath = "//div[@id='findCourse-city']")
	public List<WebElement> listOfSelectedCityCourses;
	
	@FindBy(xpath = "//div[text()='Select Center']")
	public WebElement centerDropdown;
	
	@FindBy(xpath = "(//div[text()='Center'])[2]")
	public WebElement verifyCenterDropdownFilter;
	
	@FindBy(xpath = "//div[@id='findCourse-center']")
	public List<WebElement> listOfSelectedCenterCourses;
	
	@FindBy(xpath = "//div[text()='Select Teacher']")
	public WebElement teacherDropdown;
	
	@FindBy(xpath = "//div[text()='Teacher Name']")
	public WebElement verifyTeacherDropdownFilter;
	
	@FindBy(xpath = "//div[@id='findCourse-teachers']")
	public List<WebElement> listOfSelectedTeacherCourses;
	
	@FindBy(xpath = "//div[text()='Select Program Organizer']")
	public WebElement pgmOrganizerDropdown;
	
	@FindBy(xpath = "//div[text()='Program Organizer']")
	public WebElement verifyPgmOrganizerDropdownFilter;
	
	@FindBy(xpath = "//div[@id='findCourse-organizer']")
	public List<WebElement> listOfSelectedPgmOrganizerCourses;
	
	@FindBy(xpath = "//div[text()='Residential Course']")
	public WebElement verifyResidentialCourseFilter;
	
	@FindBy(xpath = "(//button[@id='FALSE'])[1]")
	public WebElement verifyResidentialCourseNoRadioButtonFilter;
	
	@FindBy(xpath = "//h3[text()='Accommodation']")
	public WebElement verifyAccommodationTextInCourseDetailsPage;
	
	@FindBy(xpath = "//div[text()='Residential Course']")
	public WebElement verifyResidentialCourseText;
	
	@FindBy(xpath = "//abbr[@title='No']")
	public WebElement verifyNonResidentialCourse;
    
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
    
    /**
     * Retrieves the text from the first course ID element and inputs it into the search field.
     *
     * @param courseId The CourseId parameter that could be used for additional functionality.
     */
    public void courseIdSearchInputField(String courseId) {
        searchInputField.sendKeys(courseId);
        System.out.println("The text in the <p> element is: " + courseId);
    }
	public boolean verifyApplyButtonIsDisplayed()
	{
		if(applyButton.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public void clickOnApplyButton()
	{  
		applyButton.click();
	}
	/**
	 * Checks if the expected course ID is present in the list of course IDs displayed on the page.
	 * 
	 * @param expectedCourseId The course ID to look for in the list.
	 * @return true if the expected course ID is found and displayed, 
	 *         or if the 'no courses' message is displayed when the course ID is not present; false otherwise.
	 */
	public boolean isCourseIdPresent(String expectedCourseId) {
	    for (WebElement courseId : listOfCourseIdsOption) {
	        if (courseId.getText().contains(expectedCourseId) && courseId.isDisplayed()) {
	        	courseId.click();
	        	System.out.println("course id is found: " + courseId.getText());
	            return true;   
	        }
	    }
	    // Check if 'no courses' message is displayed when the course ID is not present
	    System.out.println("no courses text: " + thereAreNoCourses.getText());
	    return thereAreNoCourses.isDisplayed();
	}

	public boolean isDisplayedThereAreNoCourse()
	{
		if(thereAreNoCourses.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	
	/**
	 * Checks if the list of course IDs contains the expected number of elements after clicking the clear button.
	 * 
	 * @param expectedSize The expected number of course IDs in the list.
	 * @return true if the list contains the expected number of course IDs, false otherwise.
	 */
	public boolean verifyAllCourseAfterClickOnClearButtonIsDispalyed(int expectedSize) {
	    // Check if the list size matches the expected size
	    return listOfCourseIdsOption.size() == expectedSize;
	}
	
	public void clickOnClearAllButton()
	{  
		clearAllButton.click();
	}
	public boolean verifyClearAllButtonIsDisplayed()
	{
		if(clearAllButton.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public void clickOnSelectDateRange()
	{
		clickOnDateRange.click();
	}
	public boolean verifySelectDateRangeIsDisplayed()
	{
		if(clickOnDateRange.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public void selectStartDateFromCalender()
	{
		selectStateDate.click();
	}
	public void selectEndDateFromCalender()
	{
		selectEndDate.click();
	}
	public boolean verifyApplyButtonInCalenderIsDisplayed()
	{
		if(clickOnApplyButtonInCalender.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public void clickOnApplyButtonCalender()
	{
		clickOnApplyButtonInCalender.click();
	}
	
	/**
	 * Checks if the expected date range is present in the list of courses displayed on the page.
	 * 
	 * @param startDate The start date of the expected range.
	 * @param endDate The end date of the expected range.
	 * @return true if the expected date range is found and displayed, or if the 'no courses' message is displayed when no courses are found; false otherwise.
	 */
	public boolean isDateRangeWithinSelectedRange(int startDate, int endDate) {
	    // Check if there are any courses within the specified date range
	    boolean coursesFound = listOfSelectedDateRangeCourses.stream()
	        .map(element -> element.getText().replaceAll("\\D", "").substring(0, 2))  // Extract and trim the date
	        .map(Integer::parseInt)  // Convert to integer
	        .anyMatch(date -> date >= startDate && date <= endDate);  // Check if within range

	    // If no courses are found, check if 'no courses' message is displayed
	    if (!coursesFound) {
	        System.out.println("no courses text: " + thereAreNoCourses.getText());
	        return thereAreNoCourses.isDisplayed();
	    }
	    System.out.println("courses are found b/w the range 15 and 20 " + coursesFound);
	    return true;  // Return true if courses are found within the range
	}
	public boolean verifySelectCourseTypeIsDisplayed()
	{
		if(clickOnCoursetype.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public void clickOnSelectCoursetype()
	{
		clickOnCoursetype.click();
	}	
	public boolean searchCourseTypeIsPresentInCourseTypeDropdown(String expectedCourseType) {
	    for (WebElement courseType : listOfCourseTypesInDropdown) {
	        if (courseType.getText().equals(expectedCourseType)) {
	        	System.out.println("course type is found: " + courseType.getText());
	        	courseType.click();
	            return true; 
	        }
	    }
	    // Check if 'No search results found'  when the course type is not present
	    System.out.println("No search results found");
	    return false;
	}
	
	public void courseTypeSearchInputField(String courseType) {
		SearchInputField.sendKeys(courseType);
        System.out.println("The state text in the <p> element is: " + courseType);	
	}
	public boolean excepctedCoursesTypesFilteredData(String coursetype) {
	    for (WebElement courseTypes : listOfSelectedCourseTypes) {
	    	String actualCourseType = courseTypes.getText().trim();
	         if (actualCourseType.equals(coursetype) && courseTypes.isDisplayed()) {
	        	 System.out.println("Matching course type found " + actualCourseType);
	            return true;
	         }
	         else{
	             System.out.println("Expected course type '" + coursetype + "' but found '" + actualCourseType + "'");
	             return false;
	        }
	    } 
	    // Check if 'no courses' message is displayed when the excepected course accounting status is not present
	    System.out.println("no courses text: " + thereAreNoCourses.getText());
	    return thereAreNoCourses.isDisplayed();
	}
	public void clickOnAllFilterButton()
	{  
		allFilterButton.click();
	}
	public boolean isAllFilterButtonDisplayed()
	{
		if(allFilterButton.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public boolean isFilterByTextDisplayed()
	{
		if(verifyFilterByTextInAllFilterSection.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public boolean isCourseStatusFilterDisplayed()
	{
		if(verifyCourseStatusFilterInAllFilterSection.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
    // Method to dynamically click on the course status button based on the status text
    public void clickOnCourseStatusButton(String status) {
        WebElement statusButton = driver.findElement(By.xpath("//button[contains(text(),'" + status + "')]"));
        statusButton.click();
    }
	public void clickOnApplyButtonInAllFilterSection()
	{
		applyButtonInAllFilterSection.click();
	}
	public boolean isApplyButtonDisplayed()
	{
		if(applyButtonInAllFilterSection.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	/**
	 * Checks if the expected course status is present in the list of course statuses displayed on the page.
	 * 
	 * @param expectedCourseStatus The course status to look for in the list.
	 * @return true if the expected course status is found and displayed,
	 *         or if the 'no courses' message is displayed when the course status is not present; false otherwise.
	 * @throws AssertionError if the expected course status does not match the actual course status found.
	 */
	public boolean isExpectedCourseStatus(String expectedCourseStatus) {
	    for (WebElement courseStatus : listOfSelectedCourseStatus) {
	    	String actualCourseStatus = courseStatus.getText().trim();
	         if (actualCourseStatus.equals(expectedCourseStatus) && courseStatus.isDisplayed()) {
	        	 System.out.println("Matching course status found " + actualCourseStatus);
	            return true;
	         }
	         else{
	             System.out.println("Expected course status '" + expectedCourseStatus + "' but found '" + actualCourseStatus + "'");
	             return false;
	        }
	    } 
	    // Check if 'no courses' message is displayed when the excepected course status is not present
	    System.out.println("no courses text: " + thereAreNoCourses.getText());
	    return thereAreNoCourses.isDisplayed();
	}
	
	public boolean isVerifyAllFilterSectionOpen()
	{
		if(verifyAllFilterSectionOpen.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public boolean isCourseAccountingFilterDisplayed()
	{
		if(verifyCourseAccountingStatusFilterInAllFilterSection.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
    public void clickOnCourseAccountingStatusButton(String accountingStatus) {
        WebElement accountingStatusButton = driver.findElement(By.xpath("//button[contains(text(),'" + accountingStatus + "')]"));
        accountingStatusButton.click();
    }
	public boolean isExpectedCourseAccountingStatus(String expectedCourseAccountingStatus) {
	    for (WebElement courseAccountingStatus : listOfSelectedCourseAccountingStatus) {
	    	String actualCourseAccountingStatus = courseAccountingStatus.getText().trim();
	         if (actualCourseAccountingStatus.equals(expectedCourseAccountingStatus) && courseAccountingStatus.isDisplayed()) {
	        	 System.out.println("Matching course accounting status found " + actualCourseAccountingStatus);
	            return true;
	         }
	         else{
	             System.out.println("Expected course accounting status '" + expectedCourseAccountingStatus + "' but found '" + actualCourseAccountingStatus + "'");
	             return false;
	        }
	    } 
	    // Check if 'no courses' message is displayed when the excepected course accounting status is not present
	    System.out.println("no courses text: " + thereAreNoCourses.getText());
	    return thereAreNoCourses.isDisplayed();
	}
	public boolean isCourseVisibilityFilterDisplayed()
	{
		if(verifyCourseVisibilityFilterInAllFilterSection.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public void clickOnVisibilityButton(String visibility)
	{
		System.out.println("Matching course visibility found " + visibility);
        WebElement visibilityButton = driver.findElement(By.xpath("//label[contains(text(),'" + visibility + "')]"));
        visibilityButton.click();
	}
	public boolean isExpectedVisibilityCourses(String visibility) {
	    for (WebElement visibilityCourses : listOfSelectedVisibilityCourses) {
	    	String actualVisibility = visibilityCourses.getText().trim();
	         if (actualVisibility.equals(visibility) && visibilityCourses.isDisplayed()) {
	        	 System.out.println("Matching course visibility found " + actualVisibility);
	            return true;
	         }
	         else{
	             System.out.println("Expected course visibility '" + visibility + "' but found '" + actualVisibility + "'");
	             return false;
	        }
	    } 
	    // Check if 'no courses' message is displayed when the excepected course accounting status is not present
	    System.out.println("no courses text: " + thereAreNoCourses.getText());
	    return thereAreNoCourses.isDisplayed();
	}
	public boolean isStateDropdownFilterDisplayed()
	{
		if(verifyStateDropdownFilter.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public void clickOnStateDropdown()
	{
		stateDropdown.click();
	}
	public boolean isSearchStateOptionIsPresentInDisplayed(String expectedStateName) {
	    for (WebElement stateName : listOfDropdownOptions) {
	    	String actualStates = stateName.getText().trim();
	        if (actualStates.equals(expectedStateName)) {
	        	System.out.println("state name is found: " + stateName.getText());
	        	stateName.click();
	            return true; 
	        }
	    }
	    // Check if 'No search results found'  when the state is not present
	    System.out.println("No search results found");
	    return false;
	}
	
	public void stateSearchInputField(String stateName) {
		SearchInputField.sendKeys(stateName);
        System.out.println("The state text in the <p> element is: " + stateName);	
	}
	public boolean isExpectedStateCourses(String state) {
	    for (WebElement stateNames : listOfSelectedStateCourses) {
	    	String actualStates = stateNames.getText().trim();
	         if (actualStates.equals(state) && stateNames.isDisplayed()) {
	        	 System.out.println("Matching state found " + actualStates);
	            return true;
	         }
	         else{
	             System.out.println("Expected state '" + state + "' but found '" + actualStates + "'");
	             return false;
	        }
	    } 
	    // Check if 'no courses' message is displayed when the excepected state name is not present
	    System.out.println("no courses text: " + thereAreNoCourses.getText());
	    return thereAreNoCourses.isDisplayed();
	}
	public boolean isCityDropdownFilterDisplayed()
	{
		if(verifyCityDropdownFilter.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public void clickOnCityDropdown()
	{
		cityDropdown.click();
	}
	public boolean isSearchCityOptionIsPresentInDropdownDisplayed(String expectedCityName) {
		
	    for (WebElement city : listOfDropdownOptions) {
	    	String actualCity = city.getText().trim();
	        if (actualCity.equals(expectedCityName)) {
	        	System.out.println("city name is found: " + actualCity);
	        	city.click();
	            return true; 
	        }
	    }
	    // Check if 'No search results found'  when the city is not present
	    System.out.println("No search results found");
	    return false;
	}
	public void citySearchInputField(String cityName) {
		SearchInputField.sendKeys(cityName);
        System.out.println("The city text in the <p> element is: " + cityName);	
	}
	public boolean isExpectedCityCourses(String city) {
	    for (WebElement cityNames : listOfSelectedCityCourses) {
	    	String actualcities = cityNames.getText().trim();
	         if (actualcities.equals(city) && cityNames.isDisplayed()) {
	        	 System.out.println("Matching city found " + actualcities);
	            return true;
	         }
	         else{
	             System.out.println("Expected city '" + city + "' but found '" + actualcities + "'");
	             return false;
	        }
	    } 
	    // Check if 'no courses' message is displayed when the excepected city names is not present
	    System.out.println("no courses text: " + thereAreNoCourses.getText());
	    return thereAreNoCourses.isDisplayed();
	}
	public boolean isCenterDropdownFilterDisplayed()
	{
		if(verifyCenterDropdownFilter.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public void clickOnCenterDropdown()
	{
		centerDropdown.click();
	}
	public boolean isSearchCenterOptionIsPresentInDropdownDisplayed(String expectedCityName) {
		
	    for (WebElement center : listOfDropdownOptions) {
	    	String actualCenter = center.getText().trim();
	        if (actualCenter.equals(expectedCityName)) {
	        	System.out.println("center name is found: " + actualCenter);
	        	center.click();
	            return true; 
	        }
	    }
	    // Check if 'No search results found'  when the city is not present
	    System.out.println("No search results found");
	    return false;
	}
	public void centerSearchInputField(String centerName) {
		SearchInputField.sendKeys(centerName);
        System.out.println("The center text in the <p> element is: " + centerName);	
	}
	public boolean isExpectedCenterCourses(String center) {
	    for (WebElement centerNames : listOfSelectedCenterCourses) {
	    	String actualcenters = centerNames.getText().trim();
	         if (actualcenters.equals(center) && centerNames.isDisplayed()) {
	        	 System.out.println("Matching center found " + actualcenters);
	            return true;
	         }
	         else{
	             System.out.println("Expected center '" + center + "' but found '" + actualcenters + "'");
	             return false;
	        }
	    } 
	    // Check if 'no courses' message is displayed when the excepected center names is not present
	    System.out.println("no courses text: " + thereAreNoCourses.getText());
	    return thereAreNoCourses.isDisplayed();
	}
	public boolean isTeacherDropdownFilterDisplayed()
	{
		if(verifyTeacherDropdownFilter.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public void clickOnTeacherDropdown()
	{
		teacherDropdown.click();
	}
	public boolean isSearchTeacherOptionIsPresentInDropdownDisplayed(String expectedTeacherName) {
	    for (WebElement teacher : listOfDropdownOptions) {
	    	String actualTeacher = teacher.getText().trim();
	        if (actualTeacher.equals(expectedTeacherName)) {
	        	System.out.println("teacher name is found: " + actualTeacher);
	        	teacher.click();
	            return true; 
	        }
	    }
	    // Check if 'No search results found'  when the teacher is not present
	    System.out.println("No search results found");
	    return false;
	}
	public void teacherSearchInputField(String teacherName) {
		SearchInputField.sendKeys(teacherName);
        System.out.println("The teacher text in the <p> element is: " + teacherName);	
	}
	public boolean isExpectedTeacherCourses(String teacher) {
	    for (WebElement teacherNames : listOfSelectedTeacherCourses) {
	    	String actualTeacher = teacherNames.getText().trim();
	         if (actualTeacher.equals(teacher) && teacherNames.isDisplayed()) {
	        	 System.out.println("Matching teacher found " + actualTeacher);
	            return true;
	         }
	         else{
	             System.out.println("Expected teacher '" + teacher + "' but found '" + actualTeacher + "'");
	             return false;
	        }
	    } 
	    // Check if 'no courses' message is displayed when the excepected teacher names is not present
	    System.out.println("no courses text: " + thereAreNoCourses.getText());
	    return thereAreNoCourses.isDisplayed();
	}
	public boolean isPgmOrganizerDropdownFilterDisplayed()
	{
		if(verifyPgmOrganizerDropdownFilter.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public void clickOnPgmOrganizerDropdown()
	{
		pgmOrganizerDropdown.click();
	}
//	public boolean isSearchPgmOrganizerOptionIsPresentInDropdownDisplayed(String expectedOrganizerName) {
//	    for (WebElement organizerName : listOfDropdownOptions) {
//	    	WebElement firstOrganizerOption = listOfDropdownOptions.get(0);
//	    	System.out.println("firstOrganizerOption : "+firstOrganizerOption);
//	    	String actualOrganizer = firstOrganizerOption.getText().trim();
//	        if (actualOrganizer.equals(expectedOrganizerName)) {
//	        	System.out.println("organizer name is found: " + actualOrganizer);
//	        	actualOrganizer.click();
//	            return true; 
//	        }
//	    }
//	    // Check if 'No search results found'  when the organizer is not present
//	    System.out.println("No search results found");
//	    return false;
//	}
	public boolean isSearchPgmOrganizerOptionIsPresentInDropdownDisplayed(String expectedOrganizerName) {
	    // Get the first option in the dropdown
	    if (!listOfDropdownOptions.isEmpty()) {
	    	  // Get the first organizer option from the dropdown
	        WebElement firstOrganizerOption = listOfDropdownOptions.get(0);  // First dropdown option
	        // Clean up the text to remove any duplicate names or spaces
	        String fullOrganizerText = firstOrganizerOption.getText().replaceAll("\\s+", " ").trim();  // Clean up any extra spaces or newlines

	        // Split the text by spaces and pick the first name (assuming the duplicate is separated by space)
	        String[] organizerParts = fullOrganizerText.split("\\s+");  // Split by spaces

	        // Get the first occurrence (first part of the name)
	        String actualOrganizer = organizerParts[0] + " " + organizerParts[1];  // Get the first two words, assuming it's a two-word name like 'Nilesh Dashpute'
	        
	        System.out.println("First organizer option: " + actualOrganizer);

	        if (actualOrganizer.equals(expectedOrganizerName)) {
	        	firstOrganizerOption.click();
	            System.out.println("Organizer name is found: " + actualOrganizer);
	            return true; 
	        } else {
	            System.out.println("Expected organizer '" + expectedOrganizerName + "' but found '" + actualOrganizer + "'");
	        }
	    } else {
	        System.out.println("No options available in the dropdown");
	    }

	    // Check if 'No search results found' when the organizer is not present
	    System.out.println("No search results found");
	    return false;
	}

	public void PgmOrganizerSearchInputField(String organizerName) {
		if(organizerName.length()>1) {
			SearchInputField.sendKeys(organizerName);
	        System.out.println("The organizer text in the <p> element is: " + organizerName);
		}
		else {
			SearchInputField.sendKeys(organizerName);
	        System.out.println("organizer only one: " + organizerName);	
		}
	}
	public boolean isExpectedPgmOrganizerCourses(String organizerName) {
	    for (WebElement organizerNames : listOfSelectedPgmOrganizerCourses) {
	        // Split by comma and trim whitespace
	        for (String actualOrganizer : organizerNames.getText().trim().split(",")) {
	            if (actualOrganizer.trim().equals(organizerName) && organizerNames.isDisplayed()) {
	                System.out.println("Matching organizer found: " + actualOrganizer.trim());
	                return true;  // Return true immediately if a match is found
	            }
	            else {
	            	System.out.println("matching organizer is not found");
	            	return false;
	            }
	        }
	    }

	    // If no match found, check for the "no courses" message
	    System.out.println("No courses text: " + thereAreNoCourses.getText());
	    return thereAreNoCourses.isDisplayed();
	}
	public boolean isResidentialCourseFilterDisplayed()
	{
		if(verifyResidentialCourseFilter.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public boolean isResidentialCourseNoRadioButtonDisplayed()
	{
		if(verifyResidentialCourseNoRadioButtonFilter.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public void clickOnResidentialCourseNoRadioButton()
	{
		verifyResidentialCourseNoRadioButtonFilter.click();
	}
	public boolean clickOnFirstCourseAfterApplyTheNonResidentialFilter(String expectedCourseId) {
	    for (WebElement courseId : listOfCourseIdsOption) {
	        if (courseId.getText().contains(expectedCourseId) && courseId.isDisplayed()) {
	        	courseId.click();
	        	System.out.println("course id is found: " + courseId.getText());
	            return true;   
	        }
	    }
	    // Check if 'no courses' message is displayed when the course ID is not present
	    System.out.println("no courses text: " + thereAreNoCourses.getText());
	    return thereAreNoCourses.isDisplayed();
	}
	public boolean AccommodationTextIsDisplayed()
	{
		if(verifyAccommodationTextInCourseDetailsPage.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public boolean verifyNonResidentialCoursees(String accommodation) {
//	    for (WebElement courseId : listOfCourseIdsOption) {
//	        if (courseId.getText().contains(accommodation) && courseId.isDisplayed()) {
	               String residentialText = verifyResidentialCourseText.getText();
	               if(residentialText.equals("Residential Course")) {
	            	   verifyNonResidentialCourse.getText();
	            	   System.out.println("verify non residential text: "+ verifyNonResidentialCourse.getText());
	            	   return true;
	               }
	               else {
	                // The course is non-residential, but we expected a residential course, so fail the test case
	                System.out.println("Expected Non-Residential Course but found Residential" );
	                return false;  // Fail the test case
	               }
	}
}
