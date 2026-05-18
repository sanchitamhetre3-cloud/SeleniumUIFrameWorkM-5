package com.demowebshop.generic_utility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;


public class ExcelUtility {

	public final String filePath="./src/test/resources/DWS_TestData/RegisterNewUserTestData.xlsx";
	public   final String fetchDataFromSingleCellInExcel(String sheetName, int rowNum,int cellNum) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream(filePath);
	     
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet(sheetName);
	 String value= sh.getRow(rowNum).getCell(cellNum).getStringCellValue();
	 wb.close();
	  return value;
	
	}

}
