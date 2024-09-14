package org.aol.tests;

import java.time.Duration;
import org.aol.pages.FindCoursePage;
import org.aol.pages.HomePage;
import org.aol.pages.LoginPage;
import org.aol.testbase.BaseClass;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BX_FC_TC_201 extends BaseClass
{
	@Test(priority=1,groups = {"regression"})
	public void verifyFindCoursePage() throws InterruptedException 
	{
		logger.info("**** Starting BX_FC_TC_201_verifyFindCoursePage  ****");
		
		logger.info("User should be on login page.");
		LoginPage loginPage = new LoginPage(driver);

		logger.info("User should enter email id in email field.");
		loginPage.enterEmail(properties.getProperty("teacherEmail"));

		logger.info("User should enter password in password field.");
		loginPage.enterPassword(properties.getProperty("teacherPass"));

		logger.info("User should click on login button.");
		loginPage.clickOnLoginBtn();

		logger.info("User should be on Home Page.");
		HomePage homePage = new HomePage(driver);

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(homePage.courseLink));
		
		logger.info("User should be on Find Course Page.");
		FindCoursePage findCoursePage = new FindCoursePage(driver);
		
		logger.info("Verification of the find course is displayed.");
		Assert.assertTrue(findCoursePage.isFindCoursePageDisplayed());	
	}
	@Test(priority=2,groups = {"regression"})
	public void verifyCourseIdIsAHyperlink() throws InterruptedException
	{
		logger.info("**** Starting BX_FC_TC_202_verifyCourseIdIsAHyperlink  ****");

		logger.info("User is on Home.");
		HomePage homePage = new HomePage(driver);

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		
		logger.info("User clicked on Course.");
		wait.until(ExpectedConditions.visibilityOf(homePage.courseLink));
		homePage.clickOnCourseLink();
		
      logger.info("User clicked on Find Course.");
      homePage.clickOnFindCourseLink();

		FindCoursePage findCoursePage = new FindCoursePage(driver);
	
		Thread.sleep(2000);
		logger.info("Verification of the course id is hyperlink");
		Assert.assertTrue(findCoursePage.isCourseIdHyperlink());
	}
	@Test(priority=3,groups = {"regression"})
    public void verifyApplyButtonIsDisplayed() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_203_verifyApplyButtonIsDisplayed  ****");

        FindCoursePage findCoursePage = new FindCoursePage(driver);
 
        logger.info("User clicked on Apply Button");
        findCoursePage.clickOnApplyButton();

        Thread.sleep(1000); // Adjust the wait time as necessary
        // Assert method to check apply button is present or not
        Assert.assertTrue(findCoursePage.verifyApplyButtonIsDisplayed());
    }

	@Test(priority=4,groups = {"regression"})
    public void verifySearchCourseIdFilterFunctionalityFilteredData() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_204_verifySearchCourseIdFilterFunctionalityFilteredData  ****");

        FindCoursePage findCoursePage = new FindCoursePage(driver);
        // Enter Course ID using the method from FindCoursePage
        logger.info("User entering course ID in search input field using the displayed filtered data.");
        WebElement courseId = findCoursePage.listOfCourseIdsOption.get(0);
        String Id=courseId.getText();
		findCoursePage.courseIdSearchInputField(Id);  // This uses the text from `seacrhFilteredData` element

        logger.info("User clicked on Apply Button");
        findCoursePage.clickOnApplyButton();

        Thread.sleep(1000); // Adjust the wait time as necessary
        // Assert method to check the course ID presence or the no courses message
        Assert.assertTrue(findCoursePage.isCourseIdPresent(Id));
    }
	@Test(priority=5,groups = {"regression"})
    public void verifyclearAllButtonIsDisplayed() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_205_verifyclearAllButtonIsDisplayed  ****");

        FindCoursePage findCoursePage = new FindCoursePage(driver);
 
        logger.info("User clicked on clear all Button");
        findCoursePage.clickOnClearAllButton();

        Thread.sleep(1000); // Adjust the wait time as necessary
        // Assert method to check clear all button is present or not
        Assert.assertTrue(findCoursePage.verifyClearAllButtonIsDisplayed());
    }
	
	@Test(priority=6,groups = {"regression"})
    public void verifySelectDateRangeIsDisplayed() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_206_verifySelectDateRangeIsDisplayed  ****");

        FindCoursePage findCoursePage = new FindCoursePage(driver);

		logger.info("click on select date range to open the calender");
		findCoursePage.clickOnSelectDateRange();

        Thread.sleep(1000); // Adjust the wait time as necessary
        // Assert method to check the select the date range
        Assert.assertTrue(findCoursePage.verifySelectDateRangeIsDisplayed());
   
    }
	@Test(priority=7,groups = {"regression"})
    public void verifyApplyButtonInCalender() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_207_verifyApplyButtonInCalender  ****");

        FindCoursePage findCoursePage = new FindCoursePage(driver);

        // Assert method to check clear all button is present or not
        Assert.assertTrue(findCoursePage.verifyApplyButtonInCalenderIsDisplayed());
    }
	@Test(priority=8,groups = { "regression" })
	public void verifyCalenderFunctionalityFilteredData() throws InterruptedException {
		logger.info("**** Starting BX_FC_TC_208_verifyCalenderFunctionalityFilteredData  ****");

		FindCoursePage findCoursePage = new FindCoursePage(driver);

		logger.info("select the start date from the calender");
		findCoursePage.selectStartDateFromCalender();

		logger.info("select the end date from the calender");
		findCoursePage.selectEndDateFromCalender();
		
		logger.info("User clicked on Apply Button in calender");
		findCoursePage.clickOnApplyButtonCalender();

		logger.info("User clicked on Apply Button");
		findCoursePage.clickOnApplyButton();
		
		Thread.sleep(2000);

		// Assert method to check the courses b/w date range presence or the no courses message
		Assert.assertTrue(findCoursePage.isDateRangeWithinSelectedRange(15, 20));
	}
	@Test(priority=9,groups = {"regression"})
    public void verifySelectCourseTypeIsDisplayed() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_209_verifySelectCourseTypeIsDisplayed  ****");

        FindCoursePage findCoursePage = new FindCoursePage(driver);
        
        logger.info("User clicked on clear all Button");
	    findCoursePage.clickOnClearAllButton();
	    
		logger.info("click on select date range to open the calender");
		findCoursePage.clickOnSelectCoursetype();

        Thread.sleep(1000); // Adjust the wait time as necessary
        // Assert method to check the select the course type
        Assert.assertTrue(findCoursePage.verifySelectCourseTypeIsDisplayed());
    }
	@Test(priority=10,groups = {"regression"})
	public void verifySearchFunctionalityInCourseTypeDropdown() throws InterruptedException {
		logger.info("**** Starting BX_FC_TC_2010_verifySearchFunctionalityInCourseTypeDropdown  ****");

		FindCoursePage findCoursePage = new FindCoursePage(driver);
		logger.info("User entering state option in search input field using the displayed filtered data.");
	       //select the search result option
	  	WebElement firstCourseType = findCoursePage.listOfSelectedCourseTypes.get(0);
	  	  
	    String courseType = firstCourseType.getText();
		findCoursePage.courseTypeSearchInputField(courseType); 

		// Assert method to check the course type presence or the no courses message
		Assert.assertTrue(findCoursePage.searchCourseTypeIsPresentInCourseTypeDropdown(courseType));
	}
	@Test(priority=11,groups = {"regression"})
	public void verifyCourseTypeFilteredData() throws InterruptedException {
		logger.info("**** Starting BX_FC_TC_2011_verifyCourseTypeFilteredData  ****");

		FindCoursePage findCoursePage = new FindCoursePage(driver);
	    WebElement firstCourseType = findCoursePage.listOfSelectedCourseTypes.get(0);
		  
        String courseType = firstCourseType.getText();
        
        logger.info("User click on apply button");
        findCoursePage.clickOnApplyButton(); 
        Thread.sleep(2000);
		// Assert method to check the excepected states name presence or the no courses message
    	Assert.assertTrue(findCoursePage.excepctedCoursesTypesFilteredData(courseType));
	}
	@Test(priority=12,groups = {"regression"})
    public void VerifyAllFiltersButtonFunctionality() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_212_VerifyAllFiltersButtonFunctionality  ****");

        FindCoursePage findCoursePage = new FindCoursePage(driver);

        logger.info("User clicked on clear all Button");
	    findCoursePage.clickOnClearAllButton();
	    
        logger.info("User clicked on All filter button");
        findCoursePage.clickOnAllFilterButton();    
        Thread.sleep(2000);
        
        Assert.assertTrue(findCoursePage.isAllFilterButtonDisplayed(),"all fillter button is found");
    }
	@Test(priority=13,groups = {"regression"})
    public void VerifyApplyButtonInAdvancefilter() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_213_VerifyApplyButtonInAdvancefilter  ****");

        FindCoursePage findCoursePage = new FindCoursePage(driver);
        
        //Verify all filter is open or not by text after click on all filter button
        Assert.assertTrue(findCoursePage.isVerifyAllFilterSectionOpen(),"Verify the FilterBy text is found in All filter section");
        //Verify apply button in all filter Section
        Assert.assertTrue(findCoursePage.isApplyButtonDisplayed(),"Verify the Apply Button is found in All filter section");
    }	
	@Test(priority=14,groups = {"regression"})
    public void VerifyCourseStatusInAllFilterSection() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_214_VerifyCourseStatusInAllFilterSection  ****");

        FindCoursePage findCoursePage = new FindCoursePage(driver);
        
        //Verify Course Status filter in all filter Section
        Assert.assertTrue(findCoursePage.isCourseStatusFilterDisplayed(),"Verify the Course Status Filter is found in All filter section");
    }
	@Test(priority=15,groups = {"regression"})
    public void VerifyCourseStatusDataIsFiltered() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_215_VerifyCourseStatusDataIsFiltered  ****");

        FindCoursePage findCoursePage = new FindCoursePage(driver);

        logger.info("User select the course status");
	    WebElement courseStatus = findCoursePage.listOfSelectedCourseStatus.get(0);
		  
        String status = courseStatus.getText();
        findCoursePage.clickOnCourseStatusButton(status); 
 
        logger.info("User click on apply button");
        findCoursePage.clickOnApplyButtonInAllFilterSection(); 
        Thread.sleep(5000);

		// Assert method to check the excepected course status presence or the no courses message
    	Assert.assertTrue(findCoursePage.isExpectedCourseStatus(status));
    }
	@Test(priority=16,groups = {"regressio"})
    public void VerifyCourseAccountingFilter() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_216_VerifyCourseAccountingFilter  ****");

        FindCoursePage findCoursePage = new FindCoursePage(driver);
        
        logger.info("User clicked on clear all Button");
 	    findCoursePage.clickOnClearAllButton();
 	    
        logger.info("User clicked on all filter button");
        findCoursePage.clickOnAllFilterButton();    
        Thread.sleep(2000);
        //Verify Course Accounting filter text in all filter Section
        Assert.assertTrue(findCoursePage.isCourseAccountingFilterDisplayed(),"Verify the Course Accounting Filter is found in All filter section");
    }
	@Test(priority=17,groups = {"regression"})
    public void VerifyCourseAccountingDataIsFiltered() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_217_VerifyCourseAccountingDataIsFiltered  ****");

        FindCoursePage findCoursePage = new FindCoursePage(driver);

        Thread.sleep(2000);
        logger.info("User select the course accounting status");
	    WebElement courseAccountingStatus = findCoursePage.listOfSelectedCourseAccountingStatus.get(0);
		  
        String accountingStatus = courseAccountingStatus.getText();
        findCoursePage.clickOnCourseStatusButton(accountingStatus); 
 
        logger.info("User click on apply button");
        findCoursePage.clickOnApplyButtonInAllFilterSection(); 
        
        Thread.sleep(5000);
        scrollVerticallFromTopToBottom(findCoursePage.findcourseVerticalScrollbar);
        
        scrollHorizontallyIntoView(findCoursePage.findcourseHorizontallScrollbar);
        
        scrollVerticallFromBottomToTop(findCoursePage.findcourseHorizontallScrollbar);
        
		// Assert method to check the excepected course accounting status presence or the no courses message
    	Assert.assertTrue(findCoursePage.isExpectedCourseAccountingStatus(accountingStatus));
    }
	@Test(priority=18,groups = {"regression"})
    public void VerifyCourseVisibilityFilterInAllFilterSection() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_218_VerifyCourseVisibilityFilterInAllFilterSection  ****");
        
        FindCoursePage findCoursePage = new FindCoursePage(driver);
        
        logger.info("User clicked on clear all Button");
  	    findCoursePage.clickOnClearAllButton();
  	    
        logger.info("User clicked on all filter button");
        findCoursePage.clickOnAllFilterButton();    
        Thread.sleep(2000);
        //Verify Course Visibility filter text in all filter Section
        Assert.assertTrue(findCoursePage.isCourseVisibilityFilterDisplayed(),"Verify the Course Visibility Filter is found in All filter section");
    }
	@Test(priority=19,groups = {"regression"})
    public void VerifyCourseVisibilityDataIsFiltered() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_219_VerifyCourseAccountingDataIsFiltered  ****");

        FindCoursePage findCoursePage = new FindCoursePage(driver);

        logger.info("User select the course accounting status");
	    WebElement courseVisibility = findCoursePage.listOfSelectedVisibilityCourses.get(0);
		  
        String visibility = courseVisibility.getText();
        findCoursePage.clickOnVisibilityButton(visibility);
 
        logger.info("User click on apply button");
        findCoursePage.clickOnApplyButtonInAllFilterSection(); 
        
        Thread.sleep(5000);
        
        scrollVerticallFromTopToBottom(findCoursePage.findcourseVerticalScrollbar);
        
        scrollHorizontallyIntoView(findCoursePage.findcourseHorizontallScrollbar);
        
        scrollVerticallFromBottomToTop(findCoursePage.findcourseHorizontallScrollbar);

		// Assert method to check the excepected visibility status presence or the no courses message
    	Assert.assertTrue(findCoursePage.isExpectedVisibilityCourses(visibility));
    }
	@Test(priority=20,groups = {"regression"})
    public void VerifyStateDropdownFilterInAllFilterSection() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_220_VerifyStateDropdownFilterInAllFilterSection  ****");

        FindCoursePage findCoursePage = new FindCoursePage(driver);
        
        logger.info("User clicked on clear all Button");
  	    findCoursePage.clickOnClearAllButton();
        logger.info("User clicked on all filter button");
        findCoursePage.clickOnAllFilterButton();    
        Thread.sleep(2000);
        //Verify State dropdown filter text in all filter Section
        Assert.assertTrue(findCoursePage.isStateDropdownFilterDisplayed(),"Verify the state dropdown Filter is found in All filter section");
    }
	@Test(priority=21,groups = {"regression"})
    public void VerifySearchFunctionalityInStateDropdown() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_221_VerifyStateDropdownSearchFunctionality  ****");

        FindCoursePage findCoursePage = new FindCoursePage(driver);
        
        Thread.sleep(2000);
        logger.info("User click on state dropdown");
        findCoursePage.clickOnStateDropdown(); 
 
        logger.info("User entering state option in search input field using the displayed filtered data.");
       //select the search result option
  	    WebElement firstStateOption = findCoursePage.listOfSelectedStateCourses.get(0);
  	  
        String stateName = firstStateOption.getText();
		findCoursePage.stateSearchInputField(stateName); 
		Thread.sleep(5000);

		// Assert method to check the excepected state name is presence by using the search or the No search results found
    	Assert.assertTrue(findCoursePage.isSearchStateOptionIsPresentInDisplayed(stateName));
    }
	@Test(priority=22,groups = {"regression"})
    public void VerifyStateFilteredData() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_222_VerifyStateFilteredData  ****");

        FindCoursePage findCoursePage = new FindCoursePage(driver);
   
        logger.info("User entering state option in search input field using the displayed filtered data.");
        //select the search result option
	    WebElement firstStateOption = findCoursePage.listOfSelectedStateCourses.get(0);
	  
        String stateName = firstStateOption.getText();
		
        logger.info("User click on apply button");
        findCoursePage.clickOnApplyButtonInAllFilterSection(); 
   	   scrollVerticallFromTopToBottom(findCoursePage.findcourseVerticalScrollbar);
       
    	 scrollHorizontallyRightToLeft(findCoursePage.findcourseHorizontallScrollbar);
         scrollVerticallFromBottomToTop(findCoursePage.findcourseHorizontallScrollbar);
         Thread.sleep(5000);

		// Assert method to check the excepected states name presence or the no courses message
    	Assert.assertTrue(findCoursePage.isExpectedStateCourses(stateName));
    }
	@Test(priority=23,groups = {"regression"})
    public void VerifyCityDropdownFilterInAllFilterSection() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_223_VerifyCityDropdownFilterInAllFilterSection  ****");

        FindCoursePage findCoursePage = new FindCoursePage(driver);
        
        logger.info("User clicked on clear all Button");
  	    findCoursePage.clickOnClearAllButton();
  	    
       logger.info("User clicked on all filter button");
        findCoursePage.clickOnAllFilterButton();    
        Thread.sleep(2000);
        //Verify City dropdown filter text in all filter Section
        Assert.assertTrue(findCoursePage.isCityDropdownFilterDisplayed(),"Verify the city dropdown Filter is found in All filter section");
    }
	@Test(priority=24,groups = {"regression"})
    public void VerifySearchFunctionalityInCityDropdown() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_224_VerifySearchFunctionalityInCityDropdown  ****");

        FindCoursePage findCoursePage = new FindCoursePage(driver);
        
        Thread.sleep(2000);
        
        logger.info("User click on state dropdown");
        findCoursePage.clickOnCityDropdown(); 
 
        logger.info("User entering city option in search input field using the displayed filtered data.");
       //select the search result option
  	    WebElement firstCityOption = findCoursePage.listOfSelectedCityCourses.get(0);
  	  
        String cityName = firstCityOption.getText().trim();
		findCoursePage.citySearchInputField(cityName); 
		Thread.sleep(5000);

		// Assert method to check the excepected city name is presence by using the search or the No search results found
    	Assert.assertTrue(findCoursePage.isSearchCityOptionIsPresentInDropdownDisplayed(cityName));
    }
	@Test(priority=25,groups = {"regression"})
    public void VerifyCityFilteredData() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_225_VerifyCityFilteredData  ****");

        FindCoursePage findCoursePage = new FindCoursePage(driver);
   
        logger.info("User entering city option in search input field using the displayed filtered data.");
        //select the search result option
	    WebElement firstCityOption = findCoursePage.listOfSelectedCityCourses.get(0);
	  
        String cityName = firstCityOption.getText().trim();
//        findCoursePage.isSearchCityOptionIsPresentInDisplayed(cityName);
        logger.info("User click on apply button");
        findCoursePage.clickOnApplyButtonInAllFilterSection(); 

		// Assert method to check the excepected city name presence or the no courses message
    	Assert.assertTrue(findCoursePage.isExpectedCityCourses(cityName));
    }
	@Test(priority=26,groups = {"regression"})
    public void VerifyCenterDropdownFilterInAllFilterSection() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_226_VerifyCenterDropdownFilterInAllFilterSection  ****");

        FindCoursePage findCoursePage = new FindCoursePage(driver);
        
        logger.info("User clicked on clear all Button");
  	    findCoursePage.clickOnClearAllButton();
  	    
        logger.info("User clicked on all filter button");
        findCoursePage.clickOnAllFilterButton();    
        Thread.sleep(2000);
        //Verify center dropdown filter text in all filter Section
        Assert.assertTrue(findCoursePage.isCenterDropdownFilterDisplayed(),"Verify the center dropdown Filter is found in All filter section");
    }
	@Test(priority=27,groups = {"regression"})
    public void VerifySearchFunctionalityInCenterDropdown() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_227_VerifySearchFunctionalityInCenterDropdown  ****");

        FindCoursePage findCoursePage = new FindCoursePage(driver);
        
        Thread.sleep(2000);
        
        logger.info("User click on center dropdown");
        findCoursePage.clickOnCenterDropdown(); 
 
        logger.info("User entering center option in search input field using the displayed filtered data.");
       //select the search result option
  	    WebElement firstCenterOption = findCoursePage.listOfSelectedCenterCourses.get(0);
  	  
        String centerName = firstCenterOption.getText().trim();
		findCoursePage.centerSearchInputField(centerName); 
		Thread.sleep(5000);

		// Assert method to check the excepected center name is presence by using the search or the No search results found
    	Assert.assertTrue(findCoursePage.isSearchCenterOptionIsPresentInDropdownDisplayed(centerName));
    }
	@Test(priority=28,groups = {"regression"})
    public void VerifyCenterFilteredData() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_228_VerifyCenterFilteredData  ****");

        FindCoursePage findCoursePage = new FindCoursePage(driver);
   
        logger.info("User entering center option in search input field using the displayed filtered data.");
        //select the search result option
	    WebElement firstCenterOption = findCoursePage.listOfSelectedCenterCourses.get(0);
	  
        String centerName = firstCenterOption.getText().trim();
        logger.info("User click on apply button");
        findCoursePage.clickOnApplyButtonInAllFilterSection(); 
        Thread.sleep(5000);

		// Assert method to check the excepected center name presence or the no courses message
    	Assert.assertTrue(findCoursePage.isExpectedCenterCourses(centerName));
    }
	@Test(priority=29,groups = {"regression"})
    public void VerifyTeacherDropdownFilterInAllFilterSection() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_229_VerifyTeacherDropdownFilterInAllFilterSection  ****");

        FindCoursePage findCoursePage = new FindCoursePage(driver);
        
        logger.info("User clicked on clear all Button");
  	    findCoursePage.clickOnClearAllButton();
  	    
        logger.info("User clicked on all filter button");
        findCoursePage.clickOnAllFilterButton();    
        Thread.sleep(2000);
        //Verify teacher dropdown filter text in all filter Section
        Assert.assertTrue(findCoursePage.isTeacherDropdownFilterDisplayed(),"Verify the teacher dropdown Filter is found in All filter section");
    }
	@Test(priority=30,groups = {"regression"})
    public void VerifySearchFunctionalityInTeacherDropdown() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_230_VerifySearchFunctionalityInTeacherDropdown  ****");

        FindCoursePage findCoursePage = new FindCoursePage(driver);
        
        Thread.sleep(2000);
        
        logger.info("User click on center dropdown");
        findCoursePage.clickOnTeacherDropdown(); 
 
        logger.info("User entering center option in search input field using the displayed filtered data.");
       //select the search result option
  	    WebElement firstTeacherOption = findCoursePage.listOfSelectedTeacherCourses.get(0);
  	  
        String teacherName = firstTeacherOption.getText().trim();
		findCoursePage.centerSearchInputField(teacherName); 
		Thread.sleep(5000);

		// Assert method to check the excepected teacher name is presence by using the search or the No search results found
    	Assert.assertTrue(findCoursePage.isSearchTeacherOptionIsPresentInDropdownDisplayed(teacherName));
    }
	@Test(priority=31,groups = {"regression"})
    public void VerifyTeacherFilteredData() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_231_VerifyTeacherFilteredData  ****");

        FindCoursePage findCoursePage = new FindCoursePage(driver);
   
        logger.info("User entering teacher option in search input field using the displayed filtered data.");
        //select the search result option
	    WebElement firstTeacherOption = findCoursePage.listOfSelectedTeacherCourses.get(0);
	  
        String teacherName = firstTeacherOption.getText().trim();
        logger.info("User click on apply button");
        findCoursePage.clickOnApplyButtonInAllFilterSection(); 
        Thread.sleep(5000);

		// Assert method to check the excepected teacher name presence or the no courses message
    	Assert.assertTrue(findCoursePage.isExpectedTeacherCourses(teacherName));
    }
	@Test(priority=32,groups = {"regression"})
    public void VerifyPgmOrganizerDropdownFilterInAllFilterSection() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_232_VerifyPgmOrganizerDropdownFilterInAllFilterSection  ****");

        FindCoursePage findCoursePage = new FindCoursePage(driver);
        
        logger.info("User clicked on clear all Button");
  	    findCoursePage.clickOnClearAllButton();
  	    
	   scrollVerticallFromTopToBottom(findCoursePage.findcourseVerticalScrollbar);
	   scrollHorizontallyIntoView(findCoursePage.findcourseHorizontallScrollbar);
      scrollVerticallFromBottomToTop(findCoursePage.findcourseHorizontallScrollbar);
      
        logger.info("User clicked on all filter button");
        findCoursePage.clickOnAllFilterButton();    
        Thread.sleep(2000);
        //Verify Program Organizer dropdown filter text in all filter Section
        Assert.assertTrue(findCoursePage.isPgmOrganizerDropdownFilterDisplayed(),"Verify the teacher dropdown Filter is found in All filter section");
    }
	@Test(priority=33,groups = {"regression"})
    public void VerifySearchFunctionalityInPgmOrganizerDropdown() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_233_VerifySearchFunctionalityInPgmOrganizerDropdown  ****");

        FindCoursePage findCoursePage = new FindCoursePage(driver);
        
        Thread.sleep(2000);
        
        logger.info("User click on center dropdown");
        findCoursePage.clickOnPgmOrganizerDropdown(); 
 
        logger.info("User entering center option in search input field using the displayed filtered data.");
       //select the search result option
  	    WebElement firstPgmOrganizerOption = findCoursePage.listOfSelectedPgmOrganizerCourses.get(1);

  	    String pgmOrganizerName = firstPgmOrganizerOption.getText().trim().split(",")[0];
		findCoursePage.PgmOrganizerSearchInputField(pgmOrganizerName); 
		Thread.sleep(5000);

		// Assert method to check the excepected pgm organizer name is presence by using the search or the No search results found
    	Assert.assertTrue(findCoursePage.isSearchPgmOrganizerOptionIsPresentInDropdownDisplayed(pgmOrganizerName));
    }
	@Test(priority=34,groups = {"regression"})
    public void VerifyPgmOrganizerFilteredData() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_234_VerifyPgmOrganizerFilteredData  ****");

        FindCoursePage findCoursePage = new FindCoursePage(driver);
   
        logger.info("User entering teacher option in search input field using the displayed filtered data.");
        //select the search result option
	    WebElement firstPgmOrganizerOption = findCoursePage.listOfSelectedPgmOrganizerCourses.get(1);
	  
	    String pgmOrganizerName = firstPgmOrganizerOption.getText().trim().split(",")[0];
        logger.info("User click on apply button");
        findCoursePage.clickOnApplyButtonInAllFilterSection(); 
        Thread.sleep(5000);

		// Assert method to check the excepected program organizer name presence or the no courses message
    	Assert.assertTrue(findCoursePage.isExpectedPgmOrganizerCourses(pgmOrganizerName));
    }
	@Test(priority=35,groups = {"regression"})
    public void VerifyResidentialCourseFilterInAllFilterSection() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_235_VerifyResidentialCourseFilterInAllFilterSection  ****");

        FindCoursePage findCoursePage = new FindCoursePage(driver);
        
        logger.info("User clicked on clear all Button");
  	    findCoursePage.clickOnClearAllButton();
        logger.info("User clicked on all filter button");
        findCoursePage.clickOnAllFilterButton();    
        Thread.sleep(2000);
        //Verify Residential Course filter text in all filter Section
        Assert.assertTrue(findCoursePage.isResidentialCourseFilterDisplayed(),"Verify the Residential Course Filter is found in All filter section");
    }
	@Test(priority=36,groups = {"regression"})
    public void VerifyClickOnFirstCourseAfterApplyTheNonResidentialFilter() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_236_VerifyClickOnFirstCourseAfterApplyTheNonResidentialFilter  ****");

        FindCoursePage findCoursePage = new FindCoursePage(driver);
        
        logger.info("User clicked on residential course no radio button in all filter section.");
        findCoursePage.clickOnResidentialCourseNoRadioButton();    
        logger.info("User click on apply button");
        findCoursePage.clickOnApplyButtonInAllFilterSection(); 
        Thread.sleep(3000);
        WebElement courseId = findCoursePage.listOfCourseIdsOption.get(0);
        String Id=courseId.getText();
        //Verify Residential Course filter text in all filter Section
        Assert.assertTrue(findCoursePage.clickOnFirstCourseAfterApplyTheNonResidentialFilter(Id),"Verify the Residential Course Filter is found in All filter section");
    }
	@Test(priority=37,groups = {"regression"})
    public void VerifyAccommodationText() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_237_VerifyAccommodationText  ****");

        FindCoursePage findCoursePage = new FindCoursePage(driver);
        Thread.sleep(2000);
        //Verify Accommodation text in course details page
        Assert.assertTrue(findCoursePage.AccommodationTextIsDisplayed(),"Verify Accommodation text in course details page");
    }
	@Test(priority=38,groups = {"regression"})
    public void verifyNonResidentialCoursees() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_238_VerifyClickOnFirstCourseAfterApplyTheNonResidentialFilter  ****");

        FindCoursePage findCoursePage = new FindCoursePage(driver); 
        Thread.sleep(4000);
//        WebElement courseId = findCoursePage.listOfCourseIdsOption.get(0);

		String accommodation = findCoursePage.verifyNonResidentialCourse.getText();
//		scrollVerticallFromTopToBottom(findCoursePage.findcourseVerticalScrollbar);
		Actions action = new Actions(driver);
		action.sendKeys(Keys.PAGE_DOWN).perform();
        //Verify Residential Course dropdown filter text in all filter Section
        Assert.assertTrue(findCoursePage.verifyNonResidentialCoursees(accommodation),"Verify the Residential Course Filter is found in All filter section");
    }
}