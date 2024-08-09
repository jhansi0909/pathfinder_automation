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
	@Test(groups = {"sanity", "regression", "master"})
	public void verifyCourseIdHyperlink() throws InterruptedException 
	{
		logger.info("User is on login page");
		LoginPage loginPage = new LoginPage(driver);

		logger.info("User entering email.");
		loginPage.enterEmail(properties.getProperty("teacherEmail"));

		logger.info("User entering password.");
		loginPage.enterPassword(properties.getProperty("teacherPass"));

		logger.info("User clicked on login Button.");
		loginPage.clickOnLoginBtn();
        Thread.sleep(5000);
		logger.info("User is on Home.");
		HomePage homePage = new HomePage(driver);

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(homePage.homeHeading));
		Assert.assertTrue(homePage.isHomePageDisplayed());
		
		Thread.sleep(2000);
		logger.info("User clicked on Course Link.");
		wait.until(ExpectedConditions.visibilityOf(homePage.courseLink));
		homePage.clickOnCourseLink();

		logger.info("User clicked on Find Course Link.");
		homePage.clickOnFindCourseLink();
		
		FindCoursePage findCoursePage = new FindCoursePage(driver);
		Assert.assertTrue(findCoursePage.isFindCoursePageDisplayed());
		
		logger.info("User verify the course id is hyperlink");
		findCoursePage.isCourseIdHyperlink();
		
		logger.info("User clicked on Course Id hyper Link.");
		findCoursePage.clickOnCourseIdHyperlink();
		
		Thread.sleep(5000);
	}
}
