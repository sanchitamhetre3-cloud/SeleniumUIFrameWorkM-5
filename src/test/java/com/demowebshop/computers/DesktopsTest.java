package com.demowebshop.computers;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.demowebshop.generic_utility.BaseClass;
import com.demowebshop.generic_utility.FileUtility;
import com.demowebshop.generic_utility.WebDriverUtility;
import com.demowebshop.object_repository.BuildYourOwnComputerPage;
import com.demowebshop.object_repository.ComputersPage;
import com.demowebshop.object_repository.DesktopsPage;
import com.demowebshop.object_repository.HomePage;
import com.demowebshop.object_repository.ShoppingCartPage;

public class DesktopsTest extends BaseClass {
	@Test 
	public void addProductToCart() throws IOException
	{
		//Launching The Browser
		HomePage hp=new HomePage(driver);
		
		//clicking on computers link
		hp.clickOnComputerLink();
		
		//clicking on desktops
		ComputersPage cp=new ComputersPage(driver);
		cp.clickOnDesktopsLink();
		
		//select A to Z
		DesktopsPage dp=new DesktopsPage(driver);
		
		//select 4 per page
		//Add to cart
		
		dp.performAddToCartForBuildYourOwnComputer();
		

		//click on 400gb HDD
				BuildYourOwnComputerPage bd=new BuildYourOwnComputerPage(driver);
				//click on add to cart
				bd.chooseHDDAndAddToCart();
				//click on shopping cart
				hp.ClickOnShoppingCartLink();
				//verify
				String expectedProductName="Build your own computer";
				ShoppingCartPage sp=new ShoppingCartPage(driver);
				
				if(sp.fetchProductName().contains(expectedProductName))
				{
					System.out.println("Pass");
				}
				else
				{
				
					System.out.println("Fail");
				}

		         wu.quitFromTheBrowser(driver);
		         
	}

}
