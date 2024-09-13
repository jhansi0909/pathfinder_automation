package org.aol.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class CompleteYourPaymentPage extends BasePage
{
	public CompleteYourPaymentPage(WebDriver driver)
	{
		super(driver);
	}

	/************************* Elements *************************/

	@FindBy(xpath="//p[text()='Complete your Payment']")
	public WebElement completeYourPaymentMsg;
	
	@FindBy(xpath="//input[@id='Field-numberInput']")
	public WebElement cardNumberField;
	
	@FindBy(xpath="//input[@id='Field-expiryInput']")
	public WebElement cardExpiryField;
	
	@FindBy(xpath="//input[@id='Field-cvcInput']")
	public WebElement cardCVCField;
	
	@FindBy(xpath="//select[@name='country']")
	public WebElement countryDropdown;
	
	@FindBy(xpath="//button[contains(text(),'Pay')]")
	public WebElement payButton;
	
	@FindBy(xpath="(//iframe[contains(@name,'privateStripeFrame')])[1]")
	public WebElement frameElement;

	
	
	/************************* Actions *************************/

	public boolean isCompleteYourPaymentPageDiplayed()
	{
		if(completeYourPaymentMsg.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	public void enterCardNumber(String value)
	{
		cardNumberField.sendKeys(value);
	}
	public void enterCardExpiryDate(String value)
	{
		cardExpiryField.sendKeys(value);
	}
	public void enterCardCVCNumber(String value)
	{
		cardCVCField.sendKeys(value);
	}
	public void selectCountry(String value)
	{
		Select select = new Select(countryDropdown);
		select.selectByVisibleText(value);
	}
	public void ClickOnCountryDropdown()
	{
		countryDropdown.click();
	}
	public void ClickOnPayButton()
	{
		payButton.click();
	}
}
