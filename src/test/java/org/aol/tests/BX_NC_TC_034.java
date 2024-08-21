package org.aol.tests;

import java.time.Duration;

import org.aol.pages.AccommodationPage;
import org.aol.pages.BasicDetailsPage;
import org.aol.pages.ContactInfoPage;
import org.aol.pages.CourseDetailsPage;
import org.aol.pages.FeesPage;
import org.aol.pages.HomePage;
import org.aol.pages.LoginPage;
import org.aol.pages.TimeAndVenuePage;
import org.aol.testbase.BaseClass;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BX_NC_TC_034 extends BaseClass
{
	@Test(groups = {"sanity", "regression", "master"})
	public void verifyAllRequiredErrorMessagesOnContactInfoPage() throws InterruptedException 
	{
		logger.info("**** Starting BX_NC_TC_043_Error_Msg_Test****");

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

		logger.info("User Should add one more session.");
		timeAndVenuePage.clickOnAddSessionButton();

		logger.info("User Should click on Next Button");
		timeAndVenuePage.clickOnNextBtn();

		logger.info("User Should click on next button of Fees Page.");
		FeesPage feesPage = new FeesPage(driver);
		Actions action = new Actions(driver);
		action.sendKeys(Keys.PAGE_DOWN).perform();
		feesPage.clickOnNextBtn();

		
		AccommodationPage accommodationPage = new AccommodationPage(driver);
		
		logger.info("User Should Select Accommodation Type");
		accommodationPage.clickOnAccomodationTypeDropdown();
		accommodationPage.selectAccomodationType("Single accommodation");
		
		logger.info("User Should enter Fee Per Person");
		Thread.sleep(1000);
		accommodationPage.enterFeePerPerson("100");
		
		logger.info("User Should Enter Number Of Spot");
		Thread.sleep(1000);
		accommodationPage.enterNumberOfSpot("50");
		
		logger.info("Click on Next button.");
		accommodationPage.clickOnNextBtn();
		
		Thread.sleep(1000);
		ContactInfoPage contactInfoPage = new ContactInfoPage(driver);
		
		logger.info("verification of Alphabates Required");
		contactInfoPage.enterContactName("123");
		Thread.sleep(1000);
		Assert.assertTrue(contactInfoPage.onlyAlaphabetsAreAllowedErrorMsgIsDisplayed());
		
		logger.info("verification of Alphabates Required");
		contactInfoPage.enterContactEmail("123");
		Thread.sleep(1000);
		Assert.assertTrue(contactInfoPage.pleaseEnterCorrectEmailErrorMsgIsDisplayed());
		
		logger.info("verification of contact number contains only numbers");
		contactInfoPage.enterContactNumber("Abc");
		Thread.sleep(1000);
		Assert.assertTrue(contactInfoPage.contactNumberContainsOnlyNumbersErrorMsgIsDisplayed());
		
		logger.info("verification of contact number contains only numbers");
		contactInfoPage.enterCourseEmail("abc");
		Thread.sleep(1000);
		Assert.assertTrue(contactInfoPage.OneOfTheBCCEmailIsNotInCorrectFormatErrorMsgIsDisplayed());
	}
}
