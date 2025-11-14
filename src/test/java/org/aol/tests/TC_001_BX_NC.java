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
import org.aol.testsapis.TC_001_BX_OrganizationApi;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_001_BX_NC extends BaseClass
{
	@Test(priority=1, groups = {"regression"})
	public void verifyLoginWithValidCredentials()
	{
		logger.info("**** Starting BX_LF_TC_001_Login_Test  ****");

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

		logger.info("Verifaction of visibility of home page");
		Assert.assertTrue(homePage.isHomePageDisplayed());
	}

	@Test(dependsOnMethods= {"verifyLoginWithValidCredentials"}, priority=2, groups = {"regression"})
	public void verifyTeachingThisCourse() 
	{
		logger.info("**** Starting BX_NC_TC_002_Teaching_This_Course_Radio_Button_Test  ****");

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

		logger.info("Verification of teaching this course radio button.");
		Assert.assertTrue(basicDetailsPage.verifyTeachingThisCourseFieldIsDisplayed());
		basicDetailsPage.clickOnTeachingThisCourseRadioBtn();
		Assert.assertTrue(basicDetailsPage.verifyTeachingThisCourseFieldIsSelected());
	}

	@Test(dependsOnMethods= {"verifyLoginWithValidCredentials"}, priority=3, groups = {"regression"})
	public void verifyCoTeachingThisCourse() 
	{
		logger.info("**** Starting BX_NC_TC_003_Co-Teaching_This_Course_Radio_Button_Test  ****");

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

		logger.info("Verification of co-teaching this course radio button.");
		Assert.assertTrue(basicDetailsPage.verifyCoTeachingThisCourseFieldIsDisplayed());
		basicDetailsPage.clickOnCoTeachingThisCourseRadioBtn();
		Assert.assertTrue(basicDetailsPage.verifyCoTeachingThisCourseFieldIsSelected(),"CoTeaching this Course Fileld is not Selected.");

	}

	@Test(dependsOnMethods= {"verifyLoginWithValidCredentials"}, priority=4, groups = {"regression"})
	public void verifyOrganizingThisCourse()
	{
		logger.info("**** Starting BX_NC_TC_004_Organizing_This_Course_Radio_Button_Test  ****");

		logger.info("User should be on Basic Details Page.");
		BasicDetailsPage basicDetailsPage = new BasicDetailsPage(driver);

		logger.info("Verification of organizing this course radio button.");
		Assert.assertTrue(basicDetailsPage.verifyOrganizingThisCourseFieldIsDiplayed());
		basicDetailsPage.clickOnOrganizingThisCourseRadioBtn();
		Assert.assertTrue(basicDetailsPage.verifyOrganizingThisCourseFieldIsSelected(),"Organizing this Course Fileld is not Selected.");
	}

	@Test(dependsOnMethods= {"verifyLoginWithValidCredentials"}, priority=5, groups = {"regression"})
	public void verifyNextButtonForBasicDetailsPage() throws IOException, InterruptedException 
	{			
		logger.info("**** Starting BX_NC_TC_005_Next_Button_Test  ****");

		logger.info("User should be on Basic Details Page.");
		BasicDetailsPage basicDetailsPage = new BasicDetailsPage(driver);

		logger.info("User should click on teaching this course radio button.");
		basicDetailsPage.clickOnTeachingThisCourseRadioBtn();
		TC_001_BX_OrganizationApi organizationApi = new TC_001_BX_OrganizationApi();
		organizationApi.testGetTenantIds(properties.getProperty("countryCode"));
		
		logger.info("User should select the organization.");
		basicDetailsPage.clickOnSelectOrgnizationBtn();
		Thread.sleep(2000);
		
		organizationApi.testGetOrganization();
		basicDetailsPage.selectOrganization(0);

		logger.info("User should scroll down to next button.");
		scrollIntoView(basicDetailsPage.nextBtn);

		logger.info("User should click on the next button.");
		basicDetailsPage.clickOnNextBtn();

		logger.info("Verification of next button on Basic Details Page.");
		CourseDetailsPage courseDetailsPage = new CourseDetailsPage(driver);
		Assert.assertTrue(courseDetailsPage.isCourseDetailsPageDisplayed());
	}

	@Test(dependsOnMethods= {"verifyNextButtonForBasicDetailsPage"}, priority=6, groups = {"regression"})
	public void verifyPreviousButtonOnCourseDetailsPage() 
	{
		logger.info("**** Starting BX_NC_TC_006_Previous_Button_Test****");

		logger.info("User should be on Course Details Page.");
		CourseDetailsPage courseDetailsPage = new CourseDetailsPage(driver);

		logger.info("User should click on Previous button.");
		courseDetailsPage.clickOnPreviousBtn();

		logger.info("User should be on Basic Details Page.");
		BasicDetailsPage basicDetailsPage = new BasicDetailsPage(driver);

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(basicDetailsPage.basicDetailsHeading));

		logger.info("Verification of Previous button on course details page.");
		Assert.assertTrue(basicDetailsPage.isBasicDetailsDisplayed());
	}

	@Test(dependsOnMethods= {"verifyNextButtonForBasicDetailsPage"}, priority=7, groups = {"regression"})
	public void verifyCourseTypeIsARequiredField()
	{
		logger.info("**** Starting BX_NC_TC_007_Course_Type_DropDown_Test  ****");

		logger.info("User should be on Basic Details Page.");
		BasicDetailsPage basicDetailsPage = new BasicDetailsPage(driver);

		logger.info("User should scroll down to next button.");
		scrollIntoView(basicDetailsPage.nextBtn);

		logger.info("User should click on the next button.");
		basicDetailsPage.clickOnNextBtn();

		logger.info("User should be on Course Details Page.");
		CourseDetailsPage courseDetailsPage = new CourseDetailsPage(driver);

		logger.info("User should click on the next button.");
		courseDetailsPage.clickOnNextBtn();

		logger.info("Verification of course type is required field.");
		Assert.assertTrue(courseDetailsPage.isCourseTypeIsRequiredFieldErrorMsgDisplayed());
	}

	@Test(dependsOnMethods= {"verifyNextButtonForBasicDetailsPage"}, priority=8, groups = {"regression"})
	public void verifyIsTeacherFieldIsADisabled()
	{
		logger.info("**** Starting BX_NC_TC_008_Disabled_Teacher_Field_Test****");

		logger.info("User should be on Course Details Page.");
		CourseDetailsPage courseDetailsPage = new CourseDetailsPage(driver);

		logger.info("User should select course type.");
		courseDetailsPage.clickOnCourseTypeDropdownBtn();
		courseDetailsPage.clickOnSahajSamadhiMeditation();

		logger.info("Verification of add teacher field is disabled.");
		Assert.assertTrue(courseDetailsPage.isTeacherFieldIsDisabled());
	}

	@Test(dependsOnMethods= {"verifyNextButtonForBasicDetailsPage"}, priority=9, groups = {"regression"})
	public void verifyAssitantTeacherField() throws InterruptedException 
	{
		logger.info("**** Starting BX_NC_TC_009_Assitant_Teacher_Field_Test****");

		logger.info("User should be on Course Details Page.");
		CourseDetailsPage courseDetailsPage = new CourseDetailsPage(driver);

		logger.info("User should select course type.");
		courseDetailsPage.clickOnCourseTypeDropdownBtn();
		courseDetailsPage.clickOnSahajSamadhiMeditation();

		logger.info("Verification of add assistant teacher field.");
		Assert.assertTrue(courseDetailsPage.isAssistantTeacherFieldIsDisplayed());

		logger.info("User should click on add assitant teacher button.");
		courseDetailsPage.clickOnAddAssistantTeacherBtn();

		logger.info("User should select Assistant Teacher");
		Thread.sleep(1000);
		courseDetailsPage.enterAssistantTeacherName("A");
		courseDetailsPage.selectAssistantTeacher(0);
		courseDetailsPage.clickOnEmptySpaceForEscape();

		logger.info("Verification of selection of Assitant Teacher.");
		Assert.assertTrue(courseDetailsPage.isAssistantTeacherSelected());
	}

	@Test(dependsOnMethods= {"verifyNextButtonForBasicDetailsPage"}, priority=10, groups = {"regression"})
	public void verifyMaxCapacityField() 
	{
		logger.info("**** Starting BX_NC_TC_010_Max_Capacity_Field_Test****");

		logger.info("User should be on Course Details Page.");
		CourseDetailsPage courseDetailsPage = new CourseDetailsPage(driver);

		logger.info("User should enter max Capcity.");
		courseDetailsPage.enterTheMaxCapcity(randomNumber(2));

		logger.info("Verification of Max Capacity Filed.");
		Assert.assertTrue(courseDetailsPage.isMaxCapacityFieldIsDisplayedAndEnabled());
	}

	@Test(dependsOnMethods= {"verifyNextButtonForBasicDetailsPage"}, priority=11, groups = {"regression"})
	public void verifyPublicProgramVisibilty() 
	{
		logger.info("**** Starting BX_NC_TC_011_Public_Visibility_Test****");

		logger.info("User should be on Course Details Page.");
		CourseDetailsPage courseDetailsPage = new CourseDetailsPage(driver);

		logger.info("Verification of Public radio button.");
		Assert.assertTrue(courseDetailsPage.isPublicRadioBtnSelected());
	}

	@Test(dependsOnMethods= {"verifyNextButtonForBasicDetailsPage"}, priority=12, groups = {"regression"})
	public void verifyPrivateProgramVisibilty() 
	{
		logger.info("**** Starting BX_NC_TC_012_Private_Visibility_Test****");

		logger.info("User should be on Course Details Page.");
		CourseDetailsPage courseDetailsPage = new CourseDetailsPage(driver);

		logger.info("User should click on Private radio button.");
		courseDetailsPage.clickOnPrivateRadioBtn();

		logger.info("Verification of Private radio button.");
		Assert.assertTrue(courseDetailsPage.isPrivateRadioBtnSelected());
	}

	@Test(dependsOnMethods= {"verifyNextButtonForBasicDetailsPage"}, priority=13, groups = {"regression"})
	public void verifyNextButtonOnCourseDetailsPage() 
	{
		logger.info("**** Starting BX_NC_TC_013_Next_Button_Test****");

		logger.info("User should be on Course Details Page.");
		CourseDetailsPage courseDetailsPage = new CourseDetailsPage(driver);

		logger.info("User should click on Next button.");
		courseDetailsPage.clickOnNextBtn();

		logger.info("Verification of Next button on course details page.");
		TimeAndVenuePage timeAndVenuePage = new TimeAndVenuePage(driver);
		Assert.assertTrue(timeAndVenuePage.isTimeAndVenuePageDisplayed());
	}

	@Test(dependsOnMethods= {"verifyNextButtonOnCourseDetailsPage"}, priority=14, groups = {"regression"})
	public void verifyPreviousButtonOnTimesAndVenuePage() throws InterruptedException 
	{
		logger.info("****Starting BX_NC_TC_014_Previous_Button_Test****");

		logger.info("User should be on Times And Venue Page.");
		TimeAndVenuePage timeAndVenuePage = new TimeAndVenuePage(driver);

		logger.info("User should click on previous button.");
		timeAndVenuePage.clickOnPreviousBtn();

		logger.info("User should be on Course Details Page.");
		CourseDetailsPage courseDetailsPage = new CourseDetailsPage(driver);

		logger.info("Verification of Course Details Page Displayed");
		Assert.assertTrue(courseDetailsPage.isCourseDetailsPageDisplayed());
	}

	@Test(dependsOnMethods= {"verifyNextButtonOnCourseDetailsPage"}, priority=15, groups = {"regression"})
	public void verifyVenueIsRequiredFieldErrorMsg() throws InterruptedException 
	{
		logger.info("**** Starting BX_NC_TC_015_Venue_Is_Required_Field_Test****");

		logger.info("User should be on Course Details Page.");
		CourseDetailsPage courseDetailsPage = new CourseDetailsPage(driver);

		logger.info("User should click on Next button.");
		courseDetailsPage.clickOnNextBtn();

		logger.info("User should be on Times and Venue page.");
		TimeAndVenuePage timeAndVenuePage = new TimeAndVenuePage(driver);

		logger.info("User should click on Next button.");
		timeAndVenuePage.clickOnNextBtn();

		logger.info("Verification venue is required field error massage.");
		Assert.assertTrue(timeAndVenuePage.isVenueIsRequiredFieldErrorMsgDisplayed());
	}

	@Test(dependsOnMethods= {"verifyNextButtonOnCourseDetailsPage"}, priority=16, groups = {"regression"})
	public void verifySelectedExistingVenueIsDiplayedOnTimesAndVenuePage() throws InterruptedException 
	{
		logger.info("**** Starting BX_NC_TC_016_Existing_Venue_Selection_Test****");

		logger.info("User should be on Times And Venue Page.");
		TimeAndVenuePage timeAndVenuePage = new TimeAndVenuePage(driver);

		logger.info("User should click on View All button.");
		timeAndVenuePage.clickOnViewAllButton();

		Thread.sleep(2000);
		logger.info("User should select venue");
		timeAndVenuePage.selectVenue(0);
		Thread.sleep(1000);

		logger.info("User should click on Existing Venue Save button.");
		timeAndVenuePage.clickOnExistingVenueSaveButton();

		logger.info("Verification of selection of existing venue.");
		Assert.assertTrue(timeAndVenuePage.isExstingVenueSelected());
	}

	@Test(dependsOnMethods= {"verifyNextButtonOnCourseDetailsPage"}, priority=17, groups = {"regression"})
	public void verifyTheFunctionalityOfAddSessionButton() throws InterruptedException 
	{
		logger.info("****Starting BX_NC_TC_017_Add_Session_Test****");

		logger.info("User should be on Times And Venue Page.");
		TimeAndVenuePage timeAndVenuePage = new TimeAndVenuePage(driver);

		logger.info("User should select Date.");
		timeAndVenuePage.clickOnSelectDateButton();
		timeAndVenuePage.selectMonthAndYear(randomNumber());
		timeAndVenuePage.selectDate(randomDate());
		timeAndVenuePage.clickOnDateSaveButton();

		logger.info("User should enter Start Time.");
		timeAndVenuePage.clickOnStartTimeInspectorButton();
		timeAndVenuePage.enterStartHour(randomHour());
		timeAndVenuePage.enterStartMinutes(randomMinute());
		timeAndVenuePage.selectAMOrPM("AM");

		logger.info("User should enter End Time.");
		timeAndVenuePage.clickOnEndTimeInspectorButton();
		timeAndVenuePage.enterEndHour(randomHour());
		timeAndVenuePage.enterEndMinutes(randomMinute());
		timeAndVenuePage.selectAMOrPM("PM");

		logger.info("User Should add two more session.");
		timeAndVenuePage.clickOnAddSessionButton();

		logger.info("Verification of add session button.");
		Assert.assertTrue(timeAndVenuePage.isMoreThanOneSessonAdded());
	}

	@Test(dependsOnMethods= {"verifyNextButtonOnCourseDetailsPage"}, priority=18, groups = {"regression"})
	public void verifyTheFunctionalityOfDeleteSessionButton() throws InterruptedException 
	{
		logger.info("****Starting BX_NC_TC_018_Delete_Session_Test****");

		logger.info("User should be on Times And Venue Page.");
		TimeAndVenuePage timeAndVenuePage = new TimeAndVenuePage(driver);

		logger.info("User should delete added session.");
		timeAndVenuePage.clickOnDeleteSessionButton();
		timeAndVenuePage.clickOnDeleteSessionConfirmationAsYesButton();

		logger.info("Verification of delete session button.");
		Assert.assertFalse(timeAndVenuePage.isMoreThanOneSessonAdded());
	}

	@Test(dependsOnMethods= {"verifyNextButtonOnCourseDetailsPage"}, priority=19, groups = {"regression"})
	public void verifyNextButtonOnTimesAndVenuePage() throws InterruptedException 
	{
		logger.info("****Starting BX_NC_TC_019_Fees_Page_Displayed_Test****");

		logger.info("User should be on Times And Venue Page.");
		TimeAndVenuePage timeAndVenuePage = new TimeAndVenuePage(driver);

		logger.info("User should click on next button.");
		timeAndVenuePage.clickOnNextBtn();

		logger.info("User should be on fees page.");
		FeesPage feesPage = new FeesPage(driver);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(feesPage.feesTitle));

		logger.info("Verification of Fees Page Dispalyed.");
		Assert.assertTrue(feesPage.isFeesPageDisplayed());
	}

	@Test(dependsOnMethods= {"verifyNextButtonOnTimesAndVenuePage"}, priority=20, groups = {"regression"})
	public void verifyPreviousButtonOnFeesPage() 
	{
		logger.info("****Starting BX_NC_TC_020_Previous_Button_Test****");

		logger.info("User should be on fees page.");
		FeesPage feesPage = new FeesPage(driver);
		Actions action = new Actions(driver);
		action.sendKeys(Keys.PAGE_DOWN).perform();

		logger.info("User should click on previous button.");
		feesPage.clickOnPreviousBtn();

		logger.info("User should be on Times And Venue Page.");
		TimeAndVenuePage timeAndVenuePage = new TimeAndVenuePage(driver);

		logger.info("Verification of Times and Venue Page Displayed");
		Assert.assertTrue(timeAndVenuePage.isTimeAndVenuePageDisplayed());
	}

	@Test(dependsOnMethods= {"verifyNextButtonOnTimesAndVenuePage"}, priority=21, groups = {"regression"})
	public void verifyNextButtonOnFeesPage() throws InterruptedException
	{
		logger.info("****Starting BX_NC_TC_021_Next_Button_Test****");

		logger.info("User should be on Times And Venue Page.");
		TimeAndVenuePage timeAndVenuePage = new TimeAndVenuePage(driver);

		logger.info("User should click on next button.");
		timeAndVenuePage.clickOnNextBtn();

		Thread.sleep(1000);
		logger.info("User should be on fees page.");
		FeesPage feesPage = new FeesPage(driver);
		Actions action = new Actions(driver);
		action.sendKeys(Keys.PAGE_DOWN).perform();

		Thread.sleep(1000);
		logger.info("User should click on next button.");
		feesPage.clickOnNextBtn();

		logger.info("User should be on accommodation page.");
		AccommodationPage accommodationPage = new AccommodationPage(driver);

		logger.info("Verification of Accommodation Page Displayed");
		Assert.assertTrue(accommodationPage.isAccommodationPageDisplayed());
	}

	@Test(dependsOnMethods= {"verifyNextButtonOnFeesPage"}, priority=22, groups = {"regression"})
	public void verifyPreviousButtonOnAccommodationPage() throws InterruptedException 
	{
		logger.info("**** Starting BX_NC_TC_022_Previous_Button_Test****");

		logger.info("User should be on accommodation page.");
		AccommodationPage accommodationPage = new AccommodationPage(driver);

		logger.info("User shold click on previous button.");
		accommodationPage.clickOnPreviousBtn();

		logger.info("User should be on fees page.");
		FeesPage feesPage = new FeesPage(driver);

		logger.info("Verification of Fees Page Diplayed.");
		Assert.assertTrue(feesPage.isFeesPageDisplayed());
	}

	@Test(dependsOnMethods= {"verifyNextButtonOnFeesPage"}, priority=23, groups = {"regression"})
	public void verifyAccomodationTypeIsRequiredFieldErrorMsg() throws InterruptedException 
	{
		logger.info("**** Starting BX_NC_TC_023_Accomodation_Type_Error_Msg_Test****");

		logger.info("User should be on fees page.");
		FeesPage feesPage = new FeesPage(driver);
		Actions action = new Actions(driver);
		action.sendKeys(Keys.PAGE_DOWN).perform();

		logger.info("User should click on next button.");
		feesPage.clickOnNextBtn();

		logger.info("User should be on accommodation page.");
		AccommodationPage accommodationPage = new AccommodationPage(driver);

		logger.info("User should click on next button on accomodation page.");
		accommodationPage.clickOnNextBtn();

		logger.info("Verification of accomodation type  is required field.");
		Assert.assertTrue(accommodationPage.isAccommodationTypeIsRequiredFieldErrorMsgDisplayed());
	}

	@Test(dependsOnMethods= {"verifyNextButtonOnFeesPage"}, priority=24, groups = {"regression"})
	public void verifyFeePerPersonIsRequiredFieldErrorMsg() throws InterruptedException 
	{
		logger.info("**** Starting BX_NC_TC_024_Fee_Per_Person_Error_Msg_Test****");

		logger.info("User should be on accommodation page.");
		AccommodationPage accommodationPage = new AccommodationPage(driver);

		logger.info("User should select Accommodation Type.");
		accommodationPage.clickOnAccomodationTypeDropdown();
		accommodationPage.selectAccomodationType("Single accommodation");

		logger.info("User should click on next button on accomodation page.");
		accommodationPage.clickOnNextBtn();

		logger.info("Verification of fee per person error msg.");
		Assert.assertTrue(accommodationPage.isFeePerPersonIsRequiredFieldErrorMsgDisplayed());
	}

	@Test(dependsOnMethods= {"verifyNextButtonOnFeesPage"}, priority=25, groups = {"regression"})
	public void verifyNumberOfSpotIsRequiredFieldErrorMsg() throws InterruptedException 
	{
		logger.info("**** Starting BX_NC_TC_025_Number_Of_Spot_Error_Msg_Test****");

		logger.info("User should be on accommodation page.");
		AccommodationPage accommodationPage = new AccommodationPage(driver);

		Thread.sleep(1000);
		logger.info("User should enter Fee Per Person");
		accommodationPage.enterFeePerPerson(randomNumber(3));

		logger.info("User should click on next button on accomodation page.");
		accommodationPage.clickOnNextBtn();

		logger.info("verification of numbur of spot is required field error msg.");
		Assert.assertTrue(accommodationPage.isNumberOfSpotIsRequiredFieldErrorMsgDisplayed());
	}

	@Test(dependsOnMethods= {"verifyNextButtonOnFeesPage"}, priority=26, groups = {"regression"})
	public void verifyAddAccommodationButton() throws InterruptedException 
	{
		logger.info("**** Starting BX_NC_TC_026_Add_Accomodation_Test****");

		logger.info("User should be on accommodation page.");
		AccommodationPage accommodationPage = new AccommodationPage(driver);

		logger.info("User should enter Number Of Spot.");
		Thread.sleep(1000);
		accommodationPage.enterNumberOfSpot(randomNumber(2));

		logger.info("User should add new accommodation type.");
		accommodationPage.clickOnAddAccomodationBtn();
		accommodationPage.clickOnNewAccomodationTypeDropdown();
		Thread.sleep(1000);
		accommodationPage.selectAccomodationType("Family housing");
		Thread.sleep(1000);
		accommodationPage.enterNewFeePerPerson(randomNumber(3));
		Thread.sleep(1000);
		accommodationPage.enterNewNumberOfSpot(randomNumber(2));

		logger.info("Verification of new accomodation is added.");
		Assert.assertTrue(accommodationPage.isDeleteButtonIsDisplayed());
	}
	@Test(dependsOnMethods= {"verifyNextButtonOnFeesPage"}, priority=27, groups = {"regression"})
	public void verifyDeleteAccommodationButton() throws InterruptedException 
	{
		logger.info("**** Starting BX_NC_TC_027_Delete_Accomodation_Test****");

		logger.info("User should be on accommodation page.");
		AccommodationPage accommodationPage = new AccommodationPage(driver);

		logger.info("User should delete new accommodation type.");
		accommodationPage.clickOnDeleteAccomodationBtn();
		accommodationPage.clickOnDeleteAccomodationAsYesBtn();

		logger.info("Verification of New Accomodation is deleted.");
		Assert.assertTrue(accommodationPage.isNewAccmmodationDeleted());
	}

	@Test(dependsOnMethods= {"verifyNextButtonOnFeesPage"}, priority=28, groups = {"regression"})
	public void verifyNextButtonOnAccommodationPage() throws InterruptedException 
	{
		logger.info("**** Starting BX_NC_TC_028_Next_Button_Test****");

		logger.info("User should be on accommodation page.");
		AccommodationPage accommodationPage = new AccommodationPage(driver);

		logger.info("User should click on next button.");
		accommodationPage.clickOnNextBtn();

		logger.info("User should be on contact info page.");
		ContactInfoPage contactInfoPage = new ContactInfoPage(driver);

		logger.info("Verification of ContactInfo Page Diplayed.");
		Assert.assertTrue(contactInfoPage.isContactNameFieldDisplayed());
	}

	@Test(dependsOnMethods= {"verifyNextButtonOnAccommodationPage"}, priority=29, groups = {"regression"})
	public void verifyPrevoiusButtonOnContactInfoPage() throws InterruptedException 
	{
		logger.info("**** Starting BX_NC_TC_029_Previous_Button_Test****");

		logger.info("User should be on contact info page.");
		ContactInfoPage contactInfoPage = new ContactInfoPage(driver);

		logger.info("User should click on previous button");
		contactInfoPage.clickOnPreviousButton();

		logger.info("User should be on accommodation page.");
		AccommodationPage accommodationPage = new AccommodationPage(driver);

		logger.info("Verification of previous button on contact info page..");
		Assert.assertTrue(accommodationPage.isAccommodationPageDisplayed());
	}
	
	@Test(dependsOnMethods= {"verifyNextButtonOnAccommodationPage"}, priority=30, groups = {"regression"})
	public void verifyEmailIsARequiredField() throws InterruptedException 
	{
		logger.info("**** Starting BX_NC_TC_030_Email_Required_Field_Test****");

		logger.info("User should be on accommodation page.");
		AccommodationPage accommodationPage = new AccommodationPage(driver);

		logger.info("User should click on next button.");
		accommodationPage.clickOnNextBtn();
		
		logger.info("User should be on contact info page.");
		ContactInfoPage contactInfoPage = new ContactInfoPage(driver);

		logger.info("User should click review details button.");
		contactInfoPage.clickOnReviewDetailsButton();

		Thread.sleep(1000);
		logger.info("verification of Email is Reuired Field");
		Assert.assertTrue(contactInfoPage.contactEmailRequiredFieldErrorMsgIsDisplayed());
	}

	@Test(dependsOnMethods= {"verifyNextButtonOnAccommodationPage"}, priority=31, groups = {"regression"})
	public void verifyAddContactOnContactInfoPage() throws InterruptedException 
	{
		logger.info("**** Starting BX_NC_TC_031_Add_Contact_Test****");

		logger.info("User should be on contact info page.");
		ContactInfoPage contactInfoPage = new ContactInfoPage(driver);

		logger.info("User should enter contact name.");
		contactInfoPage.enterContactName(randomString());

		logger.info("User should enter contact email.");
		contactInfoPage.enterContactEmail(randomGmail());

		logger.info("User should enter contact number.");
		contactInfoPage.enterContactNumber(randomNumber(10));

		logger.info("User should click on add contact button.");
		contactInfoPage.clickOnAddContactButton();

		logger.info("Verification of Add Contact.");
		Assert.assertTrue(contactInfoPage.isNewContactAdded());
	}

	@Test(dependsOnMethods= {"verifyNextButtonOnAccommodationPage"}, priority=32, groups = {"regression"})
	public void verifyDeleteContactOnContactInfoPage() throws InterruptedException 
	{
		logger.info("**** Starting BX_NC_TC_032_Delete_Contact_Test****");

		logger.info("User should be on contact info page.");
		ContactInfoPage contactInfoPage = new ContactInfoPage(driver);

		logger.info("User should click On delete contact button.");
		contactInfoPage.clickOnDeleteContactButton();
		contactInfoPage.clickOnDeleteContactAsYesBtn();

		logger.info("Verification of delete contact.");
		Assert.assertTrue(contactInfoPage.isNewContactDeleted());
	}

	@Test(dependsOnMethods= {"verifyNextButtonOnAccommodationPage"}, priority=33, groups = {"regression"})
	public void verifyReviewDetailsButtonOnContactInfoPage() throws InterruptedException 
	{
		logger.info("**** Starting BX_NC_TC_033_Review_Details_Button_Test****");

		logger.info("User should be on contact info page.");
		ContactInfoPage contactInfoPage = new ContactInfoPage(driver);

		logger.info("User should enter contact name.");
		contactInfoPage.enterContactName(randomString());

		logger.info("User should click on Review Details button.");
		contactInfoPage.clickOnReviewDetailsButton();

		logger.info("User should be on Review Details page.");
		ReviewDetailsPage reviewDetailsPage = new ReviewDetailsPage(driver);

		logger.info("verification of Review Details Button on Contact Info Page");
		Assert.assertTrue(reviewDetailsPage.isReviewDetailsPageDiplayed());
	}

	@Test(dependsOnMethods= {"verifyReviewDetailsButtonOnContactInfoPage"}, priority=34, groups = {"regression"})
	public void verifyEditBoxesOnReviewDetailsPage() throws InterruptedException 
	{
		logger.info("**** Starting BX_NC_TC_034_Edit_Box_Test****");

		logger.info("User should be on Review Details page.");
		ReviewDetailsPage reviewDetailsPage = new ReviewDetailsPage(driver);

		logger.info("verification of edit boxes on Review Details Page");
		Actions action = new Actions(driver);
		action.sendKeys(Keys.PAGE_UP).perform();
		Thread.sleep(1000);
		Assert.assertTrue(reviewDetailsPage.verifyEditBoxes());
	}

	@Test(dependsOnMethods= {"verifyReviewDetailsButtonOnContactInfoPage"}, priority=35, groups = {"regression"})
	public void verifyCreationOfNewCourse() throws InterruptedException 
	{
		logger.info("**** Starting BX_NC_TC_035_New_Course_Creation_Test****");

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
