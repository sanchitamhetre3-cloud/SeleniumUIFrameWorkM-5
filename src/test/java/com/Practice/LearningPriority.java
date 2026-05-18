package com.Practice;

import org.testng.annotations.Test;

public class LearningPriority 
{
	@Test (priority=1)
	public void addNewMember()
	{
		System.out.println("New member added");
	}
	@Test (priority=2)
	public void editAddedMember()
	{
		System.out.println("The Details of the added member is changed");
	}
	@Test(priority=3)
	public void deleteTheMember()
	{
		System.out.println("added  Member has been successfully  Deleted ");
	}

}
