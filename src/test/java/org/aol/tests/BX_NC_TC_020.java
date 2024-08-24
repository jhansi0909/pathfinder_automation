package org.aol.tests;

import java.time.Duration;

import org.aol.pages.BasicDetailsPage;
import org.aol.pages.CourseDetailsPage;
import org.aol.pages.FeesPage;
import org.aol.pages.HomePage;
import org.aol.pages.LoginPage;
import org.aol.pages.TimeAndVenuePage;
import org.aol.testbase.BaseClass;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BX_NC_TC_020 extends BaseClass
{
	@Test(groups = {"sanity", "regression"})
	public void verifyFeesPageDisplayedForNewVenue() throws InterruptedException 
	{
		logger.info("****Starting BX_NC_TC_020_Fees_Page_Displayed_Test****");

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
		wait.until(ExpectedConditions.visibilityOf(homePage.homeHeading));

		logger.info("User should click on courses link.");
		wait.until(ExpectedConditions.visibilityOf(homePage.courseLink));
		homePage.clickOnCourseLink();

		logger.info("User should click on new course link.");
		homePage.clickOnNewCourseLink();
		
		logger.info("User should be on Basic Details Page.");
		BasicDetailsPage basicDetailsPage = new BasicDetailsPage(driver);
		wait.until(ExpectedConditions.visibilityOf(basicDetailsPage.basicDetailsHeading));
		
		logger.info("User should click on teaching this course radio button.");
		basicDetailsPage.clickOnTeachingThisCourseRadioBtn();
		
		logger.info("User should select the organization.");
		basicDetailsPage.clickOnSelectOrgnizationBtn();
		basicDetailsPage.clickOnAOLFoundationCanada();
		
		logger.info("User should scroll down to next button.");
		scrollIntoView(basicDetailsPage.nextBtn);
		
		logger.info("User should click on the next button.");
		basicDetailsPage.clickOnNextBtn();

		logger.info("User should be on Course Details Page.");
		CourseDetailsPage courseDetailsPage = new CourseDetailsPage(driver);
		
		logger.info("User should select course type.");
		courseDetailsPage.clickOnCourseTypeDropdownBtn();
		courseDetailsPage.clickOnSahajSamadhiMeditation();

		logger.info("User should click on add assitant teacher button.");
		courseDetailsPage.clickOnAddAssistantTeacherBtn();
		
		logger.info("User should select Assistant Teacher");
		courseDetailsPage.enterAssistantTeacherName("A");
		courseDetailsPage.selectAssistantTeacher("Venkat IE");
		courseDetailsPage.clickOnEmptySpaceForEscape();
		
		logger.info("User should enter max Capcity.");
		courseDetailsPage.enterTheMaxCapcity(randomNumber(2));
		
		logger.info("User should click on Private radio button.");
		courseDetailsPage.clickOnPrivateRadioBtn();
		
		logger.info("User should click on Public radion button.");
		courseDetailsPage.clickOnPublicRadioBtn();
		
		logger.info("User should click on Next button.");
		courseDetailsPage.clickOnNextBtn();

		logger.info("User should click on add New Venue button.");
		TimeAndVenuePage timeAndVenuePage = new TimeAndVenuePage(driver);
		timeAndVenuePage.clickOnAddNewVenueButton();
		
		logger.info("User should enter the Venue Name.");
		timeAndVenuePage.enterVenueName(randomString());
		
		logger.info("User should enter the Street Address.");
		timeAndVenuePage.enterStreetAddress(randomString());
		
		logger.info("User should enter the Postal Code.");
		timeAndVenuePage.enterPostalCode(randomNumber(6));
		
		logger.info("User should click on select state button.");
		timeAndVenuePage.clickOnSelectStateButton();
		
		logger.info("User should select the state.");
		timeAndVenuePage.selectState("British Columbia");
		
		logger.info("User should click on select city button.");
		timeAndVenuePage.clickOnSelectCityButton();
		
		Thread.sleep(1000);
		logger.info("User should select the city");
		timeAndVenuePage.selectCity("Cranbrook");
		
		
		logger.info("User should click on select center button.");
		timeAndVenuePage.clickOnSelectLocalCenterButton();
		
		Thread.sleep(1000);
		logger.info("User should select the center");
		timeAndVenuePage.selectCenter("Burnaby");
		
		logger.info("User should click on New Venue Save button.");
		Thread.sleep(1000);
		timeAndVenuePage.clickOnNewVenueSaveButton();
		
		logger.info("User should select Date.");
		timeAndVenuePage.clickOnSelectDateButton();
		timeAndVenuePage.selectMonthAndYear(randomNumber());
		timeAndVenuePage.selectDate(randomDate());
		timeAndVenuePage.clickOnDateSaveButton();
		
		logger.info("User should enter Start Time.");
		timeAndVenuePage.clickOnStartTimeInspectorButton();
		timeAndVenuePage.enterStartHour(randomHour());
		timeAndVenuePage.enterStartMinutes(randomMinute());
		timeAndVenuePage.selectAMOrPM("AM");
		
		logger.info("User should enter End Time.");
		timeAndVenuePage.clickOnEndTimeInspectorButton();
		timeAndVenuePage.enterEndHour(randomHour());
		timeAndVenuePage.enterEndMinutes(randomMinute());
		timeAndVenuePage.selectAMOrPM("PM");
		
		logger.info("User should click on next button.");
		timeAndVenuePage.clickOnNextBtn();
		
		logger.info("User should be on fees page.");
		FeesPage feesPage = new FeesPage(driver);
		wait.until(ExpectedConditions.visibilityOf(feesPage.feesTitle));
		
		logger.info("Verification of Fees Page Dispalyed.");
		Assert.assertTrue(feesPage.isFeesPageDisplayed());
	}
}
