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

public class BX_FC_TC_215 extends BaseClass {
	@Test(groups = {"sanity", "regression", "master"})
    public void VerifyCourseVisibilityFilterInAllFilterSection() throws InterruptedException {
        logger.info("**** Starting BX_FC_TC_215_VerifyCourseVisibilityFilterInAllFilterSection  ****");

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

        FindCoursePage findCoursePage = new FindCoursePage(driver);

        logger.info("User clicked on Course Link.");
        findCoursePage.clickOnAllFilterButton();    
        Thread.sleep(2000);
        //Verify Course Visibility filter text in all filter Section
        Assert.assertTrue(findCoursePage.isCourseVisibilityFilterDisplayed(),"Verify the Course Visibility Filter is found in All filter section");
    }
}
