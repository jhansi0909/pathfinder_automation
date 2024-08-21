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
	@Test(groups = {"sanity", "regression", "master"})
	public void verifyAtLeast2TeachersRequiredErrorMsgForCoTeaching() throws InterruptedException
	{
		logger.info("**** Starting BX_NC_TC_005_Co-Teaching_Required_2_Teachers_Test  ****");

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

		logger.info("User clicked on CoTeaching This Course Radio Button");
		basicDetailsPage.clickOnCoTeachingThisCourseRadioBtn();
		
		Thread.sleep(1000);
		logger.info("User Selecting the orgnization");
		basicDetailsPage.clickOnSelectOrgnizationBtn();
		basicDetailsPage.clickOnAOLFoundationCanada();
		
		scrollIntoView(basicDetailsPage.nextBtn);
		
		Thread.sleep(1000);
		logger.info("User click on the next button");
		basicDetailsPage.clickOnNextBtn();
		
		logger.info("User is on Course Details Page.");
		CourseDetailsPage courseDetailsPage = new CourseDetailsPage(driver);
		
		Thread.sleep(1000);
		logger.info("User Select Course Type");
		courseDetailsPage.clickOnCourseTypeDropdownBtn();
		courseDetailsPage.clickOnSahajSamadhiMeditation();
		
		Thread.sleep(1000);
		scrollIntoView(basicDetailsPage.nextBtn);
		logger.info("User click on the next button");
		courseDetailsPage.clickOnNextBtn();
		
		Thread.sleep(1000);
		Assert.assertTrue(courseDetailsPage.isAtLeast2TeachersRequiredErrorMsgDisplayed());
	}
}
