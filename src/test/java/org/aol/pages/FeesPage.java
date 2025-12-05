package org.aol.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

public class FeesPage extends BasePage
{
	public FeesPage(WebDriver driver)
	{
		super(driver);
	}

	/************************* Elements *************************/

	@FindBy(xpath="//p[text()='Fees']")
	public WebElement feesTitle;
	
	@FindBy(xpath="//p[text()='Standard']")
	public WebElement selectStandard;
	
	@FindBy(xpath="//p[text()='Adaptive']")
	public WebElement selectAdaptive;

	@FindBy(xpath="//div[contains(text(),'There is no price set')]")
	public WebElement NoPriceSetForCurrentSettingsMsg;

	@FindBys(@FindBy(xpath="//div[@role='option']")) 
	List<WebElement> listOfStates;

	@FindBys(@FindBy(xpath="//input[@type='checkbox']")) 
	List<WebElement> listOfCheckboxes;

	@FindBy(xpath="(//button[@role='checkbox'])[1]")
	public WebElement enableEarlyBirdFeesCheckBox;

	@FindBy(xpath="(//button[@role='checkbox'])[2]")
	public WebElement regularFeesCheckBox;

	@FindBy(xpath="(//button[@role='checkbox'])[3]")
	public WebElement studentFeesCheckBox;

	@FindBy(xpath="(//button[@role='checkbox'])[4]")
	public WebElement repeaterFeesCheckBox;

	@FindBy(xpath="(//button[@role='checkbox'])[5]")
	public WebElement seniorCitizenFeesCheckBox;

	@FindBy(xpath="//th[text()='Total Early bird Fees (undefined)']")
	public WebElement totalEarlyBirdFeesHeading;

	@FindBy(xpath="//p[text()='Early bird cut-off period']")
	public WebElement earlyBirdCutOffPeriod;

	@FindBy(xpath="//button[text()='Previous']") 
	WebElement previousBtn;

	@FindBy(xpath="//button[text()='Next']") 
	public WebElement nextBtn;

	@FindBy(xpath="(//td)[5]//div") 
	public WebElement selectedRegularTotalFee;

	@FindBy(xpath="(//td)[10]//div") 
	public WebElement selectedStudentTotalFee;

	@FindBy(xpath="(//td)[15]//div") 
	public WebElement selectedRepeaterTotalFee;



	/************************* Actions *************************/

	public boolean isFeesPageDisplayed()
	{
		if(feesTitle.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	
	public void clickOnAdaptiveFee()
	{
		selectAdaptive.click();
	}

	public boolean isNoPriceSetMsgDisplayed()
	{
		if(NoPriceSetForCurrentSettingsMsg.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public boolean isAllFeesTypeCheckboxesSelectedByDefalt()
	{
		for (WebElement checkBox : listOfCheckboxes) 
		{
			if(checkBox.isSelected()) 
			{
				return true;
			}
		}
		return false;
	}
	public boolean isRegularFeesCheckboxDisabled()
	{
		if(regularFeesCheckBox.isEnabled()) 
		{
			return false;
		}
		return true;
	}
	public void clickOnEarlyBirdFeeCheckbox()
	{
		enableEarlyBirdFeesCheckBox.click();
	}
	public void clickOnStudentFeeCheckbox()
	{
		studentFeesCheckBox.click();
	}
	public void clickOnRepeaterFeeCheckbox()
	{
		repeaterFeesCheckBox.click();
	}
	public void clickOnSeniorCitizenFeeCheckbox()
	{
		seniorCitizenFeesCheckBox.click();
	}
	public void clickOnAllFeeCheckboxExceptRegularFee() 
	{

		clickOnEarlyBirdFeeCheckbox();
		clickOnStudentFeeCheckbox();
		clickOnRepeaterFeeCheckbox();
		clickOnSeniorCitizenFeeCheckbox();
	}
	public boolean isAllFeesTypeCheckboxesDeSelectedExceptRegularFee()
	{
		if(enableEarlyBirdFeesCheckBox.isSelected()) 
		{
			return false;
		}
		else if(studentFeesCheckBox.isSelected()) 
		{
			return false;
		}
		else if(repeaterFeesCheckBox.isSelected()) 
		{
			return false;
		}
		else if(seniorCitizenFeesCheckBox.isSelected()) 
		{
			return false;
		}
		else 
		{
			return true;
		}
	}
	public boolean isEarlyBirdFeesOptionDisplayed()
	{
		if(totalEarlyBirdFeesHeading.isDisplayed()) 
		{
			return true;
		}
		else if(earlyBirdCutOffPeriod.isDisplayed()) 
		{
			return true;
		}
		else 
		{
			return false;
		}
	}
	public void clickOnPreviousBtn()
	{
		previousBtn.click();
	}
	public void clickOnNextBtn()
	{
		nextBtn.click();
	}
	public String selectedRegularTotalFee()
	{
		return selectedRegularTotalFee.getText();
	}
	public String selectedStudentTotalFee()
	{
		return selectedStudentTotalFee.getText();
	}
	public String selectedRepeaterTotalFee()
	{
		return selectedRepeaterTotalFee.getText();
	}
}
