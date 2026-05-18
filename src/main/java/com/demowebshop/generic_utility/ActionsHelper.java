package com.demowebshop.generic_utility;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.WheelInput.ScrollOrigin;

public class ActionsHelper {
          
	      public Actions act;
	      
		public ActionsHelper(WebDriver driver)
		{
			this.act=new Actions(driver);
		}
		
		public void leftMouseClick(WebElement element)
		{
			act.click(element).perform();
		}
		public void leftMouseDoubleClick(WebElement element)
		{
			act.doubleClick(element).perform();
		}
		public void rightMouseClick(WebElement element)
		{
			act.contextClick(element).perform();
		}
		public void ScrollToLocatedElement(WebElement element)
		{
			act.scrollToElement(element).perform();
		}
		public void ScrollToCoordinates(int x, int y)
		{
			act.scrollByAmount(x, y).perform();
		}
		public void mouseHoverOnElement(WebElement element)
		{
			act.moveToElement(element).perform();
		}
		public void mouseHoverOnCoordinate(int x, int y)
		{
			act.moveByOffset(x, y).perform();
		}
		public void mouseHoverOnElementWithPricision(WebElement element,int x, int y)
		{
			act.moveToElement(element, x, y).perform();
		}
		public void pressNavigationArrowDown(int numofTimesToPress)
		{
			for(int i=1;i<=numofTimesToPress;i++)
			{
				act.keyDown(Keys.ARROW_DOWN).keyUp(Keys.ARROW_DOWN).perform();
			}
		}
		public void pressEnterKey()
		{
			act.keyDown(Keys.ENTER).keyUp(Keys.ENTER).perform();
		}
		//Drag and Drop
		public void dragAndDropOnElement(WebElement sourceElement,WebElement targetElement)
		{
			act.dragAndDrop(sourceElement, targetElement).perform();
		}
		public void dragAndDropOnCoordinates(WebElement sourceElement,int x, int y)
		{
			act.dragAndDropBy(sourceElement, x, y).perform();
		}
		
}


