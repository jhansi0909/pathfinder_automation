package org.aol.tests;

import java.io.IOException;
import java.time.Duration;

import org.aol.pages.CourseDetailsPage_2;
import org.aol.pages.FindCoursePage;
import org.aol.pages.LoginPage;
import org.aol.pages.ManualRegistrationPage;
import org.aol.pages.ParticipantListingPage;
import org.aol.testbase.BaseClass;
import org.aol.utilities.EnterDataInToExcel;
import org.aol.utilities.ReadDataFromExcel;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_013_BX_MR extends BaseClass {
	@Test(groups = {"sanity", "regression", "master"})
	public void verifyManualRegistrationWithOfflinePayment() throws InterruptedException, IOException
	{
		logger.info("**** Starting BX_MR_TC_013_Manual_Registration_Test  ****");

		logger.info("User is on login page");
		LoginPage loginPage = new LoginPage(driver);

		logger.info("User entering email.");
		loginPage.enterEmail(properties.getProperty("teacherEmail"));

		logger.info("User entering password.");
		loginPage.enterPassword(properties.getProperty("teacherPass"));

		logger.info("User clicked on login Button.");
		loginPage.clickOnLoginBtn();

		logger.info("User should be on find course page.");
		FindCoursePage findCoursePage = new FindCoursePage(driver);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(findCoursePage.findCourseHeading));

		logger.info("User should enter course id in search by course id field.");
		String sheetName = "Course-Data";
		ReadDataFromExcel readDataFromExcel = new ReadDataFromExcel();
		String course_ID = readDataFromExcel.getData(sheetName, 1, 1);
		findCoursePage.enterCourseID(course_ID);

		logger.info("User should click Apply button.");
		findCoursePage.clickOnApplyButton();

		Thread.sleep(5000);
		logger.info("User should click on Course ID Link.");
		wait.until(ExpectedConditions.visibilityOf(findCoursePage.courseIDLink));
		findCoursePage.clickOnFilteredCourseIDLink();

		Thread.sleep(2000);
		logger.info("Verification of Course Details Page 2 is Displayed.");
		CourseDetailsPage_2 courseDetailsPage_2 = new CourseDetailsPage_2(driver);
		wait.until(ExpectedConditions.visibilityOf(courseDetailsPage_2.courseDetailsHeading));
		Assert.assertTrue(courseDetailsPage_2.isCourseDetailsPage_2Displayed());

		Thread.sleep(2000);
		logger.info("User should click on participant tab");
		courseDetailsPage_2.clickOnParticipantTab();

		logger.info("User should be on partipant listing page.");
		ParticipantListingPage participantListingPage = new ParticipantListingPage(driver);
		wait.until(ExpectedConditions.visibilityOf(participantListingPage.registerParticipantButton));

		logger.info("Verification of Participant Page is Displayed.");
		Assert.assertTrue(participantListingPage.isParticipantPageDisplayed());

		logger.info("User click on Participant Registration button.");
		participantListingPage.ClickOnParticipantRegisterButton();

		Thread.sleep(1000);
		logger.info("User should be on manual registration page.");
		ManualRegistrationPage manualRegistrationPage = new ManualRegistrationPage(driver);
		wait.until(ExpectedConditions.visibilityOf(manualRegistrationPage.manualRegistrationHeading));

		logger.info("Verification of Manual Registration Page is Displayed.");
		Assert.assertTrue(manualRegistrationPage.isManualRegistrationPageDisplayed());

		Thread.sleep(1000);
		logger.info("User Should verify the course name and course id in manual registration");
		String expCourseTypevalue = readDataFromExcel.getData(sheetName, 3, 1);
		String actCourseTypeValue = manualRegistrationPage.getCourseName();
		Assert.assertEquals(actCourseTypeValue, expCourseTypevalue);

		String expCourseId=readDataFromExcel.getData(sheetName, 1, 1);
		String actCouseId=manualRegistrationPage.getCourseID();
		Assert.assertEquals(expCourseId, actCouseId);

		Thread.sleep(1000);
		logger.info("User click on Select Contact dropdown in Manual Registration");
		manualRegistrationPage.ClickOnSelectConatctDropdown();

		logger.info("user search the contact through firstname in manual registration");
		manualRegistrationPage.searchContact("pavani");

		logger.info("User select any contact from the search list");
		manualRegistrationPage.selectContact(2);

		Thread.sleep(1000);
		EnterDataInToExcel eneterdataDataInToExcel = new EnterDataInToExcel();
		String sheetName3="ManualPartcipantData_OfflinePayment";
		eneterdataDataInToExcel.enterData(sheetName3, 1, 0, "Selected Contact");
		eneterdataDataInToExcel.enterData(sheetName3, 1, 1, manualRegistrationPage.getSelectedContact());

		Thread.sleep(1000);
		logger.info("User click on fee level dropdown");
		manualRegistrationPage.clickOnFeeLevel();;

		Thread.sleep(1000);
		logger.info("User click Regular fee Level");
		manualRegistrationPage.clickOnRegularFeeLevel();

		Thread.sleep(1000);
		float expregularfee = Float.parseFloat(readDataFromExcel.getData(sheetName, 9, 1));
		float actregualrfee=manualRegistrationPage.getSelectedFeeLevelAmount();
		Assert.assertEquals(expregularfee, actregualrfee);

		Thread.sleep(1000);
		logger.info("User Click on Accommodation dropdown");
		manualRegistrationPage.clickOnAccommodationDrodpown();

		Thread.sleep(1000);
		logger.info("User should select the list of Accommodations");
		manualRegistrationPage.selectAccommodation(0);

		float expaccommodationfee= Float.parseFloat(readDataFromExcel.getData(sheetName, 13, 1));
		float actaccommodationfee= manualRegistrationPage.getSelectedAccommodationfee();
		Assert.assertEquals(expaccommodationfee, actaccommodationfee);

		Thread.sleep(1000);
		logger.info("User verify the total fee");
		manualRegistrationPage.compareTotalFee();

		Thread.sleep(1000);
		logger.info("user select do you have Snore confirmation as No");
		manualRegistrationPage.clickOnNoSnore();

		logger.info("user select roommate preferences confirmation as No");
		manualRegistrationPage.clickOnNoRoommatePreference();

		logger.info("User should click on offine payment");
		manualRegistrationPage.clickOnOfflinePayment();

		logger.info("User click on payment method dropdown");
		manualRegistrationPage.clickOnOfflinePaymentMethodDropdown();

		logger.info("User select one payment method from offline payment methods");
		manualRegistrationPage.selectOfflinePaymentMethods(0);

		logger.info("User open payment date calender");
		manualRegistrationPage.clickOnPaymentDateDropdown();

		logger.info("User Click on month dropdown in payment date calendar");
		manualRegistrationPage.clickOnMonthDropdownButton();

		logger.info("User select one month from the month dropdown in payment date");
		manualRegistrationPage.selectPaymentMonth(0);

		logger.info("User selects the payment date");
		manualRegistrationPage.clickOnPaymentDate();

		logger.info("User eneter the detials in offline payment section");
		manualRegistrationPage.enterPaymentDetails(randomString());

		logger.info("User click on Save button");
		manualRegistrationPage.clickOnSaveButton();

		logger.info("User close the registration successful popup");
		manualRegistrationPage.clickOnCloseButton();
	}

}


