package com.Practice;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PracticeFindAll {
	static String orangeUrl="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	static String swagUrl="https://www.saucedemo.com/";
	static  String OrgUserName="Admin";
	static String orgPassword="admin123";
	static String swagUserName="problem_user";
	static String swagPassoword="secret_sauce";
	 WebDriver driver;
	 
	public PracticeFindAll(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindAll({@FindBy(id="user-name"),@FindBy(name="username")})
	private WebElement userName;
	
	public WebElement getUserName() {
		return userName;
	}
	@FindAll({@FindBy(id="password"),@FindBy(name="password")})
	private WebElement password;
	public WebElement getPassword() {
		return password;
	}
	@FindAll({@FindBy(id="login-button"),@FindBy(css ="[type='sbmit']")})
	private WebElement loginButton;
	public WebElement getLoginButton() {
		return loginButton;
	}
public static void main(String[] args)
{
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get(swagUrl);
	PracticeFindAll pfa=new PracticeFindAll(driver);
	pfa.getUserName().sendKeys(swagUserName);
	pfa.getPassword().sendKeys(swagPassoword);
	pfa.getLoginButton().click();
	
}
}
