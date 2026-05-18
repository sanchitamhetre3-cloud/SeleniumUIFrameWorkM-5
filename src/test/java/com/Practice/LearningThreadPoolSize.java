package com.Practice;

import org.testng.annotations.Test;

public class LearningThreadPoolSize {
	@Test (priority=1,invocationCount=5,threadPoolSize=3)
	public void addNewMember()
	{
		System.out.println("New member added");
	}
	@Test(priority=2,invocationCount=3,threadPoolSize=2)
	public void editAddedMember()
	{
		System.out.println("The Details of the added member is changed");
	}
	@Test(priority=3,invocationCount=2,threadPoolSize=1)
	public void deleteTheMember()
	{
		System.out.println("added  Member has been successfully  Deleted ");
	}

}
