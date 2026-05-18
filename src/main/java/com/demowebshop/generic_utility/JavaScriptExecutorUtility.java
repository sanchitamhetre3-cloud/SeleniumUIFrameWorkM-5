package com.demowebshop.generic_utility;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class JavaScriptExecutorUtility {

	public JavascriptExecutor js;
	
	 public  JavaScriptExecutorUtility(WebDriver driver)
	{
		this.js=(JavascriptExecutor)driver;
	}
	//scrolling
	 public void scrollFromTheOrigin(int x, int y)
	 {
		 js.executeScript("window.scrollTo("+x+","+y+")");
	 }
	 public void scrollFromTheCurrentPositionUsingCoordinates(int x, int y)
	 {
		 js.executeScript("window.scrollBy("+x+","+y+")");
	 }
	 public void scrollFromTheElement(boolean upOrDown,WebElement target)
	 {
		 js.executeScript("arguments[0].scrollIntoView("+upOrDown+")",target);
	 }
	//clicking
	 public void clickOnLocatedElement(WebElement target)
	 {
		 js.executeScript("arguments[0].click()",target);
	 }
	 //typing
	public void enterTextInTheElement(String text,WebElement target)
	{
		 js.executeScript("arguments[0].value="+text+"",target);
	}
}
