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
import org.aol.testsapis.TC_001_BX_OrganizationApi;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginAndCreateCourse extends BaseClass{

	@Test
	public void verifyIAMTeachingCourseCreation() throws InterruptedException
	{
		logger.info("**** Starting BX_LF_TC_001_Login_Test  ****");

		logger.info("User should be on login page.");
		LoginPage loginPage = new LoginPage(driver);

		Thread.sleep(2000);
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

		logger.info("Verifaction of visibility of home page");
		Assert.assertTrue(homePage.isHomePageDisplayed());

        logger.info("User should click on courses link.");
		Thread.sleep(2000);
		
        homePage.courseLink.click();
        
        homePage.clickOnNewCourseLink();
        BasicDetailsPage basicDetailsPage = new BasicDetailsPage(driver);
        basicDetailsPage.clickOnTeachingThisCourseRadioBtn();
        wait.until(ExpectedConditions.visibilityOf(basicDetailsPage.selectOrgnizationBtn));
        wait.until(ExpectedConditions.visibilityOf(basicDetailsPage.programOrganizer));
        basicDetailsPage.clickOnNextBtn();

        CourseDetailsPage courseDetailsPage = new CourseDetailsPage(driver);
        courseDetailsPage.selectCourseType("Art of Living Part 1");
        courseDetailsPage.clickOnNextBtn();
        
        TimeAndVenuePage timeAndVenuePage = new TimeAndVenuePage(driver);
    	
		timeAndVenuePage.clickOnViewAllButton();

		Thread.sleep(2000);
//		timeAndVenuePage.clickOnViewAllButton();
		timeAndVenuePage.selectVenue(1);
		timeAndVenuePage.clickOnExistingVenueSaveButton();
		
		logger.info("User should select Date.");
		timeAndVenuePage.clickOnSelectDateButton();
		timeAndVenuePage.selectMonthAndYear(randomNumber());
		timeAndVenuePage.selectDate(randomDate());
		timeAndVenuePage.clickOnDateSaveButton();
		
		logger.info("User should enter Start Time.");
		timeAndVenuePage.clickOnStartTimeInspectorButton();
		timeAndVenuePage.enterStartHour("08");
		timeAndVenuePage.enterStartMinutes(randomMinute());

		logger.info("User should enter End Time.");
		timeAndVenuePage.clickOnEndTimeInspectorButton();
		timeAndVenuePage.enterEndHour("10");
		timeAndVenuePage.enterEndMinutes(randomMinute());

		logger.info("User Should add two more session.");
		timeAndVenuePage.clickOnAddSessionButton();
		Actions action = new Actions(driver);
		action.sendKeys(Keys.PAGE_UP).perform();
		timeAndVenuePage.clickOnNextBtn();
		
        FeesPage feePage = new FeesPage(driver);
        
        Assert.assertTrue(feePage.isFeesPageDisplayed());
		feePage.clickOnAdaptiveFee();
		
		timeAndVenuePage.clickOnNextBtn();
		
		AccommodationPage accommodationPage = new AccommodationPage(driver);
		accommodationPage.clickOnYesResidential();
		accommodationPage.clickOnAccomodationTypeDropdown();
		accommodationPage.selectAccomodationType();
	
		accommodationPage.enterFeePerPerson(randomNumber(3));
		accommodationPage.enterNumberOfSpot(randomNumber(2));
		accommodationPage.clickOnNextBtn();
		
		ContactInfoPage contactInfoPage = new ContactInfoPage(driver);
		
		contactInfoPage.enterContactName(randomString());
		contactInfoPage.enterContactEmail(randomGmail());
		contactInfoPage.enterContactNumber(randomNumber(10));
		contactInfoPage.clickOnReviewDetailsButton();
		
		logger.info("User should be on Review Details page.");
		ReviewDetailsPage reviewDetailsPage = new ReviewDetailsPage(driver);

		logger.info("User should scroll down to continue button.");
		scrollIntoView(reviewDetailsPage.submitButton);

		Thread.sleep(2000);
		logger.info("User should click on continue button.");
		reviewDetailsPage.clickOnSubmitButton();
		
		logger.info("Verification of Congratulations Page is Displayed.");
		CongratulationsPage congratulationsPage = new CongratulationsPage(driver);
		Assert.assertTrue(congratulationsPage.isCongratulationsPageDiplayed());
	}   
}
