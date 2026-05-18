package com.Practice;

import org.testng.annotations.Test;

public class LearningTimeOut {
	
	//Time Duration provided for execution is 1 seconds
	@Test(timeOut=1000) 
	public void  meth() throws InterruptedException
	 {
		//waiting for 3 seconds
		Thread.sleep(3000);// throws  ThreadTimeoutException
	 }
	
}
