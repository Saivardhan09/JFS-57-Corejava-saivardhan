package com.demo.kw;

public class Student {

	String name; //instance -->Object
	
	public Student(String name) {
      name=name; //bahubali=bahubali
	}
	
	public void dispaly()
	{
		System.out.println(name);
		System.out.println(this);
	}
	
	public static void main(String[] args) {
		
		Student st= new Student("bahubali");
		st.dispaly();
		System.out.println(st);
		
	}
}
