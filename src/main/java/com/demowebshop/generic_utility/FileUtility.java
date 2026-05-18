package com.demowebshop.generic_utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {
	public final String filePath="./src/test/resources/CommonDataLogin.properties";

	public String fetchDataFromPropertiesFile(String keyName) throws IOException
	{ 
		 
		//File file=new File("./src/test/resources/CommonDataLogin.properties");// create the  file object and internally convert the file into binary code
		//FileInputStream fis=new FileInputStream(file);
            
		//all operation done in one line (code optimization)
		FileInputStream fis=new FileInputStream(filePath);
		Properties prop=new Properties();
		prop.load(fis);
		
		//String value=prop.getProperty(keyName);
		
		fis.close();
		return prop.getProperty(keyName);//code opti

		
		
	}

}
