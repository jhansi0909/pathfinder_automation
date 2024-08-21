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
	@Test(groups = {"sanity", "regression", "master"})
	public void verifyFeesPageDisplayedForNewVenue() throws InterruptedException 
	{
		logger.info("****Starting BX_NC_TC_019_Fees_Page_Displayed_Test****");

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

		logger.info("User Should Click on add New Venue Button");
		TimeAndVenuePage timeAndVenuePage = new TimeAndVenuePage(driver);
		timeAndVenuePage.clickOnAddNewVenueButton();
		
		logger.info("User Should enter the Venue Name");
		timeAndVenuePage.enterVenueName("Motel 6");
		
		logger.info("User Should enter the Street Address");
		timeAndVenuePage.enterStreetAddress("1905 Main Street");
		
		logger.info("User Should enter the Postal Code");
		timeAndVenuePage.enterPostalCode("V1C 1B2");
		
		logger.info("User Should click on select state button");
		timeAndVenuePage.clickOnSelectStateButton();
		
		logger.info("User Should select the state");
		timeAndVenuePage.selectState("British Columbia");
		
		logger.info("User Should click on select city button");
		timeAndVenuePage.clickOnSelectCityButton();
		
		Thread.sleep(1000);
		logger.info("User Should select the city");
		timeAndVenuePage.selectCity("Cranbrook");
		
		
		logger.info("User Should click on select center button");
		timeAndVenuePage.clickOnSelectLocalCenterButton();
		
		Thread.sleep(1000);
		logger.info("User Should select the center");
		timeAndVenuePage.selectCenter("Burnaby");
		
		logger.info("User Should Click on New Venue Save Button");
		timeAndVenuePage.clickOnNewVenueSaveButton();
		
		logger.info("User Should Select Date");
		timeAndVenuePage.clickOnSelectDateButton();
		timeAndVenuePage.clickOnNextMonthButton();
		timeAndVenuePage.selectDate("15");
		timeAndVenuePage.clickOnDateSaveButton();
		
		logger.info("User Should enter Start Time.");
		timeAndVenuePage.clickOnStartTimeInspectorButton();
		timeAndVenuePage.enterStartHour("09");
		timeAndVenuePage.enterStartMinutes("30");
		timeAndVenuePage.selectAMOrPM("AM");
		
		logger.info("User Should enter End Time.");
		timeAndVenuePage.clickOnEndTimeInspectorButton();
		timeAndVenuePage.enterEndHour("06");
		timeAndVenuePage.enterEndMinutes("30");
		timeAndVenuePage.selectAMOrPM("PM");
		
		logger.info("User Should Click on Next Button");
		timeAndVenuePage.clickOnNextBtn();
		FeesPage feesPage = new FeesPage(driver);
		
		wait.until(ExpectedConditions.visibilityOf(feesPage.feesTitle));
		logger.info("Verification of Fees Page Dispalyed.");
		Assert.assertTrue(feesPage.isFeesPageDisplayed());
	}
}
