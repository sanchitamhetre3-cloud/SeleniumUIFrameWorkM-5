package com.Practice;

import org.testng.annotations.Test;

public class LearningDependsOn1 {
	@Test
	public void loginDemowebShop()
	{
		System.out.println("Code login as valid user");
	}
	@Test(dependsOnMethods = "loginDemowebShop")
	public void addProductAndCheckout()
	{
		System.out.println("Code add a product and checkout");
	}
	

}
