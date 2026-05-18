package com.demowebshop.login;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.time.temporal.TemporalUnit;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v142.browser.Browser;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.demowebshop.generic_utility.BaseClass;
import com.demowebshop.generic_utility.FileUtility;
import com.demowebshop.generic_utility.JavaUtility;
import com.demowebshop.generic_utility.WebDriverUtility;
import com.demowebshop.object_repository.HomePage;
import com.demowebshop.object_repository.LoginPage;
import com.demowebshop.object_repository.MyAccountPage;
import com.demowebshop.object_repository.PasswordRecoveryPage;

public class LoginUsingValidCredentialsTest  extends BaseClass{
	              @Test
	              public void loginAsValidUser() throws InterruptedException, IOException {
	           LoginPage lp=new LoginPage(driver);
	           MyAccountPage acp=new MyAccountPage(driver);
	           hp.clickOnLoginLink();
	           lp.enterValidCredentialsAndLogin(email, password);
	           hp.clickOnMyAccountLink();
	           
	           Assert.assertTrue(acp.getPageHeaader().isDisplayed());
	           Reporter.log("The Login is Successful",true);
	           hp.clickOnLogoutLink();
	          Assert.assertEquals(wu.fetchTitleOfcurrentPage(driver), fu.fetchDataFromPropertiesFile(browser));
				Reporter.log("Test case Status :Pass ",true);
			}
	              @Test(groups={"smoke"})
	              public void recoverPassword() throws IOException
	              {
	            		LoginPage lp= new LoginPage(driver);
	            		PasswordRecoveryPage prp=new PasswordRecoveryPage(driver);
	    				hp.clickOnLoginLink();
                    lp.clickOnForgotPasswordLink();
                    prp.sendFPasswordRecovery(email);
                    wu.waitForTheElementToBeVisible(driver, 10, prp.getRecoveryMesage());
                    //validation
                    
	  				Assert.assertTrue(prp.fetchRecoveryMessage().contains("Email with instructions has been sent to you."));
	  				Reporter.log("Test Case Status: Pass",true);
	              }
}
