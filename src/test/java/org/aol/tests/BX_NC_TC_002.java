package org.aol.tests;

import java.time.Duration;

import org.aol.pages.BasicDetailsPage;
import org.aol.pages.HomePage;
import org.aol.pages.LoginPage;
import org.aol.testbase.BaseClass;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BX_NC_TC_002 extends BaseClass
{
	@Test(groups = {"sanity", "regression", "master"})
	public void verifyTeachingThisCourseField() throws InterruptedException 
	{
		logger.info("**** Starting BX_NC_TC_002_Teaching_Field_Test  ****");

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

		logger.info("Verification of Teaching This Course Field");

		Assert.assertTrue(basicDetailsPage.verifyTeachingThisCourseFieldIsDisplayed());
		basicDetailsPage.clickOnTeachingThisCourseRadioBtn();
		Assert.assertTrue(basicDetailsPage.verifyTeachingThisCourseFieldIsSelected(),"Teaching this Course Fileld is not Selected.");

	}
}
