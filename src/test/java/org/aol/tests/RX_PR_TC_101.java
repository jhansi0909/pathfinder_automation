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
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RX_PR_TC_101 extends BaseClass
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
		selectCourseType.selectByVisibleText("Art of Silence Course - Intensive");
		selectCourseType.selectByVisibleText("Advanced Art of Meditation");

		Thread.sleep(2000);
		logger.info("User Select Course Name");
		Select selectCourseName = new Select(courseDetailsPage.selectCourseNameDropDown);
		selectCourseName.selectByVisibleText("Sahaj Samadhi");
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
		
		logger.info("User Should Click on View All Button");
		TimeAndVenuePage timeAndVenuePage = new TimeAndVenuePage(driver);
		timeAndVenuePage.clickOnViewAllButton();
		
		timeAndVenuePage.clickOnAjaxOntarioCheckbox();
		Thread.sleep(1000);		
		Actions action = new Actions(driver);
		action.sendKeys(Keys.PAGE_DOWN).perform();
		Thread.sleep(1000);
		logger.info("User Should Click on Brooks Alberta CheckBox");
		timeAndVenuePage.clickOnBrooksAlbertaCheckbox();
		
		logger.info("User Should Click on Existing Venue Save Button");
		timeAndVenuePage.clickOnExistingVenueSaveButton();
		
		logger.info("User Should Click Time Zone and Select 24 hour Format");
		timeAndVenuePage.clickOnSelectTimeZoneButton();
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
		
		logger.info("User Should click next button.");
		timeAndVenuePage.clickOnNextBtn();
		
		Thread.sleep(1000);
		logger.info("Verification Next Button on Fees Page");
		FeesPage feesPage = new FeesPage(driver);
		//action.sendKeys(Keys.PAGE_DOWN).perform();
		scrollIntoView(feesPage.nextBtn);
		wait.until(ExpectedConditions.visibilityOf(feesPage.nextBtn));
		feesPage.clickOnNextBtn();
		
		Thread.sleep(2000);
		AccommodationPage accommodationPage = new AccommodationPage(driver);
		logger.info("User Should Select Accommodation Type");
		Select selectAccommodationType =  new Select(accommodationPage.selectAccomodationTypeDropdown);
		selectAccommodationType.selectByVisibleText("Single accommodation");
		
		Thread.sleep(1000);
		logger.info("User Should enter Fee Per Person");
		accommodationPage.enterFeePerPerson("100");
		
		logger.info("User Should Enter Number Of Spot");
		accommodationPage.enterNumberOfSpot("50");
		
		logger.info("User Should add new accommodation type.");
		accommodationPage.clickOnAddAccomodationBtn();
		Thread.sleep(1000);
		Select selectNewAccommodationType =  new Select(accommodationPage.selectNewAccomodationTypeDropdown);
		selectNewAccommodationType.selectByVisibleText("Family housing");
		accommodationPage.enterNewFeePerPerson("50");
		accommodationPage.enterNewNumberOfSpot("10");
		
		logger.info("Click on Next button.");
		accommodationPage.clickOnNextBtn();
		
		Thread.sleep(1000);
		logger.info("User Should Enter Contact Name");
		ContactInfoPage contactInfoPage = new ContactInfoPage(driver);
		contactInfoPage.enterContactName("Rahul Patil");
		
		logger.info("User Should Enter Contact Email");
		contactInfoPage.enterContactEmail("Rahul@gmail.com");
		
		logger.info("User Should Enter Contact Number");
		contactInfoPage.enterContactNumber("9522242628");
		
		logger.info("User Should Enter Course Email");
		contactInfoPage.enterCourseEmail("ajay@gmail.com");
		
		logger.info("User Should Click on Previous Button");
		contactInfoPage.clickOnReviewDetailsButton();
		
		ReviewDetailsPage reviewDetailsPage = new ReviewDetailsPage(driver);
		Thread.sleep(2000);
		action.sendKeys(Keys.PAGE_DOWN).perform();
		Thread.sleep(2000);
		logger.info("User should click on continue button");
		reviewDetailsPage.clickOnContinueButton();
		
		Thread.sleep(1000);
		logger.info("User Should Click Registration Link");
		CongratulationsPage congratulationsPage = new CongratulationsPage(driver);
		congratulationsPage.clickOnRegistrationLink();
		
		Thread.sleep(1000);
		switchToWindow();
		
		logger.info("Verificationof Complete Your Informarmation Page is displayed");
		CompleteYourInformationPage completeYourInformationPage = new CompleteYourInformationPage(driver);
		
		Assert.assertTrue(completeYourInformationPage.isCompleteYourPersonalInformationPageDiplayed());
	}
}
