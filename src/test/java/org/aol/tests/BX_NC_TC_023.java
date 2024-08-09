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
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BX_NC_TC_023 extends BaseClass
{
	@Test(groups = {"sanity", "regression", "master"})
	public void verifyThereIsNoPriceSetForCurrentSettings() throws InterruptedException 
	{
		logger.info("**** Starting BX_NC_TC_023_No_Price_Set_For_Current_Settings_Test****");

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

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(0));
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

		Thread.sleep(2000);
		logger.info("User Should Select the Organization.");
		Select selectOrgnization = new Select(basicDetailsPage.selectOrgnizationDropDown);
		selectOrgnization.selectByVisibleText("Art of Living Foundation Canada");

		logger.info("User Clicks on Next Button");
		basicDetailsPage.clickOnNextBtn();

		logger.info("User is On Course Details Page");
		CourseDetailsPage courseDetailsPage = new CourseDetailsPage(driver);

		Thread.sleep(2000);
		logger.info("User Should Select Course Type");
		Select selectCourseType = new Select(courseDetailsPage.selectCourseTypeDropDown);
		selectCourseType.selectByVisibleText("Advanced Art of Meditation");

		Thread.sleep(2000);
		logger.info("User Select Course Name");
		Select selectCourseName = new Select(courseDetailsPage.selectCourseNameDropDown);
		selectCourseName.selectByVisibleText("Art of meditation");
		
		logger.info("User Should Click on Add Assitant Teacher Button");
		courseDetailsPage.clickOnAddAssistantTeacherBtn();
		
		logger.info("User Select Assistant Teacher");
		courseDetailsPage.selectAssistantTeacher("Kalyan teacher");

		logger.info("User click Add Taught Language Button");
		courseDetailsPage.clickOnAddTaughtLanguageBtn();

		logger.info("User Should Select Taught Language");
		courseDetailsPage.selectTaughtLanguage("English");

		logger.info("User click Add Translation Language Button");
		courseDetailsPage.clickOnAddTranslationLanguageBtn();

		logger.info("User Should Select Translation Language");
		courseDetailsPage.selectTaughtLanguage("French");

		logger.info("User Should Enter Max Capcity");
		courseDetailsPage.enterTheMaxCapcity("100");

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
		
		logger.info("User Should select the city");
		timeAndVenuePage.selectCity("Cranbrook");
		
		logger.info("User Should click on select center button");
		timeAndVenuePage.clickOnSelectLocalCenterButton();
		
		logger.info("User Should select the center");
		timeAndVenuePage.selectCenter("Burnaby");
		
		logger.info("User Should Click on New Venue Save Button");
		timeAndVenuePage.clickOnNewVenueSaveButton();
		
		logger.info("User Should Click Time Zone and Select 12 hour Format");
		timeAndVenuePage.clickOnSelectTimeZoneButton();
		timeAndVenuePage.selectTimeZone("12 Hour Format");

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
		
		timeAndVenuePage.clickOnNextBtn();
		
		FeesPage feesPage = new FeesPage(driver);
		
		Thread.sleep(2000);
		
		logger.info("Verification No Price Set Msg Dispalyed.");
		Assert.assertTrue(feesPage.isNoPriceSetMsgDisplayed());
	}
}
