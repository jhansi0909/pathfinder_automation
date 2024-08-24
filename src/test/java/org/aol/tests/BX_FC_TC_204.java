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

public class BX_FC_TC_204 extends BaseClass
{
	
	@Test(groups = {"sanity", "regression", "master"})
	public void verifySearchFunctionality() throws InterruptedException
	{
		logger.info("**** Starting BX_FC_TC_204_verifySearchFunctionality  ****");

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

		FindCoursePage findCoursePage = new FindCoursePage(driver);
		
		Thread.sleep(2000);
		logger.info("User clicked on Course Link.");
		wait.until(ExpectedConditions.visibilityOf(homePage.courseLink));
		homePage.clickOnCourseLink();	

		logger.info("User clicked on Find Course Link.");
		homePage.clickOnFindCourseLink();
		
		Thread.sleep(3000);	
		logger.info("User entering course id in search input field.");
		findCoursePage.enterCourseID(properties.getProperty("courseID"));
		
		Assert.assertTrue(findCoursePage.isFindCoursePageDisplayed());
		logger.info("User Clicks on Apply Button");
		findCoursePage.clickOnApplyButton();
		
		logger.info("User verify the filtered data");
		findCoursePage.clickOnApplyButton();
		
		Thread.sleep(3000);	
	}
}
