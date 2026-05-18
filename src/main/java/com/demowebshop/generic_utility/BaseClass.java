package com.demowebshop.generic_utility;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.demowebshop.object_repository.HomePage;

public class BaseClass {
public WebDriver driver;
public	FileUtility fu;
public HomePage hp;
public String browser;
public String url;
public String email;
public String password;
public WebDriverUtility wu;
@BeforeSuite
public void configBeforeSuite()
{
	System.out.println("Initiating Suite Execution and Connecting to Database");
}
@BeforeTest
public void configBeforeTest()
{
	System.out.println("Initiating  Before Test Execution and Setting Environment Variable ");
}
@BeforeClass
public void configBeforeClass() throws IOException
{
	System.out.println("Initiating Before Class Execution ");
	fu=new FileUtility();
	browser=fu.fetchDataFromPropertiesFile("Browser");
	url=fu.fetchDataFromPropertiesFile("URL");
	email=fu.fetchDataFromPropertiesFile("ValidEmail");
	password=fu.fetchDataFromPropertiesFile("ValidPassword");
	
}
@BeforeMethod
public void configBeforeMethod()
{
	System.out.println("Initiating Before Method Execution");
	if(browser.contains("chrome"))
	driver=new ChromeDriver();
	else if(browser.contains("firefox"))
		driver=new FirefoxDriver();
	else if(browser.contains("edge"))
		driver=new EdgeDriver();

	wu=new WebDriverUtility();
	hp=new HomePage(driver);
	wu.maximizeBrowser(driver);
	wu.addGlobalWaitToPage(driver, 15);
	wu.OpenTheWebPage(driver, url);
}


@AfterMethod
public void configAfterMethod()
{
	wu.quitFromTheBrowser(driver);
}
@AfterClass
public void configAfterClass()
{
	System.out.println("Terminating the class Execution");	
}
@AfterTest
public void configAfterTest()
{
	System.out.println("Terminating the Test Execution");	
}
@AfterSuite
public void configAfterSuite()
{
	System.out.println("Terminating the suite Execution and disonnecting from DataBase");	
}
}
