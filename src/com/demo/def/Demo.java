package com.demo.def;

interface A{	
	void m1();
	//void chatting();
public default void sleeping()
	{
		System.out.println("sleeping with dreamzzz...");
	}

  static void chitchat()
  {
	  System.out.println("chit chatting in the class");
  }
}
public class Demo implements A{
 
	@Override
	public void m1()
	{
		System.out.println("eating in the class");
	}
	
	public void sleeping()
	{
		System.out.println("sleeping with dreamzzz along with eating...");
	}
	public static void main(String[] args) {
		
		Demo d= new Demo();		
		d.m1();
		d.sleeping();
		A.chitchat();
		
	}
}
