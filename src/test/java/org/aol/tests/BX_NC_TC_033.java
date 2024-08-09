package org.aol.tests;

import java.time.Duration;

import org.aol.pages.AccommodationPage;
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

public class BX_NC_TC_033 extends BaseClass
{
	@Test(groups = {"sanity", "regression", "master"})
	public void verifyAccomodationIsNotAllowedForNonResidentialCourse() throws InterruptedException 
	{
		logger.info("**** Starting BX_NC_TC_033_Non_Residential_Course_Test****");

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

		Thread.sleep(2000);
		logger.info("User Should Select the Organization.");
		Select selectOrgnization = new Select(basicDetailsPage.selectOrgnizationDropDown);
		selectOrgnization.selectByVisibleText("Art of Living Foundation Canada");

		logger.info("User Clicks on Next Button");
		basicDetailsPage.clickOnNextBtn();

		logger.info("User is On Course Details Page");
		CourseDetailsPage courseDetailsPage = new CourseDetailsPage(driver);

		logger.info("User Should Select Course Type");
		Thread.sleep(2000);
		Select selectCourseType = new Select(courseDetailsPage.selectCourseTypeDropDown);
		selectCourseType.selectByVisibleText("Advanced Art of Meditation");
		selectCourseType.selectByVisibleText("Online Happiness Program");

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
		
		logger.info("User Should Enter Online URL");
		TimeAndVenuePage timeAndVenuePage = new TimeAndVenuePage(driver);
		timeAndVenuePage.enterOnlineURL("https://www.google.com/");
		
		logger.info("User Should click on select state button");
		timeAndVenuePage.clickOnSelectStateButtonOnlinePgm();
		
		Thread.sleep(1000);
		logger.info("User Should select the state");
		timeAndVenuePage.selectState("Alberta");
		
		logger.info("User Should click on select city button");
		timeAndVenuePage.clickOnSelectCityButtonOnlinePgm();
		
		Thread.sleep(1000);
		logger.info("User Should select the city");
		timeAndVenuePage.selectCity("Camrose");
		
		Thread.sleep(1000);
		logger.info("User Should click on select center button");
		timeAndVenuePage.clickOnSelectLocalCenterButtonOnlinePgm();
		
		logger.info("User Should select the center");
		timeAndVenuePage.selectCenter("Calgary");
		
		logger.info("User Should Click Time Zone and Select 24 hour Format");
		timeAndVenuePage.clickOnSelectTimeZoneButtonOnlinePgm();
		timeAndVenuePage.selectTimeZone("24 Hour Format");

		logger.info("User Should Select Date");
		timeAndVenuePage.clickOnSelectDateButton();
		timeAndVenuePage.clickOnNextMonthButton();
		timeAndVenuePage.selectDate("15");
		timeAndVenuePage.clickOnDateSaveButton();
		
		logger.info("User Should enter Start Time.");
		timeAndVenuePage.clickOnStartTimeInspectorButton();
		timeAndVenuePage.enterStartHour("09");
		timeAndVenuePage.enterStartMinutes("30");
		
		logger.info("User Should enter End Time.");
		timeAndVenuePage.clickOnEndTimeInspectorButton();
		timeAndVenuePage.enterEndHour("18");
		timeAndVenuePage.enterEndMinutes("30");
		
		logger.info("User Should click next button on Times and Venue Page.");
		timeAndVenuePage.clickOnNextBtn();
		
		Thread.sleep(1000);
		logger.info("User Should click next button on Fees Page.");
		FeesPage feesPage = new FeesPage(driver);
		feesPage.clickOnNextBtn();
		
		Thread.sleep(1000);
		AccommodationPage accommodationPage = new AccommodationPage(driver);
		Assert.assertTrue(accommodationPage.isNoResidentialCourseBtnIsSelected());
		Assert.assertTrue(accommodationPage.isYesResidentialCourseBtnIsDisabled());
	}
}
