package com.demowebshop.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.demowebshop.generic_utility.SelectHelper;

public class DesktopsPage 
{
	public WebDriver driver;
	
	public DesktopsPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements( driver,this);
   }
	
	@FindBy(id = "products-orderby")
	private WebElement sortByDropdown;
	
	@FindBy(id = "products-pagesize")
	private WebElement displayPerPageDropdown;
	
	@FindBy(xpath = "//div[@data-productid='16']//input")
	private WebElement buidYourOwnComputersAddToCartButton;

	public WebElement getSortByDropdown() 
	{
		return sortByDropdown;
	}

	public WebElement getDisplayPerPageDropdown() 
	{
		return displayPerPageDropdown;
	}

	public WebElement getBuidYourOwnComputersAddToCartButton()
	{
		return buidYourOwnComputersAddToCartButton;
	}

	//Business logic
	public void selectAtoZOptions()
	{
		SelectHelper sh=new SelectHelper(sortByDropdown);
		sh.selectOptionsFromDropDown("https://demowebshop.tricentis.com/desktops?orderby=5");
	}
	
	public void SelectFourPerPageOptions()
	{
	  SelectHelper sh=new SelectHelper(displayPerPageDropdown);
	  sh.selectOptionsFromDropDown("https://demowebshop.tricentis.com/desktops?orderby=5&pagesize=4");
	}
	
	public void ClickOnAddToCart()
	{
		buidYourOwnComputersAddToCartButton.click();
	}
	
	public void performAddToCartForBuildYourOwnComputer()
	{
		SelectHelper sh=new SelectHelper(sortByDropdown);
		sh.selectOptionsFromDropDown("https://demowebshop.tricentis.com/desktops?orderby=5");
		SelectHelper shh=new SelectHelper(displayPerPageDropdown);
		sh.selectOptionsFromDropDown("4");
		buidYourOwnComputersAddToCartButton.click();
	}
}