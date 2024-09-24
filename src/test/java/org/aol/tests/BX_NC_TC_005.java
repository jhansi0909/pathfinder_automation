package org.aol.tests;

import java.time.Duration;

import org.aol.pages.AccommodationPage;
import org.aol.pages.BasicDetailsPage;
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

public class BX_NC_TC_005 extends BaseClass
{
	@Test(groups = {"sanity", "regression"})
	public void NewCourseCreationForNewVenue() throws InterruptedException 
	{
		logger.info("****Starting BX_NC_TC_005_New_Course_Creation_For_New_Venue_Test****");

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

		logger.info("User should click on courses link.");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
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
		basicDetailsPage.selectOrganization(0);
		
		logger.info("User should scroll down to next button.");
		scrollIntoView(basicDetailsPage.nextBtn);
		
		logger.info("User should click on the next button.");
		basicDetailsPage.clickOnNextBtn();

		logger.info("User should be on Course Details Page.");
		CourseDetailsPage courseDetailsPage = new CourseDetailsPage(driver);
		
		logger.info("User should select course type.");
		courseDetailsPage.clickOnCourseTypeDropdownBtn();
		courseDetailsPage.clickOnSahajSamadhiMeditation();
		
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
		timeAndVenuePage.selectState(0);

		logger.info("User should click on select city button.");
		timeAndVenuePage.clickOnSelectCityButton();

		Thread.sleep(2000);
		logger.info("User should select the city");
		timeAndVenuePage.selectCity(0);

		logger.info("User should click on select center button.");
		timeAndVenuePage.clickOnSelectLocalCenterButton();

		Thread.sleep(2000);
		logger.info("User should select the center");
		timeAndVenuePage.selectCenter(0);
		
		logger.info("User should click on New Venue Save button.");
		Thread.sleep(2000);
		timeAndVenuePage.clickOnNewVenueSaveButton();
		
		Thread.sleep(2000);
		logger.info("User should select Date.");
		timeAndVenuePage.clickOnSelectDateButton();
		timeAndVenuePage.selectMonthAndYear(randomNumber());
		timeAndVenuePage.selectDate(randomDate());
		timeAndVenuePage.clickOnDateSaveButton();
		
		Thread.sleep(1000);
		logger.info("User should enter Start Time.");
		timeAndVenuePage.clickOnStartTimeInspectorButton();
		timeAndVenuePage.enterStartHour(randomHour());
		timeAndVenuePage.enterStartMinutes(randomMinute());
		timeAndVenuePage.selectAMOrPM("AM");
		
		Thread.sleep(1000);
		logger.info("User should enter End Time.");
		timeAndVenuePage.clickOnEndTimeInspectorButton();
		timeAndVenuePage.enterEndHour(randomHour());
		timeAndVenuePage.enterEndMinutes(randomMinute());
		timeAndVenuePage.selectAMOrPM("PM");
		
		logger.info("User should click on next button.");
		timeAndVenuePage.clickOnNextBtn();
		
		logger.info("User should be on fees page.");
		FeesPage feesPage = new FeesPage(driver);
		Actions action = new Actions(driver);
		action.sendKeys(Keys.PAGE_DOWN).perform();
		
		logger.info("User should click on next button.");
		feesPage.clickOnNextBtn();
		
		logger.info("User should be on accommodation page.");
		AccommodationPage accommodationPage = new AccommodationPage(driver);
		
		logger.info("User should select Accommodation Type.");
		accommodationPage.clickOnAccomodationTypeDropdown();
		accommodationPage.selectAccomodationType("Single accommodation");
		
		Thread.sleep(1000);
		logger.info("User should enter Fee Per Person");
		accommodationPage.enterFeePerPerson(randomNumber(3));
		
		logger.info("User should enter Number Of Spot.");
		Thread.sleep(1000);
		accommodationPage.enterNumberOfSpot(randomNumber(2));
		
		logger.info("User should click on next button.");
		accommodationPage.clickOnNextBtn();
		
		logger.info("User should be on contact info page.");
		ContactInfoPage contactInfoPage = new ContactInfoPage(driver);
		
		logger.info("User should enter contact name.");
		contactInfoPage.enterContactName(randomString());
		
		logger.info("User should enter contact email.");
		contactInfoPage.enterContactEmail(randomGmail());
		
		logger.info("User should enter contact number.");
		contactInfoPage.enterContactNumber(randomNumber(10));
		
		logger.info("User should enter course email.");
		contactInfoPage.enterCourseEmail(randomGmail());
		
		logger.info("User should click on Review Details button.");
		contactInfoPage.clickOnReviewDetailsButton();
		
		logger.info("User should be on Review Details page.");
		ReviewDetailsPage reviewDetailsPage = new ReviewDetailsPage(driver);
		
		logger.info("User should scroll down to continue button.");
		scrollIntoView(reviewDetailsPage.continueButton);
		
		Thread.sleep(2000);
		logger.info("User should click on continue button.");
		reviewDetailsPage.clickOnContinueButton();
		
		Thread.sleep(1000);
		logger.info("Verification of Congratulations Page is Displayed.");
		CongratulationsPage congratulationsPage = new CongratulationsPage(driver);
		Assert.assertTrue(congratulationsPage.isCongratulationsPageDiplayed());
	}
}
