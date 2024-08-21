package org.aol.tests;

import java.time.Duration;

import org.aol.pages.BasicDetailsPage;
import org.aol.pages.CourseDetailsPage;
import org.aol.pages.HomePage;
import org.aol.pages.LoginPage;
import org.aol.pages.TimeAndVenuePage;
import org.aol.testbase.BaseClass;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BX_NC_TC_016 extends BaseClass
{
	@Test(groups = {"sanity", "regression", "master"})
	public void verifySelectedExistingVenueIsDiplayedOnTimesAndVenuePage() throws InterruptedException 
	{
		logger.info("**** Starting BX_NC_TC_016_Existing_Venue_Selection_Test****");

		logger.info("User is on login page");
		LoginPage loginPage = new LoginPage(driver);

		logger.info("User entering email.");
		loginPage.enterEmail(properties.getProperty("teacherEmail"));

		logger.info("User entering password.");
		loginPage.enterPassword(properties.getProperty("teacherPass"));

		logger.info("User clicked on login Button.");
		loginPage.clickOnLoginBtn();

		logger.info("User is on Home.");
		HomePage homePage = new HomePage(driver);

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(homePage.homeHeading));

		logger.info("User clicked on Course Link.");
		wait.until(ExpectedConditions.visibilityOf(homePage.courseLink));
		homePage.clickOnCourseLink();

		logger.info("User clicked on New Course Link.");
		homePage.clickOnNewCourseLink();

		logger.info("User is on Basic Details Page.");
		BasicDetailsPage basicDetailsPage = new BasicDetailsPage(driver);
		wait.until(ExpectedConditions.visibilityOf(basicDetailsPage.basicDetailsHeading));

		logger.info("User Clicks on Teaching This Course ");
		basicDetailsPage.clickOnTeachingThisCourseRadioBtn();

		Thread.sleep(1000);
		logger.info("User Selecting the orgnization");
		basicDetailsPage.clickOnSelectOrgnizationBtn();
		basicDetailsPage.clickOnAOLFoundationCanada();

		logger.info("User Clicks on Next Button");
		basicDetailsPage.clickOnNextBtn();

		logger.info("User is On Course Details Page");
		CourseDetailsPage courseDetailsPage = new CourseDetailsPage(driver);

		Thread.sleep(1000);
		logger.info("User Select Course Type");
		courseDetailsPage.clickOnCourseTypeDropdownBtn();
		courseDetailsPage.clickOnSahajSamadhiMeditation();

		logger.info("User Should Click on Add Assitant Teacher Button");
		courseDetailsPage.clickOnAddAssistantTeacherBtn();
		
		logger.info("User Select Assistant Teacher");
		courseDetailsPage.enterAssistantTeacherName("A");
		courseDetailsPage.selectAssistantTeacher("Venkat IE");
		courseDetailsPage.clickOnEmptySpaceForEscape();
		
		logger.info("User Should Enter Max Capcity");
		courseDetailsPage.enterTheMaxCapcity("100");
		
		logger.info("User Should Click On Private Radion Button");
		courseDetailsPage.clickOnPrivateRadioBtn();
		
		logger.info("User Should Click On Public Radion Button");
		courseDetailsPage.clickOnPublicRadioBtn();
		
		logger.info("User Should Click On Next Button");
		courseDetailsPage.clickOnNextBtn();

		logger.info("User Should Click on View All Button");
		TimeAndVenuePage timeAndVenuePage = new TimeAndVenuePage(driver);
		timeAndVenuePage.clickOnViewAllButton();
		
		logger.info("User Should Click on Sumeru Mandap CheckBox");
		timeAndVenuePage.clickOnSumeruMandapCheckbox();
		
		logger.info("User Should Click on Existing Venue Save Button");
		timeAndVenuePage.clickOnExistingVenueSaveButton();
		
		logger.info("Verification of selection of existing venue.");
		Assert.assertTrue(timeAndVenuePage.isExstingVenueSelected());
	}
}
