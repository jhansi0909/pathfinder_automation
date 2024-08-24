package org.aol.tests;

import java.time.Duration;

import org.aol.pages.FindCoursePage;
import org.aol.pages.HomePage;
import org.aol.pages.LoginPage;
import org.aol.testbase.BaseClass;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BX_FC_TC_201 extends BaseClass
{
	@Test(groups = {"regression"})
	public void verifyCourseIdIsAHyperlink() throws InterruptedException 
	{
		logger.info("**** Starting BX_FC_TC_201_Course_ID_Is_A_Hyperlink_Test  ****");
		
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
		
		logger.info("User should click on course link.");
		wait.until(ExpectedConditions.visibilityOf(homePage.courseLink));
		homePage.clickOnCourseLink();

		logger.info("User should clicked on Find Course Link.");
		homePage.clickOnFindCourseLink();
		
		logger.info("User should be on Find Course Page.");
		FindCoursePage findCoursePage = new FindCoursePage(driver);
		
		logger.info("Verification of the find course is displayed.");
		Assert.assertTrue(findCoursePage.isFindCoursePageDisplayed());
		
		Thread.sleep(2000);
		logger.info("Verification of the course id is hyperlink");
		Assert.assertTrue(findCoursePage.isCourseIdHyperlink());
		
	}
}
