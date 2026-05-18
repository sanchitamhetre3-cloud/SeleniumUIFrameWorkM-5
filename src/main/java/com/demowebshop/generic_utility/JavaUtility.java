package com.demowebshop.generic_utility;

import java.lang.constant.ConstantDesc;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.UUID;

public class JavaUtility {
//TimeStamp
	public String getTimeStamp()
	{
		DateTimeFormatter formatter=DateTimeFormatter.ofPattern("yyyy-MM-dd_HH:mm:ss");
		 return LocalDateTime.now().format(formatter); 
	}
	//RandomNumbers
	public int getRandomNumbers(int boundary)
	{
	   Random random=new Random();
	   return  random.nextInt(boundary);
	}
	//Unique Values
	public String getUniqueNumber()
	{
		 return UUID.randomUUID().toString();
	}
}
