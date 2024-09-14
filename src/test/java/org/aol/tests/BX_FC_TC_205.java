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

public class BX_FC_TC_205 extends BaseClass {
	@Test(groups = { "sanity", "regression", "master" })
	public void verifyCalenderFunctionalityFilteredData() throws InterruptedException {
		logger.info("**** Starting BX_FC_TC_205_verifyCalenderFunctionalityFilteredData  ****");

		// Login
		logger.info("User is on login page");
		LoginPage loginPage = new LoginPage(driver);

		logger.info("User entering email.");
		loginPage.enterEmail(properties.getProperty("teacherEmail"));

		logger.info("User entering password.");
		loginPage.enterPassword(properties.getProperty("teacherPass"));

		logger.info("User clicked on login Button.");
		loginPage.clickOnLoginBtn();

		// Navigate to Find Course Page
		logger.info("User is on Home.");
		HomePage homePage = new HomePage(driver);

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(homePage.homeHeading));

		FindCoursePage findCoursePage = new FindCoursePage(driver);

		logger.info("User clicked on Course Link.");
		wait.until(ExpectedConditions.visibilityOf(homePage.courseLink));
		homePage.clickOnCourseLink();

		logger.info("User clicked on Find Course Link.");
		homePage.clickOnFindCourseLink();

		Thread.sleep(3000); // Wait for the Find Course Page to load

		logger.info("click on select date range to open the calender");
		findCoursePage.clickOnSelectDateRange();

		logger.info("select the start date from the calender");
		findCoursePage.selectStartDateFromCalender();

		logger.info("select the end date from the calender");
		findCoursePage.selectEndDateFromCalender();
		Thread.sleep(5000);

		findCoursePage.clickOnApplyButtonCalender();

		logger.info("User clicked on Apply Button");
		findCoursePage.clickOnApplyButton();
		Thread.sleep(2000);

		// Assert method to check the courses b/w date range presence or the no courses message
		Assert.assertTrue(findCoursePage.isDateRangeWithinSelectedRange(15, 20));
	}
}