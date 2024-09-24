package org.aol.tests;

import java.io.IOException;
import java.time.Duration;

import org.aol.pages.CourseDetailsPage_2;
import org.aol.pages.EditCoursePage;
import org.aol.pages.FindCoursePage;
import org.aol.pages.LoginPage;
import org.aol.testbase.BaseClass;
import org.aol.utilities.ReadDataFromExcel;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BX_EC_TC_301 extends BaseClass
{
	@Test(groups = {"regression"})
	public void verifyeditCoursePage() throws InterruptedException, IOException 
	{
		logger.info("**** Starting BX_EC_TC_301_Edit_Course_Test  ****");
		
		logger.info("User should be on login page.");
		LoginPage loginPage = new LoginPage(driver);

		logger.info("User should enter email id in email field.");
		loginPage.enterEmail(properties.getProperty("teacherEmail"));

		logger.info("User should enter password in password field.");
		loginPage.enterPassword(properties.getProperty("teacherPass"));

		logger.info("User should click on login button.");
		loginPage.clickOnLoginBtn();
		
		logger.info("User should be on Find Course Page.");
		FindCoursePage findCoursePage = new FindCoursePage(driver);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(findCoursePage.findCourseHeading));
		
		logger.info("Verification of the find course is displayed.");
		Assert.assertTrue(findCoursePage.isFindCoursePageDisplayed());
		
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
		
		logger.info("User should click on Action Button");
		courseDetailsPage_2.clickOnActionButton();
		
		logger.info("User should select Edit Course Option.");
		courseDetailsPage_2.selectAction("Edit Course");
		
		logger.info("User should be on edit course Page.");
		EditCoursePage editCoursePage = new EditCoursePage(driver);
		
		logger.info("Verification of the Edit Course review details page is displayed.");
		Assert.assertTrue(editCoursePage.isReviewDetailsPageDiplayed());
		
		logger.info("User should clicked on basic course details");
		editCoursePage.clickOnBasicDetails();
		Thread.sleep(1000);
		
		logger.info("Verification of the organization dropdown is Enabled or Disabled");
		Assert.assertTrue(editCoursePage.isOrganizationButtonEnabled());
		
		logger.info("User should clicked on cancel and back to course details page");
		editCoursePage.clickOnCancelButton();
		Thread.sleep(1000);
		
		logger.info("User should clicked on Edit course details");
		editCoursePage.clickOnEditCourseDetails();
		
		logger.info("Verification of the Course type dropdown is Enabled or Disabled");
		Assert.assertTrue(editCoursePage.isCourseTypeDropdownEnabled());
		
		
		logger.info("User should clicked on Edit course details");
		String actualMaxcapacity = editCoursePage.getMaxCapacity();
		
		logger.info("User should clicked on maxCapacity field");
		editCoursePage.clickOnMaxCapacity();
		
		Thread.sleep(2000);
		logger.info("User should clear the max capacity value on Edit course details");
		editCoursePage.clearMaxCapacity();
		
		logger.info("Sending new value to the Max Capacity input field");
		editCoursePage.MaxCapacity((properties.getProperty("expMaxCapacity")));
		
		logger.info("user should save the new maxcapacity value");
		editCoursePage.clickOnSaveButton();
		
		logger.info("User should clicked on Edit course details");
		editCoursePage.clickOnEditCourseDetails();
		
		logger.info("User should clicked on Edit course maxCapacity with new value ");
		String expMaxcapacity = editCoursePage.getMaxCapacity();
		
		logger.info("user verifing the edited details");
		Assert.assertNotEquals("Values should not be equal!", expMaxcapacity, actualMaxcapacity);
		
		logger.info("user should back to edit the course page");
		editCoursePage.clickOnCancelButton();
		
		logger.info("User should clicked on Edit course details of venue");
		editCoursePage.clickOnTimeandVenue();
		
		Thread.sleep(3000);
		logger.info("User verify the actual venue of announced course");
		String actualVenue =editCoursePage.verifySelectedVenue();
		
		System.out.println("ActVenue" +actualVenue);
	
		Thread.sleep(2000);
		logger.info("User should clicked on View all venue button ");
    	editCoursePage.clickOnViewAllButton();
    	
    	Thread.sleep(2000);
    	logger.info("User should selected the new venue on edit course");
    	editCoursePage.selectNewVenue();
    	
    	logger.info("user should save the newVenue");
		editCoursePage.clickOnVenueSaveButton();
		
		logger.info("User verify the expected venue of edited ");
		String expVenue =editCoursePage.verifySelectedNewVenue();
		
		logger.info("user verifing the edited details");
		Assert.assertNotEquals("Values should not be equal!", expVenue, actualVenue);
	
		System.out.printf("expvalue" +expVenue, "actualVenue" +actualVenue);
		
		logger.info("user should save the NewVenue");
		editCoursePage.clickOnSaveButton();
		
		logger.info("User should clicked on FeeInformation details Page");
		editCoursePage.clickOnFeesInformation();
		
		Thread.sleep(10000);
		
		logger.info("Verification of the Course type dropdown is Enabled or Disabled");
		Assert.assertTrue(editCoursePage.isFeeDispalyed());
		
		logger.info("user should save the NewVenue");
		editCoursePage.clickOnSaveButton();
		
		Thread.sleep(10000);
		
	}
}
