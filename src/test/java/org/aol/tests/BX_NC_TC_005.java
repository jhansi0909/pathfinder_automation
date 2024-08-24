package org.aol.tests;

import java.time.Duration;

import org.aol.pages.BasicDetailsPage;
import org.aol.pages.CourseDetailsPage;
import org.aol.pages.HomePage;
import org.aol.pages.LoginPage;
import org.aol.testbase.BaseClass;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BX_NC_TC_005 extends BaseClass
{
	@Test(groups = {"regression"})
	public void verifyAtLeast2TeachersRequiredErrorMsgForCoTeaching() throws InterruptedException
	{
		logger.info("**** Starting BX_NC_TC_005_Co-Teaching_Required_2_Teachers_Test  ****");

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
		wait.until(ExpectedConditions.visibilityOf(homePage.homeHeading));

		logger.info("User should click on courses link.");
		wait.until(ExpectedConditions.visibilityOf(homePage.courseLink));
		homePage.clickOnCourseLink();

		logger.info("User should click on new course link.");
		homePage.clickOnNewCourseLink();
		
		logger.info("User should be on Basic Details Page.");
		BasicDetailsPage basicDetailsPage = new BasicDetailsPage(driver);
		wait.until(ExpectedConditions.visibilityOf(basicDetailsPage.basicDetailsHeading));

		logger.info("User should click on Co-Teaching This Course Radio Button.");
		basicDetailsPage.clickOnCoTeachingThisCourseRadioBtn();
		
		logger.info("User should select the organization.");
		basicDetailsPage.clickOnSelectOrgnizationBtn();
		basicDetailsPage.clickOnAOLFoundationCanada();
		
		scrollIntoView(basicDetailsPage.nextBtn);
		
		logger.info("User should click on the next button.");
		basicDetailsPage.clickOnNextBtn();
		
		logger.info("User should be on Course Details Page.");
		CourseDetailsPage courseDetailsPage = new CourseDetailsPage(driver);
		
		logger.info("User should select Course Type");
		courseDetailsPage.clickOnCourseTypeDropdownBtn();
		courseDetailsPage.clickOnSahajSamadhiMeditation();
		
		logger.info("User should scroll down to next button.");
		scrollIntoView(basicDetailsPage.nextBtn);
		
		logger.info("User should click on the next button");
		courseDetailsPage.clickOnNextBtn();
		
		Thread.sleep(1000);
		Assert.assertTrue(courseDetailsPage.isAtLeast2TeachersRequiredErrorMsgDisplayed());
	}
}
