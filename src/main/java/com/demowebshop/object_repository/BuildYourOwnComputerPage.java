package com.demowebshop.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BuildYourOwnComputerPage {
public WebDriver driver;
	
	public  BuildYourOwnComputerPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements( driver,this);
	}
	@FindBy(id = "product_attribute_16_3_6_19")
	private WebElement hDD400GBRadioButton;
	
	@FindBy(id = "add-to-cart-button-16")
	private WebElement addToCartButton;

	public WebElement getHDD400GBRadioButton() 
	{
		return hDD400GBRadioButton;
	}

	public WebElement getAddToCartButton() 
	{
		return addToCartButton;
	}
	
	//business logic
	public void Select400HddOptions()
	{
		hDD400GBRadioButton.click();
	}
	
	public void clickOnAddToCartButton()
	{
		addToCartButton.click();
	}
	public void chooseHDDAndAddToCart()
	{
		hDD400GBRadioButton.click();
		addToCartButton.click();
	}

}
