package com.Practice;

import org.testng.annotations.Test;

public class Task1 extends SampleBaseClass {
	@Test
	public void M1()
	{
		System.out.println("M1 Is  running");
	}
	@Test
	public void M2()
	{
		System.out.println("M2 Is  running");
	}
	
	class Task2 extends Task1
	{
		@Test
		public void M3()
		{
			System.out.println("M3 Is  running");
		}
		@Test
		public void M4()
		{
			System.out.println("M4 Is  running");
		}
	}
}
