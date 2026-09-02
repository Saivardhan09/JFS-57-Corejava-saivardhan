package com.demo.java8;

import java.util.ArrayList;
import java.util.Collections;

class Employee {

	int empid;
	String empname;

	public Employee(int empid, String empname) {
		this.empid = empid;
		this.empname = empname;
	}

//	@Override
//	public String toString() {
//		return "Employee [empid=" + empid + ", empname=" + empname + "]";
//	}	
	
	public void display()
	{
		System.out.println(empid+" "+empname);
	}
}
public class EmployeeDemo {
	public static void main(String[] args) {
		ArrayList<Employee> al = new ArrayList();

		 al.add(new Employee(123, "sathya"));
		 al.add(new Employee(732, "bahu"));
		 al.add(new Employee(152, "deva"));
		 al.add(new Employee(836, "kalakeya"));	 
		 System.out.println(al);	 
		 //comparetpr c=lamdaecpres
		 Collections.sort
		 (al,(e1,e2)->(e1.empid>e2.empid)?-1:(e1.empid<e2.empid)?1:0);
	     
		 System.out.println(al);
	}

}
