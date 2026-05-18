package com.demowebshop.register;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.demowebshop.generic_utility.BaseClass;
import com.demowebshop.generic_utility.ExcelUtility;
import com.demowebshop.generic_utility.FileUtility;
import com.demowebshop.generic_utility.JavaUtility;
import com.demowebshop.generic_utility.WebDriverUtility;
import com.demowebshop.object_repository.HomePage;
import com.demowebshop.object_repository.RegisterPage;
import com.demowebshop.object_repository.RegisterResultPage;

public class RegisterNewUserTest  extends BaseClass
{
	@Test(groups={"Regression"})
	public void newUserRegistration() throws IOException{
       //Reading data from excel file
		ExcelUtility eu=new ExcelUtility();
		String fn = eu.fetchDataFromSingleCellInExcel("registerNewUser",5 , 0);
		String ln = eu.fetchDataFromSingleCellInExcel("registerNewUser",5 , 1);
		String emailpart1 = eu.fetchDataFromSingleCellInExcel("registerNewUser",5 , 2);
		String emailpart2 = eu.fetchDataFromSingleCellInExcel("registerNewUser",5 , 3);
		String password = eu.fetchDataFromSingleCellInExcel("registerNewUser",5 , 4);

		RegisterPage rp=new RegisterPage(driver);
		RegisterResultPage rrp=new RegisterResultPage(driver);
		hp.clickOnComputerLink();
		rp.registerAsNewUser(fn, ln, emailpart1, emailpart2, password);
		Assert.assertEquals(rrp.fetchTextOfSuccessMessage(),"Your registration completed");
		Reporter.log("Test case Satus: Pass",true);
	}
}
