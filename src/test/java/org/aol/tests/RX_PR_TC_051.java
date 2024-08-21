package org.aol.tests;

import java.time.Duration;

import org.aol.pages.AccommodationPage;
import org.aol.pages.BasicDetailsPage;
import org.aol.pages.CompleteYourInformationPage;
import org.aol.pages.CongratulationsPage;
import org.aol.pages.ContactInfoPage;
import org.aol.pages.CourseDetailsPage;
import org.aol.pages.FeesPage;
import org.aol.pages.HomePage;
import org.aol.pages.LoginPage;
import org.aol.pages.ReviewDetailsPage;
import org.aol.pages.TimeAndVenuePage;
import org.aol.testbase.BaseClass;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RX_PR_TC_051 extends BaseClass
{
	@Test(groups = {"sanity", "regression", "master"})
	public void verifyCompleteYourInformarmationPageIsDisplayed() throws InterruptedException 
	{
		logger.info("**** Starting BX_NC_TC_051_Registration_Link_Test****");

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
		timeAndVenuePage.clickOnNextMonthButton();
		timeAndVenuePage.selectDate(randomDate());
		Thread.sleep(2000);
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

		ContactInfoPage contactInfoPage = new ContactInfoPage(driver);

		logger.info("User Should Enter Contact Name");
		contactInfoPage.enterContactName("Rahul Patil");

		logger.info("User Should Enter Contact Email");
		contactInfoPage.enterContactEmail("Rahul@gmail.com");

		logger.info("User Should Enter Contact Number");
		contactInfoPage.enterContactNumber("9522242628");

		logger.info("User Should Enter Course Email");
		contactInfoPage.enterCourseEmail("ajay@gmail.com");

		logger.info("User Should Click on Review Details Button");
		contactInfoPage.clickOnReviewDetailsButton();

		ReviewDetailsPage reviewDetailsPage = new ReviewDetailsPage(driver);
		scrollIntoView(reviewDetailsPage.continueButton);
		
		Thread.sleep(5000);
		logger.info("User should click on continue button");
		reviewDetailsPage.clickOnContinueButton();
		
		Thread.sleep(5000);
		logger.info("User Should Click Registration Link");
		CongratulationsPage congratulationsPage = new CongratulationsPage(driver);
		congratulationsPage.clickOnRegistrationLink();
		
		Thread.sleep(3000);
		switchToWindow();
		
		logger.info("Verificationof Complete Your Informarmation Page is displayed");
		CompleteYourInformationPage completeYourInformationPage = new CompleteYourInformationPage(driver);
		
		Assert.assertTrue(completeYourInformationPage.isCompleteYourPersonalInformationPageDiplayed());
	}
}
