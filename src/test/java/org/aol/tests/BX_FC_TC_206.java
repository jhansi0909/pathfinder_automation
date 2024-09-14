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

public class BX_FC_TC_206 extends BaseClass {
	@Test(groups = { "sanity", "regression", "master" })
	public void verifyProgramTypesFunctionalityFilter() throws InterruptedException {
		logger.info("**** Starting BX_FC_TC_206_verifyProgramTypesFunctionalityFilter  ****");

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

		findCoursePage.clickOnSelectCoursetype();

		String selectedCourseType = findCoursePage.selectFirstCourse();
		
		findCoursePage.clickOnApplyButton();
		
		Thread.sleep(3000);
		
		// Assert method to check the course type presence or the no courses message
		Assert.assertTrue(findCoursePage.isExcepectedCourseType(selectedCourseType));
	}
}