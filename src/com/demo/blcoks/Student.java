package com.demo.blcoks;

public class Student {

	private int marks;//0
	private String name;
	
	public void setMarks(int marks)
	{
		if(marks>=0 && marks<=100)
		{
		this.marks=marks; //this.marks=190
		}else {
			//System.out.println("invalid marks...");
			throw new IllegalArgumentException("INVALID MARKS");
		}
	}
	
	public int getMarks()
	{
		return marks;
	}
	
	public void setName(String name)
	{
		this.name=name;
	}
	
	public String getName()
	{
		return name;
	}
}
