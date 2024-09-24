package org.aol.tests;

import java.io.IOException;
import java.time.Duration;

import org.aol.pages.CourseDetailsPage_2;
import org.aol.pages.FindCoursePage;
import org.aol.pages.HomePage;
import org.aol.pages.LoginPage;
import org.aol.testbase.BaseClass;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class TC_016_CAF_NS extends BaseClass
{
	@Test(groups = {"sanity", "regression"})
	public void verifySuperAdminSubmitCAF() throws InterruptedException, IOException 
	{
		logger.info("**** Starting BX_NC_TC_012_CAF_Submission_Test****");

		logger.info("User should be on login page.");
		LoginPage loginPage = new LoginPage(driver);

		logger.info("User should enter email id in email field.");
		loginPage.enterEmail(properties.getProperty("commonEmail"));

		logger.info("User should enter password in password field.");
		loginPage.enterPassword(properties.getProperty("commonPass"));

		logger.info("User should click on login button.");
		loginPage.clickOnLoginBtn();

		logger.info("User should be on Home Page.");
		HomePage homePage = new HomePage(driver);
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(homePage.courseLink));
		
		logger.info("User should click on profile button.");
		homePage.clickOnProfileButton();
		
		logger.info("User should click on select role Button.");
		homePage.clickOnSelectRoleButton();
		
		logger.info("User should select role as Super Admin.");
		homePage.selectRole("Super Admin");
		
		Thread.sleep(1000);
		logger.info("User should click on My profile button.");
		homePage.clickOnMyProfileButton();
		
		Thread.sleep(1000);
		logger.info("User should click on courses link.");
		wait.until(ExpectedConditions.visibilityOf(homePage.courseLink));
		homePage.clickOnCourseLink();

		logger.info("User should click on find course link.");
		homePage.clickOnFindCourseLink();
		
		logger.info("User should be on Basic Details Page.");
		FindCoursePage findCoursePage = new FindCoursePage(driver);
		
		logger.info("User should click on all filter button.");
		findCoursePage.clickOnAllFilterButton();
		
		Thread.sleep(1000);
		logger.info("User should click on completed courses status button.");
		findCoursePage.clickOnCourseStatusButton("Completed");
		
		logger.info("User should click on not submitted courses accounting status button.");
		findCoursePage.clickOnCourseAccountingStatusButton("Not submitted");
		
		Thread.sleep(1000);
		logger.info("User should click on apply button.");
		findCoursePage.clickOnApplyButtonInAllFilterSection();
		
		Thread.sleep(5000);
		logger.info("User should enter course id in search by course id field.");
		findCoursePage.clickOnCourseID();
		
		Thread.sleep(5000);
		logger.info("User should be on course details page.");
		CourseDetailsPage_2 courseDetailsPage_2 = new CourseDetailsPage_2(driver);
		courseDetailsPage_2.clickOnCourseAccountingFormButton();
		
		Thread.sleep(5000);
		
	}
}
