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

public class BX_FC_TC_214 extends BaseClass {
	@Test(groups = {"sanity", "regression", "master"})
    public void VerifyCourseAccountingDataIsFiltered() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_214_VerifyCourseAccountingDataIsFiltered  ****");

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
        wait.until(ExpectedConditions.visibilityOf(homePage.homeHeading));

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
}
