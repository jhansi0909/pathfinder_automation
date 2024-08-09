package org.aol.tests;

import java.time.Duration;

import org.aol.pages.HomePage;
import org.aol.pages.LoginPage;
import org.aol.testbase.BaseClass;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BX_LF_TC_001 extends BaseClass
{
	@Test(groups = {"sanity", "regression", "master"})
	public void verifyLoginWithValidCredentials()
	{
		logger.info("**** Starting BX_LF_TC_001_Login_Test  ****");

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

		logger.info("Verifaction of visibility of home page");
		boolean status = homePage.isHomePageDisplayed();
		logger.info("home page displayed");
		Assert.assertTrue(status);
	}
}
