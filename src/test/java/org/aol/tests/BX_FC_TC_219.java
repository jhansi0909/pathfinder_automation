package org.aol.tests;

import java.time.Duration;
import org.aol.pages.FindCoursePage;
import org.aol.pages.HomePage;
import org.aol.pages.LoginPage;
import org.aol.testbase.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BX_FC_TC_219 extends BaseClass {
	@Test(groups = {"sanity", "regression", "master"})
    public void VerifyStateFilteredData() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_219_VerifyStateFilteredData  ****");

        // Login
        logger.info("User is on login page");
        LoginPage loginPage = new LoginPage(driver);

        logger.info("User entering email.");
        loginPage.enterEmail(properties.getProperty("teacherEmail"));

        logger.info("User entering password.");
        loginPage.enterPassword(properties.getProperty("teacherPass"));

        logger.info("User clicked on login Button.");
        loginPage.clickOnLoginBtn();

        // Navigate to Find Course Page
        logger.info("User is on Home.");
        HomePage homePage = new HomePage(driver);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//        wait.until(ExpectedConditions.visibilityOf(homePage.homeHeading));

        logger.info("User clicked on Course Link.");
        wait.until(ExpectedConditions.visibilityOf(homePage.courseLink));
        homePage.clickOnCourseLink();    

        logger.info("User clicked on Find Course Link.");
        homePage.clickOnFindCourseLink();
        
        Thread.sleep(5000);

        FindCoursePage findCoursePage = new FindCoursePage(driver);
        
        logger.info("User clicked on Course Link.");
        findCoursePage.clickOnAllFilterButton();  
        
        Thread.sleep(2000);
        logger.info("User click on state dropdown");
        findCoursePage.clickOnStateDropdown(); 
 
        logger.info("User entering state option in search input field using the displayed filtered data.");
        //select the search result option
	    WebElement firstStateOption = findCoursePage.listOfSelectedStateCourses.get(0);
	  
        String stateName = firstStateOption.getText();

		findCoursePage.stateSearchInputField(stateName); 
		Thread.sleep(5000);
		
        logger.info("User click on apply button");
        findCoursePage.clickOnApplyButtonInAllFilterSection(); 

		// Assert method to check the excepected states name presence or the no courses message
    	Assert.assertTrue(findCoursePage.isExpectedStateCourses(stateName));
    }
}
