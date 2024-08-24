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

public class BX_NC_TC_003 extends BaseClass
{
	@Test(groups = {"regression"})
	public void verifyCoTeachingThisCourse() 
	{
		logger.info("**** Starting BX_NC_TC_003_Co-Teaching_This_Course_Radio_Button_Test  ****");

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

		logger.info("Verification of co-teaching this course radio button.");
		Assert.assertTrue(basicDetailsPage.verifyCoTeachingThisCourseFieldIsDisplayed());
		basicDetailsPage.clickOnCoTeachingThisCourseRadioBtn();
		Assert.assertTrue(basicDetailsPage.verifyCoTeachingThisCourseFieldIsSelected(),"CoTeaching this Course Fileld is not Selected.");

	}
}
