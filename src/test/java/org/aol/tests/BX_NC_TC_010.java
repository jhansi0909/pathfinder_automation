package org.aol.tests;

import java.io.IOException;
import java.time.Duration;

import org.aol.pages.CompleteYourInformationPage;
import org.aol.pages.CompleteYourPaymentPage;
import org.aol.pages.ConfirmYourRegistrationDetailsPage;
import org.aol.pages.CourseDetailsPage_2;
import org.aol.pages.FindCoursePage;
import org.aol.pages.HomePage;
import org.aol.pages.LoginPage;
import org.aol.pages.ThankYouPage;
import org.aol.testbase.BaseClass;
import org.aol.utilities.EnterDataInToExcel;
import org.aol.utilities.ReadDataFromExcel;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BX_NC_TC_010 extends BaseClass
{
	@Test(groups = {"sanity", "regression"})
	public void verifyRXRegistrationOfRepeaterParticipant() throws InterruptedException, IOException 
	{
		logger.info("**** Starting BX_NC_TC_010_RX_Registration_Test****");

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
		wait.until(ExpectedConditions.visibilityOf(homePage.courseLink));
		
		Thread.sleep(1000);
		logger.info("User should click on courses link.");
		wait.until(ExpectedConditions.visibilityOf(homePage.courseLink));
		homePage.clickOnCourseLink();

		logger.info("User should click on find course link.");
		homePage.clickOnFindCourseLink();
		
		logger.info("User should be on Basic Details Page.");
		FindCoursePage findCoursePage = new FindCoursePage(driver);
		
		logger.info("User should enter course id in search by course id field.");
		String sheetName = "Course-Data";
		ReadDataFromExcel readDataFromExcel = new ReadDataFromExcel();
		String course_ID = readDataFromExcel.getData(sheetName, 1, 1);
		findCoursePage.enterCourseID(course_ID);
		
		logger.info("User should click Apply button.");
		findCoursePage.clickOnApplyButton();
		
		Thread.sleep(2000);
		logger.info("User should click on Course ID Link.");
		wait.until(ExpectedConditions.visibilityOf(findCoursePage.courseIDLink));
		findCoursePage.clickOnFilteredCourseIDLink();
		
		logger.info("Verification of Course Details Page 2 is Displayed.");
		CourseDetailsPage_2 courseDetailsPage_2 = new CourseDetailsPage_2(driver);
		wait.until(ExpectedConditions.visibilityOf(courseDetailsPage_2.courseDetailsHeading));
		Assert.assertTrue(courseDetailsPage_2.isCourseDetailsPage_2Displayed());
		
		logger.info("User should click on Registration URL link.");
		courseDetailsPage_2.clickOnRegistrationLink();
		
		Thread.sleep(3000);
		switchToWindow();
		
		logger.info("User Should be on complete your information page.");
		CompleteYourInformationPage completeYourInformationPage = new CompleteYourInformationPage(driver);
		
		logger.info("Verification of course is not available in your country msg displayed.");
		Assert.assertTrue(completeYourInformationPage.isCompleteYourPersonalInformationPageDiplayed());
		
		logger.info("Verification of Program Details.");
		String actCourseType = readDataFromExcel.getData(sheetName, 3, 1);
		String expCourseType = completeYourInformationPage.getCourseType();
		Assert.assertEquals(actCourseType, expCourseType);
		
		String actVenue = readDataFromExcel.getData(sheetName, 5, 1);
		String expVenue = completeYourInformationPage.getVenue();
		Assert.assertEquals(actVenue, expVenue);
		
		String actDateAndTime = readDataFromExcel.getData(sheetName, 6, 1)+" | "
		                       +readDataFromExcel.getData(sheetName, 7, 1)+" - "
				               +readDataFromExcel.getData(sheetName, 8, 1);
		String expDateAndTime = completeYourInformationPage.getDateAndTime();
		Assert.assertEquals(actDateAndTime, expDateAndTime);
		
		String sheetName2 = "Repeater Participant";
		EnterDataInToExcel enterDataInToExcel = new EnterDataInToExcel();
		enterDataInToExcel.enterData(sheetName2, 0, 0, "Category");
		enterDataInToExcel.enterData(sheetName2, 0, 1, "Details");
		
		logger.info("User Should enter First Name.");
		completeYourInformationPage.enterFirstName(randomString());
		enterDataInToExcel.enterData(sheetName2, 1, 0, "First Name");
		enterDataInToExcel.enterData(sheetName2, 1, 1, completeYourInformationPage.enteredFirstName());
		
		logger.info("User Should enter LastName Name.");
		completeYourInformationPage.enterLastName(randomString());
		enterDataInToExcel.enterData(sheetName2, 2, 0, "Last Name");
		enterDataInToExcel.enterData(sheetName2, 2, 1, completeYourInformationPage.enteredLastName());
		
		logger.info("User Should enter Email ID.");
		completeYourInformationPage.enterEmailID(randomGmail());
		enterDataInToExcel.enterData(sheetName2, 3, 0, "Email ID");
		enterDataInToExcel.enterData(sheetName2, 3, 1, completeYourInformationPage.enteredEmailID());
		
		logger.info("User Should enter Phone Number.");
		completeYourInformationPage.enterPhoneNumber(randomNumber(10));
		enterDataInToExcel.enterData(sheetName2, 4, 0, "Phone Number");
		enterDataInToExcel.enterData(sheetName2, 4, 1, completeYourInformationPage.enteredPhoneNumber());
		
		logger.info("User Should Select Gender.");
		completeYourInformationPage.selectGender("Male");
		Thread.sleep(1000);
		
		logger.info("User Should Select Referance Source.");
		completeYourInformationPage.selectReferanceSourace("Facebook");
		Thread.sleep(1000);
		
		logger.info("User Should click On Like To Receive Update CheckBox.");
		completeYourInformationPage.ClickOnLikeReceiveUpdatesCheckBox();
		
		Thread.sleep(1000);
		logger.info("User Should click On Continue Button.");
		scrollIntoView(completeYourInformationPage.continueButton);
		
		Thread.sleep(1000);
		completeYourInformationPage.clickOnContinueButton();
		
		Thread.sleep(1000);
		logger.info("User should be on confirm your registration details page.");
		ConfirmYourRegistrationDetailsPage confirmYourRegistrationDetailsPage = new ConfirmYourRegistrationDetailsPage(driver);
		wait.until(ExpectedConditions.visibilityOf(confirmYourRegistrationDetailsPage.confirmYourRegistrationDetailsMsg));
		
		logger.info("Verification of confirm your registration details page is displayed.");
		Assert.assertTrue(confirmYourRegistrationDetailsPage.isConfirmYourRegistrationDetailsPageDiplayed());
		
		Thread.sleep(1000);
		logger.info("User should click On repeater radio Button.");
		Actions action = new Actions(driver);
		action.sendKeys(Keys.PAGE_UP).perform();
		Thread.sleep(1000);
		confirmYourRegistrationDetailsPage.ClickOnRepeaterRadioButton();
		
		Thread.sleep(1000);
		logger.info("User should enter course instructor.");
		confirmYourRegistrationDetailsPage.enterCourseInstructor(randomString());
		
		Thread.sleep(1000);
		logger.info("User should enter date and time.");
		confirmYourRegistrationDetailsPage.enterCourseTimeAndVenue(randomString());
		
		logger.info("User should click On choose your accomodation type dropdown.");
		confirmYourRegistrationDetailsPage.ClickOnChooseYourAccomodationButton();
		
		logger.info("User should select accomodation type.");
		confirmYourRegistrationDetailsPage.selectAccomodationType(0);
		
		logger.info("Verification of Fees.");
		String actCourseFee = readDataFromExcel.getData(sheetName, 11, 1);
		String expCourseFee = confirmYourRegistrationDetailsPage.getCourseFee();
		Assert.assertEquals(actCourseFee, expCourseFee);
		
		String actAccommodationFee = readDataFromExcel.getData(sheetName, 13, 1);
		String expAccommodationFee = confirmYourRegistrationDetailsPage.getAccommodationFee();
		Assert.assertEquals(actAccommodationFee, expAccommodationFee);
		
		Thread.sleep(1000);
		scrollIntoView(confirmYourRegistrationDetailsPage.continueButton);
		logger.info("User should click on health declaration checkBox");
		confirmYourRegistrationDetailsPage.ClickOnHealthDeclarationCheckbox();
		
		logger.info("User should click on privacy policy checkBox");
		confirmYourRegistrationDetailsPage.ClickOnPrivacyPolicyCheckbox();
		
		Thread.sleep(1000);
		logger.info("User should click on continue button.");
		confirmYourRegistrationDetailsPage.ClickOnContinueButton();
		
		Thread.sleep(2000);
		action.sendKeys(Keys.PAGE_UP).perform();
		
		logger.info("User should be on complete your payment page.");
		CompleteYourPaymentPage completeYourPaymentPage = new CompleteYourPaymentPage(driver);
		wait.until(ExpectedConditions.visibilityOf(completeYourPaymentPage.completeYourPaymentMsg));
		
		logger.info("Verification of complete your payment page is displayed.");
		Assert.assertTrue(completeYourPaymentPage.isCompleteYourPaymentPageDiplayed());
		
		
		Thread.sleep(5000);
		locateFrame(completeYourPaymentPage.frameElement);
		
		Thread.sleep(3000);
		logger.info("User should enter card number.");
		completeYourPaymentPage.enterCardNumber(properties.getProperty("cardNumber"));
		
		logger.info("User should enter expiry date.");
		completeYourPaymentPage.enterCardExpiryDate(properties.getProperty("expiryDate"));
		
		logger.info("User should enter CVC code.");
		completeYourPaymentPage.enterCardCVCNumber(properties.getProperty("cvcCode"));
		
		
		logger.info("User should select country.");
		Thread.sleep(1000);
		completeYourPaymentPage.ClickOnCountryDropdown();
		Thread.sleep(1000);
		completeYourPaymentPage.selectCountry("India");
		
		Thread.sleep(1000);
		driver.switchTo().defaultContent();
		logger.info("User should click on Pay button.");
		completeYourPaymentPage.ClickOnPayButton();
		
		Thread.sleep(5000);
		logger.info("User should be on Thank You Page.");
		ThankYouPage thankYouPage = new ThankYouPage(driver);
		wait.until(ExpectedConditions.visibilityOf(thankYouPage.thankYouMsg));
		
		logger.info("Verification of thank you page is displayed.");
		Assert.assertTrue(thankYouPage.isThankYoutPageDiplayed());
		
		enterDataInToExcel.enterData(sheetName2, 5, 0, "Registration ID");
		enterDataInToExcel.enterData(sheetName2, 5, 1, thankYouPage.getRegistrationID());
		
		enterDataInToExcel.enterData(sheetName2, 6, 0, "Transaction ID");
		enterDataInToExcel.enterData(sheetName2, 6, 1, thankYouPage.getTransactionID());
		
		enterDataInToExcel.enterData(sheetName2, 7, 0, "Registration Amount");
		enterDataInToExcel.enterData(sheetName2, 7, 1, thankYouPage.getRegistrationAmount());
		
		enterDataInToExcel.enterData(sheetName2, 8, 0, "Payment Method");
		enterDataInToExcel.enterData(sheetName2, 8, 1, thankYouPage.getPaymentMethod());
	}
}
