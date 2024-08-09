package org.aol.tests;

import org.aol.pages.BasicDetailsPage;
import org.aol.pages.CourseDetailsPage;
import org.aol.pages.HomePage;
import org.aol.pages.LoginPage;
import org.aol.testbase.BaseClass;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class ZCF_TC_002_BX_Course_NewCourse extends BaseClass
{
  @Test(groups = {"Sanity", "Regression", "Master"})
  public void verifyLoginWithValidCredentials() throws InterruptedException 
  {
	  SoftAssert softAssert = new SoftAssert();
	  
	  logger.info("**** Starting TC_002_New_Course_Creation_Test  ****");
	  
	  logger.info("User is on login page");
	  LoginPage loginPage = new LoginPage(driver);
	  
	  logger.info("Verifaction of visibility of login page");
	  softAssert.assertTrue(loginPage.isLoginPageDisplayed());
	  logger.info("login page displayed");
	  
	  logger.info("User entering email.");
	  loginPage.enterEmail(properties.getProperty("teacherEmail"));
	  
	  logger.info("User entering password.");
	  loginPage.enterPassword(properties.getProperty("teacherPass"));
	  
	  logger.info("User clicked on login Button.");
	  loginPage.clickOnLoginBtn();
	  
	  Thread.sleep(5000);
	  //driver.navigate().refresh();
	  //Thread.sleep(3000);
	  
	  logger.info("User is on Home Page.");
	  HomePage homePage = new HomePage(driver);
	  
	  //logger.info("Verifaction of visibility of home page");
	  //softAssert.assertTrue(homePage.isHomePageDisplayed());
	  //logger.info("home page displayed");
	  
	  logger.info("User clicked on Course Link.");
	  homePage.clickOnCourseLink();
	  
	  logger.info("User clicked on New Course Link.");
	  homePage.clickOnNewCourseLink();
	  Thread.sleep(10000);
	  
	  BasicDetailsPage basicDetailsPage = new BasicDetailsPage(driver);
	  
	  logger.info("Verifaction of visibility of basic Details Page");
	  softAssert.assertTrue(basicDetailsPage.isBasicDetailsDisplayed());
	  logger.info("basic details page displayed");
	  
	  logger.info("User clicked on Teaching This Course Radio Button");
	  basicDetailsPage.clickOnTeachingThisCourseRadioBtn();
	  Thread.sleep(3000);
	  
	  logger.info("User Selecting the orgnization");
	  Select selectOrgnization = new Select(basicDetailsPage.selectOrgnizationDropDown);
	  selectOrgnization.selectByVisibleText("Art of Living Foundation Canada");
	  
	  logger.info("User click on the next button");
	  basicDetailsPage.clickOnNextBtn();
	  Thread.sleep(3000);
	  
	  logger.info("Verifaction of visibility of course Details Page");
	  CourseDetailsPage courseDetailsPage = new CourseDetailsPage(driver);
	  courseDetailsPage.isCourseDetailsPageDisplayed();
	  logger.info("course details page displayed");
	  
	  logger.info("User click on the next button");
	  basicDetailsPage.clickOnNextBtn();
	  
	  
	  
	  softAssert.assertAll();
  }
}
