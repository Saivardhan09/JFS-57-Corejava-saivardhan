package com.demo;

public class Test {
		 
	//global variables
	    int age=909;
 static	String school="gddsjfhvzds";
public static void main(String[] args) {
	
	int age=90;
	System.out.println("my age is :"+age);
	
	Test t= new Test(); //object createion
	
	System.out.println("my global age is :"+t.age);
	System.out.println("my school name is :"+Test.school);
	
}
}
