package org.aol.tests;

import java.io.IOException;
import java.time.Duration;

import org.aol.pages.CourseDetailsPage_2;
import org.aol.pages.FindCoursePage;
import org.aol.pages.HomePage;
import org.aol.pages.LoginPage;
import org.aol.pages.ReviewDetailsPage;
import org.aol.testbase.BaseClass;
import org.aol.utilities.ReadDataFromExcel;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BX_NC_TC_008 extends BaseClass
{
	@Test(dependsOnMethods = {"verifyCreationOfNewCourse"}, groups = {"sanity", "regression"})
	public void verifySuperAdminEditGeoRestriction() throws InterruptedException, IOException 
	{
		logger.info("**** Starting BX_NC_TC_008_Edit_Geo_Restriction_Test****");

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
		
		logger.info("User should enter course id in search by course id field.");
		String sheetName = "Course-Data";
		ReadDataFromExcel readDataFromExcel = new ReadDataFromExcel();
		String course_ID = readDataFromExcel.getData(sheetName, 1, 1);
		findCoursePage.enterCourseID(course_ID);
		
		logger.info("User should click Apply button.");
		findCoursePage.clickOnApplyButton();
		
		Thread.sleep(2000);
		logger.info("User should click on Course ID Link.");
		wait.until(ExpectedConditions.visibilityOf(findCoursePage.courseIDLink));
		findCoursePage.clickOnFilteredCourseIDLink();
		
		logger.info("Verification of Course Details Page 2 is Displayed.");
		CourseDetailsPage_2 courseDetailsPage_2 = new CourseDetailsPage_2(driver);
		wait.until(ExpectedConditions.visibilityOf(courseDetailsPage_2.courseDetailsHeading));
		Assert.assertTrue(courseDetailsPage_2.isCourseDetailsPage_2Displayed());
		
		logger.info("User should click on Action Button");
		courseDetailsPage_2.clickOnActionButton();
		
		logger.info("User should select Edit Course Option.");
		courseDetailsPage_2.selectAction("Edit Course");
		
		Thread.sleep(3000);
		logger.info("User should be on Review Details page.");
		ReviewDetailsPage reviewDetailsPage = new ReviewDetailsPage(driver);
		
		logger.info("User should click on course details edit box.");
		reviewDetailsPage.selectRequiredEditBox(1);
		
		Thread.sleep(3000);
		logger.info("User should click on Geo Restriction No Button.");
		reviewDetailsPage.clickOnGeoRestrictionNoButton();
		
		logger.info("User should click on Save Button.");
		reviewDetailsPage.clickOSaveButton();
		
		logger.info("User should scroll down to continue button.");
		scrollIntoView(reviewDetailsPage.continueButton);
		
		Thread.sleep(3000);
		logger.info("User should click on Continue Button.");
		reviewDetailsPage.clickOnContinueButton();
		
		Thread.sleep(3000);
		Assert.assertTrue(reviewDetailsPage.isSuccessfulyUpadatedMsgDiplayed());
		
	}
}
