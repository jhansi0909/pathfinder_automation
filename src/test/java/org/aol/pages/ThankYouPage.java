package org.aol.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ThankYouPage extends BasePage
{
	public ThankYouPage(WebDriver driver)
	{
		super(driver);
	}

	/************************* Elements *************************/

	@FindBy(xpath="//p[contains(text(),'Thank you')]")
	public WebElement thankYouMsg;
	
	@FindBy(xpath="//p[text()='Registration ID']//span")
	public WebElement registrationID;
	
	@FindBy(xpath="//p[text()='Transaction Id']//span")
	public WebElement transactionID;
	
	@FindBy(xpath="//p[text()='Amount']//span")
	public WebElement registrationAmount;
	
	@FindBy(xpath="//p[text()='Payment Method']//span")
	public WebElement paymentMethod;
	
	/************************* Actions *************************/

	public boolean isThankYoutPageDiplayed()
	{
		if(thankYouMsg.isDisplayed()) 
		{
			return true;
		}
		return false;
	}
	
	public String getRegistrationID()
	{
		return registrationID.getText();
	}
	public String getTransactionID()
	{
		return transactionID.getText();
	}
	public String getRegistrationAmount()
	{
		return registrationAmount.getText();
	}
	public String getPaymentMethod()
	{
		return paymentMethod.getText();
	}
}
