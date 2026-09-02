package com.demo.kw;

class Person{	
	int salary=60000;
	public void getSalary(int salary)
	{
		salary=50000;
		System.out.println("parent salary is :"+salary);
		System.out.println("parent class global slary :"+this.salary);
	}	
}
public class Employee extends Person {

	int salary=30000;
	public void getSalary(double salary)
	{
		System.out.println("my parttime salary is :"+salary);
	}
	public void getSalary(int salary)
	{
		 salary=20000;
		System.out.println(salary);//local
		System.out.println(this.salary);//global
		super.getSalary(40000);
		//this.getSalary(70000);
		System.out.println(this);
	}
	public static void main(String[] args) {
		
		Employee emp= new Employee();
		emp.getSalary(10000);
	}
}
