package org.aol.tests;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.aol.pages.BasicDetailsPage;
import org.aol.pages.HomePage;
import org.aol.pages.LoginPage;
import org.aol.testbase.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BX_NC_TC_006 extends BaseClass
{
	@Test(groups = {"sanity", "regression", "master"})
	public void verifyOrganizations() throws InterruptedException
	{
		logger.info("**** Starting BX_NC_TC_006_Organization_dropdown_Test  ****");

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

		List<String> expListOfOrganizarions = new ArrayList<String>();
		expListOfOrganizarions.add("");
		expListOfOrganizarions.add("Art of Living Foundation Canada");
		expListOfOrganizarions.add("Centre International l'Art de Vivre - Canada");

		Thread.sleep(2000);
		logger.info("User Selecting the orgnization");
		Select selectOrgnization = new Select(basicDetailsPage.selectOrgnizationDropDown);
		List<WebElement> organizarions = selectOrgnization.getOptions();

		List<String> actListOfOrganizarions = new ArrayList<String>(); 
		for
		(WebElement organization : organizarions) 
		{
			actListOfOrganizarions.add(organization.getText()); 
		}
		
		Assert.assertEquals(actListOfOrganizarions, expListOfOrganizarions);
	}
}
