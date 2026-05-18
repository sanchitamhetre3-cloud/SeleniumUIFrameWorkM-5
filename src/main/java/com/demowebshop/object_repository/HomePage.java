package com.demowebshop.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.demowebshop.generic_utility.BaseClass;

public class HomePage {
	
	public WebDriver driver;
	public HomePage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(linkText="Log in")
    private WebElement loginLink;

    public WebElement getLoginLink() 
    {
		return loginLink;
	}
    
	@FindBy(xpath="//div[@class='header-links']/..//a[@class='account']")
    private WebElement myAccountLink;
	  
	public WebElement getMyAccountLink() {
			 return myAccountLink;
		 }

	  @FindBy(linkText="Log out")
     private WebElement logoutLink;
    
     public WebElement getLogoutLink() {
    	   
		 return logoutLink;
	 }
	 
     @FindBy(linkText ="Register")
     private WebElement registerLink;
     
     
      public WebElement getRegisterLink() {
		return registerLink;
	}

	  @FindBy(linkText="Computers")
      private WebElement computersLink;
	  
    		 public WebElement getComputersLink() {
		return computersLink;
	}
    		@FindBy(linkText = "Shopping cart")
    		private WebElement shoppingCartLink;
    		
	 public void setShoppingCartLink(WebElement shoppingCartLink) {
				this.shoppingCartLink = shoppingCartLink;
			}
	 //Business logic
     public void clickOnLoginLink() {
     loginLink.click();
     }
     public void clickOnMyAccountLink() {
         myAccountLink.click();
         }
         
     public void clickOnLogoutLink() {
         logoutLink.click();
         }
         
     public void clickOnRegisterLink()
     {
    	 registerLink.click();
     }
     public void clickOnComputerLink()
     {
    	 computersLink.click();
     }
     public void ClickOnShoppingCartLink()
     {
    	 shoppingCartLink.click();
     }
     
}
