package com.Practice;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class LearningAssertion {
@Test
public void sumAssert()
{
	int a=5,b=10;
	int sum=a+b;
	if(sum==15)
		Reporter.log("Pass",true);
	else
		Reporter.log("Fail",true);
		
}

}
