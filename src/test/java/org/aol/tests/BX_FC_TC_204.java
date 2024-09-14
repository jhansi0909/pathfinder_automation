package org.aol.tests;

import java.time.Duration;
import org.aol.pages.FindCoursePage;
import org.aol.pages.HomePage;
import org.aol.pages.LoginPage;
import org.aol.testbase.BaseClass;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BX_FC_TC_204 extends BaseClass {
	@Test(groups = {"sanity", "regression", "master"})
    public void verifySearchCourseIdFilterFunctionality() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_204_verifySearchCourseIdFilterFunctionality  ****");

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
        
        Thread.sleep(3000); // Wait for the Find Course Page to load
        FindCoursePage findCoursePage = new FindCoursePage(driver);
        // Enter Course ID using the method from FindCoursePage
        logger.info("User entering course ID in search input field using the displayed filtered data.");
        String courseId = findCoursePage.takeFirstCourseId.getText();
		findCoursePage.searchInputField(courseId);  // This uses the text from `seacrhFilteredData` element

        logger.info("User clicked on Apply Button");
        findCoursePage.clickOnApplyButton();

        Thread.sleep(1000); // Adjust the wait time as necessary
        // Assert method to check the course ID presence or the no courses message
        Assert.assertTrue(findCoursePage.isCourseIdPresent(courseId));
   
    }
}
