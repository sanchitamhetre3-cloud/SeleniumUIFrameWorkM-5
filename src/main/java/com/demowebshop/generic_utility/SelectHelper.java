package com.demowebshop.generic_utility;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class SelectHelper {
	public Select sel;
	
	public SelectHelper(WebElement dropDownElement)
	{
		this.sel=new Select(dropDownElement);	
	}
	//Selection methods
	public void selectOptionsFromDropDown(int indexNo)
	{
		sel.selectByIndex(indexNo);
	}
	public void selectOptionsFromDropDown(String valueAttribute)
	{
		sel.selectByValue(valueAttribute);
	}
	public void selectOptionsFromDropDownByText(String valueAttribute)
	{
		sel.selectByVisibleText(valueAttribute);
	}
	public void selectOptionsFromDropDownByPartialText(String valueAttribute)
	{
		sel.selectByContainsVisibleText(valueAttribute);
	}
	//De-selection  methods
	
	public void deSelectOptionsFromDropDown(int indexNo)
	{
		sel.deselectByIndex(indexNo);
	}
	public void deSelectOptionsFromDropDown(String valueAttribute)
	{
		sel.deselectByValue(valueAttribute);
	}
	public void deSelectOptionsFromDropDownByText(String valueAttribute)
	{
		sel.deselectByVisibleText(valueAttribute);
	}
	public void deSelectOptionsFromDropDownByPartialText(String valueAttribute)
	{
		sel.deSelectByContainsVisibleText(valueAttribute);
	}
	public void deSelectAllOptions()
	{
		sel.deselectAll();
	}
	//all options
	public void fetchAllOptionsInDropDown()
	{
		 List<WebElement>options=sel.getAllSelectedOptions();
		 for(WebElement webElement:options)
		 {
			 System.out.println(webElement.getText());
		 }
	}
	//multiple verification
	public boolean checkForMultiSelect()
	{
		return sel.isMultiple();
	}

}
