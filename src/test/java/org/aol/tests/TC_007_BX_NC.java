package org.aol.tests;

import java.io.IOException;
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

public class TC_007_BX_NC extends BaseClass
{
	@Test(groups = {"sanity"})
	public void verifyCreationOfNewCourse() throws InterruptedException, IOException 
	{
		logger.info("**** Starting BX_NC_TC_007_New_Course_Creation_Test****");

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
		
//		EnterDataInToExcel enterDataInToExcel = new EnterDataInToExcel();
//		String sheetName = "Course-Data";
//
//		logger.info("User should select the organization.");
//		basicDetailsPage.clickOnSelectOrgnizationBtn();
//		basicDetailsPage.selectOrganization(0);
//
//		enterDataInToExcel.enterData(sheetName, 2, 0, "Selected Organization");
//		enterDataInToExcel.enterData(sheetName, 2, 1, basicDetailsPage.selectedOrganization());
//
//		logger.info("User should scroll down to next button.");
//		scrollIntoView(basicDetailsPage.nextBtn);
//
//		logger.info("User should click on the next button.");
//		basicDetailsPage.clickOnNextBtn();
//
//		logger.info("User should be on Course Details Page.");
//		CourseDetailsPage courseDetailsPage = new CourseDetailsPage(driver);
//
//		logger.info("User should select course type.");
//		courseDetailsPage.clickOnCourseTypeDropdownBtn();
//		courseDetailsPage.clickOnSahajSamadhiMeditation();
//
//		enterDataInToExcel.enterData(sheetName, 3, 0, "Selected Course Type");
//		enterDataInToExcel.enterData(sheetName, 3, 1, courseDetailsPage.selectedCourseType());
//
//		logger.info("User should enter max Capcity.");
//		courseDetailsPage.enterTheMaxCapcity(randomNumber(2));
//
//		enterDataInToExcel.enterData(sheetName, 4, 0, "Max Capacity");
//		enterDataInToExcel.enterData(sheetName, 4, 1, courseDetailsPage.maxCapacityValue());
//
//		logger.info("User should click on Next button.");
//		courseDetailsPage.clickOnNextBtn();
//
//		logger.info("User should click on View All button.");
//		TimeAndVenuePage timeAndVenuePage = new TimeAndVenuePage(driver);
//		timeAndVenuePage.clickOnViewAllButton();
//
//		logger.info("User should select venue");
//		Thread.sleep(2000);
//		timeAndVenuePage.selectVenue(0);
//		Thread.sleep(1000);
//
//		logger.info("User should click on Existing Venue Save button.");
//		timeAndVenuePage.clickOnExistingVenueSaveButton();
//
//		Thread.sleep(1000);
//		enterDataInToExcel.enterData(sheetName, 5, 0, "Selected Venue");
//		enterDataInToExcel.enterData(sheetName, 5, 1, timeAndVenuePage.selectedVenue());
//		System.out.println(timeAndVenuePage.selectedVenue());
//
//		Thread.sleep(1000);
//		logger.info("User should select Date.");
//		timeAndVenuePage.clickOnSelectDateButton();
//		timeAndVenuePage.selectMonthAndYear(randomNumber());
//		timeAndVenuePage.selectDate(randomDate());
//		timeAndVenuePage.clickOnDateSaveButton();
//		Thread.sleep(1000);
//		enterDataInToExcel.enterData(sheetName, 6, 0, "Selected Date");
//		enterDataInToExcel.enterData(sheetName, 6, 1, timeAndVenuePage.selectedDate());
//
//		Thread.sleep(1000);
//		logger.info("User should enter Start Time.");
//		timeAndVenuePage.clickOnStartTimeInspectorButton();
//		timeAndVenuePage.enterStartHour(randomHour());
//		timeAndVenuePage.enterStartMinutes(randomMinute());
//		timeAndVenuePage.selectAMOrPM("AM");
//		Thread.sleep(1000);
//		enterDataInToExcel.enterData(sheetName, 7, 0, "Selected Start Time");
//		enterDataInToExcel.enterData(sheetName, 7, 1, timeAndVenuePage.selectedStartTime());
//
//		Thread.sleep(1000);
//		logger.info("User should enter End Time.");
//		timeAndVenuePage.clickOnEndTimeInspectorButton();
//		timeAndVenuePage.enterEndHour(randomHour());
//		timeAndVenuePage.enterEndMinutes(randomMinute());
//		timeAndVenuePage.selectAMOrPM("PM");
//		Thread.sleep(1000);
//		enterDataInToExcel.enterData(sheetName, 8, 0, "Selected End Time");
//		enterDataInToExcel.enterData(sheetName, 8, 1, timeAndVenuePage.selectedEndTime());
//
//		Thread.sleep(1000);
//		logger.info("User should click on next button.");
//		timeAndVenuePage.clickOnNextBtn();
//
//		logger.info("User should be on fees page.");
//		FeesPage feesPage = new FeesPage(driver);
//		Thread.sleep(1000);
//		Actions action = new Actions(driver);
//		action.sendKeys(Keys.PAGE_DOWN).perform();
//
//		enterDataInToExcel.enterData(sheetName, 9, 0, "Selected Regular Total Fee");
//		enterDataInToExcel.enterData(sheetName, 9, 1, feesPage.selectedRegularTotalFee());
//		enterDataInToExcel.enterData(sheetName, 10, 0, "Selected Student Total Fee");
//		enterDataInToExcel.enterData(sheetName, 10, 1, feesPage.selectedStudentTotalFee());
//		enterDataInToExcel.enterData(sheetName, 11, 0, "Selected Repeater Total Fee");
//		enterDataInToExcel.enterData(sheetName, 11, 1, feesPage.selectedRepeaterTotalFee());
//
//		Thread.sleep(1000);
//		logger.info("User should click on next button.");
//		feesPage.clickOnNextBtn();
//
//		logger.info("User should be on accommodation page.");
//		AccommodationPage accommodationPage = new AccommodationPage(driver);
//
//		logger.info("User should select Accommodation Type.");
//		accommodationPage.clickOnAccomodationTypeDropdown();
//		accommodationPage.selectAccomodationType(0);
//		enterDataInToExcel.enterData(sheetName, 12, 0, "Selected Accommodation Type");
//		enterDataInToExcel.enterData(sheetName, 12, 1, accommodationPage.selectedAccomodationType());
//
//		Thread.sleep(1000);
//		logger.info("User should enter Fee Per Person");
//		accommodationPage.enterFeePerPerson(randomNumber(3));
//		enterDataInToExcel.enterData(sheetName, 13, 0, "Fee Per Person Value");
//		enterDataInToExcel.enterData(sheetName, 13, 1, accommodationPage.feePerPersonValue());
//
//		logger.info("User should enter Number Of Spot.");
//		Thread.sleep(1000);
//		accommodationPage.enterNumberOfSpot(randomNumber(2));
//		enterDataInToExcel.enterData(sheetName, 14, 0, "Number Of Spot Value");
//		enterDataInToExcel.enterData(sheetName, 14, 1, accommodationPage.numberOfSpotValue());
//
//		logger.info("User should click on next button.");
//		accommodationPage.clickOnNextBtn();
//
//		logger.info("User should be on contact info page.");
//		ContactInfoPage contactInfoPage = new ContactInfoPage(driver);
//
//		logger.info("User should enter contact name.");
//		contactInfoPage.enterContactName(randomString());
//		enterDataInToExcel.enterData(sheetName, 15, 0, "Entered Contact Name");
//		enterDataInToExcel.enterData(sheetName, 15, 1, contactInfoPage.enteredContactName());
//
//		logger.info("User should enter contact email.");
//		contactInfoPage.enterContactEmail(randomGmail());
//		enterDataInToExcel.enterData(sheetName, 16, 0, "Entered Contact Email");
//		enterDataInToExcel.enterData(sheetName, 16, 1, contactInfoPage.enteredContactEmail());
//
//		logger.info("User should enter contact number.");
//		contactInfoPage.enterContactNumber(randomNumber(10));
//		enterDataInToExcel.enterData(sheetName, 17, 0, "Entered Contact Number");
//		enterDataInToExcel.enterData(sheetName, 17, 1, contactInfoPage.enteredContactNumber());
//
//		logger.info("User should enter course email.");
//		contactInfoPage.enterCourseEmail(randomGmail());
//		enterDataInToExcel.enterData(sheetName, 18, 0, "Entered Course Email");
//		enterDataInToExcel.enterData(sheetName, 18, 1, contactInfoPage.enteredCourseEmail());
//
//		logger.info("User should click on Review Details button.");
//		contactInfoPage.clickOnReviewDetailsButton();
//
//		logger.info("User should be on Review Details page.");
//		ReviewDetailsPage reviewDetailsPage = new ReviewDetailsPage(driver);
//
//		logger.info("User should scroll down to continue button.");
//		scrollIntoView(reviewDetailsPage.continueButton);
//
//		Thread.sleep(2000);
//		logger.info("User should click on continue button.");
//		reviewDetailsPage.clickOnContinueButton();
//
//		Thread.sleep(1000);
//		logger.info("Verification of Congratulations Page is Displayed.");
//		CongratulationsPage congratulationsPage = new CongratulationsPage(driver);
//
//		Thread.sleep(1000);
//		enterDataInToExcel.enterData(sheetName, 1, 0, congratulationsPage.course_ID_Text());
//		enterDataInToExcel.enterData(sheetName, 1, 1, congratulationsPage.course_ID());
//
//		Assert.assertTrue(congratulationsPage.isCongratulationsPageDiplayed());
	}
}
