package com.demowebshop.generic_utility;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {

		//To switch the driver control to the child or tab
		
		public void swithToChildWindowOrTab(WebDriver driver, String childWindowUrl)
		{
			 Set<String>	allIds=driver.getWindowHandles();
			 for(String windowId:allIds)
			 {
				 driver.switchTo().window(windowId);
				 
				 if(driver.getCurrentUrl().contains(childWindowUrl))
				 {
					 break;
				 }
			 }
		}		
			 public void switchToChildWindowOrTab(WebDriver driver,String pageTitle)
			 {
				 Set<String> allIds=driver.getWindowHandles();
				 for(String windowId:allIds)
				 {
					 if(driver.getTitle().contains(pageTitle))
					 {
						 break;
					 }
				 }
			}
			 //To launch and switch the control to new window
			 public void lunchNewWindow(WebDriver driver)
			 {
				 driver.switchTo().newWindow(WindowType.WINDOW);
				 
			 }
			 //To launch and switch the control, to new tab
			 public void launchNewTab(WebDriver driver)
			 {
				 driver.switchTo().newWindow(WindowType.TAB);
			 }
			 //Manage The browser
			 //maximize
			 public void maximizeBrowser(WebDriver driver)
			 {
				 driver.manage().window().maximize();
			 }
			 //Minimize
			 public void minimizeBrowser(WebDriver driver)
			 {
				 driver.manage().window().minimize();
			 }
			 //Full-Screen
			 public void launchBrowserInFullScreen(WebDriver driver)
			 {
				 driver.manage().window().fullscreen();
			 }
			 
			 //getSize
			 public Dimension fetchBrowserDimension(WebDriver driver)
			 {
				 return driver.manage().window().getSize();
			 }
			
			 //setSize
			 public void SetBrowserDimension(WebDriver driver,int width,int height)
			 {
				driver.manage().window().setSize(new Dimension(width,height));			 
			 }
			 //GetPosition
			 public Point fetchBrowserCoordinates(WebDriver driver)
			 {
				 return driver.manage().window().getPosition();
			 }
			 //SetPosition
			 public void setBrwoserCoordinates(WebDriver driver, int x, int y)
			 {
				 driver.manage().window().setPosition(new Point(x,y));
			 }
			 //implicit Wait
			 public void addGlobalWaitToPage(WebDriver driver,long seconds)
			 {
				 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
			 }
			 //Explicit Wait
			 public void waitForTheElementToBeClickable(WebDriver driver,long second, WebElement element)
			 {
				 WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(second));
				  wait.until(ExpectedConditions.elementToBeClickable(element));
			 }
			 public void waitForTheElementToBeVisible(WebDriver driver,long second, WebElement element)
			 {
				 WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(second));
				  wait.until(ExpectedConditions.visibilityOf(element));
			 }
	//alert
			 public void acceptJavaScriptPopup(WebDriver driver)
			 {
				 driver.switchTo().alert().accept();
			 }
			 public void dismissJavaScriptPopup(WebDriver driver)
			 {
				 driver.switchTo().alert().dismiss();
			 }
			 public  void addTextAndAcceptJavaScriptPopup(WebDriver driver,String inputText)
			 {
				 Alert alert=driver.switchTo().alert();
				 alert.sendKeys(inputText);
				 alert.accept();
			 }
			 public  void addTextAndDismissJavaScriptPopup(WebDriver driver,String inputText)
			 {
				 Alert alert=driver.switchTo().alert();
				 alert.sendKeys(inputText);
				 alert.dismiss();
			 }
			 public String fetchJavaScriptPopupMessage(WebDriver driver)
			 {
				 return driver.switchTo().alert().getText();
			 }
			 //Frames
			 public void swtichTheControlInFrameByIndex(WebDriver driver,int frameIndex)
			 {
				 driver.switchTo().frame(frameIndex);
			}
			 public void swtichTheControlInFrameByAttribute(WebDriver driver,String nameOrId)
			 {
				 driver.switchTo().frame(nameOrId);
			}
			 public void switchTheControlToFrameByLocatedWebElement(WebDriver driver,WebElement element)
			 {
				 driver.switchTo().frame(element);
			 }
			 public void switchTheControlBackToParentFrame(WebDriver driver)
			 {
				 driver.switchTo().parentFrame();
			 }
			 public void switchTheControlBackToMainFrame(WebDriver driver)
			 {
				 driver.switchTo().defaultContent();
			 }
			 //Navigation
			 public void NavigateToWebPage(WebDriver driver,String url)
			 {
				driver.navigate().to(url);
			 }
			 public void NavigateForwardToWebPage(WebDriver driver)
			 {
				 driver.navigate().forward();
			 }
			 public void NavigateBackwardToWebPage(WebDriver driver)
			 {
				 driver.navigate().back();
			 }
			 public void refreshTheWebPage(WebDriver driver)
			 {
				 driver.navigate().refresh();
			 }
			 //Get
			 public void OpenTheWebPage(WebDriver driver,String url)
			 {
				 driver.get(url);
			 }
			 //GetTitle
			 public String fetchTitleOfcurrentPage(WebDriver driver)
			 {
				 return driver.getTitle();
			 }
			 //GetCurrentUrl
			 public String fetchUrlOfCurrentPage(WebDriver driver)
			 {
				 return driver.getCurrentUrl();
			 }
			 //close
			 public void closeTheCurrentBrowserWindow(WebDriver driver)
			 {
				 driver.close();
			 }
			 //quit
			 public void quitFromTheBrowser(WebDriver driver)
			 {
				 driver.quit();
			 }
		}

	


