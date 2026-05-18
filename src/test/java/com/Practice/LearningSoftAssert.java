package com.Practice;

import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class LearningSoftAssert {
	@Test
	public void SampleSoftAssert()
	{
		String expectedCondition="Home Page";
		String actualCondition="DashBoard";
		SoftAssert sw=new SoftAssert();
		sw.assertEquals(actualCondition,expectedCondition);
		Reporter.log("Pass",true);
		sw.assertAll();
		
	}
	@Test
	public void SampleSoftAssert1()
	{
		String expectedCondition="Home Page";
		String actualCondition="DashBoard";
		SoftAssert sw=new SoftAssert();
		sw.assertTrue(actualCondition.equals(expectedCondition));
		Reporter.log("Pass",true);
		sw.assertAll();
		
	}

}
