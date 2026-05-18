package com.Practice;

import org.testng.annotations.Test;

public class Member {
	@Test 
	public void addNewMember()
	{
		System.out.println("New member added");
	}
	@Test
	public void editAddedMember()
	{
		System.out.println("The Details of the added member is changed");
	}
	@Test
	public void deleteTheMember()
	{
		System.out.println("added  Member has been successfully  Deleted ");
	}

}
